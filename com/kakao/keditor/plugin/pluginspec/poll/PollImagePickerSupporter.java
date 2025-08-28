package com.kakao.keditor.plugin.pluginspec.poll;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J5\u0010\n\u001A\u00020\t2\u0006\u0010\u0003\u001A\u00020\u00022\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000BR\u001C\u0010\u0011\u001A\u00020\f8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0017\u001A\u0004\u0018\u00010\u00128&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u001D\u001A\u0004\u0018\u00010\u00188&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001C¨\u0006\u001E"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerSupporter;", "", "Landroid/app/Activity;", "pollCreatorActivity", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "currentPollImages", "Lkotlin/L;", "openPollImagePicker", "(Landroid/app/Activity;Ljava/util/List;Ljava/util/List;)V", "", "getPollImagePickerRequestCode", "()I", "setPollImagePickerRequestCode", "(I)V", "pollImagePickerRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "getPollImagePickerOpener", "()Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "setPollImagePickerOpener", "(Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;)V", "pollImagePickerOpener", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "getPollImagePickerResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "setPollImagePickerResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;)V", "pollImagePickerResultHandler", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface PollImagePickerSupporter {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void openPollImagePicker(PollImagePickerSupporter pollImagePickerSupporter0, Activity activity0, List list0, List list1) {
            A.checkNotNullParameter(activity0, "pollCreatorActivity");
            A.checkNotNullParameter(list1, "currentPollImages");
            if(pollImagePickerSupporter0.getPollImagePickerOpener() instanceof Requester) {
                PollImagePickerOpener pollImagePickerOpener0 = pollImagePickerSupporter0.getPollImagePickerOpener();
                A.checkNotNull(pollImagePickerOpener0, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerOpener.Requester");
                ((Requester)pollImagePickerOpener0).openPollImagePicker(activity0, list0, list1);
                return;
            }
            if(activity0 instanceof w) {
                PollImagePickerOpener pollImagePickerOpener1 = pollImagePickerSupporter0.getPollImagePickerOpener();
                A.checkNotNull(pollImagePickerOpener1, "null cannot be cast to non-null type com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerOpener.IntentLauncher");
                Intent intent0 = ((IntentLauncher)pollImagePickerOpener1).getPollImagePickerIntent(((w)activity0), list0, list1);
                if(intent0 != null) {
                    f f0 = ((IntentLauncher)pollImagePickerOpener1).getPollImagePickerResultLauncher();
                    if(f0 != null) {
                        f0.launch(intent0);
                    }
                }
            }
        }
    }

    PollImagePickerOpener getPollImagePickerOpener();

    int getPollImagePickerRequestCode();

    PollImagePickerResultHandler getPollImagePickerResultHandler();

    void openPollImagePicker(Activity arg1, List arg2, List arg3);

    void setPollImagePickerOpener(PollImagePickerOpener arg1);

    void setPollImagePickerRequestCode(int arg1);

    void setPollImagePickerResultHandler(PollImagePickerResultHandler arg1);
}

