package com.example.DiaryApp.features.diarylist

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.DiaryApp.screen.diarylist.DiaryListState
import kotlinx.coroutines.launch

class DiaryListViewModel(application: Application) : ViewModel() {

    private val _state = MutableLiveData(DiaryListState())

    val state: LiveData<DiaryListState> = _state

    init {
        loadDiary()
    }

    private fun loadDiary() {
        viewModelScope.launch {

            _state.value = _state.value?.copy(isLoading = true)
            try {
                val dummy = listOf(
                    "dummy1","dummy2","dummy3"
                )
            } catch (e: Exception) {
                _state.value = _state.value?.copy(
                    isLoading = false,
                    error = "에러가 발생했습니다"
                )
            }
        }
    }
}


