package com.android.jetpackapplication

import org.junit.Test

import org.junit.Assert.*
import org.junit.Before


/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class MainViewModelTest {

    private lateinit var viewModel: MainViewModel

    @Before
    fun setUp() {
        viewModel = MainViewModel()
        @Test
        fun onNameChange_updatesName() {
            val newName = "John Doe"
            viewModel.onNameChange(newName)
            assertEquals(newName,viewModel.name)
        }

    }
}