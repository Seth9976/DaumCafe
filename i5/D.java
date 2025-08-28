package I5;

import Bd.g;
import G5.u;
import M5.J1;
import c6.b;
import java.util.concurrent.atomic.AtomicReference;

public final class d implements a {
    public final b a;
    public final AtomicReference b;
    public static final c c;

    static {
        d.c = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public d(b b0) {
        super();
        this.b = new AtomicReference(null);
        this.a = b0;
        ((u)b0).whenAvailable(new g(this, 3));
    }

    @Override  // I5.a
    public h getSessionFileProvider(String s) {
        a a0 = (a)this.b.get();
        return a0 == null ? d.c : ((d)a0).getSessionFileProvider(s);
    }

    @Override  // I5.a
    public boolean hasCrashDataForCurrentSession() {
        a a0 = (a)this.b.get();
        return a0 != null && ((d)a0).hasCrashDataForCurrentSession();
    }

    @Override  // I5.a
    public boolean hasCrashDataForSession(String s) {
        a a0 = (a)this.b.get();
        return a0 != null && ((d)a0).hasCrashDataForSession(s);
    }

    @Override  // I5.a
    public void prepareNativeSession(String s, String s1, long v, J1 j10) {
        I5.g.getLogger().v("Deferring native open session: " + s);
        I5.b b0 = new I5.b(s, s1, v, j10, 0);
        ((u)this.a).whenAvailable(b0);
    }
}

