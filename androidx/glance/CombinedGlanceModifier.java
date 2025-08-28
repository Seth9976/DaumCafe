package androidx.glance;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class CombinedGlanceModifier implements y {
    public static final int $stable;
    public final y a;
    public final y b;

    public CombinedGlanceModifier(y y0, y y1) {
        super();
        this.a = y0;
        this.b = y1;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.glance.y
    public boolean all(l l0) {
        return this.a.all(l0) && this.b.all(l0);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.glance.y
    public boolean any(l l0) {
        return this.a.any(l0) || this.b.any(l0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof CombinedGlanceModifier && A.areEqual(this.a, ((CombinedGlanceModifier)object0).a) && A.areEqual(this.b, ((CombinedGlanceModifier)object0).b);
    }

    @Override  // androidx.glance.y
    public Object foldIn(Object object0, p p0) {
        Object object1 = this.a.foldIn(object0, p0);
        return this.b.foldIn(object1, p0);
    }

    @Override  // androidx.glance.y
    public Object foldOut(Object object0, p p0) {
        Object object1 = this.b.foldOut(object0, p0);
        return this.a.foldOut(object1, p0);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() * 0x1F + this.a.hashCode();
    }

    @Override  // androidx.glance.y
    public y then(y y0) {
        return y.super.then(y0);
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("["), ((String)this.foldIn("", androidx.glance.CombinedGlanceModifier.toString.1.INSTANCE)), ']');

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "acc", "Landroidx/glance/x;", "element", "invoke", "(Ljava/lang/String;Landroidx/glance/x;)Ljava/lang/String;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.CombinedGlanceModifier.toString.1 extends Lambda implements p {
            public static final androidx.glance.CombinedGlanceModifier.toString.1 INSTANCE;

            static {
                androidx.glance.CombinedGlanceModifier.toString.1.INSTANCE = new androidx.glance.CombinedGlanceModifier.toString.1();
            }

            public androidx.glance.CombinedGlanceModifier.toString.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((x)object1));
            }

            public final String invoke(String s, x x0) {
                return s.length() == 0 ? x0.toString() : s + ", " + x0;
            }
        }

    }
}

