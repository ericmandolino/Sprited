package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.EMPTY_PIXEL_PALETTE_INDEX
import com.swirlfist.sprited.domain.model.PaletteModel
import com.swirlfist.sprited.domain.model.PixelImageModel
import com.swirlfist.sprited.domain.model.PixelMatrixModel
import com.swirlfist.sprited.domain.model.PixelModel
import javax.inject.Inject

class DeletePaletteColorUseCaseImpl @Inject constructor() : DeletePaletteColorUseCase {
    override suspend fun invoke(params: DeletePaletteColorUseCase.Params): Result<PixelImageModel> =
        Result.success(
            deletePaletteColor(
                pixelImage = params.pixelImageModel,
                paletteIndex = params.paletteIndex,
            ),
        )

    private fun deletePaletteColor(
        pixelImage: PixelImageModel,
        paletteIndex: Int,
    ): PixelImageModel = with(pixelImage) {
        val currentPaletteColors = paletteModel.colors

        if (paletteIndex !in currentPaletteColors.indices) {
            return this
        }

        val newPalette = PaletteModel(
            colors = currentPaletteColors.toMutableList().apply { removeAt(paletteIndex) }.toList(),
        )

        val matrixContentResult = pixelMatrixModel.content.map { row ->
            row.map { pixel ->
                val currentPaletteIndex = pixel.paletteIndex
                when {
                    currentPaletteIndex == paletteIndex -> PixelModel(
                        paletteIndex = EMPTY_PIXEL_PALETTE_INDEX,
                    )
                    currentPaletteIndex > paletteIndex -> PixelModel(
                        paletteIndex = currentPaletteIndex - 1,
                    )
                    else -> pixel
                }
            }
        }

        PixelImageModel(
            pixelMatrixModel = PixelMatrixModel(content = matrixContentResult),
            paletteModel = newPalette,
        )
    }
}
