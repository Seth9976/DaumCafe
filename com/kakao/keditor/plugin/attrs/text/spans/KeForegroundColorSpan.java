package com.kakao.keditor.plugin.attrs.text.spans;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import androidx.compose.animation.j0;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/spans/KeForegroundColorSpan;", "Landroid/text/style/ForegroundColorSpan;", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeAttributeSpan;", "Landroid/content/Context;", "context", "", "color", "<init>", "(Landroid/content/Context;I)V", "Landroid/text/TextPaint;", "textPaint", "Lkotlin/L;", "updateDrawState", "(Landroid/text/TextPaint;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeForegroundColorSpan extends ForegroundColorSpan implements KeAttributeSpan {
    private final Context context;

    public KeForegroundColorSpan(Context context0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(v);
        this.context = context0;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override  // android.text.style.ForegroundColorSpan
    public void updateDrawState(TextPaint textPaint0) {
        A.checkNotNullParameter(textPaint0, "textPaint");
        String s = j0.n(1, "#%06X", "format(...)", new Object[]{((int)(0xFFFFFF & this.getForegroundColor()))});
        ColorType colorType0 = ColorType.Companion.getTypeByString(s);
        if(colorType0 != null) {
            textPaint0.setColor(h.getColor(this.context, colorType0.getColorRes()));
            return;
        }
        textPaint0.setColor(this.getForegroundColor());
    }
}

