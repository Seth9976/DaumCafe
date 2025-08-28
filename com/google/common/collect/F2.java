package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map.Entry;

public final class f2 {
    public final ArrayList a;

    public f2() {
        super();
        this.a = p3.newArrayList();
    }

    public ImmutableRangeMap build() {
        H5 h50 = Range.rangeLexOrdering().onKeys();
        ArrayList arrayList0 = this.a;
        Collections.sort(arrayList0, h50);
        R1 r10 = new R1(arrayList0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        R1 r11 = new R1(arrayList0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        for(int v = 0; v < arrayList0.size(); ++v) {
            Range range0 = (Range)((Map.Entry)arrayList0.get(v)).getKey();
            if(v > 0) {
                Range range1 = (Range)((Map.Entry)arrayList0.get(v - 1)).getKey();
                if(range0.isConnected(range1) && !range0.intersection(range1).isEmpty()) {
                    String s = String.valueOf(range1);
                    String s1 = String.valueOf(range0);
                    throw new IllegalArgumentException(a.n("Overlapping ranges: range ", s1.length() + (s.length() + 0x2F), s, " overlaps with entry ", s1));
                }
            }
            r10.add(range0);
            r11.add(((Map.Entry)arrayList0.get(v)).getValue());
        }
        return new ImmutableRangeMap(r10.build(), r11.build());
    }

    public f2 put(Range range0, Object object0) {
        j0.checkNotNull(range0);
        j0.checkNotNull(object0);
        j0.checkArgument(!range0.isEmpty(), "Range must not be empty, but was %s", range0);
        Map.Entry map$Entry0 = T4.immutableEntry(range0, object0);
        this.a.add(map$Entry0);
        return this;
    }

    public f2 putAll(M5 m50) {
        for(Object object0: m50.asMapOfRanges().entrySet()) {
            this.put(((Range)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        return this;
    }
}

