package androidx.compose.runtime;

import U7.p;
import androidx.collection.ScatterSet;
import androidx.collection.l0;
import androidx.collection.o0;
import androidx.collection.q0;
import androidx.compose.runtime.changelist.a;
import androidx.compose.runtime.collection.ScatterSetWrapper;
import androidx.compose.runtime.collection.h;
import androidx.compose.runtime.snapshots.M;
import androidx.compose.runtime.tooling.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;

public final class z implements K, N, f1, r1 {
    public static final int $stable = 8;
    public final v b;
    public final f c;
    public final AtomicReference d;
    public final Object e;
    public final Set f;
    public final x1 g;
    public final h h;
    public final o0 i;
    public final o0 j;
    public final h k;
    public final a l;
    public final a m;
    public final h n;
    public h o;
    public boolean p;
    public z q;
    public int r;
    public final H s;
    public final s t;
    public final m u;
    public final boolean v;
    public boolean w;
    public p x;

    public z(v v0, f f0, m m0) {
        super();
        this.b = v0;
        this.c = f0;
        this.d = new AtomicReference(null);
        this.e = new Object();
        Set set0 = new o0(0, 1, null).asMutableSet();
        this.f = set0;
        x1 x10 = new x1();
        if(v0.getCollectingCallByInformation$runtime_release()) {
            x10.collectCalledByInformation();
        }
        if(v0.getCollectingSourceInformation$runtime_release()) {
            x10.collectSourceInformation();
        }
        this.g = x10;
        this.h = new h();
        this.i = new o0(0, 1, null);
        this.j = new o0(0, 1, null);
        this.k = new h();
        a a0 = new a();
        this.l = a0;
        a a1 = new a();
        this.m = a1;
        this.n = new h();
        this.o = new h();
        this.s = new H(null, false, 3, null);
        s s0 = new s(f0, v0, x10, set0, a0, a1, this);
        v0.registerComposer$runtime_release(s0);
        this.t = s0;
        this.u = m0;
        this.v = v0 instanceof Recomposer;
        this.x = i.INSTANCE.getLambda-1$runtime_release();
    }

