package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;

public class i0 extends h0 {
    public i0() {
        super();
    }

    public static int collectionSizeOrDefault(Iterable iterable0, int v) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? ((Collection)iterable0).size() : v;
    }

    public static final Integer collectionSizeOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? ((Collection)iterable0).size() : null;
    }

    public static List flatten(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            n0.addAll(list0, ((Iterable)object0));
        }
        return list0;
    }

    public static final Pair unzip(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        ArrayList arrayList0 = new ArrayList(v);
        ArrayList arrayList1 = new ArrayList(v);
        for(Object object0: iterable0) {
            arrayList0.add(((Pair)object0).getFirst());
            arrayList1.add(((Pair)object0).getSecond());
        }
        return t.to(arrayList0, arrayList1);
    }
}

