package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.core.b;
import kotlin.jvm.internal.A;

public final class v implements r {
    public static final s Companion;
    public final b a;
    public final u b;
    public final q c;

    static {
        v.Companion = new s(null);
    }

    public v(b b0, u u0, q q0) {
        A.checkNotNullParameter(b0, "featureBounds");
        A.checkNotNullParameter(u0, "type");
        A.checkNotNullParameter(q0, "state");
        super();
        this.a = b0;
        this.b = u0;
        this.c = q0;
        v.Companion.validateFeatureBounds$window_release(b0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(v.class, class0)) {
            return false;
        }
        if(object0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        if(!A.areEqual(this.a, ((v)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((v)object0).b) ? A.areEqual(this.getState(), ((v)object0).getState()) : false;
    }

    @Override  // androidx.window.layout.r
    public Rect getBounds() {
        return this.a.toRect();
    }

    @Override  // androidx.window.layout.r
    public m getOcclusionType() {
        return this.a.getWidth() == 0 || this.a.getHeight() == 0 ? m.NONE : m.FULL;
    }

    @Override  // androidx.window.layout.r
    public o getOrientation() {
        return this.a.getWidth() <= this.a.getHeight() ? o.VERTICAL : o.HORIZONTAL;
    }

    @Override  // androidx.window.layout.r
    public q getState() {
        return this.c;
    }

    public final u getType$window_release() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.getState().hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    // 去混淆评级： 低(30)
    @Override  // androidx.window.layout.r
    public boolean isSeparating() {
        return A.areEqual(this.b, u.Companion.getHINGE()) || A.areEqual(this.b, u.Companion.getFOLD()) && A.areEqual(this.getState(), q.HALF_OPENED);
    }

    @Override
    public String toString() {
        return v.class.getSimpleName() + " { " + this.a + ", type=" + this.b + ", state=" + this.getState() + " }";
    }
}

