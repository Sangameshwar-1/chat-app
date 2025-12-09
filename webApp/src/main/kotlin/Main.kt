package com.chatapp.web

import react.*
import react.dom.client.createRoot
import web.dom.document
import kotlinx.browser.window

fun main() {
    window.onload = {
        val container = document.getElementById("root") ?: error("Couldn't find root container!")
        createRoot(container).render(App.create())
    }
}
