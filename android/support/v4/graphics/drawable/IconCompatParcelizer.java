package android.support.v4.graphics.drawable;

import J1.d;
import androidx.core.graphics.drawable.IconCompat;

public final class IconCompatParcelizer extends androidx.core.graphics.drawable.IconCompatParcelizer {
    public IconCompatParcelizer() {
        super();
    }

    @Override  // androidx.core.graphics.drawable.IconCompatParcelizer
    public static IconCompat read(d d0) {
        return androidx.core.graphics.drawable.IconCompatParcelizer.read(d0);
    }

    @Override  // androidx.core.graphics.drawable.IconCompatParcelizer
    public static void write(IconCompat iconCompat0, d d0) {
        androidx.core.graphics.drawable.IconCompatParcelizer.write(iconCompat0, d0);
    }
}

