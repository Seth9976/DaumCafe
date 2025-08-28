package b0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public abstract class t {
    public static final Rect getCharSequenceBounds(TextPaint textPaint0, CharSequence charSequence0, int v, int v1) {
        if(charSequence0 instanceof Spanned) {
            Class class0 = MetricAffectingSpan.class;
            if(u.hasSpan(((Spanned)charSequence0), class0, v, v1)) {
                Rect rect0 = new Rect();
                Rect rect1 = new Rect();
                TextPaint textPaint1 = new TextPaint();
                while(v < v1) {
                    int v2 = ((Spanned)charSequence0).nextSpanTransition(v, v1, class0);
                    MetricAffectingSpan[] arr_metricAffectingSpan = (MetricAffectingSpan[])((Spanned)charSequence0).getSpans(v, v2, class0);
                    textPaint1.set(textPaint0);
                    for(int v3 = 0; v3 < arr_metricAffectingSpan.length; ++v3) {
                        MetricAffectingSpan metricAffectingSpan0 = arr_metricAffectingSpan[v3];
                        if(((Spanned)charSequence0).getSpanStart(metricAffectingSpan0) != ((Spanned)charSequence0).getSpanEnd(metricAffectingSpan0)) {
                            metricAffectingSpan0.updateMeasureState(textPaint1);
                        }
                    }
                    if(Build.VERSION.SDK_INT >= 29) {
                        s.getTextBounds(textPaint1, charSequence0, v, v2, rect1);
                    }
                    else {
                        textPaint1.getTextBounds(charSequence0.toString(), v, v2, rect1);
                    }
                    int v4 = rect0.right;
                    rect0.right = rect1.width() + v4;
                    rect0.top = Math.min(rect0.top, rect1.top);
                    rect0.bottom = Math.max(rect0.bottom, rect1.bottom);
                    v = v2;
                }
                return rect0;
            }
        }
        return t.getStringBounds(textPaint0, charSequence0, v, v1);
    }

    public static final Rect getStringBounds(Paint paint0, CharSequence charSequence0, int v, int v1) {
        Rect rect0 = new Rect();
        if(Build.VERSION.SDK_INT >= 29) {
            s.getTextBounds(paint0, charSequence0, v, v1, rect0);
            return rect0;
        }
        paint0.getTextBounds(charSequence0.toString(), v, v1, rect0);
        return rect0;
    }
}

