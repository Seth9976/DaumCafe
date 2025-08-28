package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.CodeBlockViewModel;
import com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.CodeEditScrollView;

public abstract class KeActivityCodeBlockEditorBinding extends W {
    public final ImageView keClose;
    public final CodeEditScrollView keCodeBlockCode;
    public final LinearLayout keCodeBlockEditorToolbar;
    public final LinearLayout keCodeBlockEditorTop;
    public final TextView keOkButton;
    protected EventFlow mFlow;
    protected boolean mIsAttachable;
    protected boolean mIsOverlayOpen;
    protected String mLanguage;
    protected CodeBlockViewModel mVm;
    public final FrameLayout overlay;

    public KeActivityCodeBlockEditorBinding(Object object0, View view0, int v, ImageView imageView0, CodeEditScrollView codeEditScrollView0, LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView0, FrameLayout frameLayout0) {
        super(object0, view0, v);
        this.keClose = imageView0;
        this.keCodeBlockCode = codeEditScrollView0;
        this.keCodeBlockEditorToolbar = linearLayout0;
        this.keCodeBlockEditorTop = linearLayout1;
        this.keOkButton = textView0;
        this.overlay = frameLayout0;
    }

    public static KeActivityCodeBlockEditorBinding bind(View view0) {
        return KeActivityCodeBlockEditorBinding.bind(view0, null);
    }

    @Deprecated
    public static KeActivityCodeBlockEditorBinding bind(View view0, Object object0) {
        return (KeActivityCodeBlockEditorBinding)W.bind(object0, view0, layout.ke_activity_code_block_editor);
    }

    public EventFlow getFlow() {
        return this.mFlow;
    }

    public boolean getIsAttachable() {
        return this.mIsAttachable;
    }

    public boolean getIsOverlayOpen() {
        return this.mIsOverlayOpen;
    }

    public String getLanguage() {
        return this.mLanguage;
    }

    public CodeBlockViewModel getVm() {
        return this.mVm;
    }

    public static KeActivityCodeBlockEditorBinding inflate(LayoutInflater layoutInflater0) {
        return KeActivityCodeBlockEditorBinding.inflate(layoutInflater0, null);
    }

    public static KeActivityCodeBlockEditorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeActivityCodeBlockEditorBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeActivityCodeBlockEditorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeActivityCodeBlockEditorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_code_block_editor, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeActivityCodeBlockEditorBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeActivityCodeBlockEditorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_code_block_editor, null, false, object0);
    }

    public abstract void setFlow(EventFlow arg1);

    public abstract void setIsAttachable(boolean arg1);

    public abstract void setIsOverlayOpen(boolean arg1);

    public abstract void setLanguage(String arg1);

    public abstract void setVm(CodeBlockViewModel arg1);
}

