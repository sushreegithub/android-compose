package com.demo.mviapplication.view

sealed class MainState {
    object Idle:MainState()
    object Loading:MainState()
    data class Success<T>(val data:T):MainState()
    data class Error(val error:String?): MainState()
}