package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.PolyBookSeedData
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.domain.model.UserRole
import com.example.ui.components.BlueprintHeroBox
import com.example.ui.components.ThemeQuickToggleButton
import com.example.ui.theme.polyColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    taxonomy: List<AcademicTaxonomyEntity>,
    isBusy: Boolean,
    errorMessage: String?,
    isDarkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {},
    onSignIn: (email: String, password: String) -> Unit,
    onSignUpStudent: (
        fullName: String,
        email: String,
        password: String,
        polytechnicName: String,
        department: String,
        technology: String,
        semester: String
    ) -> Unit,
    onQuickDemoLogin: (UserRole) -> Unit
) {
    val poly = MaterialTheme.polyColors
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Sign In, 1 = Student Sign Up

    // Sign In fields
    var signInEmail by remember { mutableStateOf("") }
    var signInPassword by remember { mutableStateOf("") }
    var showSignInPassword by remember { mutableStateOf(false) }

    // Sign Up fields
    var fullName by remember { mutableStateOf("") }
    var signUpEmail by remember { mutableStateOf("") }
    var signUpPassword by remember { mutableStateOf("") }
    var showSignUpPassword by remember { mutableStateOf(false) }
    var polytechnic by remember { mutableStateOf(PolyBookSeedData.bangladeshPolytechnics.first()) }
    val departments = remember(taxonomy) {
        taxonomy.map { it.department }.distinct().ifEmpty { listOf("Engineering", "Textile & Apparel") }
    }
    var department by remember(departments) { mutableStateOf(departments.first()) }
    val technologies = remember(taxonomy, department) {
        taxonomy.filter { it.department == department }.map { it.technology }.distinct()
            .ifEmpty { listOf("Computer Science & Technology", "Electrical Technology", "Civil Technology") }
    }
    var technology by remember(technologies) { mutableStateOf(technologies.first()) }
    var semester by remember { mutableStateOf("4th Semester") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Academic Blueprint Hero Header
            BlueprintHeroBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(start = 24.dp, end = 24.dp, top = 20.dp, bottom = 44.dp)
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 560.dp)
                        .fillMaxWidth()
                        .align(Alignment.Center)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.35f)),
                                color = Color.Transparent
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_polybook_mark_1796293466585),
                                    contentDescription = "PolyBook Logo",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(RoundedCornerShape(15.dp))
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = "PolyBook",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = "Polytechnic Digital Bookstore",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFD6E7FF)
                                )
                            }
                        }
                        ThemeQuickToggleButton(
                            isDarkTheme = isDarkTheme,
                            onToggle = onToggleTheme,
                            onHeroSurface = true
                        )
                    }
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = "Department-wise & semester-wise academic Markdown books with bKash, Nagad & Rocket instant unlock.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            // Floating Auth Content overlapping the hero slightly
            Column(
                modifier = Modifier
                    .offset(y = (-24).dp)
                    .widthIn(max = 560.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, poly.cardBorderHighlight),
                    shadowElevation = if (poly.isDark) 0.dp else 4.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = selectedTab == 0,
                                onClick = { selectedTab = 0 },
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                                colors = SegmentedButtonDefaults.colors(
                                    activeContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    activeContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("auth_tab_sign_in")
                            ) {
                                Text("Sign In", fontWeight = FontWeight.SemiBold)
                            }
                            SegmentedButton(
                                selected = selectedTab == 1,
                                onClick = { selectedTab = 1 },
                                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                                colors = SegmentedButtonDefaults.colors(
                                    activeContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    activeContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("auth_tab_sign_up")
                            ) {
                                Text("Student Sign Up", fontWeight = FontWeight.SemiBold)
                            }
                        }

                        if (!errorMessage.isNullOrBlank()) {
                            Surface(
                                color = MaterialTheme.colorScheme.errorContainer,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ErrorOutline,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onErrorContainer,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = errorMessage,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }

                        AnimatedContent(
                            targetState = selectedTab,
                            transitionSpec = {
                                fadeIn(tween(180)) togetherWith fadeOut(tween(140))
                            },
                            label = "auth_tab_content"
                        ) { tab ->
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                if (tab == 0) {
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = "Welcome Back",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "Sign in with your student or admin email",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    OutlinedTextField(
                                        value = signInEmail,
                                        onValueChange = { signInEmail = it },
                                        label = { Text("Email Address") },
                                        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                                        shape = RoundedCornerShape(14.dp),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("sign_in_email_input")
                                    )
                                    OutlinedTextField(
                                        value = signInPassword,
                                        onValueChange = { signInPassword = it },
                                        label = { Text("Password") },
                                        leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                                        trailingIcon = {
                                            IconButton(onClick = { showSignInPassword = !showSignInPassword }) {
                                                Icon(
                                                    imageVector = if (showSignInPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                                    contentDescription = "Toggle password visibility"
                                                )
                                            }
                                        },
                                        visualTransformation = if (showSignInPassword) VisualTransformation.None else PasswordVisualTransformation(),
                                        shape = RoundedCornerShape(14.dp),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("sign_in_password_input")
                                    )
                                    Button(
                                        onClick = { onSignIn(signInEmail, signInPassword) },
                                        enabled = !isBusy,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(52.dp)
                                            .testTag("sign_in_submit_button")
                                    ) {
                                        if (isBusy) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(20.dp),
                                                color = MaterialTheme.colorScheme.onPrimary,
                                                strokeWidth = 2.dp
                                            )
                                        } else {
                                            Text("Sign In to PolyBook", style = MaterialTheme.typography.labelLarge)
                                        }
                                    }
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        Text(
                                            text = "Student Registration",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "Personalize your storefront by polytechnic & semester",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    OutlinedTextField(
                                        value = fullName,
                                        onValueChange = { fullName = it },
                                        label = { Text("Full Name") },
                                        leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                                        shape = RoundedCornerShape(14.dp),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("sign_up_name_input")
                                    )
                                    OutlinedTextField(
                                        value = signUpEmail,
                                        onValueChange = { signUpEmail = it },
                                        label = { Text("Student Email") },
                                        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                                        shape = RoundedCornerShape(14.dp),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("sign_up_email_input")
                                    )
                                    OutlinedTextField(
                                        value = signUpPassword,
                                        onValueChange = { signUpPassword = it },
                                        label = { Text("Password (min 6 chars)") },
                                        leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                                        trailingIcon = {
                                            IconButton(onClick = { showSignUpPassword = !showSignUpPassword }) {
                                                Icon(
                                                    imageVector = if (showSignUpPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                                    contentDescription = "Toggle password visibility"
                                                )
                                            }
                                        },
                                        visualTransformation = if (showSignUpPassword) VisualTransformation.None else PasswordVisualTransformation(),
                                        shape = RoundedCornerShape(14.dp),
                                        singleLine = true,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("sign_up_password_input")
                                    )

                                    AcademicDropdownField(
                                        label = "Polytechnic Institute",
                                        selected = polytechnic,
                                        options = PolyBookSeedData.bangladeshPolytechnics,
                                        onSelect = { polytechnic = it }
                                    )
                                    AcademicDropdownField(
                                        label = "Department",
                                        selected = department,
                                        options = departments,
                                        onSelect = { department = it }
                                    )
                                    AcademicDropdownField(
                                        label = "Technology",
                                        selected = technology,
                                        options = technologies,
                                        onSelect = { technology = it }
                                    )
                                    AcademicDropdownField(
                                        label = "Semester",
                                        selected = semester,
                                        options = PolyBookSeedData.semesters,
                                        onSelect = { semester = it }
                                    )

                                    Button(
                                        onClick = {
                                            onSignUpStudent(
                                                fullName,
                                                signUpEmail,
                                                signUpPassword,
                                                polytechnic,
                                                department,
                                                technology,
                                                semester
                                            )
                                        },
                                        enabled = !isBusy,
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(52.dp)
                                            .testTag("sign_up_submit_button")
                                    ) {
                                        Text("Create Student Account", style = MaterialTheme.typography.labelLarge)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Quick Role Access Section
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Quick Workspace Preview",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Explore the Student Bookstore & Markdown Reader or the Admin Catalog & Sales Dashboard directly.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onQuickDemoLogin(UserRole.STUDENT) },
                                enabled = !isBusy,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("quick_student_login_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.School,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Student", fontWeight = FontWeight.SemiBold)
                            }
                            OutlinedButton(
                                onClick = { onQuickDemoLogin(UserRole.ADMIN) },
                                enabled = !isBusy,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("quick_admin_login_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AdminPanelSettings,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Admin", fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AcademicDropdownField(
    label: String,
    selected: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            shape = RoundedCornerShape(14.dp),
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
