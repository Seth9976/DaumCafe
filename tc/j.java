package Tc;

import Aa.b;
import U7.a;
import U7.l;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class j {
    public static final int $stable;
    public final SnapshotStateList a;

    public j() {
        this(null, 1, null);
    }

    public j(List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.a = N1.toMutableStateList(list0);
    }

    public j(List list0, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        this(list0);
    }

    public final j addAll(List list0) {
        A.checkNotNullParameter(list0, "list");
        return this.update(new f(this, list0, 1));
    }

    public final j addAll(List list0, boolean z) {
        A.checkNotNullParameter(list0, "newItems");
        return this.update(new e(z, this, list0));
    }

    public final Object firstOrNull(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.getItems()) {
            A.reifiedOperationMarker(3, "R");
            if(object0 != null) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static Object firstOrNull$default(j j0, l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: firstOrNull");
        }
        if((v & 1) != 0) {
            A.needClassReification();
            l0 = g.INSTANCE;
        }
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: j0.getItems()) {
            A.reifiedOperationMarker(3, "R");
            if(object1 != null) {
                arrayList0.add(object1);
            }
        }
        for(Object object2: arrayList0) {
            if(((Boolean)l0.invoke(object2)).booleanValue()) {
                return object2;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final SnapshotStateList getItems() {
        return this.a;
    }

    public final j removeAll(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        return this.update(new b(11, this, l0));
    }

    public final j removeAll(List list0) {
        A.checkNotNullParameter(list0, "list");
        return this.update(new f(this, list0, 0));
    }

    public final j replaceAll(List list0, List list1) {
        A.checkNotNullParameter(list0, "fromList");
        A.checkNotNullParameter(list1, "toList");
        return this.update(new d(this, 0, list0, list1));
    }

    public final j replaceIf(l l0, l l1) {
        A.checkNotNullParameter(l0, "predicate");
        A.checkNotNullParameter(l1, "transform");
        A.needClassReification();
        return this.update(new i(this, l0, l1));
    }

    public static j replaceIf$default(j j0, l l0, l l1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceIf");
        }
        if((v & 1) != 0) {
            A.needClassReification();
            l0 = h.INSTANCE;
        }
        A.checkNotNullParameter(l0, "predicate");
        A.checkNotNullParameter(l1, "transform");
        A.needClassReification();
        return j0.update(new i(j0, l0, l1));
    }

    public abstract j update(a arg1);
}

