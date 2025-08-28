package kotlin.collections;

import Z7.q;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public class o0 extends n0 {
    public o0() {
        super();
    }

    public static final int access$reverseElementIndex(List list0, int v) {
        if(v >= 0 && v <= h0.getLastIndex(list0)) {
            return h0.getLastIndex(list0) - v;
        }
        StringBuilder stringBuilder0 = d.f(v, "Element index ", " must be in range [");
        stringBuilder0.append(new q(0, h0.getLastIndex(list0)));
        stringBuilder0.append("].");
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static final int access$reverseIteratorIndex(List list0, int v) {
        return h0.getLastIndex(list0) - v;
    }

    public static final int access$reversePositionIndex(List list0, int v) {
        if(v >= 0 && v <= list0.size()) {
            return list0.size() - v;
        }
        StringBuilder stringBuilder0 = d.f(v, "Position index ", " must be in range [");
        stringBuilder0.append(new q(0, list0.size()));
        stringBuilder0.append("].");
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static List asReversed(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return new P0(list0);
    }

    public static List asReversedMutable(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return new N0(list0);
    }
}

