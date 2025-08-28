package v;

public final class g implements Runnable {
    public final int b;
    public final CharSequence c;
    public final z d;

    public g(z z0, int v, CharSequence charSequence0) {
        super();
        this.d = z0;
        this.b = v;
        this.c = charSequence0;
    }

    @Override
    public void run() {
        Q q0 = this.d.c;
        if(q0.f == null) {
            q0.f = new M();  // 初始化器: Lv/F;-><init>()V
        }
        q0.f.onAuthenticationError(this.b, this.c);
    }
}

