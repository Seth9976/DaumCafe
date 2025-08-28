package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

public abstract class h {
    public static Drawable getButtonDrawable(CompoundButton compoundButton0) {
        return g.a(compoundButton0);
    }

    public static ColorStateList getButtonTintList(CompoundButton compoundButton0) {
        return f.a(compoundButton0);
    }

    public static PorterDuff.Mode getButtonTintMode(CompoundButton compoundButton0) {
        return f.b(compoundButton0);
    }

    public static void setButtonTintList(CompoundButton compoundButton0, ColorStateList colorStateList0) {
        f.c(compoundButton0, colorStateList0);
    }

    public static void setButtonTintMode(CompoundButton compoundButton0, PorterDuff.Mode porterDuff$Mode0) {
        f.d(compoundButton0, porterDuff$Mode0);
    }
}

