package androidx.compose.ui.text.font;

import B.e;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class P {
    public static final int $stable;
    public final ArrayList a;
    public final boolean b;

    public P(L[] arr_l) {
        super();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        boolean z = false;
        for(int v = 0; v < arr_l.length; ++v) {
            L l0 = arr_l[v];
            String s = l0.getAxisName();
            Object object0 = linkedHashMap0.get(s);
            if(object0 == null) {
                object0 = new ArrayList();
                linkedHashMap0.put(s, object0);
            }
            ((List)object0).add(l0);
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: linkedHashMap0.entrySet()) {
            String s1 = (String)((Map.Entry)object1).getKey();
            List list0 = (List)((Map.Entry)object1).getValue();
            if(list0.size() != 1) {
                throw new IllegalArgumentException(j0.q(e.y("\'", s1, "\' must be unique. Actual [ ["), s0.joinToString$default(list0, null, null, null, 0, null, null, 0x3F, null), ']').toString());
            }
            n0.addAll(arrayList0, list0);
        }
        ArrayList arrayList1 = new ArrayList(arrayList0);
        this.a = arrayList1;
        int v1 = arrayList1.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(((L)arrayList1.get(v2)).getNeedsDensity()) {
                z = true;
                break;
            }
        }
        this.b = z;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof P ? A.areEqual(this.a, ((P)object0).a) : false;
    }

    public final boolean getNeedsDensity$ui_text_release() {
        return this.b;
    }

    public final List getSettings() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

