package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Set;
import kotlin.collections.T0;

public final class n extends p {
    public static final n INSTANCE;

    static {
        n.INSTANCE = new n();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/resolve/scopes/p;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getClassifierNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getFunctionNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getVariableNames() {
        return T0.emptySet();
    }
}

