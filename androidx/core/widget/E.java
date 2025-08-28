package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

public abstract class e {
    public static Drawable getCheckMarkDrawable(CheckedTextView checkedTextView0) {
        return checkedTextView0.getCheckMarkDrawable();
    }

    public static ColorStateList getCheckMarkTintList(CheckedTextView checkedTextView0) {
        return checkedTextView0.getCheckMarkTintList();
    }

    public static PorterDuff.Mode getCheckMarkTintMode(CheckedTextView checkedTextView0) {
        return checkedTextView0.getCheckMarkTintMode();
    }

    public static void setCheckMarkTintList(CheckedTextView checkedTextView0, ColorStateList colorStateList0) {
        checkedTextView0.setCheckMarkTintList(colorStateList0);
    }

    public static void setCheckMarkTintMode(CheckedTextView checkedTextView0, PorterDuff.Mode porterDuff$Mode0) {
        checkedTextView0.setCheckMarkTintMode(porterDuff$Mode0);
    }
}

