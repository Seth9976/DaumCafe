package xd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import java.lang.ref.WeakReference;

public final class d extends ImageSpan {
    public WeakReference b;

    public d(Context context0, int v) {
        super(context0, v);
    }

    @Override  // android.text.style.DynamicDrawableSpan
    public void draw(Canvas canvas0, CharSequence charSequence0, int v, int v1, float f, int v2, int v3, int v4, Paint paint0) {
        Drawable drawable0 = this.b == null ? null : ((Drawable)this.b.get());
        if(drawable0 == null) {
            drawable0 = this.getDrawable();
            this.b = new WeakReference(drawable0);
        }
        canvas0.save();
        Paint.FontMetricsInt paint$FontMetricsInt0 = paint0.getFontMetricsInt();
        canvas0.translate(f, ((float)(v3 + paint$FontMetricsInt0.descent - (paint$FontMetricsInt0.descent - paint$FontMetricsInt0.ascent) / 2 - (drawable0.getBounds().bottom - drawable0.getBounds().top) / 2)));
        drawable0.draw(canvas0);
        canvas0.restore();
    }

    @Override  // android.text.style.DynamicDrawableSpan
    public int getSize(Paint paint0, CharSequence charSequence0, int v, int v1, Paint.FontMetricsInt paint$FontMetricsInt0) {
        Drawable drawable0 = this.b == null ? null : ((Drawable)this.b.get());
        if(drawable0 == null) {
            drawable0 = this.getDrawable();
            this.b = new WeakReference(drawable0);
        }
        Rect rect0 = drawable0.getBounds();
        if(paint$FontMetricsInt0 != null) {
            Paint.FontMetricsInt paint$FontMetricsInt1 = paint0.getFontMetricsInt();
            int v2 = (paint$FontMetricsInt1.descent - paint$FontMetricsInt1.ascent) / 2 + paint$FontMetricsInt1.ascent;
            int v3 = (rect0.bottom - rect0.top) / 2;
            int v4 = v2 - v3;
            paint$FontMetricsInt0.ascent = v4;
            paint$FontMetricsInt0.top = v4;
            int v5 = v2 + v3;
            paint$FontMetricsInt0.bottom = v5;
            paint$FontMetricsInt0.descent = v5;
        }
        return rect0.right;
    }
}

