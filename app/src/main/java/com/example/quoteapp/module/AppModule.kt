package com.example.quoteapp.module

import com.example.quoteapp.data.QuoteRepository
import com.example.quoteapp.ui.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { QuoteRepository() }

    viewModel { HomeViewModel(get()) }

    
}
