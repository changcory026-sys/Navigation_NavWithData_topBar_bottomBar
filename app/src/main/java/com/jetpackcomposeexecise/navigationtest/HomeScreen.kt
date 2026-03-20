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
import org.intellij.lang.annotations.JdkConstants

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavToProfileScreen: () -> Unit,
   //onNavToCourseDetailScreen: () -> Unit
){
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Home Screen",
            fontSize = 36.sp
        )
        Spacer(modifier = Modifier.height(36.dp))
        Button(
            onClick = onNavToProfileScreen
        ) { Text(
            text = "Navigate to Profile"
        ) }
    }
}