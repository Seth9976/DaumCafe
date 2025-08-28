package d0;

import android.graphics.Paint.FontMetricsInt;
import android.text.style.LineHeightSpan;

public final class i implements LineHeightSpan {
    public static final int $stable = 8;
    public final float a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final float f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public i(float f, int v, int v1, boolean z, boolean z1, float f1) {
        super();
        this.a = f;
        this.b = v;
        this.c = v1;
        this.d = z;
        this.e = z1;
        this.f = f1;
        this.g = 0x80000000;
        this.h = 0x80000000;
        this.i = 0x80000000;
        this.j = 0x80000000;
        if((0.0f > f1 || f1 > 1.0f) && f1 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override  // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence0, int v, int v1, int v2, int v3, Paint.FontMetricsInt paint$FontMetricsInt0) {
        boolean z = false;
        if(j.lineHeight(paint$FontMetricsInt0) <= 0) {
            return;
        }
        boolean z1 = v == this.b;
        if(v1 == this.c) {
            z = true;
        }
        boolean z2 = this.e;
        boolean z3 = this.d;
        if(z1 && z && z3 && z2) {
            return;
        }
        if(this.g == 0x80000000) {
            int v4 = (int)(((float)Math.ceil(this.a)));
            int v5 = v4 - j.lineHeight(paint$FontMetricsInt0);
            float f = this.f == -1.0f ? Math.abs(paint$FontMetricsInt0.ascent) / ((float)j.lineHeight(paint$FontMetricsInt0)) : this.f;
            int v6 = paint$FontMetricsInt0.descent;
            int v7 = ((int)(((float)(v5 > 0 ? Math.ceil((1.0f - f) * ((float)v5)) : Math.ceil(((float)v5) * f))))) + v6;
            this.i = v7;
            int v8 = v7 - v4;
            this.h = v8;
            if(z3) {
                v8 = paint$FontMetricsInt0.ascent;
            }
            this.g = v8;
            if(z2) {
                v7 = v6;
            }
            this.j = v7;
            this.k = paint$FontMetricsInt0.ascent - v8;
            this.l = v7 - v6;
        }
        paint$FontMetricsInt0.ascent = z1 ? this.g : this.h;
        paint$FontMetricsInt0.descent = z ? this.j : this.i;
    }

    public final i copy$ui_text_release(int v, int v1, boolean z) {
        return new i(this.a, v, v1, z, this.e, this.f);
    }

    public static i copy$ui_text_release$default(i i0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 4) != 0) {
            z = i0.d;
        }
        return i0.copy$ui_text_release(v, v1, z);
    }

    public final int getFirstAscentDiff() {
        return this.k;
    }

    public final int getLastDescentDiff() {
        return this.l;
    }

    public final float getLineHeight() {
        return this.a;
    }

    public final boolean getTrimLastLineBottom() {
        return this.e;
    }
}

