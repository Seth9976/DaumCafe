package com.kakao.keditor.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.R.layout;

public abstract class KeDialogAlertBinding extends W {
    public final TextView keDialogCancel;
    public final TextView keDialogConfirm;
    public final TextView keDialogContentTextView;
    public final FrameLayout keDialogOutsideClickArea;
    public final TextView keDialogTitleTextView;
    public final LinearLayout keEditLinkTitleLayout;
    protected boolean mIsCancelable;
    protected boolean mIsTitleOnly;

    public KeDialogAlertBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, TextView textView2, FrameLayout frameLayout0, TextView textView3, LinearLayout linearLayout0) {
        super(object0, view0, v);
        this.keDialogCancel = textView0;
        this.keDialogConfirm = textView1;
        this.keDialogContentTextView = textView2;
        this.keDialogOutsideClickArea = frameLayout0;
        this.keDialogTitleTextView = textView3;
        this.keEditLinkTitleLayout = linearLayout0;
    }

    public static KeDialogAlertBinding bind(View view0) {
        return KeDialogAlertBinding.bind(view0, null);
    }

    @Deprecated
    public static KeDialogAlertBinding bind(View view0, Object object0) {
        return (KeDialogAlertBinding)W.bind(object0, view0, layout.ke_dialog_alert);
    }

    public boolean getIsCancelable() {
        return this.mIsCancelable;
    }

    public boolean getIsTitleOnly() {
        return this.mIsTitleOnly;
    }

    public static KeDialogAlertBinding inflate(LayoutInflater layoutInflater0) {
        return KeDialogAlertBinding.inflate(layoutInflater0, null);
    }

    public static KeDialogAlertBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeDialogAlertBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeDialogAlertBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeDialogAlertBinding)W.inflateInternal(layoutInflater0, layout.ke_dialog_alert, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeDialogAlertBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeDialogAlertBinding)W.inflateInternal(layoutInflater0, layout.ke_dialog_alert, null, false, object0);
    }

    public abstract void setIsCancelable(boolean arg1);

    public abstract void setIsTitleOnly(boolean arg1);
}

