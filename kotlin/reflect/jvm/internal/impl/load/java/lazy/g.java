package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.load.java.D;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.c;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class g {
    public final a a;
    public final k b;
    public final l c;
    public final l d;
    public final c e;

    public g(a a0, k k0, l l0) {
        A.checkNotNullParameter(a0, "components");
        A.checkNotNullParameter(k0, "typeParameterResolver");
        A.checkNotNullParameter(l0, "delegateForDefaultTypeQualifiers");
        super();
        this.a = a0;
        this.b = k0;
        this.c = l0;
        this.d = l0;
        this.e = new c(this, k0);
    }

    public final a getComponents() {
        return this.a;
    }

    public final D getDefaultTypeQualifiers() {
        return (D)this.d.getValue();
    }

    public final l getDelegateForDefaultTypeQualifiers$descriptors_jvm() {
        return this.c;
    }

    public final U getModule() {
        return this.a.getModule();
    }

    public final E getStorageManager() {
        return this.a.getStorageManager();
    }

    public final k getTypeParameterResolver() {
        return this.b;
    }

    public final c getTypeResolver() {
        return this.e;
    }
}

