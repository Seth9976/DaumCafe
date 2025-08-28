package androidx.room;

import java.util.Set;
import kotlin.jvm.internal.A;

public abstract class x {
    public final String[] a;

    public x(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "tables");
        super();
        this.a = arr_s;
    }

    public final String[] getTables$room_runtime_release() {
        return this.a;
    }

    public boolean isRemote$room_runtime_release() {
        return false;
    }

    public abstract void onInvalidated(Set arg1);
}

