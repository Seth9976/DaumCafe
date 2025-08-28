package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.widget.ImageView;

public abstract class m {
    public static ColorStateList a(ImageView imageView0) {
        return imageView0.getImageTintList();
    }

    public static PorterDuff.Mode b(ImageView imageView0) {
        return imageView0.getImageTintMode();
    }

    public static void c(ImageView imageView0, ColorStateList colorStateList0) {
        imageView0.setImageTintList(colorStateList0);
    }

    public static void d(ImageView imageView0, PorterDuff.Mode porterDuff$Mode0) {
        imageView0.setImageTintMode(porterDuff$Mode0);
    }
}

