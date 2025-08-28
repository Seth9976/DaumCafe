package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.collections.S0;
import kotlin.collections.T0;

public final class h {
    public static final h INSTANCE;
    public static final LinkOption[] a;
    public static final LinkOption[] b;
    public static final Set c;
    public static final Set d;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.a = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
        h.b = new LinkOption[0];
        h.c = T0.emptySet();
        h.d = S0.setOf(FileVisitOption.FOLLOW_LINKS);
    }

    // 去混淆评级： 低(20)
    public final LinkOption[] toLinkOptions(boolean z) {
        return z ? h.b : h.a;
    }

    // 去混淆评级： 低(20)
    public final Set toVisitOptions(boolean z) {
        return z ? h.d : h.c;
    }
}

