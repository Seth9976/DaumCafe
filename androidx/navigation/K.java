package androidx.navigation;

import U7.l;
import androidx.core.os.f;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.I0;
import kotlin.jvm.internal.A;

public final class k {
    public int a;
    public final LinkedHashMap b;
    public V c;

    public k() {
        super();
        this.b = new LinkedHashMap();
    }

    public final j build$navigation_common_release() {
        int v = this.a;
        V v1 = this.c;
        LinkedHashMap linkedHashMap0 = this.b;
        if(linkedHashMap0.isEmpty()) {
            return new j(v, v1, null);
        }
        Pair[] arr_pair = (Pair[])I0.toList(linkedHashMap0).toArray(new Pair[0]);
        return new j(v, v1, f.bundleOf(((Pair[])Arrays.copyOf(arr_pair, arr_pair.length))));
    }

    public final Map getDefaultArguments() {
        return this.b;
    }

    public final int getDestinationId() {
        return this.a;
    }

    public final void navOptions(l l0) {
        A.checkNotNullParameter(l0, "optionsBuilder");
        NavOptionsBuilder navOptionsBuilder0 = new NavOptionsBuilder();
        l0.invoke(navOptionsBuilder0);
        this.c = navOptionsBuilder0.build$navigation_common_release();
    }

    public final void setDestinationId(int v) {
        this.a = v;
    }
}

