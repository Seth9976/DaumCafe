package com.kakao.keditor.plugin.pluginspec.poll.creator;

import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollViewHolder;", "T", "Landroidx/recyclerview/widget/z1;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "item", "Lkotlin/L;", "bind", "(Ljava/lang/Object;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class PollViewHolder extends z1 {
    public PollViewHolder(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    public abstract void bind(Object arg1);
}

