package com.vknxworks.talkctrl.ui.settings

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vknxworks.talkctrl.BuildConfig
import com.vknxworks.talkctrl.R
import com.vknxworks.talkctrl.container
import com.vknxworks.talkctrl.ui.components.Group
import com.vknxworks.talkctrl.ui.components.GroupRow
import com.vknxworks.talkctrl.ui.components.GroupSwitch
import com.vknxworks.talkctrl.ui.lock.AppLock
import java.time.LocalDate
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** The Bluetooth log for a bug report: off until you turn it on, and only ever saved to a file you choose. */
@Composable
fun LogGroup() {
    val context = LocalContext.current
    val texts = LocalResources.current
    val c = context.container
    val log = c.link.log
    val on by log.on.collectAsStateWithLifecycle()
    val count by log.count.collectAsStateWithLifecycle()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/plain")) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        val unit = c.link.state.value
        val header = "TalkCtrl ${BuildConfig.VERSION_NAME}, protocol ${unit.caipVersion ?: "?"}, firmware ${unit.firmware?.let { "${it.major}.${it.minor}" } ?: "?"}, ${if (unit.rfcomm) "classic Bluetooth" else "Bluetooth LE"}"
        c.appScope.launch {
            val ok = runCatching {
                withContext(Dispatchers.IO) {
                    // Android may have ended TalkCtrl behind its file page. The log was only in memory, so it's gone: a file with nothing in it isn't one.
                    if (!log.on.value) error("the log is gone")
                    val text = log.text(header).toByteArray()
                    com.vknxworks.talkctrl.data.ChosenFile.write(context.contentResolver, uri) { it.write(text) }
                }
            }.isSuccess
            // Nothing got as far as the file: a new one is still empty then.
            if (!ok) withContext(Dispatchers.IO) { com.vknxworks.talkctrl.data.ChosenFile.deleteIfEmpty(context.contentResolver, uri) }
            withContext(Dispatchers.Main) { Toast.makeText(context, texts.getString(if (ok) R.string.file_saved else R.string.file_save_failed), Toast.LENGTH_SHORT).show() }
        }
    }
    Group(stringResource(R.string.group_log), footer = stringResource(R.string.log_footer)) {
        GroupSwitch(stringResource(R.string.log_keep), stringResource(R.string.log_keep_sub), on, Icons.Outlined.BugReport) { log.setOn(it) }
        if (on) {
            GroupRow(
                stringResource(R.string.log_save), pluralStringResource(R.plurals.log_messages, count, count),
                icon = Icons.Outlined.FileUpload, showChevron = true,
                onClick = { AppLock.expectReturn(); picker.launch("talkctrl-log-" + LocalDate.now() + ".txt") },
            )
        }
    }
}
