package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.ClipboardActionContext

interface CopyContentUseCase : UseCase<CopyContentUseCase.Params, ClipboardActionContext> {
    data class Params(val clipboardContext: ClipboardActionContext) : UseCaseParams
}
