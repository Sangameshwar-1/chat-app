package com.chatapp.web.screens

import react.*
import react.dom.html.ReactHTML.button
import react.dom.html.ReactHTML.div
import react.dom.html.ReactHTML.h1
import react.dom.html.ReactHTML.input
import react.dom.html.ReactHTML.p
import react.router.useNavigate
import emotion.react.css
import web.cssom.*
import web.html.InputType
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

val SignUpScreen = FC<Props> {
    var email by useState("")
    var password by useState("")
    var displayName by useState("")
    var error by useState<String?>(null)
    var isLoading by useState(false)
    
    val navigate = useNavigate()
    val scope = MainScope()
    
    div {
        css {
            display = Display.flex
            flexDirection = FlexDirection.column
            alignItems = AlignItems.center
            justifyContent = JustifyContent.center
            height = 100.vh
            padding = 24.px
        }
        
        div {
            css {
                backgroundColor = Color("#ffffff")
                borderRadius = 8.px
                padding = 32.px
                boxShadow = BoxShadow(0.px, 2.px, 10.px, rgba(0, 0, 0, 0.1))
                maxWidth = 400.px
                width = 100.pct
            }
            
            h1 {
                css {
                    marginBottom = 32.px
                    textAlign = TextAlign.center
                    color = Color("#128C7E")
                }
                +"Create Account"
            }
            
            div {
                css {
                    marginBottom = 16.px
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
                    placeholder = "Display Name"
                    value = displayName
                    onChange = { displayName = it.target.value }
                }
            }
            
            div {
                css {
                    marginBottom = 16.px
                }
                
                input {
                    css {
                        width = 100.pct
                        padding = 12.px
                        border = Border(1.px, LineStyle.solid, Color("#ddd"))
                        borderRadius = 4.px
                        fontSize = 16.px
                    }
                    type = InputType.email
                    placeholder = "Email"
                    value = email
                    onChange = { email = it.target.value }
                }
            }
            
            div {
                css {
                    marginBottom = 24.px
                }
                
                input {
                    css {
                        width = 100.pct
                        padding = 12.px
                        border = Border(1.px, LineStyle.solid, Color("#ddd"))
                        borderRadius = 4.px
                        fontSize = 16.px
                    }
                    type = InputType.password
                    placeholder = "Password"
                    value = password
                    onChange = { password = it.target.value }
                }
            }
            
            error?.let { errorMsg ->
                p {
                    css {
                        color = Color("#d32f2f")
                        marginBottom = 16.px
                        textAlign = TextAlign.center
                    }
                    +errorMsg
                }
            }
            
            button {
                css {
                    width = 100.pct
                    padding = 12.px
                    backgroundColor = Color("#128C7E")
                    color = Color("#ffffff")
                    border = None.none
                    borderRadius = 4.px
                    fontSize = 16.px
                    cursor = Cursor.pointer
                    marginBottom = 16.px
                }
                disabled = isLoading
                onClick = {
                    scope.launch {
                        isLoading = true
                        // TODO: Implement actual sign up
                        navigate("/chats")
                        isLoading = false
                    }
                }
                if (isLoading) +"Loading..." else +"Sign Up"
            }
            
            p {
                css {
                    textAlign = TextAlign.center
                    color = Color("#666")
                    cursor = Cursor.pointer
                }
                onClick = { navigate("/") }
                +"Already have an account? Login"
            }
        }
    }
}
