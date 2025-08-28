package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.W;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;

public abstract class KeActivityPollCreatorBinding extends W {
    public final TextView attachPoll;
    public final ImageView close;
    protected PollItem mPollItem;
    public final TextView navigationTitle;
    public final RecyclerView pollItems;
    public final NestedScrollView scrollView;
    public final ImageView titleDelBtn;
    public final EditText titleInput;

    public KeActivityPollCreatorBinding(Object object0, View view0, int v, TextView textView0, ImageView imageView0, TextView textView1, RecyclerView recyclerView0, NestedScrollView nestedScrollView0, ImageView imageView1, EditText editText0) {
        super(object0, view0, v);
        this.attachPoll = textView0;
        this.close = imageView0;
        this.navigationTitle = textView1;
        this.pollItems = recyclerView0;
        this.scrollView = nestedScrollView0;
        this.titleDelBtn = imageView1;
        this.titleInput = editText0;
    }

    public static KeActivityPollCreatorBinding bind(View view0) {
        return KeActivityPollCreatorBinding.bind(view0, null);
    }

    @Deprecated
    public static KeActivityPollCreatorBinding bind(View view0, Object object0) {
        return (KeActivityPollCreatorBinding)W.bind(object0, view0, layout.ke_activity_poll_creator);
    }

    public PollItem getPollItem() {
        return this.mPollItem;
    }

    public static KeActivityPollCreatorBinding inflate(LayoutInflater layoutInflater0) {
        return KeActivityPollCreatorBinding.inflate(layoutInflater0, null);
    }

    public static KeActivityPollCreatorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeActivityPollCreatorBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeActivityPollCreatorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeActivityPollCreatorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_poll_creator, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeActivityPollCreatorBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeActivityPollCreatorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_poll_creator, null, false, object0);
    }

    public abstract void setPollItem(PollItem arg1);
}

