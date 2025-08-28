package net.daum.android.cafe.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import net.daum.android.cafe.a1;

public final class q {
    public q() {
        super();
    }

    public static SpannableStringBuilder get(Context context0, String s, int v, boolean z) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        int v1 = spannableStringBuilder0.length();
        spannableStringBuilder0.append(s);
        ForegroundColorSpan foregroundColorSpan0 = new ForegroundColorSpan(v);
        int v2 = s.length() + v1;
        spannableStringBuilder0.setSpan(foregroundColorSpan0, v1, v2, 33);
        if(z) {
            spannableStringBuilder0.setSpan(new TextAppearanceSpan(context0, a1.TextAppearanceBold), v1, v2, 33);
        }
        return spannableStringBuilder0;
    }

    public static SpannableStringBuilder get(CharSequence charSequence0, int v) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan0 = new ForegroundColorSpan(v);
        int v1 = spannableStringBuilder0.length();
        int v2 = charSequence0.length();
        spannableStringBuilder0.append(charSequence0);
        spannableStringBuilder0.setSpan(foregroundColorSpan0, v1, v2 + v1, 33);
        return spannableStringBuilder0;
    }

    public static SpannableStringBuilder get(String s, int v) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan0 = new ForegroundColorSpan(v);
        int v1 = spannableStringBuilder0.length();
        spannableStringBuilder0.append(s);
        spannableStringBuilder0.setSpan(foregroundColorSpan0, v1, s.length() + v1, 33);
        return spannableStringBuilder0;
    }

    public static SpannableStringBuilder get(String s, int v, int v1) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        int v2 = spannableStringBuilder0.length();
        ColorStateList colorStateList0 = new ColorStateList(new int[][]{new int[]{0x101009E}}, new int[]{v1});
        spannableStringBuilder0.append(s);
        spannableStringBuilder0.setSpan(new TextAppearanceSpan(null, 0, v, colorStateList0, null), v2, s.length() + v2, 33);
        return spannableStringBuilder0;
    }
}

