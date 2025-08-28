package androidx.compose.ui.semantics;

import U7.l;
import Z7.B;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.w;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.i0;
import kotlin.t;

public abstract class q {
    public static final AtomicInteger a;

    static {
        q.a = new AtomicInteger(0);
    }

    public static final void access$addSemanticsPropertiesFrom(N0 n00, o o0) {
        w1 w10 = n00.getProperties();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(o0, 10)), 16));
        for(Object object0: o0) {
            Pair pair0 = t.to(((SemanticsPropertyKey)((Map.Entry)object0).getKey()).getName(), ((Map.Entry)object0).getValue());
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        w10.set("properties", linkedHashMap0);
    }

    public static final w clearAndSetSemantics(w w0, l l0) {
        return w0.then(new ClearAndSetSemanticsElement(l0));
    }

    public static final int generateSemanticsId() {
        return q.a.addAndGet(1);
    }

    public static final w semantics(w w0, boolean z, l l0) {
        return w0.then(new AppendedSemanticsElement(z, l0));
    }

    public static w semantics$default(w w0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return q.semantics(w0, z, l0);
    }
}

