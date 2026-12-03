package com.swirlfist.sprited.domain.usecase

import com.swirlfist.sprited.data.repository.PixelImageEditorActionRepository
import com.swirlfist.sprited.domain.model.ClipboardActionContext
import com.swirlfist.sprited.domain.model.FloatingPixelImageModel
import com.swirlfist.sprited.domain.model.PixelImageEditorAction
import javax.inject.Inject

class PasteContentUseCaseImpl @Inject constructor(
    private val pixelImageEditorActionRepository: PixelImageEditorActionRepository,
) : PasteContentUseCase {
    override suspend fun invoke(
        params: PasteContentUseCase.Params,
    ): Result<ClipboardActionContext> = Result.success(
        pasteContent(
            clipboardContext = params.clipboardContext,
            x = params.x,
            y = params.y,
        ),
    )

    private suspend fun pasteContent(
        clipboardContext: ClipboardActionContext,
        x: Int,
        y: Int,
    ): ClipboardActionContext {
        val content = clipboardContext.clipboardContentModel
        val actionContext = clipboardContext.editorActionContext
        val actionContextResult = actionContext.copy(
            floatingPixelImage = if (content != null) {
                FloatingPixelImageModel(
                    pixelImageModel = content.pixelImageModel,
                    offset = Pair(x, y),
                )
            } else {
                actionContext.floatingPixelImage
            },
            pixelSelection = if (content != null) {
                null
            } else {
                actionContext.pixelSelection
            },
        )

        val clipboardContextResult = clipboardContext.copy(
            editorActionContext = actionContextResult,
        )

        pixelImageEditorActionRepository.addAction(
            PixelImageEditorAction.PasteContentAction(
                actionContext,
                x,
                y,
            ),
            actionContextResult,
        )

        return clipboardContextResult
    }
}
