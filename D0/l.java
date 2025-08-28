package d0;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.A;

public final class l extends ReplacementSpan {
    public static final int $stable = 0;
    public static final int ALIGN_ABOVE_BASELINE = 0;
    public static final int ALIGN_BOTTOM = 2;
    public static final int ALIGN_CENTER = 3;
    public static final int ALIGN_TEXT_BOTTOM = 5;
    public static final int ALIGN_TEXT_CENTER = 6;
    public static final int ALIGN_TEXT_TOP = 4;
    public static final int ALIGN_TOP = 1;
    public static final k Companion = null;
    public static final int UNIT_EM = 1;
    public static final int UNIT_SP = 0;
    public static final int UNIT_UNSPECIFIED = 2;
    public final float b;
    public final int c;
    public final float d;
    public final int e;
    public final float f;
    public final int g;
    public Paint.FontMetricsInt h;
    public int i;
    public int j;
    public boolean k;

    static {
        l.Companion = new k(null);
        l.$stable = 8;
    }

    public l(float f, int v, float f1, int v1, float f2, int v2) {
        super();
        this.b = f;
        this.c = v;
        this.d = f1;
        this.e = v1;
        this.f = f2;
        this.g = v2;
    }

    @Override  // android.text.style.ReplacementSpan
    public void draw(Canvas canvas0, CharSequence charSequence0, int v, int v1, float f, int v2, int v3, int v4, Paint paint0) {
    }

    public final Paint.FontMetricsInt getFontMetrics() {
        Paint.FontMetricsInt paint$FontMetricsInt0 = this.h;
        if(paint$FontMetricsInt0 != null) {
            return paint$FontMetricsInt0;
        }
        A.throwUninitializedPropertyAccessException("fontMetrics");
        return null;
    }

    public final int getHeightPx() {
        if(!this.k) {
            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
        }
        return this.j;
    }

    @Override  // android.text.style.ReplacementSpan
    @SuppressLint({"DocumentExceptions"})
    public int getSize(Paint paint0, CharSequence charSequence0, int v, int v1, Paint.FontMetricsInt paint$FontMetricsInt0) {
        int v2;
        float f3;
        this.k = true;
        float f = paint0.getTextSize();
        this.h = paint0.getFontMetricsInt();
        if(this.getFontMetrics().descent <= this.getFontMetrics().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        float f1 = this.f;
        float f2 = this.b;
        switch(this.c) {
            case 0: {
                f3 = f2 * f1;
                break;
            }
            case 1: {
                f3 = f2 * f;
                break;
            }
            default: {
                throw new IllegalArgumentException("Unsupported unit.");
            }
        }
        this.i = m.ceilToInt(f3);
        float f4 = this.d;
        switch(this.e) {
            case 0: {
                v2 = m.ceilToInt(f4 * f1);
                break;
            }
            case 1: {
                v2 = m.ceilToInt(f4 * f);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unsupported unit.");
            }
        }
        this.j = v2;
        if(paint$FontMetricsInt0 != null) {
            paint$FontMetricsInt0.ascent = this.getFontMetrics().ascent;
            paint$FontMetricsInt0.descent = this.getFontMetrics().descent;
            paint$FontMetricsInt0.leading = this.getFontMetrics().leading;
            switch(this.g) {
                case 0: {
                    if(paint$FontMetricsInt0.ascent > -this.getHeightPx()) {
                        paint$FontMetricsInt0.ascent = -this.getHeightPx();
                    }
                    break;
                }
                case 1: 
                case 4: {
                    int v3 = paint$FontMetricsInt0.ascent;
                    if(this.getHeightPx() + v3 > paint$FontMetricsInt0.descent) {
                        int v4 = paint$FontMetricsInt0.ascent;
                        paint$FontMetricsInt0.descent = this.getHeightPx() + v4;
                    }
                    break;
                }
                case 2: 
                case 5: {
                    if(paint$FontMetricsInt0.ascent > paint$FontMetricsInt0.descent - this.getHeightPx()) {
                        paint$FontMetricsInt0.ascent = paint$FontMetricsInt0.descent - this.getHeightPx();
                    }
                    break;
                }
                case 3: 
                case 6: {
                    if(paint$FontMetricsInt0.descent - paint$FontMetricsInt0.ascent < this.getHeightPx()) {
                        int v5 = paint$FontMetricsInt0.ascent - (this.getHeightPx() - (paint$FontMetricsInt0.descent - paint$FontMetricsInt0.ascent)) / 2;
                        paint$FontMetricsInt0.ascent = v5;
                        paint$FontMetricsInt0.descent = this.getHeightPx() + v5;
                    }
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown verticalAlign.");
                }
            }
            paint$FontMetricsInt0.top = Math.min(this.getFontMetrics().top, paint$FontMetricsInt0.ascent);
            paint$FontMetricsInt0.bottom = Math.max(this.getFontMetrics().bottom, paint$FontMetricsInt0.descent);
        }
        return this.getWidthPx();
    }

    public final int getVerticalAlign() {
        return this.g;
    }

    public final int getWidthPx() {
        if(!this.k) {
            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
        }
        return this.i;
    }
}

