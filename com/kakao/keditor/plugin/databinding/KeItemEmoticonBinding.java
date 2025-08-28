package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.emoticon.EmoticonItem;
import com.kakao.kemoticon.EmoticonView;

public abstract class KeItemEmoticonBinding extends W {
    public final EmoticonView keItemEmoticon;
    public final View keItemEmoticonBorder;
    protected boolean mHasFocus;
    protected EmoticonItem mItem;

    public KeItemEmoticonBinding(Object object0, View view0, int v, EmoticonView emoticonView0, View view1) {
        super(object0, view0, v);
        this.keItemEmoticon = emoticonView0;
        this.keItemEmoticonBorder = view1;
    }

    public static KeItemEmoticonBinding bind(View view0) {
        return KeItemEmoticonBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemEmoticonBinding bind(View view0, Object object0) {
        return (KeItemEmoticonBinding)W.bind(object0, view0, layout.ke_item_emoticon);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public EmoticonItem getItem() {
        return this.mItem;
    }

    public static KeItemEmoticonBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemEmoticonBinding.inflate(layoutInflater0, null);
    }

    public static KeItemEmoticonBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemEmoticonBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemEmoticonBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemEmoticonBinding)W.inflateInternal(layoutInflater0, layout.ke_item_emoticon, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemEmoticonBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemEmoticonBinding)W.inflateInternal(layoutInflater0, layout.ke_item_emoticon, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setItem(EmoticonItem arg1);
}

