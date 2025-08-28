package v;

public final class h implements Runnable {
    public final z b;

    public h(z z0) {
        super();
        this.b = z0;
    }

    @Override
    public void run() {
        Q q0 = this.b.c;
        if(q0.f == null) {
            q0.f = new M();  // 初始化器: Lv/F;-><init>()V
        }
        q0.f.onAuthenticationFailed();
    }
}

