package com.kakao.keditor.plugin.pluginspec.poll.creator;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.extension.ContentDescriptionKt;
import com.kakao.keditor.plugin.pluginspec.poll.PollFooterItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00020\u000BH\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001A\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001A\u0010\u0016R\u0014\u0010\u001B\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u0014\u0010\u001D\u001A\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001D\u0010\u001CR\u0014\u0010\u001E\u001A\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001E\u0010\u0016¨\u0006\u001F"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollFooterViewHolder;", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollViewHolder;", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollFooterItem;", "Landroid/view/View;", "view", "Landroid/graphics/Typeface;", "typeface", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;", "itemListener", "<init>", "(Landroid/view/View;Landroid/graphics/Typeface;Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollItemListener;)V", "", "pickCount", "pickCountMax", "Lkotlin/L;", "pickCountButtonDimmed", "(II)V", "item", "bind", "(Lcom/kakao/keditor/plugin/pluginspec/poll/PollFooterItem;)V", "Landroid/widget/TextView;", "titleStartDate", "Landroid/widget/TextView;", "titleEndDate", "titlePickCount", "startDate", "endDate", "pickCountDown", "Landroid/view/View;", "pickCountUp", "pickCountText", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollFooterViewHolder extends PollViewHolder {
    private final TextView endDate;
    private final View pickCountDown;
    private final TextView pickCountText;
    private final View pickCountUp;
    private final TextView startDate;
    private final TextView titleEndDate;
    private final TextView titlePickCount;
    private final TextView titleStartDate;

    public PollFooterViewHolder(View view0, Typeface typeface0, PollItemListener pollItemListener0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(pollItemListener0, "itemListener");
        super(view0);
        View view1 = view0.findViewById(id.title_start_date);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.titleStartDate = (TextView)view1;
        View view2 = view0.findViewById(id.title_end_date);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.titleEndDate = (TextView)view2;
        View view3 = view0.findViewById(id.title_pick_count);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.titlePickCount = (TextView)view3;
        View view4 = view0.findViewById(id.selected_start_date);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.startDate = (TextView)view4;
        View view5 = view0.findViewById(id.selected_end_date);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.endDate = (TextView)view5;
        View view6 = view0.findViewById(id.image_pick_count_down);
        A.checkNotNullExpressionValue(view6, "findViewById(...)");
        this.pickCountDown = view6;
        View view7 = view0.findViewById(id.image_pick_count_up);
        A.checkNotNullExpressionValue(view7, "findViewById(...)");
        this.pickCountUp = view7;
        View view8 = view0.findViewById(id.text_pick_count);
        A.checkNotNullExpressionValue(view8, "findViewById(...)");
        this.pickCountText = (TextView)view8;
        view6.setOnClickListener(new c(pollItemListener0, 0));
        view7.setOnClickListener(new c(pollItemListener0, 1));
        ((TextView)view4).setOnClickListener(new c(pollItemListener0, 2));
        ((TextView)view5).setOnClickListener(new c(pollItemListener0, 3));
        if(typeface0 != null) {
            ((TextView)view4).setTypeface(typeface0);
            ((TextView)view5).setTypeface(typeface0);
            ((TextView)view1).setTypeface(typeface0);
            ((TextView)view2).setTypeface(typeface0);
            ((TextView)view3).setTypeface(typeface0);
            ((TextView)view8).setTypeface(typeface0);
        }
        ContentDescriptionKt.applyAccessibilityInfo$default(((TextView)view4), G.getOrCreateKotlinClass(Button.class), null, null, null, null, 30, null);
        ContentDescriptionKt.applyAccessibilityInfo$default(((TextView)view5), G.getOrCreateKotlinClass(Button.class), null, null, null, null, 30, null);
    }

    private static final void _init_$lambda$2(PollItemListener pollItemListener0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        pollItemListener0.countDown();
    }

    private static final void _init_$lambda$3(PollItemListener pollItemListener0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        pollItemListener0.countUp();
    }

    private static final void _init_$lambda$4(PollItemListener pollItemListener0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        pollItemListener0.clickStartDate();
    }

    private static final void _init_$lambda$5(PollItemListener pollItemListener0, View view0) {
        A.checkNotNullParameter(pollItemListener0, "$itemListener");
        pollItemListener0.clickEndDate();
    }

    public void bind(PollFooterItem pollFooterItem0) {
        A.checkNotNullParameter(pollFooterItem0, "item");
        this.pickCountText.setText(String.valueOf(pollFooterItem0.getPickCount()));
        this.pickCountButtonDimmed(pollFooterItem0.getPickCount(), pollFooterItem0.getPickCountMax());
        String s = pollFooterItem0.getStartDate();
        if(s != null) {
            this.startDate.setText(s);
        }
        String s1 = pollFooterItem0.getEndDate();
        if(s1 != null) {
            this.endDate.setText(s1);
        }
        String s2 = this.startDate.getContext().getString(string.cd_poll_edit_start_date);
        A.checkNotNullExpressionValue(s2, "getString(...)");
        ContentDescriptionKt.setContentDescriptionWith(this.startDate, s2, new Object[]{pollFooterItem0.getStartDate()});
        String s3 = this.startDate.getContext().getString(string.cd_poll_edit_end_date);
        A.checkNotNullExpressionValue(s3, "getString(...)");
        ContentDescriptionKt.setContentDescriptionWith(this.endDate, s3, new Object[]{pollFooterItem0.getEndDate()});
        String s4 = this.titlePickCount.getContext().getString(string.cd_poll_max_select);
        A.checkNotNullExpressionValue(s4, "getString(...)");
        ContentDescriptionKt.setContentDescriptionWith(this.titlePickCount, s4, new Object[]{pollFooterItem0.getPickCount()});
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.creator.PollViewHolder
    public void bind(Object object0) {
        this.bind(((PollFooterItem)object0));
    }

    private final void pickCountButtonDimmed(int v, int v1) {
        boolean z = false;
        this.pickCountDown.setEnabled(v != 1);
        float f = 1.0f;
        this.pickCountDown.setAlpha((v == 1 ? 0.4f : 1.0f));
        View view0 = this.pickCountUp;
        if(v != v1) {
            z = true;
        }
        view0.setEnabled(z);
        View view1 = this.pickCountUp;
        if(v == v1) {
            f = 0.4f;
        }
        view1.setAlpha(f);
    }
}

