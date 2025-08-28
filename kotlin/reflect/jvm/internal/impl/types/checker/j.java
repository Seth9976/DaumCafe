package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.a;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.g;

public final class j extends k {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/types/checker/k;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public f findClassAcrossModuleDependencies(c c0) {
        A.checkNotNullParameter(c0, "classId");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public o getOrPutScopeForClass(f f0, a a0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        A.checkNotNullParameter(a0, "compute");
        return (o)a0.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public boolean isRefinementNeededForModule(U u0) {
        A.checkNotNullParameter(u0, "moduleDescriptor");
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public boolean isRefinementNeededForTypeConstructor(x0 x00) {
        A.checkNotNullParameter(x00, "typeConstructor");
        return false;
    }

    public f refineDescriptor(m m0) {
        A.checkNotNullParameter(m0, "descriptor");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public h refineDescriptor(m m0) {
        return this.refineDescriptor(m0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public Collection refineSupertypes(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        Collection collection0 = f0.getTypeConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "classDescriptor.typeConstructor.supertypes");
        return collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.k
    public L refineType(g g0) {
        A.checkNotNullParameter(g0, "type");
        return (L)g0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.k
    public g refineType(g g0) {
        return this.refineType(g0);
    }
}

