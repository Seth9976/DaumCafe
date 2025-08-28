package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.x;

public abstract class m implements N {
    public final o a;

    public m(o o0) {
        this.a = o0;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visit(i i0, Object object0) {
        this.visitConstantValue(i0, o.access$createConstant(this.a, i0, object0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public N visitAnnotation(i i0, c c0) {
        A.checkNotNullParameter(c0, "classId");
        ArrayList arrayList0 = new ArrayList();
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        n n0 = this.a.f(c0, o0.NO_SOURCE, arrayList0);
        A.checkNotNull(n0);
        return new j(n0, this, i0, arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public O visitArray(i i0) {
        return new l(this.a, i0, this);
    }

    public abstract void visitArrayValue(i arg1, ArrayList arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitClassLiteral(i i0, f f0) {
        A.checkNotNullParameter(f0, "value");
        this.visitConstantValue(i0, new x(f0));
    }

    public abstract void visitConstantValue(i arg1, g arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public abstract void visitEnd();

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.N
    public void visitEnum(i i0, c c0, i i1) {
        A.checkNotNullParameter(c0, "enumClassId");
        A.checkNotNullParameter(i1, "enumEntryName");
        this.visitConstantValue(i0, new kotlin.reflect.jvm.internal.impl.resolve.constants.j(c0, i1));
    }
}

