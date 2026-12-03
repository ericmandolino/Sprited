package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.data.repository.PixelImageEditorActionRepository
import com.swirlfist.sprited.domain.getPixelAt
import com.swirlfist.sprited.domain.getPixelHeight
import com.swirlfist.sprited.domain.getPixelWidth
import com.swirlfist.sprited.domain.model.EMPTY_PIXEL_PALETTE_INDEX
import com.swirlfist.sprited.domain.model.FloatingPixelImageModel
import com.swirlfist.sprited.domain.model.PaletteModel
import com.swirlfist.sprited.domain.model.PixelImageEditorAction
import com.swirlfist.sprited.domain.model.PixelImageEditorActionContext
import com.swirlfist.sprited.domain.model.PixelImageModel
import javax.inject.Inject

class LandFloatingImageUseCaseImpl @Inject constructor(
    private val pixelImageEditorActionRepository: PixelImageEditorActionRepository,
) : LandFloatingImageUseCase {
    override suspend fun invoke(
        params: LandFloatingImageUseCase.Params,
    ): Result<PixelImageEditorActionContext> = Result.success(
        landFloatingImage(
            actionContext = params.actionContext,
        ),
    )

    private suspend fun landFloatingImage(
        actionContext: PixelImageEditorActionContext,
    ): PixelImageEditorActionContext {
        val pixelImage = actionContext.pixelImage
        val floatingPixelImage = actionContext.floatingPixelImage

        val pixelImageResult = if (floatingPixelImage == null) {
            pixelImage
        } else {
            landFloatingImageContent(pixelImage, floatingPixelImage)
        }

        val actionContextResult = actionContext.copy(
            pixelImage = pixelImageResult,
            floatingPixelImage = null,
        )

        pixelImageEditorActionRepository.addAction(
            PixelImageEditorAction.LandFloatingImageAction(
                actionContext,
            ),
            actionContextResult,
        )

        return actionContextResult
    }

    private fun landFloatingImageContent(
        pixelImage: PixelImageModel,
        floatingPixelImage: FloatingPixelImageModel,
    ): PixelImageModel {
        val offsetX = floatingPixelImage.offset.first
        val offsetY = floatingPixelImage.offset.second
        val floatingImageWidth = floatingPixelImage.pixelImageModel.getPixelWidth()
        val floatingImageHeight = floatingPixelImage.pixelImageModel.getPixelHeight()

        val (mergedPalette, paletteIndexMap) = mergePalettes(
            palette = pixelImage.paletteModel,
            floatingPalette = floatingPixelImage.pixelImageModel.paletteModel,
        )

        val imageContentResult = pixelImage.pixelMatrixModel.content.mapIndexed { y, row ->
            val floatingY = y - offsetY
            row.mapIndexed { x, pixel ->
                val floatingX = x - offsetX
                when {
                    floatingX in (0..<floatingImageWidth) &&
                        floatingY in (0..<floatingImageHeight) -> {
                        val floatingPixel = floatingPixelImage.pixelImageModel.getPixelAt(
                            floatingX,
                            floatingY,
                        )
                        val floatingPixelPaletteIndex = floatingPixel?.paletteIndex
                        if ((floatingPixelPaletteIndex != null) &&
                            (floatingPixelPaletteIndex != EMPTY_PIXEL_PALETTE_INDEX)
                        ) {
                            floatingPixel.copy(
                                paletteIndex = paletteIndexMap.getValue(floatingPixelPaletteIndex),
                            )
                        } else {
                            pixel
                        }
                    }
                    else -> pixel
                }
            }
        }

        return pixelImage.copy(
            pixelMatrixModel = pixelImage.pixelMatrixModel.copy(
                content = imageContentResult,
            ),
            paletteModel = mergedPalette,
        )
    }

    private fun mergePalettes(
        palette: PaletteModel,
        floatingPalette: PaletteModel,
    ): Pair<PaletteModel, Map<Int, Int>> {
        val mergedPaletteColors = mutableListOf<Long>().apply {
            addAll(palette.colors)
        }
        val paletteIndexMap = mutableMapOf<Int, Int>()

        floatingPalette.colors.forEachIndexed { index, color ->
            when (val indexInMergedPalette = mergedPaletteColors.indexOf(color)) {
                -1 -> {
                    mergedPaletteColors.add(color)
                    paletteIndexMap[index] = mergedPaletteColors.lastIndex
                }
                else -> paletteIndexMap[index] = indexInMergedPalette
            }
        }

        return Pair(
            PaletteModel(colors = mergedPaletteColors.toList()),
            paletteIndexMap.toMap(),
        )
    }
}
