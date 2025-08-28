package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.pluginspec.contentsearch.webview.ContentSearchWebView;

public abstract class KeActivityContentSearchBinding extends W {
    public final ContentSearchWebView keContentSearchWebView;
    public final View keContentSearchWebViewLoadingView;
    public final FrameLayout keContentSearchWebViewWrapper;

    public KeActivityContentSearchBinding(Object object0, View view0, int v, ContentSearchWebView contentSearchWebView0, View view1, FrameLayout frameLayout0) {
        super(object0, view0, v);
        this.keContentSearchWebView = contentSearchWebView0;
        this.keContentSearchWebViewLoadingView = view1;
        this.keContentSearchWebViewWrapper = frameLayout0;
    }

    public static KeActivityContentSearchBinding bind(View view0) {
        return KeActivityContentSearchBinding.bind(view0, null);
    }

    @Deprecated
    public static KeActivityContentSearchBinding bind(View view0, Object object0) {
        return (KeActivityContentSearchBinding)W.bind(object0, view0, layout.ke_activity_content_search);
    }

    public static KeActivityContentSearchBinding inflate(LayoutInflater layoutInflater0) {
        return KeActivityContentSearchBinding.inflate(layoutInflater0, null);
    }

    public static KeActivityContentSearchBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeActivityContentSearchBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeActivityContentSearchBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeActivityContentSearchBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_content_search, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeActivityContentSearchBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeActivityContentSearchBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_content_search, null, false, object0);
    }
}

