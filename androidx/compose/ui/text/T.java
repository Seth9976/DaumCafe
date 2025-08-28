package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;

public abstract class t {
    public static final List access$getLocalPlaceholders(List list0, int v, int v1) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v2 = list0.size();
        for(int v4 = 0; v4 < v2; ++v4) {
            Object object0 = list0.get(v4);
            if(AnnotatedStringKt.intersect(v, v1, ((g)object0).getStart(), ((g)object0).getEnd())) {
                arrayList0.add(object0);
            }
        }
        List list1 = new ArrayList(arrayList0.size());
        int v5 = arrayList0.size();
        for(int v3 = 0; v3 < v5; ++v3) {
            g g0 = (g)arrayList0.get(v3);
            if(v > g0.getStart() || g0.getEnd() > v1) {
                throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
            }
            ((ArrayList)list1).add(new g(g0.getItem(), g0.getStart() - v, g0.getEnd() - v));
        }
        return list1;
    }
}

