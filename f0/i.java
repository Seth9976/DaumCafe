package F0;

import android.os.Build.VERSION;
import android.text.PrecomputedText.Params;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.util.f;

public final class i {
    public final TextPaint a;
    public final TextDirectionHeuristic b;
    public final int c;
    public final int d;
    public final PrecomputedText.Params e;

    public i(PrecomputedText.Params precomputedText$Params0) {
        super();
        this.a = precomputedText$Params0.getTextPaint();
        this.b = precomputedText$Params0.getTextDirection();
        this.c = precomputedText$Params0.getBreakStrategy();
        this.d = precomputedText$Params0.getHyphenationFrequency();
        if(Build.VERSION.SDK_INT < 29) {
            precomputedText$Params0 = null;
        }
        this.e = precomputedText$Params0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(!this.equalsWithoutTextDirection(((i)object0))) {
            return false;
        }
        TextDirectionHeuristic textDirectionHeuristic0 = ((i)object0).getTextDirection();
        return this.b == textDirectionHeuristic0;
    }

    public boolean equalsWithoutTextDirection(i i0) {
        if(this.c != i0.getBreakStrategy()) {
            return false;
        }
        if(this.d != i0.getHyphenationFrequency()) {
            return false;
        }
        TextPaint textPaint0 = this.a;
        if(textPaint0.getTextSize() != i0.getTextPaint().getTextSize()) {
            return false;
        }
        if(textPaint0.getTextScaleX() != i0.getTextPaint().getTextScaleX()) {
            return false;
        }
        if(textPaint0.getTextSkewX() != i0.getTextPaint().getTextSkewX()) {
            return false;
        }
        if(textPaint0.getLetterSpacing() != i0.getTextPaint().getLetterSpacing()) {
            return false;
        }
        if(!TextUtils.equals(textPaint0.getFontFeatureSettings(), i0.getTextPaint().getFontFeatureSettings())) {
            return false;
        }
        if(textPaint0.getFlags() != i0.getTextPaint().getFlags()) {
            return false;
        }
        if(!textPaint0.getTextLocales().equals(i0.getTextPaint().getTextLocales())) {
            return false;
        }
        return textPaint0.getTypeface() == null ? i0.getTextPaint().getTypeface() == null : textPaint0.getTypeface().equals(i0.getTextPaint().getTypeface());
    }

    public int getBreakStrategy() {
        return this.c;
    }

    public int getHyphenationFrequency() {
        return this.d;
    }

    public TextDirectionHeuristic getTextDirection() {
        return this.b;
    }

    public TextPaint getTextPaint() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return f.hash(new Object[]{this.a.getTextSize(), this.a.getTextScaleX(), this.a.getTextSkewX(), this.a.getLetterSpacing(), this.a.getFlags(), this.a.getTextLocales(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.b, this.c, this.d});
    }

    @Override
    public String toString() {
        return "{" + ("textSize=" + this.a.getTextSize()) + (", textScaleX=" + this.a.getTextScaleX()) + (", textSkewX=" + this.a.getTextSkewX()) + (", letterSpacing=" + this.a.getLetterSpacing()) + (", elegantTextHeight=" + this.a.isElegantTextHeight()) + (", textLocale=" + this.a.getTextLocales()) + (", typeface=" + this.a.getTypeface()) + (", variationSettings=" + this.a.getFontVariationSettings()) + (", textDir=" + this.b) + (", breakStrategy=" + this.c) + (", hyphenationFrequency=" + this.d) + "}";
    }
}

