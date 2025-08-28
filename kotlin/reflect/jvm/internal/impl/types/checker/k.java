package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.a;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.g;

public abstract class k extends kotlin.reflect.jvm.internal.impl.types.k {
    public k() {
        super();
    }

    public abstract f findClassAcrossModuleDependencies(c arg1);

    public abstract o getOrPutScopeForClass(f arg1, a arg2);

    public abstract boolean isRefinementNeededForModule(U arg1);

    public abstract boolean isRefinementNeededForTypeConstructor(x0 arg1);

    public abstract h refineDescriptor(m arg1);

    public abstract Collection refineSupertypes(f arg1);

    public abstract L refineType(g arg1);
}

