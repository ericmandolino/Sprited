package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.PixelImageModel

interface DeletePaletteColorUseCase : UseCase<DeletePaletteColorUseCase.Params, PixelImageModel> {

    data class Params(val pixelImageModel: PixelImageModel, val paletteIndex: Int) : UseCaseParams
}
