package androidx.room.util;

import androidx.room.W;
import androidx.room.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final boolean contains(W w0, int v, int v1) {
        A.checkNotNullParameter(w0, "<this>");
        Map map0 = w0.getMigrations();
        if(map0.containsKey(v)) {
            Map map1 = (Map)map0.get(v);
            if(map1 == null) {
                map1 = G0.emptyMap();
            }
            return map1.containsKey(v1);
        }
        return false;
    }

    public static final List findMigrationPath(W w0, int v, int v1) {
        A.checkNotNullParameter(w0, "<this>");
        if(v == v1) {
            return h0.emptyList();
        }
        boolean z = v1 > v;
        List list0 = new ArrayList();
        while(true) {
            if(!z) {
                if(v > v1) {
                    goto label_9;
                }
                break;
            }
            else if(v >= v1) {
                break;
            }
        label_9:
            Pair pair0 = z ? w0.getSortedDescendingNodes$room_runtime_release(v) : w0.getSortedNodes$room_runtime_release(v);
            if(pair0 == null) {
                return null;
            }
            boolean z1 = false;
            Map map0 = (Map)pair0.component1();
            for(Object object0: ((Iterable)pair0.component2())) {
                int v2 = ((Number)object0).intValue();
                if(z) {
                    if(v + 1 > v2 || v2 > v1) {
                        continue;
                    }
                }
                else if(v1 > v2 || v2 >= v) {
                    continue;
                }
                Object object1 = map0.get(v2);
                A.checkNotNull(object1);
                list0.add(object1);
                z1 = true;
                v = v2;
                break;
            }
            if(!z1) {
                return null;
            }
        }
        return list0;
    }

    public static final boolean isMigrationRequired(j j0, int v, int v1) {
        A.checkNotNullParameter(j0, "<this>");
        if(v <= v1 || !j0.allowDestructiveMigrationOnDowngrade) {
            Set set0 = j0.getMigrationNotRequiredFrom$room_runtime_release();
            return j0.requireMigration && (set0 == null || !set0.contains(v));
        }
        return false;
    }
}

