package com.kakao.keditor.plugin.pluginspec.poll;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l.w;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "", "()V", "IntentLauncher", "Requester", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener$Requester;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class PollImagePickerOpener {
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001A\u0004\u0018\u00010\u000B2\u0006\u0010\u0005\u001A\u00020\u00042\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u0006H&¢\u0006\u0004\b\f\u0010\rR*\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u000E8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "<init>", "()V", "Ll/w;", "pollCreatorActivity", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "currentPollImages", "Landroid/content/Intent;", "getPollImagePickerIntent", "(Ll/w;Ljava/util/List;Ljava/util/List;)Landroid/content/Intent;", "Landroidx/activity/result/f;", "pollImagePickerResultLauncher", "Landroidx/activity/result/f;", "getPollImagePickerResultLauncher", "()Landroidx/activity/result/f;", "setPollImagePickerResultLauncher", "(Landroidx/activity/result/f;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class IntentLauncher extends PollImagePickerOpener {
        private f pollImagePickerResultLauncher;

        public IntentLauncher() {
            super(null);
        }

        public abstract Intent getPollImagePickerIntent(w arg1, List arg2, List arg3);

        public f getPollImagePickerResultLauncher() {
            return this.pollImagePickerResultLauncher;
        }

        public void setPollImagePickerResultLauncher(f f0) {
            this.pollImagePickerResultLauncher = f0;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0005\u001A\u00020\u00042\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\u0006H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener$Requester;", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "<init>", "()V", "Landroid/app/Activity;", "pollCreatorActivity", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "currentPollImages", "Lkotlin/L;", "openPollImagePicker", "(Landroid/app/Activity;Ljava/util/List;Ljava/util/List;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Requester extends PollImagePickerOpener {
        public Requester() {
            super(null);
        }

        public abstract void openPollImagePicker(Activity arg1, List arg2, List arg3);
    }

    private PollImagePickerOpener() {
        super();
    }

    public PollImagePickerOpener(s s0) {
        this();
    }
}

