package androidx.compose.ui.modifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.jvm.internal.K;
import kotlin.t;

public abstract class h {
    public static final f modifierLocalMapOf() {
        return b.INSTANCE;
    }

    public static final f modifierLocalMapOf(c c0) {
        return new m(c0);
    }

    public static final f modifierLocalMapOf(c c0, c c1, c[] arr_c) {
        Pair pair0 = t.to(c0, null);
        K k0 = new K(2);
        k0.add(t.to(c1, null));
        ArrayList arrayList0 = new ArrayList(arr_c.length);
        for(int v = 0; v < arr_c.length; ++v) {
            arrayList0.add(t.to(arr_c[v], null));
        }
        k0.addSpread(arrayList0.toArray(new Pair[0]));
        return new k(pair0, ((Pair[])k0.toArray(new Pair[k0.size()])));
    }

    public static final f modifierLocalMapOf(Pair pair0) {
        f f0 = new m(((c)pair0.getFirst()));
        ((m)f0).set$ui_release(((c)pair0.getFirst()), pair0.getSecond());
        return f0;
    }

    public static final f modifierLocalMapOf(Pair pair0, Pair pair1, Pair[] arr_pair) {
        K k0 = new K(2);
        k0.add(pair1);
        k0.addSpread(arr_pair);
        return new k(pair0, ((Pair[])k0.toArray(new Pair[k0.size()])));
    }

    @kotlin.f
    public static final f modifierLocalMapOf(c[] arr_c) {
        switch(arr_c.length) {
            case 0: {
                return b.INSTANCE;
            }
            case 1: {
                return new m(((c)b0.first(arr_c)));
            }
            default: {
                Pair pair0 = t.to(b0.first(arr_c), null);
                List list0 = b0.drop(arr_c, 1);
                ArrayList arrayList0 = new ArrayList(list0.size());
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    arrayList0.add(t.to(((c)list0.get(v1)), null));
                }
                Pair[] arr_pair = (Pair[])arrayList0.toArray(new Pair[0]);
                return new k(pair0, ((Pair[])Arrays.copyOf(arr_pair, arr_pair.length)));
            }
        }
    }

    @kotlin.f
    public static final f modifierLocalMapOf(Pair[] arr_pair) {
        switch(arr_pair.length) {
            case 0: {
                return b.INSTANCE;
            }
            case 1: {
                return new k(((Pair)b0.first(arr_pair)), new Pair[0]);
            }
            default: {
                Pair pair0 = (Pair)b0.first(arr_pair);
                Pair[] arr_pair1 = (Pair[])b0.drop(arr_pair, 1).toArray(new Pair[0]);
                return new k(pair0, ((Pair[])Arrays.copyOf(arr_pair1, arr_pair1.length)));
            }
        }
    }
}

