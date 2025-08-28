package androidx.compose.runtime;

import java.util.ArrayList;

public abstract class a implements f {
    public static final int $stable = 8;
    public final Object a;
    public final ArrayList b;
    public Object c;

    public a(Object object0) {
        super();
        this.a = object0;
        this.b = new ArrayList();
        this.c = object0;
    }

    public abstract void a();

    @Override  // androidx.compose.runtime.f
    public final void clear() {
        this.b.clear();
        this.c = this.a;
        this.a();
    }

    @Override  // androidx.compose.runtime.f
    public void down(Object object0) {
        this.b.add(this.getCurrent());
        this.c = object0;
    }

    @Override  // androidx.compose.runtime.f
    public Object getCurrent() {
        return this.c;
    }

    public final Object getRoot() {
        return this.a;
    }

    @Override  // androidx.compose.runtime.f
    public abstract void insertBottomUp(int arg1, Object arg2);

    @Override  // androidx.compose.runtime.f
    public abstract void insertTopDown(int arg1, Object arg2);

    @Override  // androidx.compose.runtime.f
    public abstract void move(int arg1, int arg2, int arg3);

    @Override  // androidx.compose.runtime.f
    public void onBeginChanges() {
        f.super.onBeginChanges();
    }

    @Override  // androidx.compose.runtime.f
    public void onEndChanges() {
        f.super.onEndChanges();
    }

    @Override  // androidx.compose.runtime.f
    public abstract void remove(int arg1, int arg2);

    @Override  // androidx.compose.runtime.f
    public void up() {
        ArrayList arrayList0 = this.b;
        if(arrayList0.isEmpty()) {
            T0.throwIllegalStateException("empty stack");
        }
        this.c = arrayList0.remove(arrayList0.size() - 1);
    }
}

