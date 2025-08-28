package com.kakao.keditor.plugin.pluginspec.imagegrid;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l.w;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "", "()V", "IntentLauncher", "Requester", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener$Requester;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class CellPickerOpener {
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000E\u001A\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u000E\u0010\n\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\bH&¢\u0006\u0004\b\u000E\u0010\u000FR*\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "<init>", "()V", "Ll/w;", "imageGridEditorActivity", "", "defaultMaxCount", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "currentCells", "Landroid/content/Intent;", "getCellPickerIntent", "(Ll/w;ILjava/util/List;Ljava/util/List;)Landroid/content/Intent;", "Landroidx/activity/result/f;", "cellPickerResultLauncher", "Landroidx/activity/result/f;", "getCellPickerResultLauncher", "()Landroidx/activity/result/f;", "setCellPickerResultLauncher", "(Landroidx/activity/result/f;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class IntentLauncher extends CellPickerOpener {
        private f cellPickerResultLauncher;

        public IntentLauncher() {
            super(null);
        }

        public abstract Intent getCellPickerIntent(w arg1, int arg2, List arg3, List arg4);

        public f getCellPickerResultLauncher() {
            return this.cellPickerResultLauncher;
        }

        public void setCellPickerResultLauncher(f f0) {
            this.cellPickerResultLauncher = f0;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u000E\u0010\n\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\bH&¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener$Requester;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/CellPickerOpener;", "<init>", "()V", "Landroid/app/Activity;", "imageGridEditorActivity", "", "defaultMaxCount", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "currentCells", "Lkotlin/L;", "openCellPicker", "(Landroid/app/Activity;ILjava/util/List;Ljava/util/List;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Requester extends CellPickerOpener {
        public Requester() {
            super(null);
        }

        public abstract void openCellPicker(Activity arg1, int arg2, List arg3, List arg4);
    }

    private CellPickerOpener() {
        super();
    }

    public CellPickerOpener(s s0) {
        this();
    }
}

