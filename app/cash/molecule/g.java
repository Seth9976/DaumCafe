package app.cash.molecule;

import androidx.compose.runtime.a;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class g extends a {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g(L.INSTANCE);  // 初始化器: Landroidx/compose/runtime/a;-><init>(Ljava/lang/Object;)V
    }

    @Override  // androidx.compose.runtime.a
    public final void a() {
    }

    @Override  // androidx.compose.runtime.a
    public void insertBottomUp(int v, Object object0) {
        this.insertBottomUp(v, ((L)object0));
    }

    public void insertBottomUp(int v, L l0) {
        A.checkNotNullParameter(l0, "instance");
    }

    @Override  // androidx.compose.runtime.a
    public void insertTopDown(int v, Object object0) {
        this.insertTopDown(v, ((L)object0));
    }

    public void insertTopDown(int v, L l0) {
        A.checkNotNullParameter(l0, "instance");
    }

    @Override  // androidx.compose.runtime.a
    public void move(int v, int v1, int v2) {
    }

    @Override  // androidx.compose.runtime.a
    public void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override  // androidx.compose.runtime.a
    public void onEndChanges() {
        super.onEndChanges();
    }

    @Override  // androidx.compose.runtime.a
    public void remove(int v, int v1) {
    }
}

