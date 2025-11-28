README – Android Login & Registration Application using Jetpack Compose
🎯 AIM

Create an Android Application that includes Login and Registration screens using Jetpack Compose.

📚 Study

Jetpack Compose Course

Compose UI basics

Composable functions

TextField

Button

State management using remember & mutableStateOf

Navigation between screens

Column, Row, Spacer

Modifier basics

Shape, Color, Padding, Alignment

Material3 components

🧩 Project Overview

This app contains two main screens:

### 1️⃣ Login Screen

Includes:

Email input

Password input

Login button

Forgot Password?

Redirect to Signup page

2️⃣ Registration Screen

Includes:

Name

Phone Number

City

Email

Password

Confirm Password

Register button

Redirect to Login page

🛠️ Components Used
✔ Jetpack Compose Elements

Text()

OutlinedTextField()

Button()

Spacer()

Column(), Row()

Modifier.fillMaxWidth()

Modifier.padding()

Modifier.clip(RoundedCornerShape())

✔ Compose State Handling
var email by remember { mutableStateOf("") }
var password by remember { mutableStateOf("") }

✔ Navigation (Optional)

NavHost()

composable("login")

composable("register")

✔ Basic Example Code
Login Screen
@Composable
fun LoginScreen(onSignupClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("GUNI", fontSize = 40.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        TextButton(onClick = onSignupClick) {
            Text("Don't have an account? SIGN UP")
        }
    }
}

Registration Screen
@Composable
fun RegisterScreen(onLoginClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("GUNI", fontSize = 40.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") })
        OutlinedTextField(value = city, onValueChange = { city = it }, label = { Text("City") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        OutlinedTextField(value = cpassword, onValueChange = { cpassword = it }, label = { Text("Confirm Password") })

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }

        TextButton(onClick = onLoginClick) {
            Text("Do you have an account? LOGIN")
        }
    }
}

📱 Output Screens

(Add all screenshots exactly like your PDF)

Login Dark Theme

Registration Dark Theme

Login Light Theme

Registration Light Theme

✔ Conclusion

This application demonstrates:

UI creation using Jetpack Compose

Input field handling

State management

Simple screen navigation

Modern Android UI approach
output:
<img width="318" height="363" alt="image" src="https://github.com/user-attachments/assets/612fac1b-4ea2-42d0-bbbd-0efeceb0c8bd" />
