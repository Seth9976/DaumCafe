package androidx.glance;

import androidx.compose.runtime.a;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class b extends a {
    public static final int $stable;
    public final int d;

    public b(s s0) {
        super(s0);
        this.d = s0.getMaxDepth$glance_release();
    }

    @Override  // androidx.compose.runtime.a
    public final void a() {
        Object object0 = this.getRoot();
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        ((s)object0).getChildren().clear();
    }

    public final List b() {
        n n0 = (n)this.getCurrent();
        if(!(n0 instanceof s)) {
            throw new IllegalStateException("Current node cannot accept children");
        }
        return ((s)n0).getChildren();
    }

    public void insertBottomUp(int v, n n0) {
    }

    @Override  // androidx.compose.runtime.a
    public void insertBottomUp(int v, Object object0) {
        this.insertBottomUp(v, ((n)object0));
    }

    public void insertTopDown(int v, n n0) {
        Object object0 = this.getCurrent();
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        if(((s)object0).getMaxDepth$glance_release() > 0) {
            if(n0 instanceof s) {
                ((s)n0).setMaxDepth$glance_release((((s)n0).getResetsDepthForChildren$glance_release() ? this.d : ((s)object0).getMaxDepth$glance_release() - 1));
            }
            this.b().add(v, n0);
            return;
        }
        Object object1 = this.getRoot();
        A.checkNotNull(object1, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
        throw new IllegalArgumentException(("Too many embedded views for the current surface. The maximum depth is: " + ((s)object1).getMaxDepth$glance_release()).toString());
    }

    @Override  // androidx.compose.runtime.a
    public void insertTopDown(int v, Object object0) {
        this.insertTopDown(v, ((n)object0));
    }

    @Override  // androidx.compose.runtime.a
    public void move(int v, int v1, int v2) {
        List list0 = this.b();
        int v3 = v <= v1 ? v1 - v2 : v1;
        if(v2 == 1) {
            if(v != v1 + 1 && v != v1 - 1) {
                list0.add(v3, list0.remove(v));
                return;
            }
            list0.set(v, list0.set(v1, list0.get(v)));
            return;
        }
        List list1 = list0.subList(v, v2 + v);
        List list2 = s0.toMutableList(list1);
        list1.clear();
        list0.addAll(v3, list2);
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
        List list0 = this.b();
        if(v1 == 1) {
            list0.remove(v);
            return;
        }
        list0.subList(v, v1 + v).clear();
    }
}

