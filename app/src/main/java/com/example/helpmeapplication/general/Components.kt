package com.example.helpmeapplication.general

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.helpmeapplication.R
import com.example.helpmeapplication.ui.theme.HelpMeApplicationTheme

@Composable
fun CommonButton(
    text: String,
    onClick: () -> Unit,
    isLoading: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        )
    ) {
        if(isLoading){
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                strokeWidth = 2.dp
            )
            Spacer(modifier=Modifier.width(8.dp))
        }
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@SuppressLint("UnrememberedMutableState")
@Composable
fun RoleRadioButton(
    option: Role,
    isSelected:Boolean,
    onClick:()->Unit,
    modifier:Modifier
){
    Card(
        colors= CardDefaults.cardColors(
            containerColor = if(isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier=modifier.selectable(
            selected = isSelected,
            onClick = onClick
        )
            .border(
                width= if(isSelected) 2.dp else 1.dp,
                color= if(isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceDim,
                shape = RoundedCornerShape(10.dp)
            )
            .clip(shape = RoundedCornerShape(10.dp))
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ){
            Icon(
                painter = option.roleIcon,
                contentDescription = option.id,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier=Modifier.height(4.dp))
            Text(text=option.roleName)
        }
    }
}

@Composable
fun EmailTextField(
    email:String,
    onValueChange: (String)->Unit,
    label:String,
    isError:Boolean=false,
    errorMessage:String="",
    isDone:Boolean=false,
    @SuppressLint("ModifierParameter") modifier: Modifier= Modifier.fillMaxWidth()
){
    val imeAction = if(isDone) ImeAction.Done else ImeAction.Next
    OutlinedTextField(
        value = email,
        onValueChange = onValueChange,
        label={Text(label)},
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = imeAction
        ),
        singleLine = true,
        isError = isError,
        supportingText = {
            if(isError){
                Text(errorMessage)
            }
        },
        modifier=modifier
    )
}

@Composable
fun PasswordTextField(
    password:String,
    onValueChange: (String)->Unit,
    label:String,
    isError:Boolean=false,
    errorMessage:String="",
    isDone:Boolean=false,
    @SuppressLint("ModifierParameter") modifier: Modifier= Modifier.fillMaxWidth()
){
    var passwordVisible by remember { mutableStateOf(value = false) }
    val imeAction = if(isDone) ImeAction.Done else ImeAction.Next
    val focusManager=LocalFocusManager.current

    OutlinedTextField(
        value = password,
        onValueChange = onValueChange,
        label={Text(label)},
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = imeAction
        ),
        keyboardActions = KeyboardActions (
            onDone={
                focusManager.clearFocus()
            }
        ),
        singleLine = true,
        isError = isError,
        supportingText = {
            if(isError){
                Text(errorMessage)
            }
        },
        trailingIcon = {
            val trailingIcon = if(passwordVisible) painterResource(R.drawable.visibility_on) else painterResource(R.drawable.visibility_off)
            IconButton(
                onClick= { passwordVisible = !passwordVisible }
            ) {
                Icon(
                    painter = trailingIcon,
                    modifier=Modifier.size(24.dp),
                    contentDescription = "For check password"
                )
            }
        },
        visualTransformation = if(passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun EmailTextFieldPreview() {
    HelpMeApplicationTheme {
        EmailTextField(
            email = "example@email.com",
            onValueChange = {},
            label = "Email"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PasswordTextFieldPreview() {
    HelpMeApplicationTheme {
        PasswordTextField(
            password = "example@email.com",
            onValueChange = {},
            label = "Password",
            isError = true
        )
    }
}

