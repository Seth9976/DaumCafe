package com.kakao.keditor.plugin.pluginspec.contentsearch.webview;

import android.webkit.JavascriptInterface;
import com.google.gson.d;
import com.google.gson.e;
import com.kakao.keditor.delegate.JsonConverterKt;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0011"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface;", "", "<init>", "()V", "", "messageJson", "Lkotlin/L;", "postMessage", "(Ljava/lang/String;)V", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;", "onActionListener", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;", "getOnActionListener", "()Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;", "setOnActionListener", "(Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;)V", "OnActionListener", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchWebViewJavascriptInterface {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;", "", "Lkotlin/L;", "close", "()V", "", "cdmItemJson", "onInsertContent", "(Ljava/lang/String;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public interface OnActionListener {
        void close();

        void onInsertContent(String arg1);
    }

    private OnActionListener onActionListener;

    public ContentSearchWebViewJavascriptInterface() {
        super();
    }

    public final OnActionListener getOnActionListener() {
        return this.onActionListener;
    }

    @JavascriptInterface
    public final void postMessage(String s) {
        String s2;
        Object object0;
        A.checkNotNullParameter(s, "messageJson");
        Class class0 = JsonConverterKt.jsonConverterClass();
        Class class1 = h0.class;
        boolean z = A.areEqual(class0, class1);
        Class class2 = d.class;
        Class class3 = ContentSearchWebViewMessage.class;
        if(z) {
            object0 = new e0().add(new f7.d()).build().adapter(class3).fromJson(s);
        }
        else if(A.areEqual(class0, class2)) {
            object0 = new e().create().fromJson(s, class3);
        }
        else {
            throw new MissingJsonConverterException();
        }
        Map map0 = null;
        String s1 = ((ContentSearchWebViewMessage)object0) == null ? null : ((ContentSearchWebViewMessage)object0).getType();
        if(A.areEqual(s1, "close")) {
            OnActionListener contentSearchWebViewJavascriptInterface$OnActionListener0 = this.onActionListener;
            if(contentSearchWebViewJavascriptInterface$OnActionListener0 != null) {
                contentSearchWebViewJavascriptInterface$OnActionListener0.close();
            }
        }
        else if(A.areEqual(s1, "insertContent")) {
            Object object1 = ((ContentSearchWebViewMessage)object0).getPayload();
            if(object1 instanceof Map) {
                map0 = (Map)object1;
            }
            Class class4 = JsonConverterKt.jsonConverterClass();
            if(A.areEqual(class4, class2)) {
                s2 = new e().create().toJson(map0);
            }
            else {
                if(!A.areEqual(class4, class1)) {
                    throw new MissingJsonConverterException();
                }
                s2 = new e0().add(new f7.d()).build().adapter(Map.class).toJson(map0);
            }
            A.checkNotNull(s2);
            OnActionListener contentSearchWebViewJavascriptInterface$OnActionListener1 = this.onActionListener;
            if(contentSearchWebViewJavascriptInterface$OnActionListener1 != null) {
                contentSearchWebViewJavascriptInterface$OnActionListener1.onInsertContent(s2);
            }
        }
        else {
            OnActionListener contentSearchWebViewJavascriptInterface$OnActionListener2 = this.onActionListener;
            if(contentSearchWebViewJavascriptInterface$OnActionListener2 != null) {
                contentSearchWebViewJavascriptInterface$OnActionListener2.close();
            }
        }
    }

    public final void setOnActionListener(OnActionListener contentSearchWebViewJavascriptInterface$OnActionListener0) {
        this.onActionListener = contentSearchWebViewJavascriptInterface$OnActionListener0;
    }
}

