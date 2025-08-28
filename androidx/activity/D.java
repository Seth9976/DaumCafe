package androidx.activity;

import B.e;
import android.os.Build.VERSION;
import android.window.BackEvent;
import kotlin.jvm.internal.A;

public final class d {
    public static final c Companion = null;
    public static final int EDGE_LEFT = 0;
    public static final int EDGE_RIGHT = 1;
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    static {
        d.Companion = new c(null);
    }

    public d(float f, float f1, float f2, int v) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = v;
    }

    public d(BackEvent backEvent0) {
        A.checkNotNullParameter(backEvent0, "backEvent");
        this(b.INSTANCE.touchX(backEvent0), b.INSTANCE.touchY(backEvent0), b.INSTANCE.progress(backEvent0), b.INSTANCE.swipeEdge(backEvent0));
    }

    public final float getProgress() {
        return this.c;
    }

    public final int getSwipeEdge() {
        return this.d;
    }

    public final float getTouchX() {
        return this.a;
    }

    public final float getTouchY() {
        return this.b;
    }

    public final BackEvent toBackEvent() {
        if(Build.VERSION.SDK_INT < 34) {
            throw new UnsupportedOperationException("This method is only supported on API level 34+");
        }
        return b.INSTANCE.createOnBackEvent(this.a, this.b, this.c, this.d);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BackEventCompat{touchX=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", touchY=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", progress=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", swipeEdge=");
        return e.r(stringBuilder0, this.d, '}');
    }
}

