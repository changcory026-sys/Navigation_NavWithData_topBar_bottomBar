package com.jetpackcomposeexecise.navigationtest

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jetpackcomposeexecise.navigationtest.data.bottomTabs
import kotlinx.serialization.Serializable

//1. 添加依赖
//2. 定义Route：
@Serializable //定义无参页面的Route
object HomeScreenRoute
@Serializable
object ProfileScreenRoute
@Serializable //定义有参页面的Route
data class CourseDetailScreenRoute(val id: Int, val name: String)

//3. 在页面架构中创建 Navigation
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CupcakeAppScreen(){
    //3.1 定义NavController：记录着所有的跳转逻辑和历史记录
    val navController = rememberNavController()

    //3.2 实时监听当前所在页面的完整信息
    val navBackStackEntry by navController.currentBackStackEntryAsState()//实时监听当前页面
    val currentDestination = navBackStackEntry?.destination //获取当前页面的所有信息
    //判断是否应该显示底部导航栏（此处假定只在首页和个人中心页面显示）
    val showBottomBar = currentDestination?.hasRoute(HomeScreenRoute::class) == true ||
            currentDestination?.hasRoute(ProfileScreenRoute::class) == true


    //3.3 判断返回栈中是否有能返回的上一页
    val canNavigateBack = navController.previousBackStackEntry != null

    //3.4 获取当前页的路由，由此动态决定标题栏的文字。注意：hasRoute 需要 Navigation 2.8.0+
    val topBarTitle = when{
        currentDestination?.hasRoute(HomeScreenRoute::class) == true -> "首页"
        currentDestination?.hasRoute(ProfileScreenRoute::class) == true -> "个人中心"
        currentDestination?.hasRoute(CourseDetailScreenRoute::class) == true -> "课程详情"
        else -> "我的应用"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                //3.5 根据当前页面，自动设置标题栏文本
                title = { Text(text = topBarTitle) },
                //3.6 根据当前页面，自动设置返回Icon
                navigationIcon = {
                    //能返回上一页才显示返回icon
                    if(canNavigateBack){
                        IconButton( onClick = {navController.navigateUp() }) { //也可以用navController.popBackStack()
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack, //AutoMirrored: 阿拉伯语地区自动镜像
                                contentDescription = "返回")
                        }
                    }
                }
            )
        },
        bottomBar = {
            if(showBottomBar){//判断是否要显示BottomBar:
                NavigationBar{//Material 3 中的底部导航栏组件
                    bottomTabs.forEach {tab ->
                        //判断当前Tab是否被选中
                        val isSelected =
                            currentDestination?.hasRoute(tab.route::class) ==true

                        //定义bottomBar中的每个Tab
                        NavigationBarItem(
                            selected = isSelected,
                            icon = {Icon( tab.icon, contentDescription = tab.title)},
                            label = { Text(text = tab.title)},
                            onClick = {
                                //执行跳转
                                navController.navigate(tab.route){
                                    //必须配置项1：将返回栈中起始页外的页面清空，防止无限堆叠
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true //记录当前页面的状态（比如列表滑动到了哪里）
                                    }
                                    //必须配置项2：防止重复点击
                                    launchSingleTop = true
                                    //必须配置项3：从其他页面切回本页后恢复页面状态
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) {innerPadding -> //注意：必须使用 innerPadding，否则内容会被顶部栏遮挡
        //3.2 定义NavHost
        NavHost( //3.2.1 定义NavHost的参数
            navController = navController,
            startDestination = HomeScreenRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            //3.2.2 定义NavHost的路由
            composable<HomeScreenRoute> {
                HomeScreen(
                    onNavToProfileScreen = {
                        navController.navigate(ProfileScreenRoute)
                    },
                    modifier = Modifier
                )
            }
            composable<ProfileScreenRoute> {
                ProfileScreen(
                    onNavToHomeScreen = {
                        navController.navigate(HomeScreenRoute)
                    },
                    onNavToCourseDetailScreen = {id, name->
                        navController.navigate(CourseDetailScreenRoute(id, name))
                    }
                )
            }
            composable<CourseDetailScreenRoute> {
                //在这里获取 ViewModel:
                //此处Navigation框架会将包含路由参数的SavedStateHandle注入该 ViewModel
                val viewModel: CourseViewModel = viewModel()

                //从ViewModel中获取uiState
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                //将拆解的数据传入界面
                CourseDetail(
                    uiState = uiState,
                    onNavToHomeScreen = {navController.navigate(HomeScreenRoute)}
                )
            }
        }
    }
}