    public z(v v0, f f0, m m0, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 4) != 0) {
            m0 = null;
        }
        this(v0, f0, m0);
    }

    public final void a(Object object0, boolean z) {
        Object object1 = this.h.getMap().get(object0);
        if(object1 != null) {
            o0 o00 = this.i;
            o0 o01 = this.j;
            h h0 = this.n;
            if(object1 instanceof o0) {
                Object[] arr_object = ((o0)object1).elements;
                long[] arr_v = ((o0)object1).metadata;
                int v = arr_v.length - 2;
                if(v >= 0) {
                    int v1 = 0;
                    while(true) {
                        long v2 = arr_v[v1];
                        if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                            goto label_27;
                        }
                        int v3 = 8 - (~(v1 - v) >>> 0x1F);
                        for(int v4 = 0; v4 < v3; ++v4) {
                            if((0xFFL & v2) < 0x80L) {
                                RecomposeScopeImpl recomposeScopeImpl0 = (RecomposeScopeImpl)arr_object[(v1 << 3) + v4];
                                if(!h0.remove(object0, recomposeScopeImpl0) && recomposeScopeImpl0.invalidateForResult(object0) != InvalidationResult.IGNORED) {
                                    if(!recomposeScopeImpl0.isConditional() || z) {
                                        o00.add(recomposeScopeImpl0);
                                    }
                                    else {
                                        o01.add(recomposeScopeImpl0);
                                    }
                                }
                            }
                            v2 >>= 8;
                        }
                        if(v3 == 8) {
                        label_27:
                            if(v1 != v) {
                                ++v1;
                                continue;
                            }
                        }
                        break;
                    }
                }
            }
            else if(!h0.remove(object0, ((RecomposeScopeImpl)object1)) && ((RecomposeScopeImpl)object1).invalidateForResult(object0) != InvalidationResult.IGNORED) {
                if(((RecomposeScopeImpl)object1).isConditional() && !z) {
                    o01.add(((RecomposeScopeImpl)object1));
                    return;
                }
                o00.add(((RecomposeScopeImpl)object1));
            }
        }
    }

    @Override  // androidx.compose.runtime.N
    public void abandonChanges() {
        this.d.set(null);
        this.l.clear();
        this.m.clear();
        Set set0 = this.f;
        if(!set0.isEmpty()) {
            new x(set0).dispatchAbandons();
        }
    }

    public static final Object access$getLock$p(z z0) {
        return z0.e;
    }

    @Override  // androidx.compose.runtime.N
    public void applyChanges() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            this.c(this.l);
            this.f();
        }
        catch(Throwable throwable0) {
            try {
                try {
                    if(!this.f.isEmpty()) {
                        new x(this.f).dispatchAbandons();
                    }
                    throw throwable0;
                }
                catch(Exception exception0) {
                }
                this.abandonChanges();
                throw exception0;
            }
            catch(Throwable throwable1) {
            }
            __monitor_exit(object0);
            throw throwable1;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.N
    public void applyLateChanges() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            if(this.m.isNotEmpty()) {
                this.c(this.m);
            }
        }
        catch(Throwable throwable0) {
            try {
                try {
                    if(!this.f.isEmpty()) {
                        new x(this.f).dispatchAbandons();
                    }
                    throw throwable0;
                }
                catch(Exception exception0) {
                }
                this.abandonChanges();
                throw exception0;
            }
            catch(Throwable throwable1) {
            }
            __monitor_exit(object0);
            throw throwable1;
        }
        __monitor_exit(object0);
    }

    public final void b(Set set0, boolean z) {
        boolean z2;
        Object[] arr_object9;
        int v44;
        int v41;
        int v40;
        long[] arr_v11;
        int v32;
        long[] arr_v8;
        boolean z1;
        Object[] arr_object6;
        long[] arr_v6;
        long v28;
        int v25;
        int v24;
        long[] arr_v5;
        o0 o00;
        h h3;
        int v9;
        int v8;
        h h1;
        Object[] arr_object2;
        h h0 = this.k;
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
                        goto label_72;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    int v4 = 0;
                    while(v4 < v3) {
                        if((v2 & 0xFFL) < 0x80L) {
                            Object object0 = arr_object[(v1 << 3) + v4];
                            if(object0 instanceof RecomposeScopeImpl) {
                                ((RecomposeScopeImpl)object0).invalidateForResult(null);
                                goto label_53;
                            }
                            else {
                                this.a(object0, z);
                                Object object1 = h0.getMap().get(object0);
                                if(object1 == null) {
                                label_53:
                                    arr_object2 = arr_object;
                                    h1 = h0;
                                    v8 = v3;
                                    v9 = v4;
                                }
                                else if(object1 instanceof o0) {
                                    Object[] arr_object1 = ((o0)object1).elements;
                                    long[] arr_v1 = ((o0)object1).metadata;
                                    int v5 = arr_v1.length - 2;
                                    if(v5 >= 0) {
                                        arr_object2 = arr_object;
                                        h1 = h0;
                                        int v6 = 0;
                                        while(true) {
                                            long v7 = arr_v1[v6];
                                            v8 = v3;
                                            v9 = v4;
                                            if((~v7 << 7 & v7 & 0x8080808080808080L) == 0x8080808080808080L) {
                                                goto label_42;
                                            }
                                            int v10 = 8 - (~(v6 - v5) >>> 0x1F);
                                            for(int v11 = 0; v11 < v10; ++v11) {
                                                if((v7 & 0xFFL) < 0x80L) {
                                                    this.a(((V)arr_object1[(v6 << 3) + v11]), z);
                                                }
                                                v7 >>= 8;
                                            }
                                            if(v10 == 8) {
                                            label_42:
                                                if(v6 != v5) {
                                                    ++v6;
                                                    v3 = v8;
                                                    v4 = v9;
                                                    continue;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    else {
                                        goto label_53;
                                    }
                                }
                                else {
                                    arr_object2 = arr_object;
                                    h1 = h0;
                                    v8 = v3;
                                    v9 = v4;
                                    this.a(((V)object1), z);
                                }
                            }
                        }
                        else {
                            arr_object2 = arr_object;
                            h1 = h0;
                            v8 = v3;
                            v9 = v4;
                        }
                        v2 >>= 8;
                        v4 = v9 + 1;
                        h0 = h1;
                        v3 = v8;
                        arr_object = arr_object2;
                    }
                    Object[] arr_object3 = arr_object;
                    h h2 = h0;
                    if(v3 == 8) {
                        goto label_74;
                    label_72:
                        arr_object3 = arr_object;
                        h2 = h0;
                    label_74:
                        if(v1 == v) {
                            goto label_110;
                        }
                        else {
                            ++v1;
                            arr_object = arr_object3;
                            h0 = h2;
                            continue;
                        }
                    }
                    else {
                        goto label_110;
                    }
                    break;
                }
            }
            else {
                goto label_110;
            }
        }
        else {
            Iterator iterator0 = set0.iterator();
        label_80:
            while(iterator0.hasNext()) {
                Object object2 = iterator0.next();
                if(object2 instanceof RecomposeScopeImpl) {
                    ((RecomposeScopeImpl)object2).invalidateForResult(null);
                }
                else {
                    this.a(object2, z);
                    Object object3 = h0.getMap().get(object2);
                    if(object3 != null) {
                        if(object3 instanceof o0) {
                            Object[] arr_object4 = ((o0)object3).elements;
                            long[] arr_v2 = ((o0)object3).metadata;
                            int v12 = arr_v2.length - 2;
                            if(v12 < 0) {
                                continue;
                            }
                            int v13 = 0;
                            while(true) {
                                long v14 = arr_v2[v13];
                                if((~v14 << 7 & v14 & 0x8080808080808080L) != 0x8080808080808080L) {
                                    int v15 = 8 - (~(v13 - v12) >>> 0x1F);
                                    for(int v16 = 0; v16 < v15; ++v16) {
                                        if((v14 & 0xFFL) < 0x80L) {
                                            this.a(((V)arr_object4[(v13 << 3) + v16]), z);
                                        }
                                        v14 >>= 8;
                                    }
                                    if(v15 == 8) {
                                        goto label_105;
                                    }
                                    continue label_80;
                                }
                            label_105:
                                if(v13 == v12) {
                                    continue label_80;
                                }
                                ++v13;
                            }
                        }
                        this.a(((V)object3), z);
                    }
                }
            }
        label_110:
            h3 = this.h;
            o00 = this.i;
            if(z) {
                o0 o01 = this.j;
                if(o01.isNotEmpty()) {
                    l0 l00 = h3.getMap();
                    long[] arr_v3 = l00.metadata;
                    int v17 = arr_v3.length - 2;
                    if(v17 >= 0) {
                        int v18 = 0;
                        while(true) {
                            long v19 = arr_v3[v18];
                            if((~v19 << 7 & v19 & 0x8080808080808080L) == 0x8080808080808080L) {
                                arr_v8 = arr_v3;
                            }
                            else {
                                int v20 = 8 - (~(v18 - v17) >>> 0x1F);
                                int v21 = 0;
                                while(v21 < v20) {
                                    if((v19 & 0xFFL) < 0x80L) {
                                        int v22 = (v18 << 3) + v21;
                                        Object object4 = l00.keys[v22];
                                        Object object5 = l00.values[v22];
                                        if(object5 instanceof o0) {
                                            A.checkNotNull(object5, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                            o0 o02 = (o0)object5;
                                            Object[] arr_object5 = o02.elements;
                                            long[] arr_v4 = o02.metadata;
                                            arr_v5 = arr_v3;
                                            int v23 = arr_v4.length - 2;
                                            v24 = v17;
                                            v25 = v18;
                                            if(v23 >= 0) {
                                                int v26 = 0;
                                                while(true) {
                                                    long v27 = arr_v4[v26];
                                                    v28 = v19;
                                                    if((~v27 << 7 & v27 & 0x8080808080808080L) == 0x8080808080808080L) {
                                                        goto label_165;
                                                    }
                                                    int v29 = 8 - (~(v26 - v23) >>> 0x1F);
                                                    int v30 = 0;
                                                    while(v30 < v29) {
                                                        if((v27 & 0xFFL) < 0x80L) {
                                                            arr_v6 = arr_v4;
                                                            int v31 = (v26 << 3) + v30;
                                                            arr_object6 = arr_object5;
                                                            RecomposeScopeImpl recomposeScopeImpl0 = (RecomposeScopeImpl)arr_object5[v31];
                                                            if(o01.contains(recomposeScopeImpl0) || o00.contains(recomposeScopeImpl0)) {
                                                                o02.removeElementAt(v31);
                                                            }
                                                        }
                                                        else {
                                                            arr_v6 = arr_v4;
                                                            arr_object6 = arr_object5;
                                                        }
                                                        v27 >>= 8;
                                                        ++v30;
                                                        arr_v4 = arr_v6;
                                                        arr_object5 = arr_object6;
                                                    }
                                                    long[] arr_v7 = arr_v4;
                                                    Object[] arr_object7 = arr_object5;
                                                    if(v29 == 8) {
                                                        goto label_167;
                                                    label_165:
                                                        arr_v7 = arr_v4;
                                                        arr_object7 = arr_object5;
                                                    label_167:
                                                        if(v26 != v23) {
                                                            ++v26;
                                                            v19 = v28;
                                                            arr_v4 = arr_v7;
                                                            arr_object5 = arr_object7;
                                                            continue;
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                            else {
                                                v28 = v19;
                                            }
                                            z1 = o02.isEmpty();
                                        }
                                        else {
                                            arr_v5 = arr_v3;
                                            v24 = v17;
                                            v25 = v18;
                                            v28 = v19;
                                            A.checkNotNull(object5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                            z1 = o01.contains(((RecomposeScopeImpl)object5)) || o00.contains(((RecomposeScopeImpl)object5));
                                        }
                                        if(z1) {
                                            l00.removeValueAt(v22);
                                        }
                                    }
                                    else {
                                        arr_v5 = arr_v3;
                                        v24 = v17;
                                        v25 = v18;
                                        v28 = v19;
                                    }
                                    v19 = v28 >> 8;
                                    ++v21;
                                    v17 = v24;
                                    arr_v3 = arr_v5;
                                    v18 = v25;
                                }
                                arr_v8 = arr_v3;
                                if(v20 != 8) {
                                    break;
                                }
                            }
                            v32 = v18;
                            if(v32 == v17) {
                                break;
                            }
                            v18 = v32 + 1;
                            arr_v3 = arr_v8;
                        }
                    }
                    o01.clear();
                    this.d();
                    return;
                }
            }
        }
        if(o00.isNotEmpty()) {
            l0 l01 = h3.getMap();
            long[] arr_v9 = l01.metadata;
            int v33 = arr_v9.length - 2;
            if(v33 >= 0) {
                int v34 = 0;
                while(true) {
                    long v35 = arr_v9[v34];
                    if((~v35 << 7 & v35 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_285;
                    }
                    int v36 = 8 - (~(v34 - v33) >>> 0x1F);
                    int v37 = 0;
                    while(v37 < v36) {
                        if((v35 & 0xFFL) < 0x80L) {
                            int v38 = (v34 << 3) + v37;
                            Object object6 = l01.keys[v38];
                            Object object7 = l01.values[v38];
                            if(object7 instanceof o0) {
                                A.checkNotNull(object7, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                o0 o03 = (o0)object7;
                                Object[] arr_object8 = o03.elements;
                                long[] arr_v10 = o03.metadata;
                                int v39 = arr_v10.length - 2;
                                arr_v11 = arr_v9;
                                v40 = v34;
                                v41 = v37;
                                if(v39 >= 0) {
                                    int v42 = 0;
                                    while(true) {
                                        long v43 = arr_v10[v42];
                                        v44 = v36;
                                        if((~v43 << 7 & v43 & 0x8080808080808080L) == 0x8080808080808080L) {
                                            goto label_254;
                                        }
                                        int v45 = 8 - (~(v42 - v39) >>> 0x1F);
                                        int v46 = 0;
                                        while(v46 < v45) {
                                            if((v43 & 0xFFL) < 0x80L) {
                                                int v47 = (v42 << 3) + v46;
                                                arr_object9 = arr_object8;
                                                if(o00.contains(((RecomposeScopeImpl)arr_object8[v47]))) {
                                                    o03.removeElementAt(v47);
                                                }
                                            }
                                            else {
                                                arr_object9 = arr_object8;
                                            }
                                            v43 >>= 8;
                                            ++v46;
                                            arr_object8 = arr_object9;
                                        }
                                        Object[] arr_object10 = arr_object8;
                                        if(v45 == 8) {
                                            goto label_255;
                                        label_254:
                                            arr_object10 = arr_object8;
                                        label_255:
                                            if(v42 != v39) {
                                                ++v42;
                                                v36 = v44;
                                                arr_object8 = arr_object10;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                }
                                else {
                                    v44 = v36;
                                }
                                z2 = o03.isEmpty();
                            }
                            else {
                                arr_v11 = arr_v9;
                                v40 = v34;
                                v44 = v36;
                                v41 = v37;
                                A.checkNotNull(object7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                z2 = o00.contains(((RecomposeScopeImpl)object7));
                            }
                            if(z2) {
                                l01.removeValueAt(v38);
                            }
                        }
                        else {
                            arr_v11 = arr_v9;
                            v40 = v34;
                            v44 = v36;
                            v41 = v37;
                        }
                        v35 >>= 8;
                        v37 = v41 + 1;
                        v34 = v40;
                        arr_v9 = arr_v11;
                        v36 = v44;
                    }
                    long[] arr_v12 = arr_v9;
                    if(v36 == 8) {
                        goto label_286;
                    label_285:
                        arr_v12 = arr_v9;
                    label_286:
                        if(v34 != v33) {
                            ++v34;
                            arr_v9 = arr_v12;
                            continue;
                        }
                        this.d();
                        o00.clear();
                        return;
                    }
                    break;
                }
            }
            this.d();
            o00.clear();
        }
    }

    public final void c(a a0) {
        int v14;
        boolean z;
        long[] arr_v3;
        int v10;
        int v9;
        long[] arr_v2;
        Object object1;
        C1 c10;
        Object object0;
        e2 e20;
        f f0 = this.c;
        a a1 = this.m;
        x x0 = new x(this.f);
        try {
            if(!a0.isEmpty()) {
                e20 = e2.INSTANCE;
                object0 = e20.beginSection("Compose:applyChanges");
                goto label_6;
            }
            goto label_124;
        }
        catch(Throwable throwable0) {
            goto label_118;
        }
        try {
        label_6:
            f0.onBeginChanges();
            c10 = this.g.openWriter();
        }
        catch(Throwable throwable1) {
            goto label_17;
        }
        try {
            a0.executeAndFlushAllPendingChanges(f0, c10, x0);
            goto label_13;
        }
        catch(Throwable throwable2) {
            try {
                c10.close(false);
                throw throwable2;
            label_13:
                c10.close(true);
                f0.onEndChanges();
                goto label_19;
            }
            catch(Throwable throwable1) {
            }
        }
        try {
        label_17:
            e2.INSTANCE.endSection(object0);
            throw throwable1;
        label_19:
            e20.endSection(object0);
            x0.dispatchRememberObservers();
            x0.dispatchSideEffects();
            if(this.p) {
                object1 = e20.beginSection("Compose:unobserve");
                goto label_24;
            }
            goto label_121;
        }
        catch(Throwable throwable0) {
            goto label_118;
        }
        try {
        label_24:
            this.p = false;
            l0 l00 = this.h.getMap();
            long[] arr_v = l00.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_102;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    int v4 = 0;
                    while(v4 < v3) {
                        if((v2 & 0xFFL) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            Object object2 = l00.keys[v5];
                            Object object3 = l00.values[v5];
                            if(object3 instanceof o0) {
                                A.checkNotNull(object3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                o0 o00 = (o0)object3;
                                Object[] arr_object = o00.elements;
                                long[] arr_v1 = o00.metadata;
                                int v6 = arr_v1.length - 2;
                                arr_v2 = arr_v;
                                if(v6 >= 0) {
                                    int v7 = 0;
                                    while(true) {
                                        long v8 = arr_v1[v7];
                                        v9 = v4;
                                        v10 = v1;
                                        if((~v8 << 7 & v8 & 0x8080808080808080L) == 0x8080808080808080L) {
                                            goto label_69;
                                        }
                                        int v11 = 8 - (~(v7 - v6) >>> 0x1F);
                                        int v12 = 0;
                                        while(v12 < v11) {
                                            if((v8 & 0xFFL) < 0x80L) {
                                                arr_v3 = arr_v1;
                                                int v13 = (v7 << 3) + v12;
                                                if(!((RecomposeScopeImpl)arr_object[v13]).getValid()) {
                                                    o00.removeElementAt(v13);
                                                }
                                            }
                                            else {
                                                arr_v3 = arr_v1;
                                            }
                                            v8 >>= 8;
                                            ++v12;
                                            arr_v1 = arr_v3;
                                        }
                                        long[] arr_v4 = arr_v1;
                                        if(v11 == 8) {
                                            goto label_70;
                                        label_69:
                                            arr_v4 = arr_v1;
                                        label_70:
                                            if(v7 != v6) {
                                                ++v7;
                                                v1 = v10;
                                                v4 = v9;
                                                arr_v1 = arr_v4;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                }
                                else {
                                    v9 = v4;
                                    v10 = v1;
                                }
                                z = o00.isEmpty();
                            }
                            else {
                                arr_v2 = arr_v;
                                v9 = v4;
                                v10 = v1;
                                A.checkNotNull(object3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                z = !((RecomposeScopeImpl)object3).getValid();
                            }
                            if(z) {
                                l00.removeValueAt(v5);
                            }
                        }
                        else {
                            arr_v2 = arr_v;
                            v9 = v4;
                            v10 = v1;
                        }
                        v2 >>= 8;
                        v4 = v9 + 1;
                        arr_v = arr_v2;
                        v1 = v10;
                    }
                    long[] arr_v5 = arr_v;
                    if(v3 == 8) {
                        v14 = v1;
                        goto label_104;
                    }
                    else {
                        this.d();
                        goto label_115;
                    label_102:
                        arr_v5 = arr_v;
                        v14 = v1;
                    label_104:
                        if(v14 != v) {
                            v1 = v14 + 1;
                            arr_v = arr_v5;
                            continue;
                        }
                        break;
                    }
                    goto label_115;
                }
            }
            this.d();
            goto label_115;
        }
        catch(Throwable throwable3) {
        }
        try {
            e2.INSTANCE.endSection(object1);
            throw throwable3;
        label_115:
            e2.INSTANCE.endSection(object1);
            goto label_121;
        }
        catch(Throwable throwable0) {
        }
    label_118:
        if(a1.isEmpty()) {
            x0.dispatchAbandons();
        }
        throw throwable0;
    label_121:
        if(a1.isEmpty()) {
            x0.dispatchAbandons();
        }
        return;
    label_124:
        if(a1.isEmpty()) {
            x0.dispatchAbandons();
        }
    }

    @Override  // androidx.compose.runtime.N
    public void changesApplied() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            this.t.changesApplied$runtime_release();
            if(!this.f.isEmpty()) {
                new x(this.f).dispatchAbandons();
            }
        }
        catch(Throwable throwable0) {
            try {
                try {
                    if(!this.f.isEmpty()) {
                        new x(this.f).dispatchAbandons();
                    }
                    throw throwable0;
                }
                catch(Exception exception0) {
                }
                this.abandonChanges();
                throw exception0;
            }
            catch(Throwable throwable1) {
            }
            __monitor_exit(object0);
            throw throwable1;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.N
    public void composeContent(p p0) {
        Object object0;
        try {
            object0 = this.e;
            __monitor_enter(object0);
        }
        catch(Throwable throwable0) {
            goto label_17;
        }
        try {
            this.e();
            h h0 = this.o;
            this.o = new h();
            try {
                this.i();
                this.t.composeContent$runtime_release(h0, p0);
                goto label_14;
            }
            catch(Exception exception0) {
                this.o = h0;
                throw exception0;
            }
        }
        catch(Throwable throwable1) {
            try {
                __monitor_exit(object0);
                throw throwable1;
            label_14:
                __monitor_exit(object0);
                return;
            }
            catch(Throwable throwable0) {
            }
        }
        try {
        label_17:
            if(!this.f.isEmpty()) {
                new x(this.f).dispatchAbandons();
            }
            throw throwable0;
        }
        catch(Exception exception1) {
        }
        this.abandonChanges();
        throw exception1;
    }

    public final int composerStacksSizes$runtime_release() {
        return this.t.stacksSize$runtime_release();
    }

    public final void d() {
        boolean z;
        long[] arr_v3;
        int v9;
        long[] arr_v2;
        l0 l00 = this.k.getMap();
        long[] arr_v = l00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_74;
                }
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
                                    v9 = v1;
                                    Object[] arr_object1 = arr_object;
                                    if((~v8 << 7 & v8 & 0x8080808080808080L) == 0x8080808080808080L) {
                                        goto label_45;
                                    }
                                    int v10 = 8 - (~(v7 - v6) >>> 0x1F);
                                    int v11 = 0;
                                    while(v11 < v10) {
                                        if(Long.compare(v8 & 0xFFL, 0x80L) < 0) {
                                            int v12 = (v7 << 3) + v11;
                                            arr_v3 = arr_v1;
                                            if(!this.h.contains(((V)arr_object1[v12]))) {
                                                o00.removeElementAt(v12);
                                            }
                                        }
                                        else {
                                            arr_v3 = arr_v1;
                                        }
                                        v8 >>= 8;
                                        ++v11;
                                        arr_v1 = arr_v3;
                                    }
                                    Object[] arr_object2 = arr_object1;
                                    long[] arr_v4 = arr_v1;
                                    if(v10 == 8) {
                                        goto label_47;
                                    label_45:
                                        arr_object2 = arr_object1;
                                        arr_v4 = arr_v1;
                                    label_47:
                                        if(v7 != v6) {
                                            ++v7;
                                            arr_v1 = arr_v4;
                                            arr_object = arr_object2;
                                            v1 = v9;
                                            continue;
                                        }
                                    }
                                    break;
                                }
                            }
                            else {
                                v9 = v1;
                            }
                            z = o00.isEmpty();
                        }
                        else {
                            arr_v2 = arr_v;
                            v9 = v1;
                            A.checkNotNull(object1, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                            z = !this.h.contains(((V)object1));
                        }
                        if(z) {
                            l00.removeValueAt(v5);
                        }
                    }
                    else {
                        arr_v2 = arr_v;
                        v9 = v1;
                    }
                    v2 >>= 8;
                    ++v4;
                    arr_v = arr_v2;
                    v1 = v9;
                }
                long[] arr_v5 = arr_v;
                if(v3 == 8) {
                    int v13 = v1;
                    goto label_76;
                label_74:
                    arr_v5 = arr_v;
                    v13 = v1;
                label_76:
                    if(v13 != v) {
                        v1 = v13 + 1;
                        arr_v = arr_v5;
                        continue;
                    }
                }
                goto label_80;
            }
        }
        else {
        label_80:
            o0 o01 = this.j;
            if(o01.isNotEmpty()) {
                Object[] arr_object3 = o01.elements;
                long[] arr_v6 = o01.metadata;
                int v14 = arr_v6.length - 2;
                if(v14 >= 0) {
                    int v15 = 0;
                    while(true) {
                        long v16 = arr_v6[v15];
                        if((~v16 << 7 & v16 & 0x8080808080808080L) != 0x8080808080808080L) {
                            int v17 = 8 - (~(v15 - v14) >>> 0x1F);
                            for(int v18 = 0; v18 < v17; ++v18) {
                                if((v16 & 0xFFL) < 0x80L) {
                                    int v19 = (v15 << 3) + v18;
                                    if(!((RecomposeScopeImpl)arr_object3[v19]).isConditional()) {
                                        o01.removeElementAt(v19);
                                    }
                                }
                                v16 >>= 8;
                            }
                            if(v17 == 8) {
                                goto label_100;
                            }
                            break;
                        }
                    label_100:
                        if(v15 == v14) {
                            break;
                        }
                        ++v15;
                    }
                }
            }
        }
    }

    @Override  // androidx.compose.runtime.r1
    public void deactivate() {
        C1 c10;
        x x0;
        Object object1;
        e2 e20;
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            boolean z = this.g.getGroupsSize() > 0;
            if(z || !this.f.isEmpty()) {
                e20 = e2.INSTANCE;
                object1 = e20.beginSection("Compose:deactivate");
                goto label_6;
            }
            goto label_24;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
        label_6:
            x0 = new x(this.f);
            if(z) {
                this.c.onBeginChanges();
                c10 = this.g.openWriter();
                goto label_10;
            }
            goto label_18;
        }
        catch(Throwable throwable1) {
            goto label_21;
        }
        try {
        label_10:
            t.deactivateCurrentGroup(c10, x0);
            goto label_15;
        }
        catch(Throwable throwable2) {
            try {
                c10.close(false);
                throw throwable2;
            label_15:
                c10.close(true);
                this.c.onEndChanges();
                x0.dispatchRememberObservers();
            label_18:
                x0.dispatchAbandons();
                goto label_23;
            }
            catch(Throwable throwable1) {
            }
        }
        try {
        label_21:
            e2.INSTANCE.endSection(object1);
            throw throwable1;
        label_23:
            e20.endSection(object1);
        label_24:
            this.h.clear();
            this.k.clear();
            this.o.clear();
            this.l.clear();
            this.m.clear();
            this.t.deactivate$runtime_release();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // androidx.compose.runtime.N
    public Object delegateInvalidations(N n0, int v, U7.a a0) {
        if(n0 != null && !A.areEqual(n0, this) && v >= 0) {
            this.q = (z)n0;
            this.r = v;
            try {
                Object object0 = a0.invoke();
                this.q = null;
                this.r = 0;
                return object0;
            }
            catch(Throwable throwable0) {
                this.q = null;
                this.r = 0;
                throw throwable0;
            }
        }
        return a0.invoke();
    }

    @Override  // androidx.compose.runtime.N, androidx.compose.runtime.r1
    public void dispose() {
        C1 c10;
        x x0;
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            if(this.t.isComposing$runtime_release()) {
                T0.throwIllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
            }
            if(!this.w) {
                this.w = true;
                this.x = i.INSTANCE.getLambda-2$runtime_release();
                a a0 = this.t.getDeferredChanges$runtime_release();
                if(a0 != null) {
                    this.c(a0);
                }
                boolean z = this.g.getGroupsSize() > 0;
                if(z || !this.f.isEmpty()) {
                    x0 = new x(this.f);
                    if(z) {
                        this.c.onBeginChanges();
                        c10 = this.g.openWriter();
                        goto label_16;
                    }
                    goto label_25;
                }
                goto label_26;
            }
            goto label_31;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
        label_16:
            t.removeCurrentGroup(c10, x0);
            goto label_21;
        }
        catch(Throwable throwable1) {
            try {
                c10.close(false);
                throw throwable1;
            label_21:
                c10.close(true);
                this.c.clear();
                this.c.onEndChanges();
                x0.dispatchRememberObservers();
            label_25:
                x0.dispatchAbandons();
            label_26:
                this.t.dispose$runtime_release();
                goto label_31;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(object0);
        throw throwable0;
    label_31:
        __monitor_exit(object0);
        this.b.unregisterComposition$runtime_release(this);
    }

    @Override  // androidx.compose.runtime.N
    public void disposeUnusedMovableContent(w0 w00) {
        x x0 = new x(this.f);
        C1 c10 = w00.getSlotTable$runtime_release().openWriter();
        try {
            t.removeCurrentGroup(c10, x0);
        }
        catch(Throwable throwable0) {
            c10.close(false);
            throw throwable0;
        }
        c10.close(true);
        x0.dispatchRememberObservers();
    }

    public final void e() {
        AtomicReference atomicReference0 = this.d;
        Object object0 = atomicReference0.getAndSet(androidx.compose.runtime.A.a);
        if(object0 != null) {
            if(!A.areEqual(object0, androidx.compose.runtime.A.a)) {
                if(object0 instanceof Set) {
                    this.b(((Set)object0), true);
                    return;
                }
                if(object0 instanceof Object[]) {
                    for(int v = 0; v < ((Set[])object0).length; ++v) {
                        this.b(((Set[])object0)[v], true);
                    }
                    return;
                }
                t.composeRuntimeError(("corrupt pendingModifications drain: " + atomicReference0));
                throw new KotlinNothingValueException();
            }
            t.composeRuntimeError("pending composition has not been applied");
            throw new KotlinNothingValueException();
        }
    }

    public final void f() {
        AtomicReference atomicReference0 = this.d;
        Object object0 = atomicReference0.getAndSet(null);
        if(!A.areEqual(object0, androidx.compose.runtime.A.a)) {
            if(object0 instanceof Set) {
                this.b(((Set)object0), false);
                return;
            }
            if(object0 instanceof Object[]) {
                for(int v = 0; v < ((Set[])object0).length; ++v) {
                    this.b(((Set[])object0)[v], false);
                }
                return;
            }
            if(object0 == null) {
                t.composeRuntimeError("calling recordModificationsOf and applyChanges concurrently is not supported");
                throw new KotlinNothingValueException();
            }
            t.composeRuntimeError(("corrupt pendingModifications drain: " + atomicReference0));
            throw new KotlinNothingValueException();
        }
    }

    public final InvalidationResult g(RecomposeScopeImpl recomposeScopeImpl0, d d0, Object object0) {
        z z1;
        Object object1 = this.e;
        __monitor_enter(object1);
        try {
            z z0 = this.q;
            z1 = null;
            if(z0 != null) {
                if(!this.g.groupContainsAnchor(this.r, d0)) {
                    z0 = null;
                }
                z1 = z0;
            }
            if(z1 == null) {
                if(this.isComposing() && this.t.tryImminentInvalidation$runtime_release(recomposeScopeImpl0, object0)) {
                    goto label_52;
                }
                this.i();
                if(object0 == null) {
                    this.o.set(recomposeScopeImpl0, t1.INSTANCE);
                }
                else if(object0 instanceof V) {
                    Object object2 = this.o.getMap().get(recomposeScopeImpl0);
                    if(object2 == null) {
                        this.o.add(recomposeScopeImpl0, object0);
                    }
                    else if(object2 instanceof o0) {
                        Object[] arr_object = ((o0)object2).elements;
                        long[] arr_v = ((o0)object2).metadata;
                        int v = arr_v.length - 2;
                        if(v >= 0) {
                            int v1 = 0;
                            while(true) {
                                long v2 = arr_v[v1];
                                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                                    int v4 = 0;
                                    while(true) {
                                        if(v4 >= v3) {
                                            if(v3 == 8) {
                                                break;
                                            }
                                            this.o.add(recomposeScopeImpl0, object0);
                                            goto label_54;
                                        }
                                        if((v2 & 0xFFL) < 0x80L && arr_object[(v1 << 3) + v4] == t1.INSTANCE) {
                                            goto label_54;
                                        }
                                        v2 >>= 8;
                                        ++v4;
                                    }
                                }
                                if(v1 == v) {
                                    break;
                                }
                                ++v1;
                            }
                        }
                        this.o.add(recomposeScopeImpl0, object0);
                    }
                    else if(object2 != t1.INSTANCE) {
                        this.o.add(recomposeScopeImpl0, object0);
                    }
                }
                else {
                    this.o.set(recomposeScopeImpl0, t1.INSTANCE);
                }
            }
            goto label_54;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(object1);
        throw throwable0;
    label_52:
        __monitor_exit(object1);
        return InvalidationResult.IMMINENT;
    label_54:
        __monitor_exit(object1);
        if(z1 != null) {
            return z1.g(recomposeScopeImpl0, d0, object0);
        }
        this.b.invalidate$runtime_release(this);
        return this.isComposing() ? InvalidationResult.DEFERRED : InvalidationResult.SCHEDULED;
    }

    public final p getComposable() {
        return this.x;
    }

    @Override  // androidx.compose.runtime.K
    public Object getCompositionService(J j0) {
        return A.areEqual(j0, androidx.compose.runtime.A.getCompositionImplServiceKey()) ? this : null;
    }

    public final List getConditionalScopes$runtime_release() {
        return s0.toList(this.j.asSet());
    }

    public final Set getDerivedStateDependencies$runtime_release() {
        return this.k.getMap().asMap().keySet();
    }

    @Override  // androidx.compose.runtime.N, androidx.compose.runtime.r1
    public boolean getHasInvalidations() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            if(this.o.getSize() > 0) {
                goto label_7;
            }
            else {
                goto label_9;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_7:
        boolean z = true;
        goto label_10;
    label_9:
        z = false;
    label_10:
        __monitor_exit(object0);
        return z;
    }

    @Override  // androidx.compose.runtime.N
    public boolean getHasPendingChanges() {
        boolean z;
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            z = this.t.getHasPendingChanges$runtime_release();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    public final Set getObservedObjects$runtime_release() {
        return this.h.getMap().asMap().keySet();
    }

    public final H getObserverHolder$runtime_release() {
        return this.s;
    }

    public final boolean getPendingInvalidScopes$runtime_release() {
        return this.p;
    }

    public static void getPendingInvalidScopes$runtime_release$annotations() {
    }

    public final m getRecomposeContext() {
        return this.u == null ? this.b.getRecomposeCoroutineContext$runtime_release() : this.u;
    }

    public final x1 getSlotTable$runtime_release() {
        return this.g;
    }

    public static void getSlotTable$runtime_release$annotations() {
    }

    public final void h(Object object0) {
        Object object1 = this.h.getMap().get(object0);
        if(object1 != null) {
            h h0 = this.n;
            if(object1 instanceof o0) {
                Object[] arr_object = ((o0)object1).elements;
                long[] arr_v = ((o0)object1).metadata;
                int v = arr_v.length - 2;
                if(v >= 0) {
                    int v1 = 0;
                    while(true) {
                        long v2 = arr_v[v1];
                        if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                            goto label_22;
                        }
                        int v3 = 8 - (~(v1 - v) >>> 0x1F);
                        for(int v4 = 0; v4 < v3; ++v4) {
                            if((0xFFL & v2) < 0x80L) {
                                RecomposeScopeImpl recomposeScopeImpl0 = (RecomposeScopeImpl)arr_object[(v1 << 3) + v4];
                                if(recomposeScopeImpl0.invalidateForResult(object0) == InvalidationResult.IMMINENT) {
                                    h0.add(object0, recomposeScopeImpl0);
                                }
                            }
                            v2 >>= 8;
                        }
                        if(v3 == 8) {
                        label_22:
                            if(v1 != v) {
                                ++v1;
                                continue;
                            }
                        }
                        break;
                    }
                }
            }
            else if(((RecomposeScopeImpl)object1).invalidateForResult(object0) == InvalidationResult.IMMINENT) {
                h0.add(object0, ((RecomposeScopeImpl)object1));
            }
        }
    }

    public final void i() {
        if(!this.s.getRoot()) {
            boolean z = this.b.getObserverHolder$runtime_release() == null;
            A.areEqual(null, null);
        }
    }

    @Override  // androidx.compose.runtime.N
    public void insertMovableContent(List list0) {
        Set set0 = this.f;
        int v = list0.size();
        boolean z = false;
        for(int v1 = 0; true; ++v1) {
            if(v1 >= v) {
                z = true;
                break;
            }
            if(!A.areEqual(((x0)((Pair)list0.get(v1)).getFirst()).getComposition$runtime_release(), this)) {
                break;
            }
        }
        t.runtimeCheck(z);
        try {
            this.t.insertMovableContentReferences(list0);
        }
        catch(Throwable throwable0) {
            try {
                if(!set0.isEmpty()) {
                    new x(set0).dispatchAbandons();
                }
                throw throwable0;
            }
            catch(Exception exception0) {
            }
            this.abandonChanges();
            throw exception0;
        }
    }

    @Override  // androidx.compose.runtime.f1
    public InvalidationResult invalidate(RecomposeScopeImpl recomposeScopeImpl0, Object object0) {
        if(recomposeScopeImpl0.getDefaultsInScope()) {
            recomposeScopeImpl0.setDefaultsInvalid(true);
        }
        d d0 = recomposeScopeImpl0.getAnchor();
        if(d0 != null && d0.getValid()) {
            if(!this.g.ownsAnchor(d0)) {
                return this.q == null || !this.q.isComposing() || !this.q.t.tryImminentInvalidation$runtime_release(recomposeScopeImpl0, object0) ? InvalidationResult.IGNORED : InvalidationResult.IMMINENT;
            }
            return recomposeScopeImpl0.getCanRecompose() ? this.g(recomposeScopeImpl0, d0, object0) : InvalidationResult.IGNORED;
        }
        return InvalidationResult.IGNORED;
    }

    @Override  // androidx.compose.runtime.N
    public void invalidateAll() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            Object[] arr_object = this.g.getSlots();
            int v = 0;
            while(true) {
                if(v >= arr_object.length) {
                    goto label_14;
                }
                Object object1 = arr_object[v];
                RecomposeScopeImpl recomposeScopeImpl0 = object1 instanceof RecomposeScopeImpl ? ((RecomposeScopeImpl)object1) : null;
                if(recomposeScopeImpl0 != null) {
                    recomposeScopeImpl0.invalidate();
                }
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(object0);
        throw throwable0;
    label_14:
        __monitor_exit(object0);
    }

    public final void invalidateGroupsWithKey(int v) {
        List list0;
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            list0 = this.g.invalidateGroupsWithKey$runtime_release(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(list0 != null) {
            int v1 = list0.size();
            int v2 = 0;
            while(v2 < v1) {
                if(((RecomposeScopeImpl)list0.get(v2)).invalidateForResult(null) == InvalidationResult.IGNORED) {
                    goto label_16;
                }
                ++v2;
            }
            return;
        }
    label_16:
        if(this.t.forceRecomposeScopes$runtime_release()) {
            this.b.invalidate$runtime_release(this);
        }
    }

    @Override  // androidx.compose.runtime.N
    public boolean isComposing() {
        return this.t.isComposing$runtime_release();
    }

    @Override  // androidx.compose.runtime.N, androidx.compose.runtime.r1
    public boolean isDisposed() {
        return this.w;
    }

    public final boolean isRoot() {
        return this.v;
    }

    public static void j(x1 x10) {
        Object[] arr_object = x10.getSlots();
        ArrayList arrayList0 = new ArrayList();
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            Object object0 = arr_object[v1];
            RecomposeScopeImpl recomposeScopeImpl0 = object0 instanceof RecomposeScopeImpl ? ((RecomposeScopeImpl)object0) : null;
            if(recomposeScopeImpl0 != null) {
                arrayList0.add(recomposeScopeImpl0);
            }
        }
        int v2 = arrayList0.size();
        for(int v = 0; v < v2; ++v) {
            RecomposeScopeImpl recomposeScopeImpl1 = (RecomposeScopeImpl)arrayList0.get(v);
            d d0 = recomposeScopeImpl1.getAnchor();
            if(d0 != null && !x10.slotsOf$runtime_release(d0.toIndexFor(x10)).contains(recomposeScopeImpl1)) {
                T0.throwIllegalStateException(("Misaligned anchor " + d0 + " in scope " + recomposeScopeImpl1 + " encountered, scope found at " + b0.indexOf(x10.getSlots(), recomposeScopeImpl1)));
            }
        }
    }

    public final androidx.compose.runtime.tooling.d observe$runtime_release(c c0) {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            this.s.setObserver(c0);
            this.s.setRoot(true);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return new y(this);
    }

    @Override  // androidx.compose.runtime.N
    public boolean observesAnyOf(Set set0) {
        h h0 = this.k;
        h h1 = this.h;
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
                        goto label_22;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            Object object0 = arr_object[(v1 << 3) + v4];
                            if(h1.contains(object0) || h0.contains(object0)) {
                                return true;
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                    label_22:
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
            for(Object object1: set0) {
                if(h1.contains(object1) || h0.contains(object1)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override  // androidx.compose.runtime.N
    public void prepareCompose(U7.a a0) {
        this.t.prepareCompose$runtime_release(a0);
    }

    @Override  // androidx.compose.runtime.N
    public boolean recompose() {
        boolean z;
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            this.e();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
            h h0 = this.o;
            this.o = new h();
            try {
                this.i();
                z = this.t.recompose$runtime_release(h0);
                if(!z) {
                    this.f();
                }
                goto label_24;
            }
            catch(Exception exception0) {
                this.o = h0;
                throw exception0;
            }
        }
        catch(Throwable throwable1) {
            try {
                try {
                    if(!this.f.isEmpty()) {
                        new x(this.f).dispatchAbandons();
                    }
                    throw throwable1;
                }
                catch(Exception exception1) {
                }
                this.abandonChanges();
                throw exception1;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(object0);
        throw throwable0;
    label_24:
        __monitor_exit(object0);
        return z;
    }

    @Override  // androidx.compose.runtime.f1
    public void recomposeScopeReleased(RecomposeScopeImpl recomposeScopeImpl0) {
        this.p = true;
    }

    @Override  // androidx.compose.runtime.N
    public void recordModificationsOf(Set set0) {
        Set set1;
        while(true) {
            Object object0 = this.d.get();
            boolean z = true;
            if((object0 == null ? true : A.areEqual(object0, androidx.compose.runtime.A.a))) {
                set1 = set0;
            }
            else if(object0 instanceof Set) {
                set1 = new Set[]{object0, set0};
            }
            else {
                if(!(object0 instanceof Object[])) {
                    break;
                }
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                set1 = G.plus(((Set[])object0), set0);
            }
            AtomicReference atomicReference0 = this.d;
            while(!atomicReference0.compareAndSet(object0, set1)) {
                if(atomicReference0.get() != object0) {
                    z = false;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(z) {
                if(object0 == null) {
                    Object object1 = this.e;
                    __monitor_enter(object1);
                    try {
                        this.f();
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(object1);
                        throw throwable0;
                    }
                    __monitor_exit(object1);
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException(("corrupt pendingModifications: " + this.d).toString());
    }

    @Override  // androidx.compose.runtime.N, androidx.compose.runtime.f1
    public void recordReadOf(Object object0) {
        s s0 = this.t;
        if(!s0.getAreChildrenComposing$runtime_release()) {
            RecomposeScopeImpl recomposeScopeImpl0 = s0.getCurrentRecomposeScope$runtime_release();
            if(recomposeScopeImpl0 != null) {
                recomposeScopeImpl0.setUsed(true);
                if(!recomposeScopeImpl0.recordRead(object0)) {
                    if(object0 instanceof androidx.compose.runtime.snapshots.N) {
                        ((androidx.compose.runtime.snapshots.N)object0).recordReadIn-h_f27i8$runtime_release(1);
                    }
                    this.h.add(object0, recomposeScopeImpl0);
                    if(object0 instanceof V) {
                        U u0 = ((T)(((V)object0))).getCurrentRecord();
                        h h0 = this.k;
                        h0.removeScope(object0);
                        q0 q00 = ((S)u0).getDependencies();
                        Object[] arr_object = q00.keys;
                        long[] arr_v = q00.metadata;
                        int v = arr_v.length - 2;
                        if(v >= 0) {
                            for(int v1 = 0; true; ++v1) {
                                long v2 = arr_v[v1];
                                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                                    for(int v4 = 0; v4 < v3; ++v4) {
                                        if((v2 & 0xFFL) < 0x80L) {
                                            M m0 = (M)arr_object[(v1 << 3) + v4];
                                            if(m0 instanceof androidx.compose.runtime.snapshots.N) {
                                                ((androidx.compose.runtime.snapshots.N)m0).recordReadIn-h_f27i8$runtime_release(1);
                                            }
                                            h0.add(m0, object0);
                                        }
                                        v2 >>= 8;
                                    }
                                    if(v3 != 8) {
                                        recomposeScopeImpl0.recordDerivedStateValue(((V)object0), ((S)u0).getCurrentValue());
                                        return;
                                    }
                                }
                                if(v1 == v) {
                                    break;
                                }
                            }
                            recomposeScopeImpl0.recordDerivedStateValue(((V)object0), ((S)u0).getCurrentValue());
                            return;
                        }
                        recomposeScopeImpl0.recordDerivedStateValue(((V)object0), ((S)u0).getCurrentValue());
                    }
                }
            }
        }
    }

    @Override  // androidx.compose.runtime.N
    public void recordWriteOf(Object object0) {
        Object object1 = this.e;
        __monitor_enter(object1);
        try {
            this.h(object0);
            Object object2 = this.k.getMap().get(object0);
            if(object2 != null) {
                if(object2 instanceof o0) {
                    Object[] arr_object = ((o0)object2).elements;
                    long[] arr_v = ((o0)object2).metadata;
                    int v = arr_v.length - 2;
                    if(v >= 0) {
                        int v1 = 0;
                        while(true) {
                            long v2 = arr_v[v1];
                            if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                                goto label_22;
                            }
                            int v3 = 8 - (~(v1 - v) >>> 0x1F);
                            for(int v4 = 0; v4 < v3; ++v4) {
                                if((0xFFL & v2) < 0x80L) {
                                    this.h(((V)arr_object[(v1 << 3) + v4]));
                                }
                                v2 >>= 8;
                            }
                            if(v3 == 8) {
                            label_22:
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
                    this.h(((V)object2));
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
    }

    public final void removeDerivedStateObservation$runtime_release(V v0) {
        if(!this.h.contains(v0)) {
            this.k.removeScope(v0);
        }
    }

    public final void removeObservation$runtime_release(Object object0, RecomposeScopeImpl recomposeScopeImpl0) {
        this.h.remove(object0, recomposeScopeImpl0);
    }

    public final void setComposable(p p0) {
        this.x = p0;
    }

    @Override  // androidx.compose.runtime.N, androidx.compose.runtime.r1
    public void setContent(p p0) {
        if(this.w) {
            T0.throwIllegalStateException("The composition is disposed");
        }
        this.x = p0;
        this.b.composeInitial$runtime_release(this, p0);
    }

    @Override  // androidx.compose.runtime.r1
    public void setContentWithReuse(p p0) {
        s s0 = this.t;
        s0.startReuseFromRoot();
        if(this.w) {
            T0.throwIllegalStateException("The composition is disposed");
        }
        this.x = p0;
        this.b.composeInitial$runtime_release(this, p0);
        s0.endReuseFromRoot();
    }

    public final void setPendingInvalidScopes$runtime_release(boolean z) {
        this.p = z;
    }

    @Override  // androidx.compose.runtime.N
    public void verifyConsistent() {
        Object object0 = this.e;
        __monitor_enter(object0);
        try {
            if(!this.isComposing()) {
                this.t.verifyConsistent$runtime_release();
                this.g.verifyWellFormed();
                z.j(this.g);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

