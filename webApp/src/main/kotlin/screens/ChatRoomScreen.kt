package com.chatapp.web.screens

import react.*
import react.dom.html.ReactHTML.button
import react.dom.html.ReactHTML.div
import react.dom.html.ReactHTML.h3
import react.dom.html.ReactHTML.input
import react.dom.html.ReactHTML.p
import react.router.useNavigate
import react.router.useParams
import emotion.react.css
import web.cssom.*
import web.html.InputType

val ChatRoomScreen = FC<Props> {
    val params = useParams()
    val chatId = params["chatId"]
    val navigate = useNavigate()
    
    var messageText by useState("")
    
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
            
            h3 { +"Chat Room" }
        }
        
        // Messages Area
        div {
            css {
                flex = Flex(1.0, 1.0, Auto.auto)
                overflowY = Overflow.scroll
                padding = 16.px
                backgroundColor = Color("#ECE5DD")
            }
            
            p {
                css {
                    textAlign = TextAlign.center
                    color = Color("#666")
                }
                +"No messages yet"
            }
        }
        
        // Message Input
        div {
            css {
                display = Display.flex
                padding = 16.px
                backgroundColor = Color("#ffffff")
                borderTop = Border(1.px, LineStyle.solid, Color("#ddd"))
            }
            
            input {
                css {
                    flex = Flex(1.0, 1.0, Auto.auto)
                    padding = 12.px
                    border = Border(1.px, LineStyle.solid, Color("#ddd"))
                    borderRadius = 24.px
                    fontSize = 16.px
                    marginRight = 8.px
                }
                type = InputType.text
                placeholder = "Type a message..."
                value = messageText
                onChange = { messageText = it.target.value }
            }
            
            button {
                css {
                    padding = 12.px.unsafeCast<Padding>()
                    paddingLeft = 24.px
                    paddingRight = 24.px
                    backgroundColor = Color("#128C7E")
                    color = Color("#ffffff")
                    border = None.none
                    borderRadius = 24.px
                    cursor = Cursor.pointer
                    fontSize = 16.px
                }
                onClick = {
                    if (messageText.isNotBlank()) {
                        // TODO: Send message
                        messageText = ""
                    }
                }
                +"Send"
            }
        }
    }
}
