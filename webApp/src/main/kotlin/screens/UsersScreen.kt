package com.chatapp.web.screens

import react.*
import react.dom.html.ReactHTML.button
import react.dom.html.ReactHTML.div
import react.dom.html.ReactHTML.h2
import react.dom.html.ReactHTML.input
import react.dom.html.ReactHTML.p
import react.router.useNavigate
import emotion.react.css
import web.cssom.*
import web.html.InputType

val UsersScreen = FC<Props> {
    val navigate = useNavigate()
    var searchQuery by useState("")
    
    div {
        css {
            display = Display.flex
            flexDirection = FlexDirection.column
            height = 100.vh
        }
        
        // Header
        div {
            css {
                backgroundColor = Color("#128C7E")
                color = Color("#ffffff")
                padding = 16.px
                display = Display.flex
                alignItems = AlignItems.center
            }
            
            button {
                css {
                    backgroundColor = Color("transparent")
                    color = Color("#ffffff")
                    border = None.none
                    cursor = Cursor.pointer
                    fontSize = 24.px
                    marginRight = 16.px
                }
                onClick = { navigate("/chats") }
                +"←"
            }
            
            h2 { +"Select User" }
        }
        
        // Search Bar
        div {
            css {
                padding = 16.px
                backgroundColor = Color("#ffffff")
            }
            
            input {
                css {
                    width = 100.pct
                    padding = 12.px
                    border = Border(1.px, LineStyle.solid, Color("#ddd"))
                    borderRadius = 4.px
                    fontSize = 16.px
                }
                type = InputType.text
                placeholder = "Search users..."
                value = searchQuery
                onChange = { searchQuery = it.target.value }
            }
        }
        
        // Users List
        div {
            css {
                flex = Flex(1.0, 1.0, Auto.auto)
                overflowY = Overflow.scroll
                backgroundColor = Color("#ffffff")
            }
            
            p {
                css {
                    textAlign = TextAlign.center
                    padding = 32.px
                    color = Color("#666")
                }
                +"Loading users..."
            }
        }
    }
}
