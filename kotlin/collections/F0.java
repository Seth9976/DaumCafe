package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.A;

public class f0 {
    public f0() {
        super();
    }

    public static List build(List list0) {
        A.checkNotNullParameter(list0, "builder");
        return ((ListBuilder)list0).build();
    }

    public static final Object[] copyToArrayOfAny(Object[] arr_object, boolean z) {
        A.checkNotNullParameter(arr_object, "<this>");
        Class class0 = Object[].class;
        if(!z || !A.areEqual(arr_object.getClass(), class0)) {
            arr_object = Arrays.copyOf(arr_object, arr_object.length, class0);
            A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
        }
        return arr_object;
    }

    public static List createListBuilder() {
        return new ListBuilder(0, 1, null);
    }

    public static List createListBuilder(int v) {
        return new ListBuilder(v);
    }

    public static List listOf(Object object0) [...] // Inlined contents

    public static List shuffled(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        List list0 = s0.toMutableList(iterable0);
        Collections.shuffle(list0);
        return list0;
    }

    public static final List shuffled(Iterable iterable0, Random random0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(random0, "random");
        List list0 = s0.toMutableList(iterable0);
        Collections.shuffle(list0, random0);
        return list0;
    }

    public static Object[] terminateCollectionToArray(int v, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        if(v < arr_object.length) {
            arr_object[v] = null;
        }
        return arr_object;
    }
}

