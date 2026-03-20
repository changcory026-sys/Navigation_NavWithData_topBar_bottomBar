package com.jetpackcomposeexecise.navigationtest

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    onNavToHomeScreen: () -> Unit,
    onNavToCourseDetailScreen: (Int, String) -> Unit, //跳转回调（传递参数）
){
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Profile Screen",
            fontSize = 36.sp
        )
        Spacer(modifier = Modifier.height(36.dp))
        Button(
            onClick = onNavToHomeScreen
        ) { Text(
            text = "Navigate to Home"
        ) }
        Spacer(modifier = Modifier.height(36.dp))

        Button(
            onClick = { onNavToCourseDetailScreen(101,"化学") }//传入带传递的数据
        ) { Text(
            text = "Navigate to CourseDetailScreen(带参)"
        ) }

    }
}