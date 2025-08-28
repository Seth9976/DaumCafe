package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.widget.CompoundButton;

public abstract class f {
    public static ColorStateList a(CompoundButton compoundButton0) {
        return compoundButton0.getButtonTintList();
    }

    public static PorterDuff.Mode b(CompoundButton compoundButton0) {
        return compoundButton0.getButtonTintMode();
    }

    public static void c(CompoundButton compoundButton0, ColorStateList colorStateList0) {
        compoundButton0.setButtonTintList(colorStateList0);
    }

    public static void d(CompoundButton compoundButton0, PorterDuff.Mode porterDuff$Mode0) {
        compoundButton0.setButtonTintMode(porterDuff$Mode0);
    }
}

