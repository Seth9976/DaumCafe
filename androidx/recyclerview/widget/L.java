package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public final class l {
    public final z0 a;
    public final f b;
    public final Executor c;
    public final CopyOnWriteArrayList d;
    public List e;
    public List f;
    public int g;
    public static final k h;

    static {
        l.h = new k();
    }

    public l(Q0 q00, K k0) {
        this(new d(q00), new e(k0).build());
    }

    public l(z0 z00, f f0) {
        super();
        this.d = new CopyOnWriteArrayList();
        this.f = Collections.emptyList();
        this.a = z00;
        this.b = f0;
        if(f0.getMainThreadExecutor() != null) {
            this.c = f0.getMainThreadExecutor();
            return;
        }
        this.c = l.h;
    }

    public final void a(List list0, Runnable runnable0) {
        for(Object object0: this.d) {
            ((x0)(((j)object0))).onCurrentListChanged(list0, this.f);
        }
        if(runnable0 != null) {
            runnable0.run();
        }
    }

    public void addListListener(j j0) {
        this.d.add(j0);
    }

    public List getCurrentList() {
        return this.f;
    }

    public void removeListListener(j j0) {
        this.d.remove(j0);
    }

    public void submitList(List list0) {
        this.submitList(list0, null);
    }

    public void submitList(List list0, Runnable runnable0) {
        int v = this.g + 1;
        this.g = v;
        List list1 = this.e;
        if(list0 == list1) {
            if(runnable0 != null) {
                runnable0.run();
            }
            return;
        }
        List list2 = this.f;
        z0 z00 = this.a;
        if(list0 == null) {
            this.e = null;
            this.f = Collections.emptyList();
            z00.onRemoved(0, list1.size());
            this.a(list2, runnable0);
            return;
        }
        if(list1 == null) {
            this.e = list0;
            this.f = Collections.unmodifiableList(list0);
            z00.onInserted(0, list0.size());
            this.a(list2, runnable0);
            return;
        }
        this.b.getBackgroundThreadExecutor().execute(new i(this, list1, list0, v, runnable0));
    }
}

