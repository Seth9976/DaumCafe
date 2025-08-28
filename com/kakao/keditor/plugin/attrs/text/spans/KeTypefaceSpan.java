package com.kakao.keditor.plugin.attrs.text.spans;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\f2\u0006\u0010\u0010\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/text/spans/KeTypefaceSpan;", "Landroid/text/style/TypefaceSpan;", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeAttributeSpan;", "", "family", "Landroid/graphics/Typeface;", "type", "<init>", "(Ljava/lang/String;Landroid/graphics/Typeface;)V", "Landroid/graphics/Paint;", "paint", "tf", "Lkotlin/L;", "applyCustomTypeFace", "(Landroid/graphics/Paint;Landroid/graphics/Typeface;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "updateMeasureState", "Landroid/graphics/Typeface;", "getType", "()Landroid/graphics/Typeface;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeTypefaceSpan extends TypefaceSpan implements KeAttributeSpan {
    private final Typeface type;

    public KeTypefaceSpan(String s, Typeface typeface0) {
        A.checkNotNullParameter(typeface0, "type");
        super(s);
        this.type = typeface0;
    }

    private final void applyCustomTypeFace(Paint paint0, Typeface typeface0) {
        Typeface typeface1 = paint0.getTypeface();
        int v = (typeface1 == null ? 0 : typeface1.getStyle()) & ~typeface0.getStyle();
        if((v & 1) != 0) {
            paint0.setFakeBoldText(true);
        }
        if((v & 2) != 0) {
            paint0.setTextSkewX(-0.25f);
        }
        paint0.setTypeface(typeface0);
    }

    public final Typeface getType() {
        return this.type;
    }

    @Override  // android.text.style.TypefaceSpan
    public void updateDrawState(TextPaint textPaint0) {
        A.checkNotNullParameter(textPaint0, "ds");
        this.applyCustomTypeFace(textPaint0, this.type);
    }

    @Override  // android.text.style.TypefaceSpan
    public void updateMeasureState(TextPaint textPaint0) {
        A.checkNotNullParameter(textPaint0, "paint");
        this.applyCustomTypeFace(textPaint0, this.type);
    }
}

