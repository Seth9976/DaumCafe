package com.kakao.keditor.plugin.pluginspec.imagegrid;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001C\u0010\u000E\u001A\u00020\t8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001E\u0010\u0014\u001A\u0004\u0018\u00010\u000F8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001E\u0010\u001A\u001A\u0004\u0018\u00010\u00158&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridCellEditorSupporter;", "", "Landroid/app/Activity;", "activity", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "cellItem", "Lkotlin/L;", "openCellEditor", "(Landroid/app/Activity;Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)V", "", "getCellEditorRequestCode", "()I", "setCellEditorRequestCode", "(I)V", "cellEditorRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "getCellEditorOpener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "setCellEditorOpener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;)V", "cellEditorOpener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "getCellEditorResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;", "setCellEditorResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorResultHandler;)V", "cellEditorResultHandler", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ImageGridCellEditorSupporter {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void openCellEditor(ImageGridCellEditorSupporter imageGridCellEditorSupporter0, Activity activity0, ImageGridCellItem imageGridCellItem0) {
            A.checkNotNullParameter(activity0, "activity");
            if(imageGridCellEditorSupporter0.getCellEditorOpener() instanceof Requester) {
                CellEditorOpener cellEditorOpener0 = imageGridCellEditorSupporter0.getCellEditorOpener();
                A.checkNotNull(cellEditorOpener0, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener.Requester");
                ((Requester)cellEditorOpener0).openCellEditor(activity0, imageGridCellItem0);
                return;
            }
            if(activity0 instanceof w) {
                CellEditorOpener cellEditorOpener1 = imageGridCellEditorSupporter0.getCellEditorOpener();
                A.checkNotNull(cellEditorOpener1, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener.IntentLauncher");
                Intent intent0 = ((IntentLauncher)cellEditorOpener1).getCellEditorIntent(((w)activity0), imageGridCellItem0);
                if(intent0 != null) {
                    f f0 = ((IntentLauncher)cellEditorOpener1).getCellEditorResultLauncher();
                    if(f0 != null) {
                        f0.launch(intent0);
                    }
                }
            }
        }
    }

    CellEditorOpener getCellEditorOpener();

    int getCellEditorRequestCode();

    CellEditorResultHandler getCellEditorResultHandler();

    void openCellEditor(Activity arg1, ImageGridCellItem arg2);

    void setCellEditorOpener(CellEditorOpener arg1);

    void setCellEditorRequestCode(int arg1);

    void setCellEditorResultHandler(CellEditorResultHandler arg1);
}

