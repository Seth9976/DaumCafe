package X4;

import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;

public final class c extends InsetDrawable {
    @Override  // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return -1;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return -1;
    }

    @Override  // android.graphics.drawable.InsetDrawable
    public boolean getPadding(Rect rect0) {
        return false;
    }
}

