package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.findOtherIndexToMergeTo
import com.swirlfist.sprited.domain.model.PixelImageModel
import javax.inject.Inject

class MergePaletteColorUseCaseImpl @Inject constructor(
    private val deletePaletteColorUseCase: DeletePaletteColorUseCase,
) : MergePaletteColorUseCase {
    override suspend fun invoke(params: MergePaletteColorUseCase.Params): Result<PixelImageModel> =
        Result.success(
            mergePaletteColor(
                pixelImage = params.pixelImageModel,
                paletteIndex = params.paletteIndex,
            ),
        )

    private suspend fun mergePaletteColor(
        pixelImage: PixelImageModel,
        paletteIndex: Int,
    ): PixelImageModel {
        val content = pixelImage.pixelMatrixModel.content

        val newPaletteIndex = pixelImage.paletteModel.findOtherIndexToMergeTo(paletteIndex)

        if (newPaletteIndex == -1) {
            return pixelImage
        }

        val contentResult = content.map { row ->
            row.map { pixel ->
                if (pixel.paletteIndex == paletteIndex) {
                    pixel.copy(paletteIndex = newPaletteIndex)
                } else {
                    pixel
                }
            }
        }

        return deletePaletteColorUseCase(
            params = DeletePaletteColorUseCase.Params(
                pixelImageModel = pixelImage.copy(
                    pixelMatrixModel = pixelImage.pixelMatrixModel.copy(content = contentResult),
                ),
                paletteIndex,
            ),
        ).getOrNull() ?: pixelImage
    }
}
