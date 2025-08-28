package androidx.compose.ui;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class CombinedModifier implements w {
    public static final int $stable;
    public final w b;
    public final w c;

    public CombinedModifier(w w0, w w1) {
        super();
        this.b = w0;
        this.c = w1;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.w
    public boolean all(l l0) {
        return this.b.all(l0) && this.c.all(l0);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.w
    public boolean any(l l0) {
        return this.b.any(l0) || this.c.any(l0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof CombinedModifier && A.areEqual(this.b, ((CombinedModifier)object0).b) && A.areEqual(this.c, ((CombinedModifier)object0).c);
    }

    @Override  // androidx.compose.ui.w
    public Object foldIn(Object object0, p p0) {
        Object object1 = this.b.foldIn(object0, p0);
        return this.c.foldIn(object1, p0);
    }

    @Override  // androidx.compose.ui.w
    public Object foldOut(Object object0, p p0) {
        Object object1 = this.c.foldOut(object0, p0);
        return this.b.foldOut(object1, p0);
    }

    public final w getInner$ui_release() {
        return this.c;
    }

    public final w getOuter$ui_release() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() * 0x1F + this.b.hashCode();
    }

    @Override  // androidx.compose.ui.w
    public w then(w w0) {
        return w.super.then(w0);
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("["), ((String)this.foldIn("", androidx.compose.ui.CombinedModifier.toString.1.INSTANCE)), ']');

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "acc", "Landroidx/compose/ui/u;", "element", "invoke", "(Ljava/lang/String;Landroidx/compose/ui/u;)Ljava/lang/String;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.CombinedModifier.toString.1 extends Lambda implements p {
            public static final androidx.compose.ui.CombinedModifier.toString.1 INSTANCE;

            static {
                androidx.compose.ui.CombinedModifier.toString.1.INSTANCE = new androidx.compose.ui.CombinedModifier.toString.1();
            }

            public androidx.compose.ui.CombinedModifier.toString.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((u)object1));
            }

            public final String invoke(String s, u u0) {
                return s.length() == 0 ? u0.toString() : s + ", " + u0;
            }
        }

    }
}

