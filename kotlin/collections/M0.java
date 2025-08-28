package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.A;

public class m0 extends l0 {
    public m0() {
        super();
    }

    public static void sort(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        if(list0.size() > 1) {
            Collections.sort(list0);
        }
    }

    public static void sortWith(List list0, Comparator comparator0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(list0.size() > 1) {
            Collections.sort(list0, comparator0);
        }
    }
}

