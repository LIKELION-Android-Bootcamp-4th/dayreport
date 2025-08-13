package com.example.DiaryApp.screen.diarylist

import android.app.Application
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.DiaryApp.features.diarylist.DiaryListViewModel

private fun DiaryListViewModel.createDiary(newDiaryName: String) {}


private fun Nothing?.navigate(createRoute: Any) {}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiaryListScreen(navController: NavHostController) {
    val context = LocalContext.current
    val viewModel = remember {
        DiaryListViewModel(context.applicationContext as Application)
    }

    val state by viewModel.state.observeAsState(DiaryListState())

    var newDiaryName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Diary",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {},
                actions = {
                }
            )
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 15.dp, start = 15.dp, end = 15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = newDiaryName,
                        onValueChange = { newDiaryName = it},
                        label = { Text("새로운 일기") },
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    )

                    Button(
                        onClick = {
                            if (newDiaryName.isNotBlank()) {
                                viewModel.createDiary(newDiaryName)
                            }
                        },
                        modifier = Modifier.height(56.dp)
                    ) {
                        Text("생성")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))


                if (state.isLoading) {
                    CircularProgressIndicator()
                } else if (state.diarylist.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("일기가 없습니다")
                    }
                } else {
                    LazyColumn {
                        items(state.diarylist) { diary ->
                            DiaryItem(
                                diary = diary,
                                onClick ={
                                }
                            )
                        }
                    }
                }
            }
        }
    )
}



@Composable
fun DiaryItem(diary: Map<String, String>, onClick: () -> Unit) {
    TODO("Not yet implemented")
}




