package com.swirlfist.sprited.presentation.section

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.swirlfist.sprited.R
import com.swirlfist.sprited.domain.model.PaletteModel

sealed interface ActionButtonType {

    data object NoParentActionUndoRedoButtonGroupType : NoParentActionButtonGroupType

    data object NoParentActionZoomButtonGroupType : NoParentActionButtonGroupType

    data object NoParentActionSelectionButtonGroupType : NoParentActionButtonGroupType

    data object InkBucketActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_ink_bucket_24dp,
            contentDescription = R.string.cd_actions_section_button_ink_bucket,
        ),
        ActionButtonType

    data object InkPenActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_ink_pen_24dp,
            contentDescription = R.string.cd_actions_section_button_ink_pen,
        ),
        ActionButtonType

    data object InkEraserActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_ink_eraser_24dp,
            contentDescription = R.string.cd_actions_section_button_ink_eraser,
        ),
        ActionButtonType

    data object OpenToolsActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_open_tools_24dp,
            contentDescription = R.string.cd_actions_section_button_open_tools,
        ),
        ActionButtonType

    data object UndoActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_undo_24,
            contentDescription = R.string.cd_actions_section_button_undo,
        ),
        ActionButtonType

    data object RedoActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_redo_24,
            contentDescription = R.string.cd_actions_section_button_redo,
        ),
        ActionButtonType

    data object MoveImageActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_move_image_24dp,
            contentDescription = R.string.cd_actions_section_button_move_image,
        ),
        ActionButtonType

    data object MoveImageDownActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_move_image_down_24dp,
            contentDescription = R.string.cd_actions_section_button_move_image_down,
        ),
        ActionButtonType

    data object MoveImageLeftActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_move_image_left_24dp,
            contentDescription = R.string.cd_actions_section_button_move_image_left,
        ),
        ActionButtonType

    data object MoveImageRightActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_move_image_right_24dp,
            contentDescription = R.string.cd_actions_section_button_move_image_right,
        ),
        ActionButtonType

    data object MoveImageUpActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_move_image_up_24dp,
            contentDescription = R.string.cd_actions_section_button_move_image_up,
        ),
        ActionButtonType

    data object ZoomInActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_zoom_in_24,
            contentDescription = R.string.cd_actions_section_button_zoom_in,
        ),
        ActionButtonType

    data object ZoomOutActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_zoom_out_24,
            contentDescription = R.string.cd_actions_section_button_zoom_out,
        ),
        ActionButtonType

    data object OpenPaletteActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_open_palette_24dp,
            contentDescription = R.string.cd_actions_section_button_open_palette,
        ),
        ActionButtonType

    data object EditPaletteActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_edit_palette_24dp,
            contentDescription = R.string.cd_actions_section_button_edit_palette,
        ),
        ActionButtonType

    data class PickPaletteColorActionButtonType(val paletteIndex: Int, val palette: PaletteModel) :
        ActionButtonType

    data object SavePixelImageActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_save_pixel_image_24dp,
            contentDescription = R.string.cd_actions_section_button_save_pixel_image,
        ),
        ActionButtonType

    data object OpenPixelImageActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_open_pixel_image_24dp,
            contentDescription = R.string.cd_actions_section_button_open_pixel_image,
        ),
        ActionButtonType

    data object ExportPixelImageActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_export_pixel_image_24dp,
            contentDescription = R.string.cd_actions_section_button_export_pixel_image,
        ),
        ActionButtonType

    data object TogglePreviewActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_preview_24dp,
            contentDescription = R.string.cd_actions_section_button_toggle_preview,
        ),
        ActionButtonType

    data object SelectRectangleActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_select_rect_24dp,
            contentDescription = R.string.cd_actions_section_button_select_rectangle,
        ),
        ActionButtonType

    data object SelectTouchActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_select_pointer_24dp,
            contentDescription = R.string.cd_actions_section_button_select_touch,
        ),
        ActionButtonType

    data object SelectMagicWandActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_select_wand_24dp,
            contentDescription = R.string.cd_actions_section_button_select_magic_wand,
        ),
        ActionButtonType

    data object DeselectActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_deselect_24dp,
            contentDescription = R.string.cd_actions_section_button_deselect,
        ),
        ActionButtonType

    data object MoveSelectionActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_move_selection_24dp,
            contentDescription = R.string.cd_actions_section_button_move_selection,
        ),
        ActionButtonType

    data object CopyActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_copy_24dp,
            contentDescription = R.string.cd_actions_section_button_copy,
        ),
        ActionButtonType

    data object CutActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_cut_24dp,
            contentDescription = R.string.cd_actions_section_button_cut,
        ),
        ActionButtonType

    data object PasteActionButtonType :
        ActionIconButtonType(
            icon = R.drawable.ic_actions_section_paste_24dp,
            contentDescription = R.string.cd_actions_section_button_paste,
        ),
        ActionButtonType
}

abstract class ActionIconButtonType(
    @DrawableRes val icon: Int,
    @StringRes val contentDescription: Int,
)

sealed interface NoParentActionButtonGroupType : ActionButtonType
