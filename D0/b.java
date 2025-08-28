package d0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class b extends MetricAffectingSpan {
    public static final int $stable;
    public final String b;

    public b(String s) {
        super();
        this.b = s;
    }

    public final String getFontFeatureSettings() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.setFontFeatureSettings(this.b);
    }

    @Override  // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint0) {
        textPaint0.setFontFeatureSettings(this.b);
    }
}

