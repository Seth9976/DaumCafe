package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.widget.ImageView;

public abstract class n {
    public static ColorStateList getImageTintList(ImageView imageView0) {
        return m.a(imageView0);
    }

    public static PorterDuff.Mode getImageTintMode(ImageView imageView0) {
        return m.b(imageView0);
    }

    public static void setImageTintList(ImageView imageView0, ColorStateList colorStateList0) {
        m.c(imageView0, colorStateList0);
    }

    public static void setImageTintMode(ImageView imageView0, PorterDuff.Mode porterDuff$Mode0) {
        m.d(imageView0, porterDuff$Mode0);
    }
}

