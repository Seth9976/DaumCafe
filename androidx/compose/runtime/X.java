package androidx.compose.runtime;

import U7.a;
import androidx.collection.P;
import androidx.collection.o0;
import androidx.collection.t;
import androidx.collection.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class x implements o1 {
    public final Set a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public o0 e;
    public final ArrayList f;
    public final P g;
    public final P h;

    public x(Set set0) {
        super();
        this.a = set0;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = new P(0, 1, null);
        this.h = new P(0, 1, null);
    }

    public final void a(int v) {
        ArrayList arrayList0 = this.f;
        if(!arrayList0.isEmpty()) {
            int v2 = 0;
            List list0 = null;
            Object object0 = null;
            Object object1 = null;
            while(true) {
                P p0 = this.h;
                if(v2 >= p0.getSize()) {
                    break;
                }
                if(v <= p0.get(v2)) {
                    Object object2 = arrayList0.remove(v2);
                    int v3 = p0.removeAt(v2);
                    int v4 = this.g.removeAt(v2);
                    if(list0 == null) {
                        list0 = h0.mutableListOf(new Object[]{object2});
                        object1 = new P(0, 1, null);
                        ((P)object1).add(v3);
                        object0 = new P(0, 1, null);
                    }
                    else {
                        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        A.checkNotNull(object1, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        list0.add(object2);
                        ((P)object1).add(v3);
                    }
                    ((P)object0).add(v4);
                }
                else {
                    ++v2;
                }
            }
            if(list0 != null) {
                A.checkNotNull(object0, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                A.checkNotNull(object1, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int v5 = list0.size();
                for(int v1 = 0; v1 < v5 - 1; ++v1) {
                    int v6 = list0.size();
                    for(int v7 = v1 + 1; v7 < v6; ++v7) {
                        int v8 = ((t)object1).get(v1);
                        int v9 = ((t)object1).get(v7);
                        if(v8 < v9 || v9 == v8 && ((t)object0).get(v1) < ((t)object0).get(v7)) {
                            androidx.compose.runtime.A.access$swap(list0, v1, v7);
                            androidx.compose.runtime.A.access$swap(((P)object0), v1, v7);
                            androidx.compose.runtime.A.access$swap(((P)object1), v1, v7);
                        }
                    }
                }
                this.c.addAll(list0);
            }
        }
    }

    public final void b(int v, int v1, int v2, Object object0) {
        this.a(v);
        if(v2 >= 0 && v2 < v) {
            this.f.add(object0);
            this.g.add(v1);
            this.h.add(v2);
            return;
        }
        this.c.add(object0);
    }

    @Override  // androidx.compose.runtime.o1
    public void deactivating(l l0, int v, int v1, int v2) {
        this.b(v, v1, v2, l0);
    }

    public final void dispatchAbandons() {
        Set set0 = this.a;
        if(!set0.isEmpty()) {
            Object object0 = e2.INSTANCE.beginSection("Compose:abandons");
            try {
                Iterator iterator0 = set0.iterator();
                while(iterator0.hasNext()) {
                    Object object1 = iterator0.next();
                    iterator0.remove();
                    ((p1)object1).onAbandoned();
                }
            }
            catch(Throwable throwable0) {
                e2.INSTANCE.endSection(object0);
                throw throwable0;
            }
            e2.INSTANCE.endSection(object0);
        }
    }

    public final void dispatchRememberObservers() {
        this.a(0x80000000);
        ArrayList arrayList0 = this.c;
        Set set0 = this.a;
        if(!arrayList0.isEmpty()) {
            Object object0 = e2.INSTANCE.beginSection("Compose:onForgotten");
            try {
                o0 o00 = this.e;
                int v = arrayList0.size() - 1;
                while(true) {
                    if(-1 >= v) {
                        goto label_22;
                    }
                    Object object1 = arrayList0.get(v);
                    if(object1 instanceof p1) {
                        set0.remove(object1);
                        ((p1)object1).onForgotten();
                    }
                    if(object1 instanceof l) {
                        if(o00 == null || !o00.contains(object1)) {
                            ((l)object1).onDeactivate();
                        }
                        else {
                            ((l)object1).onRelease();
                        }
                    }
                    --v;
                }
            }
            catch(Throwable throwable0) {
            }
            e2.INSTANCE.endSection(object0);
            throw throwable0;
        label_22:
            e2.INSTANCE.endSection(object0);
        }
        ArrayList arrayList1 = this.b;
        if(!arrayList1.isEmpty()) {
            Object object2 = e2.INSTANCE.beginSection("Compose:onRemembered");
            try {
                int v1 = arrayList1.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    p1 p10 = (p1)arrayList1.get(v2);
                    set0.remove(p10);
                    p10.onRemembered();
                }
            }
            catch(Throwable throwable1) {
                e2.INSTANCE.endSection(object2);
                throw throwable1;
            }
            e2.INSTANCE.endSection(object2);
        }
    }

    public final void dispatchSideEffects() {
        ArrayList arrayList0 = this.d;
        if(!arrayList0.isEmpty()) {
            Object object0 = e2.INSTANCE.beginSection("Compose:sideeffects");
            try {
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((a)arrayList0.get(v1)).invoke();
                }
                arrayList0.clear();
            }
            catch(Throwable throwable0) {
                e2.INSTANCE.endSection(object0);
                throw throwable0;
            }
            e2.INSTANCE.endSection(object0);
        }
    }

    @Override  // androidx.compose.runtime.o1
    public void forgetting(p1 p10, int v, int v1, int v2) {
        this.b(v, v1, v2, p10);
    }

    @Override  // androidx.compose.runtime.o1
    public void releasing(l l0, int v, int v1, int v2) {
        o0 o00 = this.e;
        if(o00 == null) {
            o00 = y0.mutableScatterSetOf();
            this.e = o00;
        }
        o00.plusAssign(l0);
        this.b(v, v1, v2, l0);
    }

    @Override  // androidx.compose.runtime.o1
    public void remembering(p1 p10) {
        this.b.add(p10);
    }

    @Override  // androidx.compose.runtime.o1
    public void sideEffect(a a0) {
        this.d.add(a0);
    }
}

