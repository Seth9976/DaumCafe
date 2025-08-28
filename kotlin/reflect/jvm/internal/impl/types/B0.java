package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.checker.r;

public final class b0 extends f {
    public final x0 d;
    public final o e;

    public b0(r r0, boolean z, x0 x00) {
        A.checkNotNullParameter(r0, "originalTypeVariable");
        A.checkNotNullParameter(x00, "constructor");
        super(r0, z);
        this.d = x00;
        this.e = r0.getBuiltIns().getAnyType().getMemberScope();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public x0 getConstructor() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.f
    public o getMemberScope() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.f
    public f materialize(boolean z) {
        return new b0(null, z, this.getConstructor());
    }

    // 去混淆评级： 低(40)
    @Override  // kotlin.reflect.jvm.internal.impl.types.T
    public String toString() {
        return this.isMarkedNullable() ? "Stub (BI): null?" : "Stub (BI): null";
    }
}

