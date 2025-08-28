package androidx.compose.runtime.collection;

import U7.l;
import androidx.collection.ScatterSet;
import java.util.Collection;
import java.util.Set;

public abstract class g {
    public static final boolean fastAny(Set set0, l l0) {
        if(set0 instanceof ScatterSetWrapper) {
            ScatterSet scatterSet0 = ((ScatterSetWrapper)set0).getSet$runtime_release();
            Object[] arr_object = scatterSet0.elements;
            long[] arr_v = scatterSet0.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_17;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L && ((Boolean)l0.invoke(arr_object[(v1 << 3) + v4])).booleanValue()) {
                            return true;
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                    label_17:
                        if(v1 != v) {
                            ++v1;
                            continue;
                        }
                    }
                    break;
                }
            }
        }
        else if(!(set0 instanceof Collection) || !set0.isEmpty()) {
            for(Object object0: set0) {
                if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    public static final void fastForEach(Set set0, l l0) {
        if(set0 instanceof ScatterSetWrapper) {
            ScatterSet scatterSet0 = ((ScatterSetWrapper)set0).getSet$runtime_release();
            Object[] arr_object = scatterSet0.elements;
            long[] arr_v = scatterSet0.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_18;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            l0.invoke(arr_object[(v1 << 3) + v4]);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                    label_18:
                        if(v1 != v) {
                            ++v1;
                            continue;
                        }
                    }
                    break;
                }
            }
        }
        else {
            for(Object object0: set0) {
                l0.invoke(object0);
            }
        }
    }

    public static final Set wrapIntoSet(ScatterSet scatterSet0) {
        return new ScatterSetWrapper(scatterSet0);
    }
}

