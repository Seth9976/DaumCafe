package F2;

import android.util.DisplayMetrics;

public final class t implements u {
    public final DisplayMetrics a;

    public t(DisplayMetrics displayMetrics0) {
        super();
        this.a = displayMetrics0;
    }

    @Override  // F2.u
    public int getHeightPixels() {
        return this.a.heightPixels;
    }

    @Override  // F2.u
    public int getWidthPixels() {
        return this.a.widthPixels;
    }
}

