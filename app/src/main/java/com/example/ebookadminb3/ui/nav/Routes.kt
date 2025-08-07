package com.example.ebookadminb3.ui.nav

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    object AddBooksScreen : Routes()

    @Serializable
    object DeleteBooksScreen : Routes()


}