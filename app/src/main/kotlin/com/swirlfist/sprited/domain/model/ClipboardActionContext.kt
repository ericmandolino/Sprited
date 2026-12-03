package com.swirlfist.sprited.domain.model

data class ClipboardActionContext(
    val editorActionContext: PixelImageEditorActionContext,
    val clipboardContentModel: ClipboardContentModel?,
)
