package net.daum.android.cafe.widget;

import android.text.TextPaint;
import android.text.style.URLSpan;

public class UrlSpanRemoveLink extends URLSpan {
    public final int b;

    public UrlSpanRemoveLink(String s, int v) {
        super(s);
        this.b = v;
    }

    @Override  // android.text.style.ClickableSpan
    public void updateDrawState(TextPaint textPaint0) {
        super.updateDrawState(textPaint0);
        textPaint0.setUnderlineText(false);
        textPaint0.setColor(this.b);
    }
}

