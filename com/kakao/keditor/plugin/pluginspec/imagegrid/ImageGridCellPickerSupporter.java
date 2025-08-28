package com.kakao.keditor.plugin.pluginspec.imagegrid;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J=\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u001C\u0010\u0012\u001A\u00020\u00048&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u001E\u0010\u0018\u001A\u0004\u0018\u00010\u00138&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001E\u0010\u001E\u001A\u0004\u0018\u00010\u00198&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001D¨\u0006\u001F"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridCellPickerSupporter;", "", "Landroid/app/Activity;", "imageGridEditorActivity", "", "defaultMaxCount", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "currentCells", "Lkotlin/L;", "openCellPicker", "(Landroid/app/Activity;ILjava/util/List;Ljava/util/List;)V", "getCellPickerRequestCode", "()I", "setCellPickerRequestCode", "(I)V", "cellPickerRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "getCellPickerOpener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "setCellPickerOpener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;)V", "cellPickerOpener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "getCellPickerResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;", "setCellPickerResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerResultHandler;)V", "cellPickerResultHandler", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ImageGridCellPickerSupporter {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void openCellPicker(ImageGridCellPickerSupporter imageGridCellPickerSupporter0, Activity activity0, int v, List list0, List list1) {
            A.checkNotNullParameter(activity0, "imageGridEditorActivity");
            A.checkNotNullParameter(list1, "currentCells");
            if(imageGridCellPickerSupporter0.getCellPickerOpener() instanceof Requester) {
                CellPickerOpener cellPickerOpener0 = imageGridCellPickerSupporter0.getCellPickerOpener();
                A.checkNotNull(cellPickerOpener0, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener.Requester");
                ((Requester)cellPickerOpener0).openCellPicker(activity0, v, list0, list1);
                return;
            }
            if(activity0 instanceof w) {
                CellPickerOpener cellPickerOpener1 = imageGridCellPickerSupporter0.getCellPickerOpener();
                A.checkNotNull(cellPickerOpener1, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener.IntentLauncher");
                Intent intent0 = ((IntentLauncher)cellPickerOpener1).getCellPickerIntent(((w)activity0), v, list0, list1);
                if(intent0 != null) {
                    f f0 = ((IntentLauncher)cellPickerOpener1).getCellPickerResultLauncher();
                    if(f0 != null) {
                        f0.launch(intent0);
                    }
                }
            }
        }
    }

    CellPickerOpener getCellPickerOpener();

    int getCellPickerRequestCode();

    CellPickerResultHandler getCellPickerResultHandler();

    void openCellPicker(Activity arg1, int arg2, List arg3, List arg4);

    void setCellPickerOpener(CellPickerOpener arg1);

    void setCellPickerRequestCode(int arg1);

    void setCellPickerResultHandler(CellPickerResultHandler arg1);
}

