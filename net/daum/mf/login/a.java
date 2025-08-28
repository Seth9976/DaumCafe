package net.daum.mf.login;

import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.V;

public final class a {
    public static final a INSTANCE;
    public static final l a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = n.lazy(DaumLoginCoroutineScope.main.2.INSTANCE);
    }

    public final V getMain() {
        return (V)a.a.getValue();
    }
}

