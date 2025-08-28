package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.types.L;

final class TypeIntersector.intersectTypesWithoutIntersectionType.filteredEqualTypes.1 extends FunctionReference implements p {
    public TypeIntersector.intersectTypesWithoutIntersectionType.filteredEqualTypes.1(Object object0) {
        super(2, object0);
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
    public final String getName() {
        return "isStrictSupertype";
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final g getOwner() {
        return G.getOrCreateKotlinClass(z.class);
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }

    public final Boolean invoke(L l0, L l1) {
        A.checkNotNullParameter(l0, "p0");
        A.checkNotNullParameter(l1, "p1");
        return Boolean.valueOf(z.access$isStrictSupertype(((z)this.receiver), l0, l1));
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((L)object1));
    }
}

