package androidx.compose.foundation.lazy.layout;

import Z7.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;

public abstract class u {
    public static final List calculateLazyLayoutPinnedIndices(J j0, Z z0, m m0) {
        if(!m0.hasIntervals() && z0.isEmpty()) {
            return h0.emptyList();
        }
        List list0 = new ArrayList();
        q q0 = m0.hasIntervals() ? new q(m0.getStart(), Math.min(m0.getEnd(), j0.getItemCount() - 1)) : q.Companion.getEMPTY();
        int v = z0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            W w0 = (W)(((Y)z0.get(v1)));
            int v2 = K.findIndexByKey(j0, w0.getKey(), w0.getIndex());
            if((v2 > q0.getLast() || q0.getFirst() > v2) && v2 >= 0 && v2 < j0.getItemCount()) {
                list0.add(v2);
            }
        }
        int v3 = q0.getFirst();
        int v4 = q0.getLast();
        if(v3 <= v4) {
            while(true) {
                list0.add(v3);
                if(v3 == v4) {
                    break;
                }
                ++v3;
            }
        }
        return list0;
    }
}

