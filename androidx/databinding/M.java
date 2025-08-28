package androidx.databinding;

import androidx.core.util.k;

public final class m extends e {
    public static final k g;
    public static final androidx.databinding.k h;

    static {
        m.g = new k(10);
        m.h = new androidx.databinding.k();  // 初始化器: Landroidx/databinding/d;-><init>()V
    }

    public m() {
        super(m.h);
    }

    public static l f(int v, int v1, int v2) {
        l l0 = (l)m.g.acquire();
        if(l0 == null) {
            l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        l0.start = v;
        l0.to = v1;
        l0.count = v2;
        return l0;
    }

    public void notifyCallbacks(w w0, int v, l l0) {
        __monitor_enter(this);
        try {
            super.notifyCallbacks(w0, v, l0);
            if(l0 != null) {
                m.g.release(l0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // androidx.databinding.e
    public void notifyCallbacks(Object object0, int v, Object object1) {
        this.notifyCallbacks(((w)object0), v, ((l)object1));
    }

    public void notifyChanged(w w0) {
        this.notifyCallbacks(w0, 0, null);
    }

    public void notifyChanged(w w0, int v, int v1) {
        this.notifyCallbacks(w0, 1, m.f(v, 0, v1));
    }

    public void notifyInserted(w w0, int v, int v1) {
        this.notifyCallbacks(w0, 2, m.f(v, 0, v1));
    }

    public void notifyMoved(w w0, int v, int v1, int v2) {
        this.notifyCallbacks(w0, 3, m.f(v, v1, v2));
    }

    public void notifyRemoved(w w0, int v, int v1) {
        this.notifyCallbacks(w0, 4, m.f(v, 0, v1));
    }
}

