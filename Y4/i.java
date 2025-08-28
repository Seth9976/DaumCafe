package y4;

import android.os.SystemClock;

public final class i implements f {
    public static final i a;

    static {
        i.a = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // y4.f
    public final long currentThreadTimeMillis() {
        return SystemClock.currentThreadTimeMillis();
    }

    @Override  // y4.f
    public final long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override  // y4.f
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    public static f getInstance() {
        return i.a;
    }

    @Override  // y4.f
    public final long nanoTime() {
        return System.nanoTime();
    }
}

