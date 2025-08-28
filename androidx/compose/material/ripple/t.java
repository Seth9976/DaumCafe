package androidx.compose.material.ripple;

import Z7.B;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;

public final class t extends RippleDrawable {
    public static final r Companion;
    public final boolean b;
    public b0 c;
    public Integer d;
    public boolean e;

    static {
        t.Companion = new r(null);
    }

    public t(boolean z) {
        super(ColorStateList.valueOf(0xFF000000), null, (z ? new ColorDrawable(-1) : null));
        this.b = z;
    }

    @Override  // android.graphics.drawable.RippleDrawable
    public Rect getDirtyBounds() {
        if(!this.b) {
            this.e = true;
        }
        Rect rect0 = super.getDirtyBounds();
        this.e = false;
        return rect0;
    }

    @Override  // android.graphics.drawable.RippleDrawable
    public boolean isProjected() {
        return this.e;
    }

    public final void setColor-DxMtmZc(long v, float f) {
        long v1 = b0.copy-wmQWz5c$default(v, B.coerceAtMost(f, 1.0f), 0.0f, 0.0f, 0.0f, 14, null);
        if(!(this.c == null ? false : b0.equals-impl0(this.c.unbox-impl(), v1))) {
            this.c = b0.box-impl(v1);
            this.setColor(ColorStateList.valueOf(e0.toArgb-8_81llA(v1)));
        }
    }

    public final void trySetRadius(int v) {
        if(this.d == null || ((int)this.d) != v) {
            this.d = v;
            s.INSTANCE.setRadius(this, v);
        }
    }
}

