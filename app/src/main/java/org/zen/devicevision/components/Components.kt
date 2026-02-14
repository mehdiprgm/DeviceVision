package org.zen.devicevision.components

import android.R.attr.contentDescription
import android.graphics.RenderEffect
import android.graphics.drawable.Drawable
import android.provider.CalendarContract
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import org.zen.devicevision.R
import org.zen.devicevision.ui.theme.AppTextStyles

@Composable
private fun GenerateTextStyle(appTextStyle: AppTextStyle): TextStyle {
    return when (appTextStyle) {
        AppTextStyle.Small -> {
            AppTextStyles.textSmall.copy(
                fontFamily = MaterialTheme.typography.bodySmall.fontFamily
            )
        }

        AppTextStyle.Normal -> {
            AppTextStyles.textNormal.copy(
                fontFamily = MaterialTheme.typography.bodyMedium.fontFamily
            )
        }

        AppTextStyle.Large -> {
            AppTextStyles.textLarge.copy(
                fontFamily = MaterialTheme.typography.bodyLarge.fontFamily
            )
        }

        AppTextStyle.Huge -> {
            AppTextStyles.textHuge.copy(
                fontFamily = MaterialTheme.typography.bodyLarge.fontFamily
            )
        }
    }
}

@Composable
private fun TextFieldComponent(
    modifier: Modifier = Modifier,
    hint: String = "",
    hintTextColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    appTextStyle: AppTextStyle = AppTextStyle.Normal,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
    isPassword: Boolean = false,
    @DrawableRes leadIcon: Int? = null,
    @DrawableRes endIcon: Int? = null,
    leadIconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    endIconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    shape: Shape = RoundedCornerShape(0.dp),
    endIconClick: () -> Unit = {},
    enabled: Boolean = true,
    text: String,
    onTextChange: (String) -> Unit,
) {
    var visualTransformation by remember {
        mutableStateOf(VisualTransformation.None)
    }

    OutlinedTextField(
        modifier = modifier,
        value = text,
        enabled = enabled,
        onValueChange = onTextChange,
        shape = shape,
        placeholder = {
            TextComponent(
                text = hint, textColor = hintTextColor
            )
        },
        leadingIcon = {
            if (leadIcon != null) {
                Icon(
                    painter = painterResource(id = leadIcon),
                    contentDescription = null,
                    tint = leadIconTint
                )
            }
        },
        trailingIcon = {
            if (endIcon != null) {
                Icon(
                    modifier = Modifier.clickable(onClick = endIconClick),
                    painter = painterResource(id = endIcon),
                    contentDescription = null,
                    tint = endIconTint
                )
            }
        },
        singleLine = singleLine,
        textStyle = GenerateTextStyle(appTextStyle = appTextStyle),
        keyboardOptions = keyboardOptions,
        visualTransformation = if (isPassword) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        }
    )
}

@Composable
fun TextComponent(
    modifier: Modifier = Modifier,
    appTextStyle: AppTextStyle = AppTextStyle.Normal,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
    text: String
) {
    Text(
        modifier = modifier,
        text = text,
        style = GenerateTextStyle(appTextStyle),
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        color = textColor,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
fun TextButtonComponent(
    modifier: Modifier = Modifier,
    text: String = "",
    appTextStyle: AppTextStyle = AppTextStyle.Normal,
    buttonColors: ButtonColors = ButtonDefaults.buttonColors(),
    enabled: Boolean = true,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier, contentAlignment = Alignment.Center
    ) {
        Button(onClick = onClick, modifier = modifier, colors = buttonColors, enabled = enabled) {
            Text(
                text = text,
                style = GenerateTextStyle(appTextStyle),
                fontStyle = fontStyle,
                fontWeight = fontWeight,
                textAlign = TextAlign.Center,
            )
        }
    }

}

@Composable
fun ImageButtonComponent(
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.None,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    contentDescription: String? = null,
    enabled: Boolean = true,
    iconPadding: Dp = 0.dp,
    onClick: () -> Unit,
    painter: Painter
) {
    Image(
        modifier = modifier
            .background(color = backgroundColor)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(all = iconPadding)
            .clip(shape = CircleShape),
        painter = painter,
        contentDescription = contentDescription,
        contentScale = contentScale,
    )
}

@Composable
fun LottieAnimationComponent(
    modifier: Modifier = Modifier, @RawRes resId: Int
) {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(resId = resId)
    )

    val progress by animateLottieCompositionAsState(
        composition = composition, iterations = LottieConstants.IterateForever
    )

    LottieAnimation(
        composition = composition, progress = { progress }, modifier = modifier
    )
}

@Composable
fun TextFieldComponent(
    modifier: Modifier = Modifier,
    hint: String = "",
    hintTextColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    appTextStyle: AppTextStyle = AppTextStyle.Normal,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
    endIconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    shape: Shape = RoundedCornerShape(0.dp),
    enabled: Boolean = true,
    text: String,
    onTextChange: (String) -> Unit,
) {
    OutlinedTextField(
        modifier = modifier,
        value = text,
        enabled = enabled,
        onValueChange = onTextChange,
        shape = shape,
        placeholder = {
            TextComponent(
                text = hint, textColor = hintTextColor
            )
        },
        trailingIcon = {
            if (text.isNotEmpty()) {
                Icon(
                    modifier = Modifier.clickable(onClick = {
                        onTextChange("")
                    }),
                    painter = painterResource(id = R.drawable.ic_clear),
                    contentDescription = null,
                    tint = endIconTint
                )
            }

        },
        singleLine = singleLine,
        textStyle = GenerateTextStyle(appTextStyle = appTextStyle),
        keyboardOptions = keyboardOptions
    )
}

@Composable
fun TextFieldPasswordComponent(
    modifier: Modifier = Modifier,
    hint: String = "",
    hintTextColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    appTextStyle: AppTextStyle = AppTextStyle.Normal,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
    endIconTint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    shape: Shape = RoundedCornerShape(0.dp),
    enabled: Boolean = true,
    text: String,
    onTextChange: (String) -> Unit,
) {
    var visualTransformation by remember {
        mutableStateOf(VisualTransformation.None)
    }

    OutlinedTextField(
        modifier = modifier,
        value = text,
        enabled = enabled,
        onValueChange = onTextChange,
        shape = shape,
        placeholder = {
            TextComponent(
                text = hint, textColor = hintTextColor
            )
        },
        trailingIcon = {
            Icon(
                modifier = Modifier.clickable(onClick = {
                    if (visualTransformation == VisualTransformation.None) {
                        visualTransformation = PasswordVisualTransformation()
                    } else {
                        visualTransformation = VisualTransformation.None
                    }
                }),
                painter = painterResource(id = R.drawable.ic_eye),
                contentDescription = null,
                tint = endIconTint
            )
        },
        singleLine = singleLine,
        textStyle = GenerateTextStyle(appTextStyle = appTextStyle),
        keyboardOptions = keyboardOptions,
        visualTransformation = PasswordVisualTransformation()
    )
}