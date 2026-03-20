package com.jetpackcomposeexecise.navigationtest

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.jetpackcomposeexecise.navigationtest.model.CourseUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CourseViewModel(
    savedStateHandle: SavedStateHandle //不需手动传参，系统自动注入
): ViewModel() {

    //使用 toRoute 自动获取导航参数
    private val args = savedStateHandle.toRoute<CourseDetailScreenRoute>()

    //使用解析出来的数据
    private val _uiState = MutableStateFlow(
        CourseUiState(
            id = args.id,
            name = args.name
        )
    )
    val uiState = _uiState.asStateFlow()

    init {
        // 打印一下看看是否拿到了数据
        println("Course ID is: ${_uiState.value.id}")
    }
}