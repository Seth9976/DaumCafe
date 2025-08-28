package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import c8.f;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.storage.v;

public final class d extends n {
    public static final c Companion;
    public static final d e;

    static {
        d.Companion = new c(null);
        d d0 = new d(new v("FallbackBuiltIns"));  // 初始化器: Lkotlin/reflect/jvm/internal/impl/builtins/n;-><init>(Lkotlin/reflect/jvm/internal/impl/storage/E;)V
        d0.c(true);
        d.e = d0;
    }

    public static final n access$getInstance$cp() {
        return d.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.builtins.n
    public f getPlatformDependentDeclarationFilter() {
        return c8.d.INSTANCE;
    }
}

