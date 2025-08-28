package androidx.compose.runtime.collection;

import U7.l;
import androidx.collection.l0;
import androidx.collection.o0;
import androidx.collection.x0;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;

public final class h {
    public static final int $stable = 8;
    public final l0 a;

    public h() {
        super();
        this.a = x0.mutableScatterMapOf();
    }

    public final void add(Object object0, Object object1) {
        l0 l00 = this.a;
        int v = l00.findInsertIndex(object0);
        Object object2 = v >= 0 ? null : l00.values[v];
        if(object2 != null) {
            if(object2 instanceof o0) {
                A.checkNotNull(object2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>");
                ((o0)object2).add(object1);
                object1 = object2;
            }
            else if(object2 == object1) {
                object1 = object2;
            }
            else {
                o0 o00 = new o0(0, 1, null);
                A.checkNotNull(object2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0");
                o00.add(object2);
                o00.add(object1);
                object1 = o00;
            }
        }
        if(v < 0) {
            l00.keys[~v] = object0;
            l00.values[~v] = object1;
            return;
        }
        l00.values[v] = object1;
    }

    public final boolean anyScopeOf(Object object0, l l0) {
        Object object1 = this.getMap().get(object0);
        if(object1 != null) {
            if(!(object1 instanceof o0)) {
                return ((Boolean)l0.invoke(object1)).booleanValue();
            }
            Object[] arr_object = ((o0)object1).elements;
            long[] arr_v = ((o0)object1).metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_19;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L && ((Boolean)l0.invoke(arr_object[(v1 << 3) + v4])).booleanValue()) {
                            return true;
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                    label_19:
                        if(v1 != v) {
                            ++v1;
                            continue;
                        }
                    }
                    return false;
                }
                return ((Boolean)l0.invoke(object1)).booleanValue();
            }
        }
        return false;
    }

    public final Map asMap() {
        Set set0;
        Map map0 = new HashMap();
        Object[] arr_object = this.a.keys;
        Object[] arr_object1 = this.a.values;
        long[] arr_v = this.a.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            Object object0 = arr_object[v5];
                            Object object1 = arr_object1[v5];
                            A.checkNotNull(object0, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4");
                            if(object1 instanceof o0) {
                                A.checkNotNull(object1, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4>");
                                set0 = ((o0)object1).asSet();
                            }
                            else {
                                A.checkNotNull(object1, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4");
                                set0 = T0.mutableSetOf(new Object[]{object1});
                            }
                            map0.put(object0, set0);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_28;
                    }
                    break;
                }
            label_28:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        return map0;
    }

    public final void clear() {
        this.a.clear();
    }

    public final boolean contains(Object object0) {
        return this.a.containsKey(object0);
    }

    public final void forEachScopeOf(Object object0, l l0) {
        Object object1 = this.getMap().get(object0);
        if(object1 != null) {
            if(object1 instanceof o0) {
                Object[] arr_object = ((o0)object1).elements;
                long[] arr_v = ((o0)object1).metadata;
                int v = arr_v.length - 2;
                if(v >= 0) {
                    int v1 = 0;
                    while(true) {
                        long v2 = arr_v[v1];
                        if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                            goto label_19;
                        }
                        int v3 = 8 - (~(v1 - v) >>> 0x1F);
                        for(int v4 = 0; v4 < v3; ++v4) {
                            if((0xFFL & v2) < 0x80L) {
                                l0.invoke(arr_object[(v1 << 3) + v4]);
                            }
                            v2 >>= 8;
                        }
                        if(v3 == 8) {
                        label_19:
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
                l0.invoke(object1);
            }
        }
    }

    public final l0 getMap() {
        return this.a;
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final boolean remove(Object object0, Object object1) {
        l0 l00 = this.a;
        Object object2 = l00.get(object0);
        if(object2 == null) {
            return false;
        }
        if(object2 instanceof o0) {
            boolean z = ((o0)object2).remove(object1);
            if(z && ((o0)object2).isEmpty()) {
                l00.remove(object0);
            }
            return z;
        }
        if(A.areEqual(object2, object1)) {
            l00.remove(object0);
            return true;
        }
        return false;
    }

    public final void removeScope(Object object0) {
        boolean z;
        l0 l00 = this.a;
        long[] arr_v = l00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            Object object1 = l00.keys[v5];
                            Object object2 = l00.values[v5];
                            if(object2 instanceof o0) {
                                A.checkNotNull(object2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                                ((o0)object2).remove(object0);
                                z = ((o0)object2).isEmpty();
                            }
                            else {
                                z = object2 == object0;
                            }
                            if(z) {
                                l00.removeValueAt(v5);
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_26;
                    }
                    break;
                }
            label_26:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
    }

    public final void removeScopeIf(l l0) {
        int v15;
        long[] arr_v3;
        boolean z;
        int v14;
        int v13;
        int v9;
        long[] arr_v2;
        l0 l00 = this.getMap();
        long[] arr_v = l00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                    arr_v3 = arr_v;
                }
                else {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    int v4 = 0;
                    while(v4 < v3) {
                        if((v2 & 0xFFL) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            Object object0 = l00.keys[v5];
                            Object object1 = l00.values[v5];
                            if(object1 instanceof o0) {
                                A.checkNotNull(object1, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                o0 o00 = (o0)object1;
                                Object[] arr_object = o00.elements;
                                long[] arr_v1 = o00.metadata;
                                int v6 = arr_v1.length - 2;
                                arr_v2 = arr_v;
                                if(v6 >= 0) {
                                    int v7 = 0;
                                    while(true) {
                                        long v8 = arr_v1[v7];
                                        v9 = v3;
                                        if((~v8 << 7 & v8 & 0x8080808080808080L) == 0x8080808080808080L) {
                                            goto label_43;
                                        }
                                        int v10 = 8 - (~(v7 - v6) >>> 0x1F);
                                        int v11 = 0;
                                        while(v11 < v10) {
                                            if((v8 & 0xFFL) < 0x80L) {
                                                int v12 = (v7 << 3) + v11;
                                                v13 = v1;
                                                if(((Boolean)l0.invoke(arr_object[v12])).booleanValue()) {
                                                    o00.removeElementAt(v12);
                                                }
                                            }
                                            else {
                                                v13 = v1;
                                            }
                                            v8 >>= 8;
                                            ++v11;
                                            v1 = v13;
                                        }
                                        v14 = v1;
                                        if(v10 == 8) {
                                            goto label_44;
                                        label_43:
                                            v14 = v1;
                                        label_44:
                                            if(v7 != v6) {
                                                ++v7;
                                                v3 = v9;
                                                v1 = v14;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                }
                                else {
                                    v14 = v1;
                                    v9 = v3;
                                }
                                z = o00.isEmpty();
                            }
                            else {
                                arr_v2 = arr_v;
                                v14 = v1;
                                v9 = v3;
                                A.checkNotNull(object1, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                z = ((Boolean)l0.invoke(object1)).booleanValue();
                            }
                            if(z) {
                                l00.removeValueAt(v5);
                            }
                        }
                        else {
                            arr_v2 = arr_v;
                            v14 = v1;
                            v9 = v3;
                        }
                        v2 >>= 8;
                        ++v4;
                        arr_v = arr_v2;
                        v3 = v9;
                        v1 = v14;
                    }
                    arr_v3 = arr_v;
                    if(v3 != 8) {
                        break;
                    }
                }
                v15 = v1;
                if(v15 == v) {
                    break;
                }
                v1 = v15 + 1;
                arr_v = arr_v3;
            }
        }
    }

    public final void set(Object object0, Object object1) {
        this.a.set(object0, object1);
    }
}

