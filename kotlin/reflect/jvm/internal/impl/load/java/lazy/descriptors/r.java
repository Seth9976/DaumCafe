package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import i8.j;
import i8.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.D;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class r extends f {
    public final g l;
    public final D m;

    public r(g g0, y y0, int v, m m0) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(y0, "javaTypeParameter");
        A.checkNotNullParameter(m0, "containingDeclaration");
        E e0 = g0.getStorageManager();
        LazyJavaAnnotations lazyJavaAnnotations0 = new LazyJavaAnnotations(g0, y0, false, 4, null);
        i i0 = ((D)y0).getName();
        t0 t00 = g0.getComponents().getSupertypeLoopChecker();
        super(e0, m0, lazyJavaAnnotations0, i0, Variance.INVARIANT, false, v, o0.NO_SOURCE, t00);
        this.l = g0;
        this.m = (D)y0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public final List b(List list0) {
        A.checkNotNullParameter(list0, "bounds");
        return this.l.getComponents().getSignatureEnhancement().enhanceTypeParameterBounds(this, list0, this.l);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public final List c() {
        Collection collection0 = this.m.getUpperBounds();
        g g0 = this.l;
        if(collection0.isEmpty()) {
            T t0 = g0.getModule().getBuiltIns().getAnyType();
            A.checkNotNullExpressionValue(t0, "c.module.builtIns.anyType");
            T t1 = g0.getModule().getBuiltIns().getNullableAnyType();
            A.checkNotNullExpressionValue(t1, "c.module.builtIns.nullableAnyType");
            return f0.listOf(KotlinTypeFactory.flexibleType(t0, t1));
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            arrayList0.add(g0.getTypeResolver().transformJavaType(((j)object0), b.toAttributes$default(TypeUsage.COMMON, false, false, this, 3, null)));
        }
        return arrayList0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public final void reportSupertypeLoopError(L l0) {
        A.checkNotNullParameter(l0, "type");
    }
}

