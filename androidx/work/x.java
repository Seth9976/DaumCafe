package androidx.work;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public final class X {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;

    public X(W w0) {
        super();
        this.a = w0.a;
        this.b = w0.b;
        this.c = w0.c;
        this.d = w0.d;
    }

    public static X fromIds(List list0) {
        return W.fromIds(list0).build();
    }

    public static X fromIds(UUID[] arr_uUID) {
        return X.fromIds(Arrays.asList(arr_uUID));
    }

    public static X fromStates(List list0) {
        return W.fromStates(list0).build();
    }

    public static X fromStates(WorkInfo.State[] arr_workInfo$State) {
        return W.fromStates(Arrays.asList(arr_workInfo$State)).build();
    }

    public static X fromTags(List list0) {
        return W.fromTags(list0).build();
    }

    public static X fromTags(String[] arr_s) {
        return X.fromTags(Arrays.asList(arr_s));
    }

    public static X fromUniqueWorkNames(List list0) {
        return W.fromUniqueWorkNames(list0).build();
    }

    public static X fromUniqueWorkNames(String[] arr_s) {
        return W.fromUniqueWorkNames(Arrays.asList(arr_s)).build();
    }

    public List getIds() {
        return this.a;
    }

    public List getStates() {
        return this.d;
    }

    public List getTags() {
        return this.c;
    }

    public List getUniqueWorkNames() {
        return this.b;
    }
}

