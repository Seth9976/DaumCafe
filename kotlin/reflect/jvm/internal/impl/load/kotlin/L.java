package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.j;
import kotlin.reflect.jvm.internal.impl.resolve.constants.x;

public final class l implements O {
    public final ArrayList a;
    public final o b;
    public final i c;
    public final m d;

    public l(o o0, i i0, m m0) {
        super();
        this.b = o0;
        this.c = i0;
        this.d = m0;
        this.a = new ArrayList();
    }

    public static final ArrayList access$getElements$p(l l0) {
        return l0.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visit(Object object0) {
        g g0 = o.access$createConstant(this.b, this.c, object0);
        this.a.add(g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public N visitAnnotation(c c0) {
        A.checkNotNullParameter(c0, "classId");
        ArrayList arrayList0 = new ArrayList();
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        n n0 = this.b.f(c0, o0.NO_SOURCE, arrayList0);
        A.checkNotNull(n0);
        return new k(n0, this, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visitClassLiteral(f f0) {
        A.checkNotNullParameter(f0, "value");
        x x0 = new x(f0);
        this.a.add(x0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visitEnd() {
        this.d.visitArrayValue(this.c, this.a);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.O
    public void visitEnum(c c0, i i0) {
        A.checkNotNullParameter(c0, "enumClassId");
        A.checkNotNullParameter(i0, "enumEntryName");
        j j0 = new j(c0, i0);
        this.a.add(j0);
    }
}

