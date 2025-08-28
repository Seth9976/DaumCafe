package com.kakao.keditor.plugin.pluginspec.poll;

import android.app.Activity;
import android.content.Intent;
import com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorAdapter;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\t\u001A\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "", "Landroid/app/Activity;", "pollCreatorActivity", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "pollAdapter", "", "resultCode", "Landroid/content/Intent;", "data", "Lkotlin/L;", "onPollImagePickerResult", "(Landroid/app/Activity;Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;ILandroid/content/Intent;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface PollImagePickerResultHandler {
    void onPollImagePickerResult(Activity arg1, PollCreatorAdapter arg2, int arg3, Intent arg4);
}

