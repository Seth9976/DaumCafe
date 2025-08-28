package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.file.FileItem;

public abstract class KeItemFileBinding extends W {
    public final TextView keItemFileName;
    public final TextView keItemFileSize;
    public final View keItemItemBorder;
    protected FileItem mFileItem;
    protected boolean mHasFocus;

    public KeItemFileBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, View view1) {
        super(object0, view0, v);
        this.keItemFileName = textView0;
        this.keItemFileSize = textView1;
        this.keItemItemBorder = view1;
    }

    public static KeItemFileBinding bind(View view0) {
        return KeItemFileBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemFileBinding bind(View view0, Object object0) {
        return (KeItemFileBinding)W.bind(object0, view0, layout.ke_item_file);
    }

    public FileItem getFileItem() {
        return this.mFileItem;
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public static KeItemFileBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemFileBinding.inflate(layoutInflater0, null);
    }

    public static KeItemFileBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemFileBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemFileBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemFileBinding)W.inflateInternal(layoutInflater0, layout.ke_item_file, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemFileBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemFileBinding)W.inflateInternal(layoutInflater0, layout.ke_item_file, null, false, object0);
    }

    public abstract void setFileItem(FileItem arg1);

    public abstract void setHasFocus(boolean arg1);
}

