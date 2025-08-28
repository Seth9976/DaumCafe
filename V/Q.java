package v;

public final class q implements Runnable {
    public final G b;
    public final z c;

    public q(z z0, G g0) {
        super();
        this.c = z0;
        this.b = g0;
    }

    @Override
    public void run() {
        Q q0 = this.c.c;
        if(q0.f == null) {
            q0.f = new M();  // 初始化器: Lv/F;-><init>()V
        }
        q0.f.onAuthenticationSucceeded(this.b);
    }
}

