package coil.request;

import androidx.lifecycle.E;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.i;
import androidx.lifecycle.y;

public final class h extends y {
    public static final h INSTANCE;
    public static final g b;

    static {
        h.INSTANCE = new h();  // 初始化器: Landroidx/lifecycle/y;-><init>()V
        h.b = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.lifecycle.y
    public void addObserver(E e0) {
        if(!(e0 instanceof i)) {
            throw new IllegalArgumentException((e0 + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        ((i)e0).onCreate(h.b);
        ((i)e0).onStart(h.b);
        ((i)e0).onResume(h.b);
    }

    @Override  // androidx.lifecycle.y
    public Lifecycle.State getCurrentState() {
        return Lifecycle.State.RESUMED;
    }

    @Override  // androidx.lifecycle.y
    public void removeObserver(E e0) {
    }

    @Override
    public String toString() {
        return "coil.request.GlobalLifecycle";
    }
}

