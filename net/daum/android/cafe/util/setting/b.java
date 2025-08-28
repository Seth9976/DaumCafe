package net.daum.android.cafe.util.setting;

import U7.l;
import java.util.List;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;

public interface b {
    Object find(l arg1, d arg2);

    Object get(String arg1, d arg2);

    h getAll();

    Object insertAll(List arg1, InsertPolicy arg2, d arg3);

    static Object insertAll$default(b b0, List list0, InsertPolicy insertPolicy0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertAll");
        }
        if((v & 2) != 0) {
            insertPolicy0 = InsertPolicy.DROP_OLDEST;
        }
        return ((DataStoreAdapterImpl)b0).insertAll(list0, insertPolicy0, d0);
    }

    Object insertOrReplace(e arg1, InsertPolicy arg2, d arg3);

    static Object insertOrReplace$default(b b0, e e0, InsertPolicy insertPolicy0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertOrReplace");
        }
        if((v & 2) != 0) {
            insertPolicy0 = InsertPolicy.DROP_OLDEST;
        }
        return ((DataStoreAdapterImpl)b0).insertOrReplace(e0, insertPolicy0, d0);
    }

    Object remove(String arg1, d arg2);

    Object removeAll(l arg1, d arg2);

    static Object removeAll$default(b b0, l l0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeAll");
        }
        if((v & 1) != 0) {
            l0 = null;
        }
        return ((DataStoreAdapterImpl)b0).removeAll(l0, d0);
    }

    void runWithScope(l arg1);
}

