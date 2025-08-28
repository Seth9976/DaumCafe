package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

public final class l {
    public final EdgeEffect a;

    @Deprecated
    public l(Context context0) {
        super();
        this.a = new EdgeEffect(context0);
    }

    public static EdgeEffect create(Context context0, AttributeSet attributeSet0) {
        return Build.VERSION.SDK_INT < 0x1F ? new EdgeEffect(context0) : k.create(context0, attributeSet0);
    }

    @Deprecated
    public boolean draw(Canvas canvas0) {
        return this.a.draw(canvas0);
    }

    @Deprecated
    public void finish() {
        this.a.finish();
    }

    public static float getDistance(EdgeEffect edgeEffect0) {
        return Build.VERSION.SDK_INT < 0x1F ? 0.0f : k.getDistance(edgeEffect0);
    }

    @Deprecated
    public boolean isFinished() {
        return this.a.isFinished();
    }

    @Deprecated
    public boolean onAbsorb(int v) {
        this.a.onAbsorb(v);
        return true;
    }

    public static void onPull(EdgeEffect edgeEffect0, float f, float f1) {
        j.a(edgeEffect0, f, f1);
    }

    @Deprecated
    public boolean onPull(float f) {
        this.a.onPull(f);
        return true;
    }

    @Deprecated
    public boolean onPull(float f, float f1) {
        l.onPull(this.a, f, f1);
        return true;
    }

    public static float onPullDistance(EdgeEffect edgeEffect0, float f, float f1) {
        if(Build.VERSION.SDK_INT >= 0x1F) {
            return k.onPullDistance(edgeEffect0, f, f1);
        }
        l.onPull(edgeEffect0, f, f1);
        return f;
    }

    @Deprecated
    public boolean onRelease() {
        this.a.onRelease();
        return this.a.isFinished();
    }

    @Deprecated
    public void setSize(int v, int v1) {
        this.a.setSize(v, v1);
    }
}

