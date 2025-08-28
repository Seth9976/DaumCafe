package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import m8.b;

public final class o implements p {
    public static final o INSTANCE;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public boolean getAllowUnstableDependencies() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public b getBinaryVersion() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public boolean getPreserveDeclarationsOrdering() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public boolean getReportErrorsOnPreReleaseDependencies() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public boolean getSkipMetadataVersionCheck() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public boolean getSkipPrereleaseCheck() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.p
    public boolean getTypeAliasesAllowed() {
        return true;
    }
}

