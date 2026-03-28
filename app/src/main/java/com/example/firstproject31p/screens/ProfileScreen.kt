package com.example.firstproject31p.screens

import android.inputmethodservice.Keyboard
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstproject31p.R
import kotlin.collections.emptyList

@Composable
fun ProfileScreen() {
    Column(
        Modifier.Companion.fillMaxSize(),
        horizontalAlignment = Alignment.Companion.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(true) }
        var list  by remember {  mutableStateOf(listOf<String>())}

        /*  BasicTextField(
              value = email,
              onValueChange = {it->email = it},
              keyboardOptions = KeyboardOptions.Default.copy(
                  keyboardType = KeyboardType.Email,
                  imeAction = ImeAction.Next
              ),
              decorationBox = {
                  Box(
                      modifier = Modifier.fillMaxSize().padding(bottom = 4.dp)
                  ){
                      Row (
                          Modifier.fillMaxWidth(),
                          verticalAlignment = Alignment.CenterVertically
                      ){
                          Box(Modifier.weight(1f))
                          {
                              if(email.isEmpty()){
                                  Text(
                                      text = "Введите email"
                                  )
                              }
                              it

                          }

                      }
                  }
              }
          )*/

        TextField(
            value = email,
            onValueChange = { it -> email = it },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            placeholder = {Text("Введите email")}
        )

        TextField(
            value = password,
            onValueChange = { it -> password = it },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            placeholder = {Text("Введите email")},
            visualTransformation = if (!passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Person
                else Icons.Filled.Close



                IconButton(onClick = {passwordVisible = !passwordVisible}){
                    Icon(imageVector  = image, "")
                }
            }

        )
        var country by remember { mutableStateOf("") }
        TextField(
            value = country,
            onValueChange = { it -> country = it },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            placeholder = {Text("Введите страну")}
        )
        Button(
            onClick = {
                list+= country
                country = ""
            }
        ) {
           Text("Добавить страну")
        }

        LazyColumn{
            items( list) {
                Text(text = it, fontFamily =  FontFamily(
                    Font(R.font.roboto)
                ))
            }
        }

    }
}