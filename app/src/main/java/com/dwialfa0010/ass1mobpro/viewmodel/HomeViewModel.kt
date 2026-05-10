package com.dwialfa0010.ass1mobpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dwialfa0010.ass1mobpro.data.ViewPreference
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val preference: ViewPreference
) : ViewModel() {

    private val _showList = MutableStateFlow(true)
    val showList: StateFlow<Boolean> = _showList.asStateFlow()

    init {
        viewModelScope.launch {
            preference.showListFlow.collect {
                _showList.value = it
            }
        }
    }

    fun toggleView() {
        viewModelScope.launch {
            preference.saveViewMode(!_showList.value)
        }
    }
}