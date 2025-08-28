package C;

import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.l;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;

public final class e implements i {
    public final i a;

    public e(i i0) {
        this.a = i0;
        super();
    }

    public g restore(Object object0) {
        i i0;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        int v = ((Number)((List)object0).get(0)).intValue();
        int v1 = ((Number)((List)object0).get(1)).intValue();
        int v2 = ((Number)((List)object0).get(2)).intValue();
        List list0 = f0.createListBuilder();
        int v3;
        for(v3 = 3; true; ++v3) {
            i0 = this.a;
            if(v3 >= v1 + 3) {
                break;
            }
            Object object1 = i0.restore(((List)object0).get(v3));
            A.checkNotNull(object1);
            list0.add(object1);
        }
        List list1 = f0.build(list0);
        List list2 = f0.createListBuilder();
        while(v3 < v1 + v2 + 3) {
            Object object2 = i0.restore(((List)object0).get(v3));
            A.checkNotNull(object2);
            list2.add(object2);
            ++v3;
        }
        return new g(list1, f0.build(list2), v);
    }

    @Override  // androidx.compose.runtime.saveable.i
    public Object restore(Object object0) {
        return this.restore(object0);
    }

    public Object save(l l0, g g0) {
        i i0;
        List list0 = f0.createListBuilder();
        list0.add(g0.a);
        list0.add(g0.b.size());
        list0.add(g0.c.size());
        SnapshotStateList snapshotStateList0 = g0.b;
        int v = snapshotStateList0.size();
        for(int v2 = 0; true; ++v2) {
            i0 = this.a;
            if(v2 >= v) {
                break;
            }
            list0.add(i0.save(l0, snapshotStateList0.get(v2)));
        }
        SnapshotStateList snapshotStateList1 = g0.c;
        int v3 = snapshotStateList1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            list0.add(i0.save(l0, snapshotStateList1.get(v1)));
        }
        return f0.build(list0);
    }

    @Override  // androidx.compose.runtime.saveable.i
    public Object save(l l0, Object object0) {
        return this.save(l0, ((g)object0));
    }
}

