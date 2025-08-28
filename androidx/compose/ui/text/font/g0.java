package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;

public abstract class g0 {
    public static final e0 PlatformTypefaces() {
        return new f0();
    }

    public static final String getWeightSuffixForFallbackFamilyName(String s, T t0) {
        int v = t0.getWeight();
        if(v / 100 >= 0 && v / 100 < 2) {
            return s + "-thin";
        }
        if(2 <= v / 100 && v / 100 < 4) {
            return s + "-light";
        }
        switch(v / 100) {
            case 4: {
                return s;
            }
            case 5: {
                return s + "-medium";
            }
            default: {
                return 6 <= v / 100 && v / 100 < 8 || 8 > v / 100 || v / 100 >= 11 ? s : s + "-black";
            }
        }
    }

    public static final Typeface setFontVariationSettings(Typeface typeface0, P p0, Context context0) {
        return k0.INSTANCE.setFontVariationSettings(typeface0, p0, context0);
    }
}

