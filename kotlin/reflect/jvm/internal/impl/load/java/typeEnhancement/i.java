package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.E;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.u;

public final class i extends u implements P {
    public final T c;

    public i(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        super();
        this.c = t0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public final T getDelegate() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public boolean isMarkedNullable() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.P
    public boolean isTypeParameter() {
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T makeNullableAsSpecified(boolean z) {
        return z ? this.c.makeNullableAsSpecified(true) : this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 makeNullableAsSpecified(boolean z) {
        return this.makeNullableAsSpecified(z);
    }

    public i replaceAttributes(m0 m00) {
        A.checkNotNullParameter(m00, "newAttributes");
        return new i(this.c.replaceAttributes(m00));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public T replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.U0
    public U0 replaceAttributes(m0 m00) {
        return this.replaceAttributes(m00);
    }

    public i replaceDelegate(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        return new i(t0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public u replaceDelegate(T t0) {
        return this.replaceDelegate(t0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.P
    public L substitutionResult(L l0) {
        A.checkNotNullParameter(l0, "replacement");
        L l1 = l0.unwrap();
        if(!TypeUtilsKt.isTypeParameter(l1) && !R0.isNullableType(l1)) {
            return l1;
        }
        if(l1 instanceof T) {
            L l2 = ((T)l1).makeNullableAsSpecified(false);
            return TypeUtilsKt.isTypeParameter(((T)l1)) ? new i(((T)l2)) : l2;
        }
        if(!(l1 instanceof E)) {
            throw new IllegalStateException(("Incorrect type: " + l1).toString());
        }
        T t0 = ((E)l1).getLowerBound();
        T t1 = t0.makeNullableAsSpecified(false);
        if(TypeUtilsKt.isTypeParameter(t0)) {
            t1 = new i(t1);
        }
        T t2 = ((E)l1).getUpperBound();
        T t3 = t2.makeNullableAsSpecified(false);
        if(TypeUtilsKt.isTypeParameter(t2)) {
            t3 = new i(t3);
        }
        return T0.wrapEnhancement(KotlinTypeFactory.flexibleType(t1, t3), T0.getEnhancement(l1));
    }
}

