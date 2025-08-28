package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.pluginspec.html.editor.HtmlViewModel;
import com.kakao.keditor.plugin.pluginspec.html.editor.view.HtmlEditScrollView;

public abstract class KeActivityHtmlEditorBinding extends W {
    public final ImageView keClose;
    public final LinearLayout keCodeBlockEditorTop;
    public final HtmlEditScrollView keHtmlCode;
    public final TextView keOkButton;
    protected EventFlow mFlow;
    protected boolean mIsAttachable;
    protected boolean mIsOverlayOpen;
    protected HtmlViewModel mVm;

    public KeActivityHtmlEditorBinding(Object object0, View view0, int v, ImageView imageView0, LinearLayout linearLayout0, HtmlEditScrollView htmlEditScrollView0, TextView textView0) {
        super(object0, view0, v);
        this.keClose = imageView0;
        this.keCodeBlockEditorTop = linearLayout0;
        this.keHtmlCode = htmlEditScrollView0;
        this.keOkButton = textView0;
    }

    public static KeActivityHtmlEditorBinding bind(View view0) {
        return KeActivityHtmlEditorBinding.bind(view0, null);
    }

    @Deprecated
    public static KeActivityHtmlEditorBinding bind(View view0, Object object0) {
        return (KeActivityHtmlEditorBinding)W.bind(object0, view0, layout.ke_activity_html_editor);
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

    public HtmlViewModel getVm() {
        return this.mVm;
    }

    public static KeActivityHtmlEditorBinding inflate(LayoutInflater layoutInflater0) {
        return KeActivityHtmlEditorBinding.inflate(layoutInflater0, null);
    }

    public static KeActivityHtmlEditorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeActivityHtmlEditorBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeActivityHtmlEditorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeActivityHtmlEditorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_html_editor, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeActivityHtmlEditorBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeActivityHtmlEditorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_html_editor, null, false, object0);
    }

    public abstract void setFlow(EventFlow arg1);

    public abstract void setIsAttachable(boolean arg1);

    public abstract void setIsOverlayOpen(boolean arg1);

    public abstract void setVm(HtmlViewModel arg1);
}

