package i5;

import android.graphics.drawable.Drawable;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p5.b;

public final class w implements b {
    public final FloatingActionButton a;

    public w(FloatingActionButton floatingActionButton0) {
        super();
        this.a = floatingActionButton0;
    }

    @Override  // p5.b
    public float getRadius() {
        return ((float)this.a.getSizeDimension()) / 2.0f;
    }

    @Override  // p5.b
    public boolean isCompatPaddingEnabled() {
        return this.a.l;
    }

    @Override  // p5.b
    public void setBackgroundDrawable(Drawable drawable0) {
        if(drawable0 != null) {
            this.a.super.setBackgroundDrawable(drawable0);
        }
    }

    @Override  // p5.b
    public void setShadowPadding(int v, int v1, int v2, int v3) {
        this.a.m.set(v, v1, v2, v3);
        this.a.setPadding(v + this.a.j, v1 + this.a.j, v2 + this.a.j, v3 + this.a.j);
    }
}

