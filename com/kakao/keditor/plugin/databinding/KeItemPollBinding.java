package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;

public abstract class KeItemPollBinding extends W {
    public final View kePluginPollBorder;
    public final TextView kePluginPollDateRange;
    public final ImageView kePluginPollIcon;
    public final LinearLayout kePluginPollItemOptionSelect;
    public final LinearLayout kePluginPollSummary;
    public final TextView kePluginPollTitle;
    public final TextView kePluginPollType;
    protected boolean mHasFocus;
    protected PollItem mPollItem;

    public KeItemPollBinding(Object object0, View view0, int v, View view1, TextView textView0, ImageView imageView0, LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView1, TextView textView2) {
        super(object0, view0, v);
        this.kePluginPollBorder = view1;
        this.kePluginPollDateRange = textView0;
        this.kePluginPollIcon = imageView0;
        this.kePluginPollItemOptionSelect = linearLayout0;
        this.kePluginPollSummary = linearLayout1;
        this.kePluginPollTitle = textView1;
        this.kePluginPollType = textView2;
    }

    public static KeItemPollBinding bind(View view0) {
        return KeItemPollBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemPollBinding bind(View view0, Object object0) {
        return (KeItemPollBinding)W.bind(object0, view0, layout.ke_item_poll);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public PollItem getPollItem() {
        return this.mPollItem;
    }

    public static KeItemPollBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemPollBinding.inflate(layoutInflater0, null);
    }

    public static KeItemPollBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemPollBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemPollBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemPollBinding)W.inflateInternal(layoutInflater0, layout.ke_item_poll, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemPollBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemPollBinding)W.inflateInternal(layoutInflater0, layout.ke_item_poll, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setPollItem(PollItem arg1);
}

