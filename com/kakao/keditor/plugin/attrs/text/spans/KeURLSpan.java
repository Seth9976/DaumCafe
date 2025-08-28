package com.kakao.keditor.plugin.attrs.text.spans;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000ER\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000F\u001A\u0004\b\u0006\u0010\u0010R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001A\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/spans/KeURLSpan;", "Landroid/text/style/CharacterStyle;", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeAttributeSpan;", "", "url", "", "isLinkNewWindow", "linkTitle", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Landroid/text/TextPaint;", "tp", "Lkotlin/L;", "updateDrawState", "(Landroid/text/TextPaint;)V", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getLinkTitle", "()Ljava/lang/String;", "getUrl", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeURLSpan extends CharacterStyle implements KeAttributeSpan {
    private final Boolean isLinkNewWindow;
    private final String linkTitle;
    private final String url;

    public KeURLSpan(String s, Boolean boolean0, String s1) {
        super();
        this.isLinkNewWindow = boolean0;
        this.linkTitle = s1;
        if(s == null) {
            s = "";
        }
        this.url = s;
    }

    public KeURLSpan(String s, Boolean boolean0, String s1, int v, s s2) {
        if((v & 2) != 0) {
            boolean0 = Boolean.TRUE;
        }
        if((v & 4) != 0) {
            s1 = null;
        }
        this(s, boolean0, s1);
    }

    public final String getLinkTitle() {
        return this.linkTitle;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean isLinkNewWindow() {
        return this.isLinkNewWindow;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        A.checkNotNullParameter(textPaint0, "tp");
        textPaint0.setColor(textPaint0.linkColor);
        textPaint0.setUnderlineText(true);
    }
}

