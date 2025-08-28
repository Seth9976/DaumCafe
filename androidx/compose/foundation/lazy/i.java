package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;

public abstract class i {
    public static final p findOrComposeLazyListHeader(List list0, q q0, List list1, int v, int v1, int v2) {
        int v3 = ((p)s0.first(list0)).getIndex();
        int v4 = list1.size();
        int v5 = -1;
        int v6 = -1;
        int v7 = 0;
        while(v7 < v4 && ((Number)list1.get(v7)).intValue() <= v3) {
            v6 = ((Number)list1.get(v7)).intValue();
            ++v7;
            Object object0 = v7 < 0 || v7 > h0.getLastIndex(list1) ? -1 : list1.get(v7);
            v5 = ((Number)object0).intValue();
        }
        int v8 = list0.size();
        int v9 = 0x80000000;
        int v10 = 0x80000000;
        int v11 = -1;
        for(int v12 = 0; v12 < v8; ++v12) {
            p p0 = (p)list0.get(v12);
            if(p0.getIndex() == v6) {
                v9 = p0.getOffset();
                v11 = v12;
            }
            else if(p0.getIndex() == v5) {
                v10 = p0.getOffset();
            }
        }
        if(v6 == -1) {
            return null;
        }
        p p1 = q.getAndMeasure-0kLqBqw$default(q0, v6, 0L, 2, null);
        p1.setNonScrollableItem(true);
        int v13 = v9 == 0x80000000 ? -v : Math.max(-v, v9);
        if(v10 != 0x80000000) {
            v13 = Math.min(v13, v10 - p1.getSize());
        }
        p1.position(v13, v1, v2);
        if(v11 != -1) {
            list0.set(v11, p1);
            return p1;
        }
        list0.add(0, p1);
        return p1;
    }
}

