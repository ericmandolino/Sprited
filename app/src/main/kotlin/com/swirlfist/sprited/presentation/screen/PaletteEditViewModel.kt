package com.swirlfist.sprited.presentation.screen

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swirlfist.sprited.domain.findOtherIndexToMergeTo
import com.swirlfist.sprited.domain.model.PaletteModel
import com.swirlfist.sprited.domain.model.PixelImageModel
import com.swirlfist.sprited.domain.model.PixelMatrixModel
import com.swirlfist.sprited.domain.usecase.DeletePaletteColorUseCase
import com.swirlfist.sprited.domain.usecase.MergePaletteColorUseCase
import com.swirlfist.sprited.domain.usecase.execute
import com.swirlfist.sprited.presentation.state.PaletteEditDialogState
import com.swirlfist.sprited.presentation.state.PaletteEditState
import com.swirlfist.sprited.presentation.state.PixelImagePreviewSectionState
import com.swirlfist.sprited.presentation.state.addNewColor
import com.swirlfist.sprited.presentation.state.deleteSelectedColor
import com.swirlfist.sprited.presentation.state.updateColorComponentBlue
import com.swirlfist.sprited.presentation.state.updateColorComponentGreen
import com.swirlfist.sprited.presentation.state.updateColorComponentRed
import com.swirlfist.sprited.presentation.state.updateSelectedColor
import com.swirlfist.sprited.presentation.state.updateSelectedPreviewBackgroundColor
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class PaletteEditViewModel @Inject constructor(
    private val deletePaletteColorUseCase: DeletePaletteColorUseCase,
    private val mergePaletteColorUseCase: MergePaletteColorUseCase,
) : ViewModel() {
    private val _paletteEditDialogState = MutableStateFlow(
        value = PaletteEditDialogState(
            paletteEditState = PaletteEditState(
                onAddPaletteColorClick = ::addColorToPalette,
                onPaletteColorClick = ::updateSelectedPaletteColor,
                onDeletePaletteColorClick = ::deleteColorFromPalette,
                onMergePaletteColorClick = ::mergePaletteColor,
                onRedComponentSliderChange = ::updatePaletteColorComponentRed,
                onGreenComponentSliderChange = ::updatePaletteColorComponentGreen,
                onBlueComponentSliderChange = ::updatePaletteColorComponentBlue,
            ),
        ),
    )
    val paletteEditDialogState = _paletteEditDialogState.asStateFlow()

    fun setOriginalPalette(palette: PaletteModel) {
        _paletteEditDialogState.update { state ->
            state.copy(
                paletteEditState = state.paletteEditState.copy(
                    paletteColors = palette.colors,
                    selectedPaletteIndex = null,
                ),
            )
        }
    }

    fun setOriginalPixelMatrix(pixelMatrix: PixelMatrixModel) {
        val paletteColors = _paletteEditDialogState.value.paletteEditState.paletteColors

        _paletteEditDialogState.update { state ->
            state.copy(
                pixelImagePreviewSectionState = PixelImagePreviewSectionState(
                    isFitAvailableSpace = true,
                    onPreviewBackgroundColorSelected = ::onPreviewBackgroundColorSelected,
                ),
                pixelImageModel = PixelImageModel(
                    pixelMatrixModel = pixelMatrix,
                    paletteModel = PaletteModel(paletteColors),
                ),
            )
        }
    }

    private fun addColorToPalette() {
        _paletteEditDialogState.update { state ->
            state.copy(
                paletteEditState = state.paletteEditState.addNewColor(),
            )
        }
    }

    private fun updateSelectedPaletteColor(paletteIndex: Int) {
        _paletteEditDialogState.update { state ->
            state.copy(
                paletteEditState = state.paletteEditState.updateSelectedColor(paletteIndex),
            )
        }
    }

    private fun deleteColorFromPalette() {
        val paletteEditDialogState = _paletteEditDialogState.value
        val paletteEditState = paletteEditDialogState.paletteEditState
        val selectedPaletteIndex = paletteEditState.selectedPaletteIndex ?: return
        val pixelImage = paletteEditDialogState.pixelImageModel

        if (pixelImage == null) {
            _paletteEditDialogState.update { state ->
                state.copy(
                    paletteEditState = paletteEditState.deleteSelectedColor(),
                )
            }
        } else {
            viewModelScope.launch {
                deletePaletteColorUseCase.execute(
                    successBlock = { pixelImageResult ->
                        _paletteEditDialogState.update { state ->
                            state.copy(
                                paletteEditState = paletteEditState.deleteSelectedColor(),
                                pixelImageModel = pixelImageResult,
                            )
                        }
                    },
                    params = DeletePaletteColorUseCase.Params(
                        pixelImageModel = pixelImage,
                        paletteIndex = selectedPaletteIndex,
                    ),
                )
            }
        }
    }

    private fun mergePaletteColor() {
        val paletteEditDialogState = _paletteEditDialogState.value
        val paletteEditState = paletteEditDialogState.paletteEditState
        val selectedPaletteIndex = paletteEditState.selectedPaletteIndex ?: return
        val pixelImage = paletteEditDialogState.pixelImageModel

        if (pixelImage == null) {
            val indexToMergeTo = PaletteModel(paletteEditState.paletteColors)
                .findOtherIndexToMergeTo(selectedPaletteIndex)
            if (indexToMergeTo != -1) {
                deleteColorFromPalette()
            }
        } else {
            viewModelScope.launch {
                mergePaletteColorUseCase.execute(
                    successBlock = { pixelImageResult ->
                        _paletteEditDialogState.update { state ->
                            state.copy(
                                paletteEditState = paletteEditState.copy(
                                    paletteColors = pixelImageResult.paletteModel.colors,
                                    selectedPaletteIndex = null,
                                ),
                                pixelImageModel = pixelImageResult,
                            )
                        }
                    },
                    params = MergePaletteColorUseCase.Params(
                        pixelImageModel = pixelImage,
                        paletteIndex = selectedPaletteIndex,
                    ),
                )
            }
        }
    }

    private fun updatePaletteColorComponentRed(value: Float) {
        _paletteEditDialogState.updateColorComponent { paletteEditState ->
            paletteEditState.updateColorComponentRed(value)
        }
    }

    private fun updatePaletteColorComponentGreen(value: Float) {
        _paletteEditDialogState.updateColorComponent { paletteEditState ->
            paletteEditState.updateColorComponentGreen(value)
        }
    }

    private fun updatePaletteColorComponentBlue(value: Float) {
        _paletteEditDialogState.updateColorComponent { paletteEditState ->
            paletteEditState.updateColorComponentBlue(value)
        }
    }

    private fun MutableStateFlow<PaletteEditDialogState>.updateColorComponent(
        updatePaletteEditStateComponent: (PaletteEditState) -> PaletteEditState,
    ) = update { state ->
        val newPaletteEditState = updatePaletteEditStateComponent(state.paletteEditState)
        val newPaletteColors = newPaletteEditState.paletteColors
        state.copy(
            paletteEditState = newPaletteEditState,
            pixelImageModel = state.pixelImageModel?.replacePalette(
                newPaletteColors,
            ),
        )
    }

    private fun PixelImageModel.replacePalette(newPaletteColors: List<Long>) = copy(
        paletteModel = PaletteModel(newPaletteColors),
    )

    private fun onPreviewBackgroundColorSelected(color: Color) {
        _paletteEditDialogState.update { state ->
            state.copy(
                pixelImagePreviewSectionState = state.pixelImagePreviewSectionState
                    ?.updateSelectedPreviewBackgroundColor(
                        color,
                    ),
            )
        }
    }
}
