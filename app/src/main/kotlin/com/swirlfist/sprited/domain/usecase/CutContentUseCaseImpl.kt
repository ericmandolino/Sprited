package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.data.repository.PixelImageEditorActionRepository
import com.swirlfist.sprited.domain.model.ClipboardActionContext
import com.swirlfist.sprited.domain.model.ClipboardContentModel
import com.swirlfist.sprited.domain.model.PixelImageEditorAction
import javax.inject.Inject

class CutContentUseCaseImpl @Inject constructor(
    private val convertSelectionToFloatingImageUseCase: ConvertSelectionToFloatingImageUseCase,
    private val pixelImageEditorActionRepository: PixelImageEditorActionRepository,
) : CutContentUseCase {
    override suspend fun invoke(params: CutContentUseCase.Params): Result<ClipboardActionContext> =
        Result.success(
            cutContent(
                clipboardContext = params.clipboardContext,
            ),
        )

    private suspend fun cutContent(
        clipboardContext: ClipboardActionContext,
    ): ClipboardActionContext {
        val clipboardContent = clipboardContext.clipboardContentModel
        val actionContext = clipboardContext.editorActionContext
        val convertSelectionContextResult = convertSelectionToFloatingImageUseCase.invoke(
            params = ConvertSelectionToFloatingImageUseCase.Params(actionContext),
        ).getOrNull()
        val content = convertSelectionContextResult?.floatingPixelImage?.pixelImageModel

        val pixelImageResult = convertSelectionContextResult?.pixelImage ?: actionContext.pixelImage
        val clipboardContentResult = if (content != null) {
            clipboardContent?.copy(pixelImageModel = content) ?: ClipboardContentModel(
                pixelImageModel = content,
            )
        } else {
            clipboardContent
        }
        val actionContextResult = actionContext.copy(
            pixelImage = pixelImageResult,
            pixelSelection = null,
            floatingPixelImage = null,
        )

        val clipboardContextResult = clipboardContext.copy(
            clipboardContentModel = clipboardContentResult,
            editorActionContext = actionContextResult,
        )

        pixelImageEditorActionRepository.addAction(
            PixelImageEditorAction.CutContentAction(
                actionContext,
            ),
            actionContextResult,
        )

        return clipboardContextResult
    }
}
