package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;

public final class j implements N {
    public final n a;
    public final n b;
    public final m c;
    public final i d;
    public final ArrayList e;

    public j(n n0, m m0, i i0, ArrayList arrayList0) {
        super();
        this.b = n0;
        this.c = m0;
        this.d = i0;
        this.e = arrayList0;
        this.a = n0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visit(i i0, Object object0) {
        this.a.visit(i0, object0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public N visitAnnotation(i i0, c c0) {
        A.checkNotNullParameter(c0, "classId");
        return this.a.visitAnnotation(i0, c0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public O visitArray(i i0) {
        return this.a.visitArray(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitClassLiteral(i i0, f f0) {
        A.checkNotNullParameter(f0, "value");
        this.a.visitClassLiteral(i0, f0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitEnd() {
        this.b.visitEnd();
        a a0 = new a(((d)s0.single(this.e)));
        this.c.visitConstantValue(this.d, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitEnum(i i0, c c0, i i1) {
        A.checkNotNullParameter(c0, "enumClassId");
        A.checkNotNullParameter(i1, "enumEntryName");
        this.a.visitEnum(i0, c0, i1);
    }
}

