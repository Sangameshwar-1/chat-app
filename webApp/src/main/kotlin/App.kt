package com.chatapp.web

import react.*
import react.router.*
import react.router.dom.*
import com.chatapp.web.screens.*
import emotion.react.css
import web.cssom.*

val App = FC<Props> {
    BrowserRouter {
        div {
            css {
                width = 100.pct
                height = 100.vh
                display = Display.flex
                flexDirection = FlexDirection.column
            }
            
            Routes {
                Route {
                    path = "/"
                    element = LoginScreen.create()
                }
                
                Route {
                    path = "/signup"
                    element = SignUpScreen.create()
                }
                
                Route {
                    path = "/chats"
                    element = ChatListScreen.create()
                }
                
                Route {
                    path = "/chat/:chatId"
                    element = ChatRoomScreen.create()
                }
                
                Route {
                    path = "/users"
                    element = UsersScreen.create()
                }
                
                Route {
                    path = "/profile"
                    element = ProfileScreen.create()
                }
            }
        }
    }
}
