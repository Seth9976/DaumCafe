package d0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class q extends MetricAffectingSpan {
    public static final int $stable = 8;
    public final Typeface b;

    public q(Typeface typeface0) {
        super();
        this.b = typeface0;
    }

    public final Typeface getTypeface() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.setTypeface(this.b);
    }

    @Override  // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint0) {
        textPaint0.setTypeface(this.b);
    }
}

