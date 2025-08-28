package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;

public abstract class KeItemPollSubBinding extends W {
    public final ImageView kePluginPollItemImage;
    public final TextView kePluginPollItemText;
    protected PollSubItem mPollSubItem;

    public KeItemPollSubBinding(Object object0, View view0, int v, ImageView imageView0, TextView textView0) {
        super(object0, view0, v);
        this.kePluginPollItemImage = imageView0;
        this.kePluginPollItemText = textView0;
    }

    public static KeItemPollSubBinding bind(View view0) {
        return KeItemPollSubBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemPollSubBinding bind(View view0, Object object0) {
        return (KeItemPollSubBinding)W.bind(object0, view0, layout.ke_item_poll_sub);
    }

    public PollSubItem getPollSubItem() {
        return this.mPollSubItem;
    }

    public static KeItemPollSubBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemPollSubBinding.inflate(layoutInflater0, null);
    }

    public static KeItemPollSubBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemPollSubBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemPollSubBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemPollSubBinding)W.inflateInternal(layoutInflater0, layout.ke_item_poll_sub, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemPollSubBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemPollSubBinding)W.inflateInternal(layoutInflater0, layout.ke_item_poll_sub, null, false, object0);
    }

    public abstract void setPollSubItem(PollSubItem arg1);
}

