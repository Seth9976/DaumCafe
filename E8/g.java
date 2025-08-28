package e8;

import androidx.compose.animation.j0;
import j8.b;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.P;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Q;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.text.N;

public final class g implements T {
    public static final f Factory;
    public final Class a;
    public final b b;

    static {
        g.Factory = new f(null);
    }

    public g(Class class0, b b0, s s0) {
        super();
        this.a = class0;
        this.b = b0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof g && A.areEqual(this.a, ((g)object0).a);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.T
    public b getClassHeader() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.T
    public c getClassId() {
        return ReflectClassUtilKt.getClassId(this.a);
    }

    public final Class getKlass() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.T
    public String getLocation() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = this.a.getName();
        A.checkNotNullExpressionValue(s, "klass.name");
        return j0.r(stringBuilder0, N.replace$default(s, '.', '/', false, 4, null), ".class");
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.T
    public void loadClassAnnotations(P p0, byte[] arr_b) {
        A.checkNotNullParameter(p0, "visitor");
        e8.c.INSTANCE.loadClassAnnotations(this.a, p0);
    }

    @Override
    public String toString() {
        return g.class.getName() + ": " + this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.T
    public void visitMembers(Q q0, byte[] arr_b) {
        A.checkNotNullParameter(q0, "visitor");
        e8.c.INSTANCE.visitMembers(this.a, q0);
    }
}

