package androidx.glance.appwidget.lazy;

import android.os.Bundle;
import androidx.glance.layout.c;
import androidx.glance.layout.f;
import androidx.glance.n;
import androidx.glance.s;
import androidx.glance.y;

public abstract class b extends s {
    public static final int $stable = 8;
    public y d;
    public int e;
    public Bundle f;

    public b() {
        super(0, true, 1, null);
        this.d = y.Companion;
        this.e = f.Companion.getStart-PGIyAqw();
    }

    @Override  // androidx.glance.s
    public abstract n copy();

    public final Bundle getActivityOptions() {
        return this.f;
    }

    public final int getHorizontalAlignment-PGIyAqw() {
        return this.e;
    }

    @Override  // androidx.glance.s
    public y getModifier() {
        return this.d;
    }

    public final void setActivityOptions(Bundle bundle0) {
        this.f = bundle0;
    }

    public final void setHorizontalAlignment-uMT2-20(int v) {
        this.e = v;
    }

    @Override  // androidx.glance.s
    public void setModifier(y y0) {
        this.d = y0;
    }

    @Override
    public String toString() {
        return "EmittableLazyList(modifier=" + this.getModifier() + ", horizontalAlignment=" + c.toString-impl(this.e) + ", activityOptions=" + this.f + ", children=[\n" + this.a() + "\n])";
    }
}

