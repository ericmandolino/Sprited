package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.domain.model.ClipboardActionContext
import com.swirlfist.sprited.domain.model.ClipboardContentModel
import javax.inject.Inject

class CopyContentUseCaseImpl @Inject constructor(
    private val convertSelectionToFloatingImageUseCase: ConvertSelectionToFloatingImageUseCase,
) : CopyContentUseCase {
    override suspend fun invoke(
        params: CopyContentUseCase.Params,
    ): Result<ClipboardActionContext> = Result.success(
        copyContent(
            clipboardContext = params.clipboardContext,
        ),
    )

    private suspend fun copyContent(
        clipboardContext: ClipboardActionContext,
    ): ClipboardActionContext {
        val clipboardContent = clipboardContext.clipboardContentModel
        val actionContext = clipboardContext.editorActionContext
        val content = convertSelectionToFloatingImageUseCase.invoke(
            params = ConvertSelectionToFloatingImageUseCase.Params(actionContext),
        ).getOrNull()?.floatingPixelImage?.pixelImageModel

        val clipboardContentResult = if (content != null) {
            clipboardContent?.copy(pixelImageModel = content) ?: ClipboardContentModel(
                pixelImageModel = content,
            )
        } else {
            clipboardContent
        }

        val clipboardContextResult = clipboardContext.copy(
            clipboardContentModel = clipboardContentResult,
        )

        return clipboardContextResult
    }
}
