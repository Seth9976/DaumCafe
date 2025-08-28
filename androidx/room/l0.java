package androidx.room;

import C1.m;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.TreeMap;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l0 {
    public l0(s s0) {
        super();
    }

    public final m0 acquire(String s, int v) {
        m0 m00;
        A.checkNotNullParameter(s, "query");
        TreeMap treeMap0 = m0.queryPool;
        __monitor_enter(treeMap0);
        try {
            Map.Entry map$Entry0 = treeMap0.ceilingEntry(v);
            if(map$Entry0 != null) {
                treeMap0.remove(map$Entry0.getKey());
                m00 = (m0)map$Entry0.getValue();
                m00.init(s, v);
                A.checkNotNull(m00);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(treeMap0);
            throw throwable0;
        }
    label_13:
        __monitor_exit(treeMap0);
        return m00;
    label_15:
        __monitor_exit(treeMap0);
        m0 m01 = new m0(v, null);
        m01.init(s, v);
        return m01;
    }

    public final m0 copyFrom(m m0) {
        A.checkNotNullParameter(m0, "supportSQLiteQuery");
        m0 m00 = this.acquire(m0.getSql(), m0.getArgCount());
        m0.bindTo(new k0(m00));
        return m00;
    }

    public static void getDESIRED_POOL_SIZE$annotations() {
    }

    public static void getPOOL_LIMIT$annotations() {
    }

    public static void getQueryPool$annotations() {
    }

    public final void prunePoolLocked$room_runtime_release() {
        TreeMap treeMap0 = m0.queryPool;
        if(treeMap0.size() > 15) {
            int v = treeMap0.size() - 10;
            Iterator iterator0 = treeMap0.descendingKeySet().iterator();
            A.checkNotNullExpressionValue(iterator0, "iterator(...)");
            while(v > 0) {
                iterator0.next();
                iterator0.remove();
                --v;
            }
        }
    }
}

