package com.example.helpmeapplication.signIn

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.helpmeapplication.general.CommonButton
import com.example.helpmeapplication.general.EmailTextField
import com.example.helpmeapplication.general.PasswordTextField
import com.example.helpmeapplication.general.Role
import com.example.helpmeapplication.general.RoleRadioButton
import com.example.helpmeapplication.R
import com.example.helpmeapplication.ui.theme.HelpMeApplicationTheme

@Composable
fun SignInPage(
    modifier: Modifier = Modifier,
    viewModel: SignInViewModel = viewModel(factory = SignInViewModel.Factory),
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var selectedRoleId by remember { mutableStateOf("1") }
    val uiState = viewModel.uiState
    val context = LocalContext.current

    val roles = listOf(
        Role(
            id = "1",
            roleName = "User",
            roleIcon = painterResource(id = R.drawable.user_icon),
        ),
        Role(
            id = "2",
            roleName = "Technician",
            roleIcon = painterResource(id = R.drawable.technician_icon),
        ),
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Sign In",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            roles.forEach { role ->
                RoleRadioButton(
                    option = role,
                    isSelected = selectedRoleId == role.id,
                    onClick = { selectedRoleId = role.id },
                    modifier = Modifier.size(100.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        EmailTextField(
            email = email,
            onValueChange = {
                email = it
                viewModel.resetEmailState()
                            },
            label = "Email",
            isError = uiState.emailError?.isNotBlank() == true,
            errorMessage = uiState.emailError?:"",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        PasswordTextField(
            password = password,
            onValueChange = {
                password = it
                viewModel.onPasswordChange(it)
                            },
            label = "Password",
            isError = uiState.passwordError?.isNotBlank() == true,
            errorMessage = uiState.passwordError?:"",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        PasswordTextField(
            password = confirmPassword,
            onValueChange = {
                confirmPassword = it
                viewModel.onConfirmPasswordChange(it)
                            },
            label = "Confirm Password",
            isDone = true,
            isError = uiState.confirmPasswordError?.isNotBlank() == true,
            errorMessage = uiState.confirmPasswordError?:"",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text=uiState.errorMessage?:"",
            color = MaterialTheme.colorScheme.error,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(16.dp))

        CommonButton(
            text = "Sign In",
            onClick = { viewModel.signIn(email=email,password=password, context=context) },
            isLoading = uiState.isLoading,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SignInPagePreview() {
    HelpMeApplicationTheme {
        SignInPage()
    }
}
