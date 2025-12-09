package com.chatapp.web.screens

import react.*
import react.dom.html.ReactHTML.button
import react.dom.html.ReactHTML.div
import react.dom.html.ReactHTML.h2
import react.dom.html.ReactHTML.h3
import react.dom.html.ReactHTML.p
import react.router.useNavigate
import emotion.react.css
import web.cssom.*

val ProfileScreen = FC<Props> {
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
            
            h2 { +"Profile" }
        }
        
        // Profile Content
        div {
            css {
                flex = Flex(1.0, 1.0, Auto.auto)
                padding = 24.px
                backgroundColor = Color("#ffffff")
                display = Display.flex
                flexDirection = FlexDirection.column
                alignItems = AlignItems.center
            }
            
            div {
                css {
                    width = 120.px
                    height = 120.px
                    borderRadius = 50.pct
                    backgroundColor = Color("#128C7E")
                    display = Display.flex
                    alignItems = AlignItems.center
                    justifyContent = JustifyContent.center
                    fontSize = 48.px
                    color = Color("#ffffff")
                    marginBottom = 24.px
                }
                +"👤"
            }
            
            h3 {
                css {
                    marginBottom = 8.px
                }
                +"User Name"
            }
            
            p {
                css {
                    color = Color("#666")
                    marginBottom = 32.px
                }
                +"user@example.com"
            }
            
            button {
                css {
                    padding = 12.px.unsafeCast<Padding>()
                    paddingLeft = 32.px
                    paddingRight = 32.px
                    backgroundColor = Color("#d32f2f")
                    color = Color("#ffffff")
                    border = None.none
                    borderRadius = 4.px
                    cursor = Cursor.pointer
                    fontSize = 16.px
                }
                onClick = { navigate("/") }
                +"Sign Out"
            }
        }
    }
}
