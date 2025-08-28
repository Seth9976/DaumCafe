package kotlin.collections;

import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public final boolean entryEquals$kotlin_stdlib(Map.Entry map$Entry0, Object object0) {
        A.checkNotNullParameter(map$Entry0, "e");
        return object0 instanceof Map.Entry ? A.areEqual(map$Entry0.getKey(), ((Map.Entry)object0).getKey()) && A.areEqual(map$Entry0.getValue(), ((Map.Entry)object0).getValue()) : false;
    }

    public final int entryHashCode$kotlin_stdlib(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "e");
        Object object0 = map$Entry0.getKey();
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        Object object1 = map$Entry0.getValue();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 ^ v;
    }

    public final String entryToString$kotlin_stdlib(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "e");
        return map$Entry0.getKey() + '=' + map$Entry0.getValue();
    }
}

