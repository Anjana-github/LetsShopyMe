package com.example.letsshopyme.data.remote

/**
 * STEP 1: A simple sealed class that wraps every possible outcome of
 * a network/repository call: Loading, Success, or Error.
 *
 * ViewModels expose this type so the UI can render a loading
 * animation, the real content, or an error message — without ever
 * needing to know about Retrofit, exceptions, or HTTP codes directly.
 */
sealed class ApiResult<out T> {
    data object Loading : ApiResult<Nothing>()
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String) : ApiResult<Nothing>()
}
