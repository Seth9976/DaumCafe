package com.kakao.keditor.plugin.pluginspec.poll.creator;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\bf\u0018\u00002\u00020\u0001J\u001F\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\n\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\f\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000E\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u000E\u0010\rJ\u000F\u0010\u000F\u001A\u00020\u0006H&¢\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0010J\u000F\u0010\u0012\u001A\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0010J\u000F\u0010\u0013\u001A\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "", "", "text", "", "index", "Lkotlin/L;", "updateText", "(Ljava/lang/String;I)V", "viewHeight", "remove", "(II)V", "add", "(I)V", "clickImage", "countUp", "()V", "countDown", "clickStartDate", "clickEndDate", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface PollItemListener {
    void add(int arg1);

    void clickEndDate();

    void clickImage(int arg1);

    void clickStartDate();

    void countDown();

    void countUp();

    void remove(int arg1, int arg2);

    void updateText(String arg1, int arg2);
}

