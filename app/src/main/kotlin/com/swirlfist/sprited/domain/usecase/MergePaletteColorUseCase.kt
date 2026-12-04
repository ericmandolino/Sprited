package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.PixelImageModel

interface MergePaletteColorUseCase : UseCase<MergePaletteColorUseCase.Params, PixelImageModel> {

    data class Params(val pixelImageModel: PixelImageModel, val paletteIndex: Int) : UseCaseParams
}
