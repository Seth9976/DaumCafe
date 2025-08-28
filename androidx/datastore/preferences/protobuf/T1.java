package androidx.datastore.preferences.protobuf;

import java.util.List;

public final class t1 implements s1 {
    @Override  // androidx.datastore.preferences.protobuf.s1
    public void makeImmutableListAt(Object object0, long v) {
        ((e)(((i1)D2.c.getObject(object0, v)))).makeImmutable();
    }

    @Override  // androidx.datastore.preferences.protobuf.s1
    public void mergeListsAt(Object object0, Object object1, long v) {
        i1 i10 = (i1)D2.c.getObject(object0, v);
        i1 i11 = (i1)D2.c.getObject(object1, v);
        int v1 = i10.size();
        int v2 = i11.size();
        if(v1 > 0 && v2 > 0) {
            if(!((e)i10).isModifiable()) {
                i10 = i10.mutableCopyWithCapacity(v2 + v1);
            }
            i10.addAll(i11);
        }
        if(v1 > 0) {
            i11 = i10;
        }
        D2.v(object0, v, i11);
    }

    @Override  // androidx.datastore.preferences.protobuf.s1
    public List mutableListAt(Object object0, long v) {
        List list0 = (e)(((i1)D2.c.getObject(object0, v)));
        if(!((e)list0).isModifiable()) {
            int v1 = list0.size();
            list0 = ((i1)list0).mutableCopyWithCapacity((v1 == 0 ? 10 : v1 * 2));
            D2.v(object0, v, list0);
        }
        return list0;
    }
}

