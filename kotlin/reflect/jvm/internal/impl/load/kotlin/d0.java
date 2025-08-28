package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class d0 implements c0 {
    public static final d0 INSTANCE;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.c0
    public L commonSupertype(Collection collection0) {
        A.checkNotNullParameter(collection0, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + s0.joinToString$default(collection0, null, null, null, 0, null, null, 0x3F, null));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.c0
    public String getPredefinedFullInternalNameForClass(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.c0
    public String getPredefinedInternalNameForClass(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.c0
    public Object getPredefinedTypeForClass(f f0) {
        return this.getPredefinedTypeForClass(f0);
    }

    public F getPredefinedTypeForClass(f f0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.c0
    public L preprocessType(L l0) {
        A.checkNotNullParameter(l0, "kotlinType");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.c0
    public void processErrorType(L l0, f f0) {
        A.checkNotNullParameter(l0, "kotlinType");
        A.checkNotNullParameter(f0, "descriptor");
    }
}

