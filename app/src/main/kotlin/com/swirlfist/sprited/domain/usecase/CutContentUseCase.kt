package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.ClipboardActionContext

interface CutContentUseCase : UseCase<CutContentUseCase.Params, ClipboardActionContext> {
    data class Params(val clipboardContext: ClipboardActionContext) : UseCaseParams
}
