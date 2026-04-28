package service.mattwithersconsult.app.ui.composable.screen.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import service.mattwithersconsult.app.R
import androidx.compose.foundation.clickable
import androidx.compose.ui.platform.LocalUriHandler
import service.mattwithersconsult.app.ui.theme.TMWRSAccent
import service.mattwithersconsult.app.ui.theme.TMWRSBorder
import service.mattwithersconsult.app.ui.theme.TMWRSMuted

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    SettingsScreenContent(modifier = modifier)
}

@Composable
fun SettingsScreenContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Text(
            text = "ACCOUNT",
            style = MaterialTheme.typography.labelMedium,
            color = TMWRSAccent,
        )

        Spacer(Modifier.height(16.dp))

        SettingsItem(
            label = stringResource(R.string.settings_screen_company_label),
            value = stringResource(R.string.company_name),
        )

        SettingsDivider()

        SettingsItem(
            label = stringResource(R.string.settings_screen_version_label),
            value = stringResource(R.string.app_version),
        )

        SettingsDivider()

        val uriHandler = LocalUriHandler.current

        SettingsItem(
            label = stringResource(R.string.settings_screen_customer_support_label),
            value = stringResource(R.string.customer_support_link),
            valueColor = TMWRSAccent,
            onClick = {
                uriHandler.openUri("https://matttwiithers.uk")
            }
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = "LEGAL",
            style = MaterialTheme.typography.labelMedium,
            color = TMWRSAccent,
        )

        Spacer(Modifier.height(16.dp))

        SettingsItem(
            label = stringResource(R.string.settings_screen_about_label),
            value = "Matt Withers Consult provides expert management consultancy services to organisations seeking strategic growth and operational excellence.",
        )

        SettingsDivider()

        SettingsItem(
            label = stringResource(R.string.settings_screen_privacy_label),
            value = "We respect your privacy and are committed to protecting your personal data in accordance with applicable data protection legislation.",
        )

        SettingsDivider()

        SettingsItem(
            label = stringResource(R.string.settings_screen_terms_label),
            value = "Use of our services is subject to our standard terms and conditions. All consultancy engagements are governed by individual service agreements.",
        )
    }
}

@Composable
private fun SettingsItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: Color = TMWRSMuted,
    onClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(0.35f),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = valueColor,
            modifier = Modifier.weight(0.65f),
        )
    }
}

@Composable
private fun SettingsDivider() {
    HorizontalDivider(color = TMWRSBorder, thickness = 1.dp)
}
