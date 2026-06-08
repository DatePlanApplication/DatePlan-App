package mayckgomes.com.dateplan.presentation.dates

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dateplan.composeapp.generated.resources.Res
import dateplan.composeapp.generated.resources.back
import dateplan.composeapp.generated.resources.cancel
import dateplan.composeapp.generated.resources.`continue`
import dateplan.composeapp.generated.resources.create_date
import dateplan.composeapp.generated.resources.date
import dateplan.composeapp.generated.resources.date_network_error
import dateplan.composeapp.generated.resources.delete
import dateplan.composeapp.generated.resources.detalls
import dateplan.composeapp.generated.resources.edit_date
import dateplan.composeapp.generated.resources.hour
import dateplan.composeapp.generated.resources.icon
import dateplan.composeapp.generated.resources.inputtext_detalls
import dateplan.composeapp.generated.resources.inputtext_local
import dateplan.composeapp.generated.resources.inputtext_title
import dateplan.composeapp.generated.resources.last_edit_by
import dateplan.composeapp.generated.resources.local
import dateplan.composeapp.generated.resources.not_defined
import dateplan.composeapp.generated.resources.save
import dateplan.composeapp.generated.resources.select
import dateplan.composeapp.generated.resources.title
import dateplan.composeapp.generated.resources.warning_back_main
import dateplan.composeapp.generated.resources.warning_back_title
import dateplan.composeapp.generated.resources.warning_date_conflict
import dateplan.composeapp.generated.resources.warning_date_delete
import dateplan.composeapp.generated.resources.warning_date_no_exists
import dateplan.composeapp.generated.resources.warning_relationship_no_exists
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import mayckgomes.com.dateplan.core.network.NetworkStatus
import mayckgomes.com.dateplan.core.theme.theme.AppTheme
import mayckgomes.com.dateplan.core.utils.BackAction
import mayckgomes.com.dateplan.core.utils.DateFormat
import mayckgomes.com.dateplan.core.utils.DateParse
import mayckgomes.com.dateplan.core.utils.TimeFormat
import mayckgomes.com.dateplan.core.utils.TimeParse
import mayckgomes.com.dateplan.core.utils.is24HourFormat
import mayckgomes.com.dateplan.domain.useCases.dates.ActualDate
import mayckgomes.com.dateplan.presentation.components.LogoImage
import mayckgomes.com.dateplan.presentation.components.ads.AdsBanner
import mayckgomes.com.dateplan.presentation.components.ads.AdsId
import mayckgomes.com.dateplan.presentation.components.dialog.dialog.Dialog
import mayckgomes.com.dateplan.presentation.components.icons.Icons
import mayckgomes.com.dateplan.presentation.components.icons.getListIcons
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePicker
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledDatePickerTime
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledOutlinedButton
import mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTextfield
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun DatesScreen(
    back: () -> Unit,
    isEdit: Boolean
) {

    val viewmodel: DatesViewmodel = koinViewModel()
    val saveDate: ActualDate = koinInject()

    val user by viewmodel.user.collectAsStateWithLifecycle()

    val datePickerState = rememberDatePickerState()
    val timePickerState = rememberTimePickerState(is24Hour = is24HourFormat())

    val actualDate = saveDate.date.value

    val focusManager = LocalFocusManager.current

    val scope = rememberCoroutineScope()

    val iconId by viewmodel.idIcon.collectAsStateWithLifecycle()
    val date by viewmodel.date.collectAsStateWithLifecycle()
    val time by viewmodel.time.collectAsStateWithLifecycle()

    val local by viewmodel.local.collectAsStateWithLifecycle()
    val localFocusRequester = remember { FocusRequester() }
    val localBringIntoViewRequester = remember { BringIntoViewRequester() }

    val title by viewmodel.title.collectAsStateWithLifecycle()
    val titleFocusRequester = remember { FocusRequester() }
    val titleBringIntoViewRequester = remember { BringIntoViewRequester() }

    val description by viewmodel.description.collectAsStateWithLifecycle()
    val descriptionFocusRequester = remember { FocusRequester() }
    val descriptionBringIntoViewRequester = remember { BringIntoViewRequester() }

    val showDatePicker by viewmodel.showDatePicker.collectAsStateWithLifecycle()
    val showTimePicker by viewmodel.showTimePicker.collectAsStateWithLifecycle()
    val showMenu by viewmodel.showMenu.collectAsStateWithLifecycle()
    val showOfflineError by viewmodel.showOfflineError.collectAsStateWithLifecycle()
    val showNoRelationshipError by viewmodel.showNoRelationshipError.collectAsStateWithLifecycle()
    val showDateNotExistsError by viewmodel.showDateNotExistsError.collectAsStateWithLifecycle()
    val showDeleteAlert by viewmodel.showDeleteDialog.collectAsStateWithLifecycle()
    val showBackAlert by viewmodel.showBackDialog.collectAsStateWithLifecycle()
    val showDuplicateDateAlert by viewmodel.showDuplicateDateAlert.collectAsStateWithLifecycle()

    val isLoading by viewmodel.isLoading.collectAsStateWithLifecycle()
    val network by viewmodel.network.collectAsStateWithLifecycle()

    val isValid by remember(date, time, title, local, description) {
        derivedStateOf {
            date != null && time != null && title.isNotEmpty() && local.isNotEmpty()
        }
    }

    val isChange by remember(date, time, local, title) {

        derivedStateOf {
            iconId != viewmodel.iconInitialValue.value ||
            date != viewmodel.dateInitialValue.value ||
            time != viewmodel.timeInitialValue.value ||
            local != viewmodel.localInitialValue.value ||
            title != viewmodel.titleInitialValue.value ||
            description != viewmodel.descriptionInitialValue.value
        }
    }

    LaunchedEffect(Unit) {
        if (isEdit) {

            viewmodel.setIconInitialValue(actualDate!!.iconId)
            viewmodel.setDateInitialValue(DateParse(actualDate.date))
            viewmodel.setTimeInitialValue(TimeParse(actualDate.time))
            viewmodel.setlocalInitialValue(actualDate.local)
            viewmodel.setTitleInitialValue(actualDate.title)
            viewmodel.setDescriptionInitialValue(actualDate.description)

        }
    }

    AppTheme {

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .systemBarsPadding(),

            topBar = {

                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                    title = {
                        LogoImage()
                    },
                    navigationIcon = {

                        IconButton(onClick = { viewmodel.setBackDialog(true) }) {
                            Icon(
                                imageVector = Icons.BackArrow,
                                contentDescription = "Back"
                            )
                        }

                    }
                )

            },

            bottomBar = {

                when {

                    network == NetworkStatus.Online && isEdit -> {

                        if (isLoading) {

                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                CircularProgressIndicator()

                            }


                        } else {

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                StyledButton(

                                    modifier = Modifier
                                        .fillMaxWidth(0.5f)
                                        .padding(horizontal = 12.dp),

                                    onClick = {

                                        if (isChange) {

                                            val existsDate = viewmodel.verifyDate()

                                            if (existsDate) {

                                                viewmodel.setShowDuplicateDateAlert(true)

                                            } else {

                                                viewmodel.editDate(
                                                    actualDate!!.id
                                                ) {
                                                    back()
                                                }

                                            }


                                        } else {

                                            back()

                                        }

                                    },

                                    conteinerColor = MaterialTheme.colorScheme.primary
                                ) {
                                    Text(
                                        text = stringResource(Res.string.save),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.background
                                    )
                                }

                                StyledOutlinedButton(
                                    modifier = Modifier
                                        .fillMaxWidth(1f)
                                        .padding(horizontal = 12.dp),
                                    onClick = {

                                        viewmodel.showDeleteDialogTrue()

                                    },
                                    conteinerColor = MaterialTheme.colorScheme.background,
                                    borderColor = MaterialTheme.colorScheme.primary
                                ) {
                                    Text(
                                        text = stringResource(Res.string.delete),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                            }

                        }

                    }

                    network == NetworkStatus.Online && !isEdit -> {

                        StyledButton(
                            enable = isValid && !isLoading,
                            modifier = Modifier.padding(horizontal = 12.dp),
                            onClick = {

                                val existsCompromisso = viewmodel.verifyDate()

                                if (existsCompromisso) {

                                    viewmodel.setShowDuplicateDateAlert(true)

                                } else {

                                    viewmodel.createDate {
                                        back()
                                    }

                                }

                            },
                            conteinerColor = MaterialTheme.colorScheme.primary
                        ) {
                            if (isLoading) {

                                CircularProgressIndicator()

                            } else {

                                Text(
                                    text = stringResource(Res.string.save),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.background
                                )

                            }
                        }

                    }

                    network == NetworkStatus.Offline -> {

                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = stringResource(Res.string.date_network_error),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                    }

                }

            }

        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
                    .imePadding()
            ) {

                if (user.plan == "gratis" || user.plan == "Free") {
                    AdsBanner(
                        idAndroid = AdsId.date,
                        idIos = null,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                } else {

                    Spacer(Modifier.size(40.dp))

                }


                Text(
                    text = if (isEdit) stringResource(Res.string.edit_date) else stringResource(Res.string.create_date),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if (isEdit) {

                    Text(
                        text = "${stringResource(Res.string.last_edit_by)} ${
                            viewmodel.getAuthorName(
                                authorId = actualDate!!.authorId
                            )
                        }",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(Modifier.size(40.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = stringResource(Res.string.icon),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.background,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground)
                    ) {

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .padding(12.dp)
                        ) {

                            Icon(
                                imageVector = getListIcons()[iconId.toInt()],
                                contentDescription = "Icon",
                                tint = MaterialTheme.colorScheme.primary
                            )

                            IconButton(onClick = {
                                viewmodel.showMenuTrue()
                            }) {

                                Icon(
                                    imageVector = Icons.DownArrow,
                                    contentDescription = "Icon",
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.rotate(if (showMenu) 180f else 0f)
                                )

                            }

                            DropdownMenu(
                                containerColor = MaterialTheme.colorScheme.background,
                                expanded = showMenu,
                                onDismissRequest = { viewmodel.showMenuFalse() }
                            ) {

                                getListIcons()
                                    .forEachIndexed { index, icon ->

                                        DropdownMenuItem(
                                            text = {
                                                Icon(
                                                    imageVector = icon,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.primary
                                                )
                                            },
                                            onClick = {
                                                viewmodel.setIdIcon(index.toLong())
                                                viewmodel.showMenuFalse()
                                            }
                                        )


                                    }

                            }
                        }

                    }

                }

                Text(
                    text = stringResource(Res.string.date),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))


                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(12.dp)
                    ) {

                        Text(
                            text = if (date == null) stringResource(Res.string.not_defined) else DateFormat(
                                date!!
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Button(
                            onClick = { viewmodel.showDatePickerTrue() },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = stringResource(Res.string.select),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )
                        }


                    }

                }

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.hour),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.onBackground)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(12.dp)
                    ) {

                        Text(
                            text = if (time == null) stringResource(Res.string.not_defined) else TimeFormat(
                                time!!
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Button(
                            onClick = { viewmodel.showTimePickerTrue() },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = stringResource(Res.string.select),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.background
                            )
                        }

                    }

                }

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.local),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    modifier = Modifier
                        .focusRequester(localFocusRequester)
                        .bringIntoViewRequester(localBringIntoViewRequester)
                        .onFocusChanged { focusState ->

                            if (focusState.isFocused) {

                                scope.launch {

                                    delay(50)
                                    localBringIntoViewRequester.bringIntoView()

                                }

                            }

                        },
                    value = local,
                    label = stringResource(Res.string.inputtext_local),
                    onValueChange = {

                        if (local.length < 250) {

                            viewmodel.setLocal(it)

                        }

                    },
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = {titleFocusRequester.requestFocus()}
                    )
                )

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.title),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    modifier = Modifier
                        .focusRequester(titleFocusRequester)
                        .bringIntoViewRequester(titleBringIntoViewRequester)
                        .onFocusChanged { focusState ->

                            if (focusState.isFocused) {

                                scope.launch {

                                    delay(50)
                                    titleBringIntoViewRequester.bringIntoView()

                                }

                            }

                        },
                    value = title,
                    label = stringResource(Res.string.inputtext_title),
                    onValueChange = {

                        if (title.length < 500) {
                            viewmodel.setTitle(it)
                        }

                    },
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = {descriptionFocusRequester.requestFocus()}
                    )
                )

                Spacer(Modifier.size(20.dp))

                Text(
                    text = stringResource(Res.string.detalls),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(Modifier.size(10.dp))

                StyledTextfield(
                    modifier = Modifier
                        .height(140.dp)
                        .focusRequester(descriptionFocusRequester)
                        .bringIntoViewRequester(descriptionBringIntoViewRequester)
                        .onFocusChanged { focusState ->

                            if (focusState.isFocused) {

                                scope.launch {

                                    delay(50)
                                    descriptionBringIntoViewRequester.bringIntoView()

                                }

                            }

                        },
                    value = description,
                    label = stringResource(Res.string.inputtext_detalls),
                    singleLine = false,
                    onValueChange = {

                        if (description.length < 500) {
                            viewmodel.setDescription(it)
                        }

                    },
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {focusManager.clearFocus()}
                    )
                )

                Spacer(Modifier.size(20.dp))
            }

        }

        if (showDatePicker) {

            StyledDatePicker(
                state = datePickerState,
                time = StyledDatePickerTime.Future,
                onDismiss = { viewmodel.showDatePickerFalse() },
                onConfirm = {

                    viewmodel.setDate(it)

                    viewmodel.showDatePickerFalse()

                }
            )

        }

        if (showTimePicker) {
            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.styledComponents.StyledTimePicker(
                state = timePickerState,
                onDismiss = {
                    viewmodel.showTimePickerFalse()
                },
                onConfirm = {
                    viewmodel.setTime(it)
                    viewmodel.showTimePickerFalse()
                }
            )
        }

        if (showDeleteAlert) {

            Dialog(
                textMain = stringResource(Res.string.warning_date_delete),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.delete),
                onDimissRequest = { viewmodel.showDeleteDialogFalse() },
                onConfirmRequest = {

                    viewmodel.showDeleteDialogFalse()

                    viewmodel.deleteDate(
                        idDate = actualDate!!.id
                    ) {
                        back()
                    }

                }
            )

        }

        if (showDuplicateDateAlert) {

            Dialog(
                textMain = stringResource(Res.string.warning_date_conflict),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.`continue`),
                onDimissRequest = {

                    viewmodel.setShowDuplicateDateAlert(false)

                },
                onConfirmRequest = {

                    viewmodel.setShowDuplicateDateAlert(false)

                    if (isEdit) {

                        viewmodel.editDate(
                            actualDate!!.id
                        ) {
                            back()
                        }

                    } else {

                        viewmodel.createDate {
                            back()
                        }

                    }
                }
            )

        }


        if (showBackAlert) {

            Dialog(
                textTitle = stringResource(Res.string.warning_back_title),
                textMain = stringResource(Res.string.warning_back_main),
                textDimiss = stringResource(Res.string.cancel),
                textConfirm = stringResource(Res.string.back),
                onDimissRequest = { viewmodel.setBackDialog(false) },
                onConfirmRequest = {

                    back()

                    viewmodel.setBackDialog(false)

                }
            )

        }

        if (showNoRelationshipError) {

            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog(
                textMain = stringResource(Res.string.warning_relationship_no_exists),
                onConfirmRequest = {

                    viewmodel.changeUserRelationship()

                    back()

                }
            )

        }

        if (showDateNotExistsError) {

            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog(
                textMain = stringResource(Res.string.warning_date_no_exists),
                onConfirmRequest = {

                    viewmodel.updateMainScreen()

                    back()

                }
            )

        }

        if (showOfflineError) {

            _root_ide_package_.mayckgomes.com.dateplan.presentation.components.dialog.simpleDialog.SimpleDialog(
                textMain = stringResource(Res.string.date_network_error),
                onConfirmRequest = {

                    back()

                }
            )

        }

        BackAction {

            viewmodel.setBackDialog(true)

        }

    }
}