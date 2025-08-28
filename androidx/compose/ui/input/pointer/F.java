package androidx.compose.ui.input.pointer;

import androidx.collection.U;
import androidx.collection.c0;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.v;
import java.util.List;
import kotlin.jvm.internal.A;

public final class f {
    public static final int $stable = 8;
    public final N a;
    public final k b;
    public final U c;

    public f(N n0) {
        super();
        this.a = n0;
        this.b = new k();
        this.c = new U(10);
    }

    public final void addHitPath-QJqDSyo(long v, List list0, boolean z) {
        Object object1;
        k k0 = this.b;
        U u0 = this.c;
        u0.clear();
        int v1 = list0.size();
        k k1 = k0;
        int v2 = 0;
        boolean z1 = true;
        while(v2 < v1) {
            v v3 = (v)list0.get(v2);
            if(z1) {
                e e0 = k1.getChildren();
                int v4 = e0.getSize();
                if(v4 > 0) {
                    Object[] arr_object = e0.getContent();
                    int v5 = 0;
                    while(true) {
                        Object object0 = arr_object[v5];
                        if(A.areEqual(((j)object0).getModifierNode(), v3)) {
                            object1 = object0;
                            goto label_23;
                        }
                        if(v5 + 1 >= v4) {
                            break;
                        }
                        ++v5;
                    }
                }
                object1 = null;
            label_23:
                if(((j)object1) == null) {
                    z1 = false;
                }
                else {
                    ((j)object1).markIsIn();
                    ((j)object1).getPointerIds().add-0FcD4WY(v);
                    Object object2 = u0.get(v);
                    if(object2 == null) {
                        object2 = new c0(0, 1, null);
                        u0.set(v, object2);
                    }
                    ((c0)object2).add(((j)object1));
                    k1 = (j)object1;
                    goto label_43;
                }
            }
            j j0 = new j(v3);
            j0.getPointerIds().add-0FcD4WY(v);
            Object object3 = u0.get(v);
            if(object3 == null) {
                object3 = new c0(0, 1, null);
                u0.set(v, object3);
            }
            ((c0)object3).add(j0);
            k1.getChildren().add(j0);
            k1 = j0;
        label_43:
            ++v2;
        }
        if(z) {
            long[] arr_v = u0.keys;
            Object[] arr_object1 = u0.values;
            long[] arr_v1 = u0.metadata;
            int v6 = arr_v1.length - 2;
            if(v6 >= 0) {
                int v7 = 0;
                while(true) {
                    long v8 = arr_v1[v7];
                    if((~v8 << 7 & v8 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v9 = 8 - (~(v7 - v6) >>> 0x1F);
                        for(int v10 = 0; v10 < v9; ++v10) {
                            if((0xFFL & v8) < 0x80L) {
                                int v11 = (v7 << 3) + v10;
                                k0.removeInvalidPointerIdsAndChanges(arr_v[v11], ((c0)arr_object1[v11]));
                            }
                            v8 >>= 8;
                        }
                        if(v9 == 8) {
                            goto label_64;
                        }
                        break;
                    }
                label_64:
                    if(v7 == v6) {
                        break;
                    }
                    ++v7;
                }
            }
        }
    }

    public static void addHitPath-QJqDSyo$default(f f0, long v, List list0, boolean z, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z = false;
        }
        f0.addHitPath-QJqDSyo(v, list0, z);
    }

    public final void clearPreviouslyHitModifierNodeCache() {
        this.b.clear();
    }

    public final boolean dispatchChanges(g g0, boolean z) {
        k k0 = this.b;
        N n0 = this.a;
        if(!k0.buildCache(g0.getChanges(), n0, g0, z)) {
            return false;
        }
        boolean z1 = k0.dispatchMainEventPass(g0.getChanges(), n0, g0, z);
        return k0.dispatchFinalEventPass(g0) || z1;
    }

    public static boolean dispatchChanges$default(f f0, g g0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return f0.dispatchChanges(g0, z);
    }

    public final k getRoot$ui_release() {
        return this.b;
    }

    public final void processCancel() {
        this.b.dispatchCancel();
        this.clearPreviouslyHitModifierNodeCache();
    }

    public final void removeDetachedPointerInputNodes() {
        this.b.removeDetachedPointerInputModifierNodes();
    }
}

