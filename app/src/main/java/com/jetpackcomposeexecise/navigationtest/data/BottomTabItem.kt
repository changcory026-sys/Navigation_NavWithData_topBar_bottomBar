package com.jetpackcomposeexecise.navigationtest.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.jetpackcomposeexecise.navigationtest.HomeScreenRoute
import com.jetpackcomposeexecise.navigationtest.ProfileScreenRoute
import kotlinx.serialization.Serializable

//1. 定义底部 Tab 的数据
//1.1 定义底部 Tab 的数据结构（T 代表类型安全的路由对象）
data class BottomTabItem<T: Any>(
    val title: String,
    val icon: ImageVector,
    val route: T //比如 HomeScreenRoute
)
//1.2 定义底部 Tab 的具体数据
val bottomTabs = listOf(
    BottomTabItem("Home", Icons.Default.Home, HomeScreenRoute),
    BottomTabItem("Profile", Icons.Default.Person, ProfileScreenRoute)
)
