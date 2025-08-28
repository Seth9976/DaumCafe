package com.kakao.keditor.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import com.kakao.keditor.event.EventFlow;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l.w;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/PickerOpener;", "", "()V", "IntentLauncher", "Requester", "Lcom/kakao/keditor/plugin/PickerOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/PickerOpener$Requester;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class PickerOpener {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR*\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/keditor/plugin/PickerOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/PickerOpener;", "<init>", "()V", "Ll/w;", "activity", "Landroid/content/Intent;", "getPickerIntent", "(Ll/w;)Landroid/content/Intent;", "Landroidx/activity/result/f;", "pickerResultLauncher", "Landroidx/activity/result/f;", "getPickerResultLauncher", "()Landroidx/activity/result/f;", "setPickerResultLauncher", "(Landroidx/activity/result/f;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class IntentLauncher extends PickerOpener {
        private f pickerResultLauncher;

        public IntentLauncher() {
            super(null);
        }

        public abstract Intent getPickerIntent(w arg1);

        public f getPickerResultLauncher() {
            return this.pickerResultLauncher;
        }

        public void setPickerResultLauncher(f f0) {
            this.pickerResultLauncher = f0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/plugin/PickerOpener$Requester;", "Lcom/kakao/keditor/plugin/PickerOpener;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lcom/kakao/keditor/event/EventFlow;", "flow", "Lkotlin/L;", "openPicker", "(Landroid/app/Activity;Lcom/kakao/keditor/event/EventFlow;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Requester extends PickerOpener {
        public Requester() {
            super(null);
        }

        public abstract void openPicker(Activity arg1, EventFlow arg2);
    }

    private PickerOpener() {
        super();
    }

    public PickerOpener(s s0) {
        this();
    }
}

