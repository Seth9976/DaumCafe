package a1;

import androidx.datastore.preferences.core.c;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.t;

public abstract class g {
    public static final f actionParametersOf(e[] arr_e) {
        return g.mutableActionParametersOf(((e[])Arrays.copyOf(arr_e, arr_e.length)));
    }

    public static final j mutableActionParametersOf(e[] arr_e) {
        ArrayList arrayList0 = new ArrayList(arr_e.length);
        for(int v = 0; v < arr_e.length; ++v) {
            e e0 = arr_e[v];
            arrayList0.add(t.to(e0.getKey$glance_release(), e0.getValue$glance_release()));
        }
        Pair[] arr_pair = (Pair[])arrayList0.toArray(new Pair[0]);
        return new j(G0.mutableMapOf(((Pair[])Arrays.copyOf(arr_pair, arr_pair.length))));
    }

    public static final j toMutableParameters(f f0) {
        return new j(G0.toMutableMap(f0.asMap()));
    }

    public static final f toParameters(f f0) {
        return g.toMutableParameters(f0);
    }

    public static final d toParametersKey(c c0) {
        return new d(c0.getName());
    }
}

