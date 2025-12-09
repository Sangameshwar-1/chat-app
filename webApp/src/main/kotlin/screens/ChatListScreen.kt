package com.chatapp.web.screens

import react.*
import react.dom.html.ReactHTML.button
import react.dom.html.ReactHTML.div
import react.dom.html.ReactHTML.h2
import react.dom.html.ReactHTML.p
import react.router.useNavigate
import emotion.react.css
import web.cssom.*

val ChatListScreen = FC<Props> {
    val navigate = useNavigate()
    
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
                justifyContent = JustifyContent.spaceBetween
                alignItems = AlignItems.center
            }
            
            h2 { +"Chats" }
            
            div {
                button {
                    css {
                        padding = 8.px
                        margin = 0.px
                        marginRight = 8.px
                        backgroundColor = Color("transparent")
                        color = Color("#ffffff")
                        border = None.none
                        cursor = Cursor.pointer
                        fontSize = 24.px
                    }
                    onClick = { navigate("/users") }
                    +"+"
                }
                
                button {
                    css {
                        padding = 8.px
                        margin = 0.px
                        backgroundColor = Color("transparent")
                        color = Color("#ffffff")
                        border = None.none
                        cursor = Cursor.pointer
                        fontSize = 16.px
                    }
                    onClick = { navigate("/profile") }
                    +"👤"
                }
            }
        }
        
        // Chat List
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
                +"No chats yet. Start a conversation!"
            }
        }
    }
}
