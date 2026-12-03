package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.ClipboardActionContext

interface PasteContentUseCase : UseCase<PasteContentUseCase.Params, ClipboardActionContext> {
    data class Params(
        val clipboardContext: ClipboardActionContext,
        val x: Int = 0,
        val y: Int = 0,
    ) : UseCaseParams
}
