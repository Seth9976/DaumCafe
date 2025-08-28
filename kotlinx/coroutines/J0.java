package kotlinx.coroutines;

import H8.e;
import H8.f;
import kotlinx.coroutines.internal.D;

public final class j0 {
    public static final j0 INSTANCE;
    public static final f a;
    public static final z1 b;
    public static final e c;

    static {
        j0.INSTANCE = new j0();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.a = f.INSTANCE;
        j0.b = z1.INSTANCE;
        j0.c = e.INSTANCE;
    }

    public static final L getDefault() {
        return j0.a;
    }

    public static void getDefault$annotations() {
    }

    public static final L getIO() {
        return j0.c;
    }

    public static void getIO$annotations() {
    }

    public static final c1 getMain() {
        return D.dispatcher;
    }

    public static void getMain$annotations() {
    }

    public static final L getUnconfined() {
        return j0.b;
    }

    public static void getUnconfined$annotations() {
    }

    public final void shutdown() {
        Z.INSTANCE.shutdown();
        f.INSTANCE.shutdown$kotlinx_coroutines_core();
    }
}

