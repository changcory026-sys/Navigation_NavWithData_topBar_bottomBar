package com.jetpackcomposeexecise.navigationtest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetpackcomposeexecise.navigationtest.model.CourseUiState

@Composable
fun CourseDetail(
    uiState: CourseUiState,
    onNavToHomeScreen: () -> Unit,
    modifier: Modifier = Modifier,
){
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "CourseDetail Screen",
            fontSize = 36.sp,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = "课程编号：${uiState.id}",
            fontSize = 24.sp,
            modifier = Modifier.padding(8.dp)
        )
        Text(
            text = "课程名字：${uiState.name}",
            fontSize = 24.sp,
            modifier = Modifier.padding(8.dp)
        )
        Button(
            onClick = onNavToHomeScreen
        ) { Text(
            text = "Navigate to Home"
        ) }
    }
}