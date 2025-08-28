package c4;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan.Standard;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.Map;

public abstract class f {
    public static void applyStylesToSpan(SpannableStringBuilder spannableStringBuilder0, int v, int v1, g g0) {
        if(g0.getStyle() != -1) {
            spannableStringBuilder0.setSpan(new StyleSpan(g0.getStyle()), v, v1, 33);
        }
        if(g0.isLinethrough()) {
            spannableStringBuilder0.setSpan(new StrikethroughSpan(), v, v1, 33);
        }
        if(g0.isUnderline()) {
            spannableStringBuilder0.setSpan(new UnderlineSpan(), v, v1, 33);
        }
        if(g0.hasFontColor()) {
            spannableStringBuilder0.setSpan(new ForegroundColorSpan(g0.getFontColor()), v, v1, 33);
        }
        if(g0.hasBackgroundColor()) {
            spannableStringBuilder0.setSpan(new BackgroundColorSpan(g0.getBackgroundColor()), v, v1, 33);
        }
        if(g0.getFontFamily() != null) {
            spannableStringBuilder0.setSpan(new TypefaceSpan(g0.getFontFamily()), v, v1, 33);
        }
        if(g0.getTextAlign() != null) {
            spannableStringBuilder0.setSpan(new AlignmentSpan.Standard(g0.getTextAlign()), v, v1, 33);
        }
        switch(g0.getFontSizeUnit()) {
            case 1: {
                spannableStringBuilder0.setSpan(new AbsoluteSizeSpan(((int)g0.getFontSize()), true), v, v1, 33);
                return;
            }
            case 2: {
                spannableStringBuilder0.setSpan(new RelativeSizeSpan(g0.getFontSize()), v, v1, 33);
                return;
            }
            case 3: {
                spannableStringBuilder0.setSpan(new RelativeSizeSpan(g0.getFontSize() / 100.0f), v, v1, 33);
            }
        }
    }

    public static g resolveStyle(g g0, String[] arr_s, Map map0) {
        int v = 0;
        if(g0 == null && arr_s == null) {
            return null;
        }
        if(g0 == null && arr_s.length == 1) {
            return (g)map0.get(arr_s[0]);
        }
        if(g0 == null && arr_s.length > 1) {
            g g1 = new g();
            while(v < arr_s.length) {
                g1.chain(((g)map0.get(arr_s[v])));
                ++v;
            }
            return g1;
        }
        if(g0 != null && arr_s != null && arr_s.length == 1) {
            return g0.chain(((g)map0.get(arr_s[0])));
        }
        if(g0 != null && arr_s != null && arr_s.length > 1) {
            while(v < arr_s.length) {
                g0.chain(((g)map0.get(arr_s[v])));
                ++v;
            }
        }
        return g0;
    }
}

