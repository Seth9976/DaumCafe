package com.kakao.keditor.plugin.pluginspec.poll.creator;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.plugin.R.id;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000BR\u0014\u0010\r\u001A\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollAddItemViewHolder;", "Landroidx/recyclerview/widget/z1;", "Landroid/view/View;", "view", "Landroid/graphics/Typeface;", "typeface", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "itemListener", "<init>", "(Landroid/view/View;Landroid/graphics/Typeface;Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;)V", "addBtn", "Landroid/view/View;", "Landroid/widget/TextView;", "addText", "Landroid/widget/TextView;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollAddItemViewHolder extends z1 {
    private final View addBtn;
    private final TextView addText;

    public PollAddItemViewHolder(View view0, Typeface typeface0, PollItemListener pollItemListener0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(pollItemListener0, "itemListener");
        super(view0);
        View view1 = view0.findViewById(id.poll_item_add);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.addBtn = view1;
        View view2 = view0.findViewById(id.poll_item_add_text);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.addText = (TextView)view2;
        view1.setOnClickListener(new a(pollItemListener0, this, 0));
        ((TextView)view2).setOnClickListener(new a(pollItemListener0, this, 1));
        if(typeface0 != null) {
            ((TextView)view2).setTypeface(typeface0);
        }
    }

    private static final void _init_$lambda$0(PollItemListener pollItemListener0, PollAddItemViewHolder pollAddItemViewHolder0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        A.checkNotNullParameter(pollAddItemViewHolder0, "this$0");
        pollItemListener0.add(pollAddItemViewHolder0.itemView.getHeight());
    }

    private static final void _init_$lambda$1(PollItemListener pollItemListener0, PollAddItemViewHolder pollAddItemViewHolder0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        A.checkNotNullParameter(pollAddItemViewHolder0, "this$0");
        pollItemListener0.add(pollAddItemViewHolder0.itemView.getHeight());
    }
}

