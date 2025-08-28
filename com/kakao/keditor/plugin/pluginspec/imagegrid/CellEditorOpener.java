package com.kakao.keditor.plugin.pluginspec.imagegrid;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l.w;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "", "()V", "IntentLauncher", "Requester", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener$Requester;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class CellEditorOpener {
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001A\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nR*\u0010\f\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000B8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\f\u0010\r\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "<init>", "()V", "Ll/w;", "imageGridEditorActivity", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "cellItem", "Landroid/content/Intent;", "getCellEditorIntent", "(Ll/w;Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)Landroid/content/Intent;", "Landroidx/activity/result/f;", "cellEditorResultLauncher", "Landroidx/activity/result/f;", "getCellEditorResultLauncher", "()Landroidx/activity/result/f;", "setCellEditorResultLauncher", "(Landroidx/activity/result/f;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class IntentLauncher extends CellEditorOpener {
        private f cellEditorResultLauncher;

        public IntentLauncher() {
            super(null);
        }

        public abstract Intent getCellEditorIntent(w arg1, ImageGridCellItem arg2);

        public f getCellEditorResultLauncher() {
            return this.cellEditorResultLauncher;
        }

        public void setCellEditorResultLauncher(f f0) {
            this.cellEditorResultLauncher = f0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener$Requester;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellEditorOpener;", "<init>", "()V", "Landroid/app/Activity;", "imageGridEditorActivity", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "cellItem", "Lkotlin/L;", "openCellEditor", "(Landroid/app/Activity;Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Requester extends CellEditorOpener {
        public Requester() {
            super(null);
        }

        public abstract void openCellEditor(Activity arg1, ImageGridCellItem arg2);
    }

    private CellEditorOpener() {
        super();
    }

    public CellEditorOpener(s s0) {
        this();
    }
}

