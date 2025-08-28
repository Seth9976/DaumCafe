package androidx.room;

import U7.l;
import androidx.lifecycle.S;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.A;

public final class u {
    public final RoomDatabase a;
    public final Set b;

    public u(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "database");
        super();
        this.a = roomDatabase0;
        Set set0 = Collections.newSetFromMap(new IdentityHashMap());
        A.checkNotNullExpressionValue(set0, "newSetFromMap(...)");
        this.b = set0;
    }

    public final S create(String[] arr_s, boolean z, l l0) {
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(l0, "lambdaFunction");
        return new a0(this.a, this, z, arr_s, l0);
    }

    public final S create(String[] arr_s, boolean z, Callable callable0) {
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(callable0, "callableFunction");
        return new K(this.a, this, z, arr_s, callable0);
    }

    public final Set getLiveDataSet$room_runtime_release() {
        return this.b;
    }

    public final void onActive(S s0) {
        A.checkNotNullParameter(s0, "liveData");
        this.b.add(s0);
    }

    public final void onInactive(S s0) {
        A.checkNotNullParameter(s0, "liveData");
        this.b.remove(s0);
    }
}

