package com.kakao.keditor.plugin.pluginspec.imagegrid;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\n\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "", "Landroid/app/Activity;", "imageGridEditorActivity", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;", "imageGridAdapter", "", "resultCode", "Landroid/content/Intent;", "data", "focusedCellIndex", "Lkotlin/L;", "onCellPickerResult", "(Landroid/app/Activity;Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;ILandroid/content/Intent;Ljava/lang/Integer;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface CellPickerResultHandler {
    void onCellPickerResult(Activity arg1, ImageGridAdapter arg2, int arg3, Intent arg4, Integer arg5);
}

