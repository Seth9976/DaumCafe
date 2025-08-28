package androidx.compose.runtime;

import U7.l;
import U7.p;
import androidx.collection.O;
import androidx.collection.l0;
import androidx.compose.runtime.changelist.a;
import androidx.compose.runtime.changelist.c;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.internal.e;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.internal.h;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jeb.synthetic.TWR;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class s implements o {
    public static final int $stable = 8;
    public int A;
    public int B;
    public boolean C;
    public final r D;
    public final Z1 E;
    public boolean F;
    public boolean G;
    public w1 H;
    public x1 I;
    public C1 J;
    public boolean K;
    public S0 L;
    public a M;
    public final c N;
    public d O;
    public androidx.compose.runtime.changelist.d P;
    public boolean Q;
    public int R;
    public final f a;
    public final v b;
    public final x1 c;
    public final Set d;
    public final a e;
    public final a f;
    public final N g;
    public final Z1 h;
    public Pending i;
    public int j;
    public int k;
    public int l;
    public final k0 m;
    public int[] n;
    public O o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final ArrayList s;
    public final k0 t;
    public S0 u;
    public androidx.compose.runtime.collection.a v;
    public boolean w;
    public final k0 x;
    public boolean y;
    public int z;

    public s(f f0, v v0, x1 x10, Set set0, a a0, a a1, N n0) {
        super();
        d d0;
        this.a = f0;
        this.b = v0;
        this.c = x10;
        this.d = set0;
        this.e = a0;
        this.f = a1;
        this.g = n0;
        this.h = new Z1();
        this.m = new k0();
        this.s = new ArrayList();
        this.t = new k0();
        this.u = h.persistentCompositionLocalHashMapOf();
        this.x = new k0();
        this.z = -1;
        this.C = v0.getCollectingSourceInformation$runtime_release() || v0.getCollectingCallByInformation$runtime_release();
        this.D = new r(this);
        this.E = new Z1();
        w1 w10 = x10.openReader();
        w10.close();
        this.H = w10;
        x1 x11 = new x1();
        if(v0.getCollectingSourceInformation$runtime_release()) {
            x11.collectSourceInformation();
        }
        if(v0.getCollectingCallByInformation$runtime_release()) {
            x11.collectCalledByInformation();
        }
        this.I = x11;
        C1 c10 = x11.openWriter();
        c10.close(true);
        this.J = c10;
        this.N = new c(this, a0);
        w1 w11 = this.I.openReader();
        try {
            d0 = w11.anchor(0);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(w11, throwable0);
            throw throwable0;
        }
        w11.close();
        this.O = d0;
        this.P = new androidx.compose.runtime.changelist.d();
    }

    public final S0 A(S0 s00, S0 s01) {
        R0 r00 = ((g)s00).builder();
        r00.putAll(s01);
        S0 s02 = ((e)r00).build();
        this.v(204, t.getProviderMaps());
        this.nextSlot();
        this.updateValue(s02);
        this.nextSlot();
        this.updateValue(s01);
        this.h(false);
        return s02;
    }

    public final int B(int v) {
        if(v < 0) {
            return this.o == null || !this.o.contains(v) ? 0 : this.o.get(v);
        }
        int[] arr_v = this.n;
        if(arr_v != null) {
            int v1 = arr_v[v];
            return v1 < 0 ? this.H.nodeCount(v) : v1;
        }
        return this.H.nodeCount(v);
    }

    public final void a() {
        this.b();
        this.h.clear();
        this.m.clear();
        this.t.clear();
        this.x.clear();
        this.v = null;
        this.P.clear();
        this.R = 0;
        this.A = 0;
        this.r = false;
        this.Q = false;
        this.y = false;
        this.F = false;
        this.q = false;
        this.z = -1;
        if(!this.H.getClosed()) {
            this.H.close();
        }
        if(!this.J.getClosed()) {
            this.k();
        }
    }

    public static final c access$getChangeListWriter$p(s s0) {
        return s0.N;
    }

    public static final int access$getChildrenComposing$p(s s0) {
        return s0.A;
    }

    public static final v access$getParentContext$p(s s0) {
        return s0.b;
    }

    public static final x1 access$getSlotTable$p(s s0) {
        return s0.c;
    }

    public static final void access$invokeMovableContentLambda(s s0, v0 v00, S0 s00, Object object0, boolean z) {
        s0.m(v00, s00, object0, z);
    }

    public static final void access$setChildrenComposing$p(s s0, int v) {
        s0.A = v;
    }

    @Override  // androidx.compose.runtime.o
    public void apply(Object object0, p p0) {
        if(this.getInserting()) {
            this.P.updateNode(object0, p0);
            return;
        }
        this.N.updateNode(object0, p0);
    }

    public final void b() {
        this.i = null;
        this.j = 0;
        this.k = 0;
        this.R = 0;
        this.r = false;
        this.N.resetTransientState();
        this.E.clear();
        this.n = null;
        this.o = null;
    }

    @Override  // androidx.compose.runtime.o
    public v buildContext() {
        this.v(206, t.getReference());
        H h0 = null;
        if(this.getInserting()) {
            C1.markGroup$default(this.J, 0, 1, null);
        }
        Object object0 = this.nextSlot();
        androidx.compose.runtime.p p0 = object0 instanceof androidx.compose.runtime.p ? ((androidx.compose.runtime.p)object0) : null;
        if(p0 == null) {
            int v = this.getCompoundKeyHash();
            boolean z = this.p;
            boolean z1 = this.C;
            N n0 = this.getComposition();
            z z2 = n0 instanceof z ? ((z)n0) : null;
            if(z2 != null) {
                h0 = z2.getObserverHolder$runtime_release();
            }
            p0 = new androidx.compose.runtime.p(new q(this, v, z, z1, h0));
            this.updateValue(p0);
        }
        p0.getRef().updateCompositionLocalScope(this.d());
        this.h(false);
        return p0.getRef();
    }

    public final int c(int v, int v1, int v2, int v3) {
        int v4;
        if(v != v2) {
            w1 w10 = this.H;
            if(w10.hasObjectKey(v)) {
                Object object0 = w10.groupObjectKey(v);
                if(object0 == null) {
                    v4 = 0;
                }
                else if(object0 instanceof Enum) {
                    v4 = ((Enum)object0).ordinal();
                }
                else if(object0 instanceof v0) {
                    v4 = 0x78CC281;
                }
                else {
                    v4 = object0.hashCode();
                }
            }
            else {
                int v5 = w10.groupKey(v);
                if(v5 == 0xCF) {
                    Object object1 = w10.groupAux(v);
                    if(object1 != null && !A.areEqual(object1, o.Companion.getEmpty())) {
                        v5 = object1.hashCode();
                    }
                }
                v4 = v5;
            }
            if(v4 == 0x78CC281) {
                return 0x78CC281;
            }
            int v6 = this.H.parent(v);
            if(v6 != v2) {
                v3 = this.c(v6, this.n(v6), v2, v3);
            }
            if(this.H.hasObjectKey(v)) {
                v1 = 0;
            }
            return Integer.rotateLeft(Integer.rotateLeft(v3, 3) ^ v4, 3) ^ v1;
        }
        return v3;
    }

    public final Object cache(boolean z, U7.a a0) {
        Object object0 = this.nextSlotForCache();
        if(object0 == o.Companion.getEmpty() || z) {
            object0 = a0.invoke();
            this.updateCachedValue(object0);
        }
        return object0;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(byte b) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Byte && b == ((Number)object0).byteValue()) {
            return false;
        }
        this.updateValue(b);
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(char c) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Character && c == ((Character)object0).charValue()) {
            return false;
        }
        this.updateValue(Character.valueOf(c));
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(double f) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Double && f == ((Number)object0).doubleValue()) {
            return false;
        }
        this.updateValue(f);
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(float f) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Float && f == ((Number)object0).floatValue()) {
            return false;
        }
        this.updateValue(f);
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(int v) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Integer && v == ((Number)object0).intValue()) {
            return false;
        }
        this.updateValue(v);
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(long v) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Long && v == ((Number)object0).longValue()) {
            return false;
        }
        this.updateValue(v);
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(Object object0) {
        if(!A.areEqual(this.nextSlot(), object0)) {
            this.updateValue(object0);
            return true;
        }
        return false;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(short v) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Short && v == ((Number)object0).shortValue()) {
            return false;
        }
        this.updateValue(v);
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changed(boolean z) {
        Object object0 = this.nextSlot();
        if(object0 instanceof Boolean && z == ((Boolean)object0).booleanValue()) {
            return false;
        }
        this.updateValue(Boolean.valueOf(z));
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public boolean changedInstance(Object object0) {
        if(this.nextSlot() != object0) {
            this.updateValue(object0);
            return true;
        }
        return false;
    }

    public final void changesApplied$runtime_release() {
        this.v = null;
    }

    @Override  // androidx.compose.runtime.o
    public void collectParameterInformation() {
        this.p = true;
        this.C = true;
        this.c.collectSourceInformation();
        this.I.collectSourceInformation();
        this.J.updateToTableMaps();
    }

    public final void composeContent$runtime_release(androidx.compose.runtime.collection.h h0, p p0) {
        if(!this.e.isEmpty()) {
            t.composeImmediateRuntimeError("Expected applyChanges() to have been called");
        }
        this.f(h0, p0);
    }

    @Override  // androidx.compose.runtime.o
    public Object consume(B b0) {
        return G.read(this.d(), b0);
    }

    @Override  // androidx.compose.runtime.o
    public void createNode(U7.a a0) {
        if(!this.r) {
            t.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if(!this.getInserting()) {
            t.composeImmediateRuntimeError("createNode() can only be called when inserting");
        }
        int v = this.m.peek();
        d d0 = this.J.anchor(this.J.getParent());
        ++this.k;
        this.P.createAndInsertNode(a0, v, d0);
    }

    public final S0 d() {
        S0 s00 = this.L;
        return s00 == null ? this.e(this.H.getParent()) : s00;
    }

    public final void deactivate$runtime_release() {
        this.E.clear();
        this.s.clear();
        this.e.clear();
        this.v = null;
    }

    @Override  // androidx.compose.runtime.o
    public void deactivateToEndGroup(boolean z) {
        if(this.k != 0) {
            t.composeImmediateRuntimeError("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if(!this.getInserting()) {
            if(!z) {
                this.k = this.H.getParentNodes();
                this.H.skipToGroupEnd();
                return;
            }
            int v = this.H.getCurrentGroup();
            int v1 = this.H.getCurrentEnd();
            this.N.deactivateCurrentGroup();
            t.access$removeRange(this.s, v, v1);
            this.H.skipToGroupEnd();
        }
    }

    @Override  // androidx.compose.runtime.o
    public void disableReusing() {
        this.y = false;
    }

    @Override  // androidx.compose.runtime.o
    public void disableSourceInformation() {
        this.C = false;
    }

    public final void dispose$runtime_release() {
        e2 e20 = e2.INSTANCE;
        Object object0 = e20.beginSection("Compose:Composer.dispose");
        try {
            this.b.unregisterComposer$runtime_release(this);
            this.deactivate$runtime_release();
            this.getApplier().clear();
            this.G = true;
        }
        catch(Throwable throwable0) {
            e2.INSTANCE.endSection(object0);
            throw throwable0;
        }
        e20.endSection(object0);
    }

    public final S0 e(int v) {
        S0 s00;
        if(this.getInserting() && this.K) {
            for(int v1 = this.J.getParent(); v1 > 0; v1 = this.J.parent(v1)) {
                if(this.J.groupKey(v1) == 202 && A.areEqual(this.J.groupObjectKey(v1), t.getCompositionLocalMap())) {
                    Object object0 = this.J.groupAux(v1);
                    A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    this.L = (S0)object0;
                    return (S0)object0;
                }
            }
        }
        if(this.H.getSize() > 0) {
            while(v > 0) {
                if(this.H.groupKey(v) == 202 && A.areEqual(this.H.groupObjectKey(v), t.getCompositionLocalMap())) {
                    androidx.compose.runtime.collection.a a0 = this.v;
                    if(a0 == null) {
                    label_17:
                        Object object1 = this.H.groupAux(v);
                        A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        s00 = (S0)object1;
                    }
                    else {
                        s00 = (S0)a0.get(v);
                        if(s00 == null) {
                            goto label_17;
                        }
                    }
                    this.L = s00;
                    return s00;
                }
                v = this.H.parent(v);
            }
        }
        this.L = this.u;
        return this.u;
    }

    @Override  // androidx.compose.runtime.o
    public void enableReusing() {
        this.y = this.z >= 0;
    }

    @Override  // androidx.compose.runtime.o
    public void endDefaults() {
        this.h(false);
        RecomposeScopeImpl recomposeScopeImpl0 = this.getCurrentRecomposeScope$runtime_release();
        if(recomposeScopeImpl0 != null && recomposeScopeImpl0.getUsed()) {
            recomposeScopeImpl0.setDefaultsInScope(true);
        }
    }

    @Override  // androidx.compose.runtime.o
    public void endMovableGroup() {
        this.h(false);
    }

    @Override  // androidx.compose.runtime.o
    public void endNode() {
        this.h(true);
    }

    @Override  // androidx.compose.runtime.o
    public void endProvider() {
        this.h(false);
        this.h(false);
        this.w = t.access$asBool(this.x.pop());
        this.L = null;
    }

    @Override  // androidx.compose.runtime.o
    public void endProviders() {
        this.h(false);
        this.h(false);
        this.w = t.access$asBool(this.x.pop());
        this.L = null;
    }

    @Override  // androidx.compose.runtime.o
    public void endReplaceGroup() {
        this.h(false);
    }

    @Override  // androidx.compose.runtime.o
    public void endReplaceableGroup() {
        this.h(false);
    }

    @Override  // androidx.compose.runtime.o
    public u1 endRestartGroup() {
        u1 u10 = null;
        RecomposeScopeImpl recomposeScopeImpl0 = this.E.isNotEmpty() ? ((RecomposeScopeImpl)this.E.pop()) : null;
        if(recomposeScopeImpl0 != null) {
            recomposeScopeImpl0.setRequiresRecompose(false);
        }
        if(recomposeScopeImpl0 != null) {
            l l0 = recomposeScopeImpl0.end(this.B);
            if(l0 != null) {
                this.N.endCompositionScope(l0, this.getComposition());
            }
        }
        if(recomposeScopeImpl0 != null && !recomposeScopeImpl0.getSkipped$runtime_release() && (recomposeScopeImpl0.getUsed() || this.p)) {
            if(recomposeScopeImpl0.getAnchor() == null) {
                recomposeScopeImpl0.setAnchor((this.getInserting() ? this.J.anchor(this.J.getParent()) : this.H.anchor(this.H.getParent())));
            }
            recomposeScopeImpl0.setDefaultsInvalid(false);
            u10 = recomposeScopeImpl0;
        }
        this.h(false);
        return u10;
    }

    @Override  // androidx.compose.runtime.o
    public void endReusableGroup() {
        if(this.y && this.H.getParent() == this.z) {
            this.z = -1;
            this.y = false;
        }
        this.h(false);
    }

    public final void endReuseFromRoot() {
        if(this.F || this.z != 100) {
            T0.throwIllegalArgumentException("Cannot disable reuse from root if it was caused by other groups");
        }
        this.z = -1;
        this.y = false;
    }

    @Override  // androidx.compose.runtime.o
    public void endToMarker(int v) {
        if(v < 0) {
            C1 c10 = this.J;
            int v1;
            while((v1 = c10.getParent()) > -v) {
                this.h(c10.isNode(v1));
            }
        }
        else {
            if(this.getInserting()) {
                C1 c11 = this.J;
                while(this.getInserting()) {
                    this.h(c11.isNode(c11.getParent()));
                }
            }
            w1 w10 = this.H;
            int v2;
            while((v2 = w10.getParent()) > v) {
                this.h(w10.isNode(v2));
            }
        }
    }

    public final void f(androidx.compose.runtime.collection.h h0, p p0) {
        androidx.compose.runtime.collection.e e0;
        Object object3;
        long[] arr_v1;
        ArrayList arrayList0;
        if(this.F) {
            t.composeImmediateRuntimeError("Reentrant composition is not supported");
        }
        Object object0 = e2.INSTANCE.beginSection("Compose:recompose");
        try {
            this.B = androidx.compose.runtime.snapshots.s.currentSnapshot().getId();
            this.v = null;
            l0 l00 = h0.getMap();
            Object[] arr_object = l00.keys;
            Object[] arr_object1 = l00.values;
            long[] arr_v = l00.metadata;
            int v = arr_v.length - 2;
            arrayList0 = this.s;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_42;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    int v4 = 0;
                    while(v4 < v3) {
                        if((v2 & 0xFFL) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            Object object1 = arr_object[v5];
                            Object object2 = arr_object1[v5];
                            A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            RecomposeScopeImpl recomposeScopeImpl0 = (RecomposeScopeImpl)object1;
                            d d0 = ((RecomposeScopeImpl)object1).getAnchor();
                            if(d0 == null) {
                                arr_v1 = arr_v;
                            }
                            else {
                                int v6 = d0.getLocation$runtime_release();
                                arr_v1 = arr_v;
                                if(object2 == t1.INSTANCE) {
                                    object2 = null;
                                }
                                arrayList0.add(new m0(((RecomposeScopeImpl)object1), v6, object2));
                            }
                        }
                        else {
                            arr_v1 = arr_v;
                        }
                        v2 >>= 8;
                        ++v4;
                        arr_v = arr_v1;
                    }
                    long[] arr_v2 = arr_v;
                    if(v3 == 8) {
                        goto label_43;
                    label_42:
                        arr_v2 = arr_v;
                    label_43:
                        if(v1 != v) {
                            ++v1;
                            arr_v = arr_v2;
                            continue;
                        }
                    }
                    goto label_47;
                }
            }
            else {
            label_47:
                kotlin.collections.m0.sortWith(arrayList0, t.access$getInvalidationLocationAscending$p());
                this.j = 0;
                this.F = true;
            }
        }
        catch(Throwable throwable0) {
            e2.INSTANCE.endSection(object0);
            throw throwable0;
        }
        try {
            this.x();
            object3 = this.nextSlot();
            if(object3 != p0 && p0 != null) {
                this.updateValue(p0);
            }
            e0 = N1.derivedStateObservers();
        }
        catch(Throwable throwable1) {
            goto label_75;
        }
        try {
            e0.add(this.D);
            if(p0 != null) {
                this.v(200, t.getInvocation());
                androidx.compose.runtime.c.invokeComposable(this, p0);
                this.h(false);
            }
            else if((this.q || this.w) && object3 != null && !A.areEqual(object3, o.Companion.getEmpty())) {
                this.v(200, t.getInvocation());
                androidx.compose.runtime.c.invokeComposable(this, ((p)M.beforeCheckcastToFunctionOfArity(object3, 2)));
                this.h(false);
            }
            else {
                this.skipCurrentGroup();
            }
            goto label_71;
        }
        catch(Throwable throwable2) {
        }
        try {
            e0.removeAt(e0.getSize() - 1);
            throw throwable2;
        label_71:
            e0.removeAt(e0.getSize() - 1);
            this.i();
            goto label_81;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_75:
            this.F = false;
            arrayList0.clear();
            this.a();
            t.runtimeCheck(this.J.getClosed());
            this.k();
            throw throwable1;
        label_81:
            this.F = false;
            arrayList0.clear();
            t.runtimeCheck(this.J.getClosed());
            this.k();
        }
        catch(Throwable throwable0) {
            e2.INSTANCE.endSection(object0);
            throw throwable0;
        }
        e2.INSTANCE.endSection(object0);
    }

    public final boolean forceRecomposeScopes$runtime_release() {
        if(!this.p) {
            this.p = true;
            this.q = true;
            return true;
        }
        return false;
    }

    public final void g(int v, int v1) {
        if(v > 0 && v != v1) {
            this.g(this.H.parent(v), v1);
            if(this.H.isNode(v)) {
                Object object0 = this.H.node(v);
                this.N.moveDown(object0);
            }
        }
    }

    @Override  // androidx.compose.runtime.o
    public f getApplier() {
        return this.a;
    }

    @Override  // androidx.compose.runtime.o
    public m getApplyCoroutineContext() {
        return this.b.getEffectCoroutineContext();
    }

    public final boolean getAreChildrenComposing$runtime_release() {
        return this.A > 0;
    }

    public final int getChangeCount$runtime_release() {
        return this.e.getSize();
    }

    @Override  // androidx.compose.runtime.o
    public N getComposition() {
        return this.g;
    }

    @Override  // androidx.compose.runtime.o
    public androidx.compose.runtime.tooling.a getCompositionData() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.o
    public int getCompoundKeyHash() {
        return this.R;
    }

    @Override  // androidx.compose.runtime.o
    public static void getCompoundKeyHash$annotations() {
    }

    @Override  // androidx.compose.runtime.o
    public F getCurrentCompositionLocalMap() {
        return this.d();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.o
    public int getCurrentMarker() {
        return this.getInserting() ? -this.J.getParent() : this.H.getParent();
    }

    public final RecomposeScopeImpl getCurrentRecomposeScope$runtime_release() {
        if(this.A == 0) {
            return this.E.isNotEmpty() ? ((RecomposeScopeImpl)this.E.peek()) : null;
        }
        return null;
    }

    @Override  // androidx.compose.runtime.o
    public boolean getDefaultsInvalid() {
        if(this.getSkipping() && !this.w) {
            RecomposeScopeImpl recomposeScopeImpl0 = this.getCurrentRecomposeScope$runtime_release();
            return recomposeScopeImpl0 != null && recomposeScopeImpl0.getDefaultsInvalid();
        }
        return true;
    }

    @Override  // androidx.compose.runtime.o
    public static void getDefaultsInvalid$annotations() {
    }

    public final a getDeferredChanges$runtime_release() {
        return this.M;
    }

    public final boolean getHasInvalidations() {
        return !this.s.isEmpty();
    }

    public final boolean getHasPendingChanges$runtime_release() {
        return this.e.isNotEmpty();
    }

    public final x1 getInsertTable$runtime_release() {
        return this.I;
    }

    @Override  // androidx.compose.runtime.o
    public boolean getInserting() {
        return this.Q;
    }

    @Override  // androidx.compose.runtime.o
    public static void getInserting$annotations() {
    }

    public final w1 getReader$runtime_release() {
        return this.H;
    }

    @Override  // androidx.compose.runtime.o
    public b1 getRecomposeScope() {
        return this.getCurrentRecomposeScope$runtime_release();
    }

    @Override  // androidx.compose.runtime.o
    public Object getRecomposeScopeIdentity() {
        RecomposeScopeImpl recomposeScopeImpl0 = this.getCurrentRecomposeScope$runtime_release();
        return recomposeScopeImpl0 != null ? recomposeScopeImpl0.getAnchor() : null;
    }

    @Override  // androidx.compose.runtime.o
    public boolean getSkipping() {
        if(!this.getInserting() && !this.y && !this.w) {
            RecomposeScopeImpl recomposeScopeImpl0 = this.getCurrentRecomposeScope$runtime_release();
            return recomposeScopeImpl0 != null && !recomposeScopeImpl0.getRequiresRecompose() && !this.q;
        }
        return false;
    }

    @Override  // androidx.compose.runtime.o
    public static void getSkipping$annotations() {
    }

    public final void h(boolean z) {
        k0 k02;
        k0 k01;
        int v11;
        Set set1;
        List list2;
        k0 k00 = this.m;
        int v = k00.peek2();
        if(this.getInserting()) {
            int v1 = this.J.getParent();
            int v2 = this.J.groupKey(v1);
            Object object0 = this.J.groupObjectKey(v1);
            Object object1 = this.J.groupAux(v1);
            if(object0 != null) {
                this.R = Integer.rotateRight((object0 instanceof Enum ? ((Enum)object0).ordinal() : object0.hashCode()) ^ Integer.rotateRight(this.getCompoundKeyHash(), 3), 3);
            }
            else if(object1 != null && v2 == 0xCF && !A.areEqual(object1, o.Companion.getEmpty())) {
                this.R = Integer.rotateRight(Integer.rotateRight(v - 1 ^ this.getCompoundKeyHash(), 3) ^ object1.hashCode(), 3);
            }
            else {
                this.R = Integer.rotateRight(Integer.rotateRight(v - 1 ^ this.getCompoundKeyHash(), 3) ^ v2, 3);
            }
        }
        else {
            int v3 = this.H.getParent();
            int v4 = this.H.groupKey(v3);
            Object object2 = this.H.groupObjectKey(v3);
            Object object3 = this.H.groupAux(v3);
            if(object2 != null) {
                this.R = Integer.rotateRight((object2 instanceof Enum ? ((Enum)object2).ordinal() : object2.hashCode()) ^ Integer.rotateRight(this.getCompoundKeyHash(), 3), 3);
            }
            else if(object3 != null && v4 == 0xCF && !A.areEqual(object3, o.Companion.getEmpty())) {
                this.R = Integer.rotateRight(Integer.rotateRight(v - 1 ^ this.getCompoundKeyHash(), 3) ^ object3.hashCode(), 3);
            }
            else {
                this.R = Integer.rotateRight(Integer.rotateRight(v - 1 ^ this.getCompoundKeyHash(), 3) ^ v4, 3);
            }
        }
        int v5 = this.k;
        Pending pending0 = this.i;
        ArrayList arrayList0 = this.s;
        c c0 = this.N;
        if(pending0 == null || pending0.getKeyInfos().size() <= 0) {
            k02 = k00;
        }
        else {
            List list0 = pending0.getKeyInfos();
            List list1 = pending0.getUsed();
            Set set0 = androidx.compose.runtime.snapshots.a.fastToSet(list1);
            LinkedHashSet linkedHashSet0 = new LinkedHashSet();
            int v6 = list1.size();
            int v7 = list0.size();
            int v8 = 0;
            int v9 = 0;
            int v10 = 0;
            while(v9 < v7) {
                o0 o00 = (o0)list0.get(v9);
                if(set0.contains(o00)) {
                    k01 = k00;
                    set1 = set0;
                    v11 = v7;
                    if(linkedHashSet0.contains(o00)) {
                        ++v9;
                    }
                    else if(v10 < v6) {
                        o0 o01 = (o0)list1.get(v10);
                        if(o01 == o00) {
                            list2 = list1;
                            ++v9;
                        }
                        else {
                            int v12 = pending0.nodePositionOf(o01);
                            linkedHashSet0.add(o01);
                            if(v12 == v8) {
                                list2 = list1;
                            }
                            else {
                                int v13 = pending0.updatedNodeCountOf(o01);
                                list2 = list1;
                                c0.moveNode(pending0.getStartIndex() + v12, pending0.getStartIndex() + v8, v13);
                                pending0.registerMoveNode(v12, v8, v13);
                            }
                        }
                        ++v10;
                        v8 += pending0.updatedNodeCountOf(o01);
                        v7 = v11;
                        k00 = k01;
                        set0 = set1;
                        list1 = list2;
                        continue;
                    }
                }
                else {
                    set1 = set0;
                    v11 = v7;
                    c0.removeNode(pending0.getStartIndex() + pending0.nodePositionOf(o00), o00.getNodes());
                    pending0.updateNodeCount(o00.getLocation(), 0);
                    c0.moveReaderRelativeTo(o00.getLocation());
                    this.H.reposition(o00.getLocation());
                    this.s(this.H.getCurrentGroup());
                    c0.removeCurrentGroup();
                    this.H.skipGroup();
                    k01 = k00;
                    t.access$removeRange(arrayList0, o00.getLocation(), this.H.groupSize(o00.getLocation()) + o00.getLocation());
                    ++v9;
                }
                v7 = v11;
                k00 = k01;
                set0 = set1;
            }
            k02 = k00;
            c0.endNodeMovement();
            if(list0.size() > 0) {
                c0.moveReaderRelativeTo(this.H.getGroupEnd());
                this.H.skipToGroupEnd();
            }
        }
        int v14 = this.j;
        while(!this.H.isGroupEnd()) {
            int v15 = this.H.getCurrentGroup();
            this.s(this.H.getCurrentGroup());
            c0.removeCurrentGroup();
            c0.removeNode(v14, this.H.skipGroup());
            t.access$removeRange(arrayList0, v15, this.H.getCurrentGroup());
        }
        boolean z1 = this.getInserting();
        if(z1) {
            if(z) {
                this.P.endNodeInsert();
                v5 = 1;
            }
            this.H.endEmpty();
            int v16 = this.J.getParent();
            this.J.endGroup();
            if(!this.H.getInEmpty()) {
                this.J.endInsert();
                this.J.close(true);
                d d0 = this.O;
                if(this.P.isEmpty()) {
                    c0.insertSlots(d0, this.I);
                }
                else {
                    c0.insertSlots(d0, this.I, this.P);
                    this.P = new androidx.compose.runtime.changelist.d();
                }
                this.Q = false;
                if(!this.c.isEmpty()) {
                    this.y(-2 - v16, 0);
                    this.z(-2 - v16, v5);
                }
            }
        }
        else {
            if(z) {
                c0.moveUp();
            }
            int v17 = this.H.getRemainingSlots();
            if(v17 > 0) {
                c0.trimValues(v17);
            }
            c0.endCurrentGroup();
            int v18 = this.H.getParent();
            if(v5 != this.B(v18)) {
                this.z(v18, v5);
            }
            if(z) {
                v5 = 1;
            }
            this.H.endGroup();
            c0.endNodeMovement();
        }
        Pending pending1 = (Pending)this.h.pop();
        if(pending1 != null && !z1) {
            pending1.setGroupIndex(pending1.getGroupIndex() + 1);
        }
        this.i = pending1;
        this.j = k02.pop() + v5;
        this.l = k02.pop();
        this.k = k02.pop() + v5;
    }

    public final void i() {
        this.h(false);
        this.b.doneComposing$runtime_release();
        this.h(false);
        this.N.endRoot();
        this.N.finalizeComposition();
        if(!this.h.isEmpty()) {
            t.composeImmediateRuntimeError("Start/end imbalance");
        }
        this.b();
        this.H.close();
        this.q = false;
        this.w = t.access$asBool(this.x.pop());
    }

    @Override  // androidx.compose.runtime.o
    public void insertMovableContent(v0 v00, Object object0) {
        A.checkNotNull(v00, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        this.m(v00, this.d(), object0, false);
    }

    @Override  // androidx.compose.runtime.o
    public void insertMovableContentReferences(List list0) {
        try {
            this.l(list0);
        }
        catch(Throwable throwable0) {
            this.a();
            throw throwable0;
        }
        this.b();
    }

    public final boolean isComposing$runtime_release() {
        return this.F;
    }

    public final boolean isDisposed$runtime_release() {
        return this.G;
    }

    public final void j(boolean z, Pending pending0) {
        this.h.push(this.i);
        this.i = pending0;
        this.m.push(this.k);
        this.m.push(this.l);
        this.m.push(this.j);
        if(z) {
            this.j = 0;
        }
        this.k = 0;
        this.l = 0;
    }

    @Override  // androidx.compose.runtime.o
    public Object joinKey(Object object0, Object object1) {
        Object object2 = t.access$getKey(this.H.getGroupObjectKey(), object0, object1);
        return object2 == null ? new n0(object0, object1) : object2;
    }

    public final void k() {
        x1 x10 = new x1();
        if(this.C) {
            x10.collectSourceInformation();
        }
        if(this.b.getCollectingCallByInformation$runtime_release()) {
            x10.collectCalledByInformation();
        }
        this.I = x10;
        C1 c10 = x10.openWriter();
        c10.close(true);
        this.J = c10;
    }

    public final void l(List list0) {
        w1 w14;
        w1 w13;
        int v7;
        boolean z;
        w1 w12;
        int[] arr_v1;
        androidx.compose.runtime.collection.a a4;
        a a3;
        a a2;
        androidx.compose.runtime.collection.a a1;
        int[] arr_v;
        w1 w11;
        w1 w10;
        int v4;
        d d3;
        x1 x12;
        androidx.compose.runtime.internal.d d1;
        int v3;
        x0 x01;
        x0 x00;
        int v2;
        int v1;
        x1 x10 = this.c;
        v v0 = this.b;
        c c0 = this.N;
        a a0 = c0.getChangeList();
        try {
            c0.setChangeList(this.f);
            c0.resetSlots();
            v1 = list0.size();
            v2 = 0;
            while(true) {
            label_8:
                if(v2 >= v1) {
                    goto label_121;
                }
                Pair pair0 = (Pair)list0.get(v2);
                x00 = (x0)pair0.component1();
                x01 = (x0)pair0.component2();
                d d0 = x00.getAnchor$runtime_release();
                v3 = x00.getSlotTable$runtime_release().anchorIndex(d0);
                d1 = new androidx.compose.runtime.internal.d(0, 1, null);
                c0.determineMovableContentNodeIndex(d1, d0);
                if(x01 == null) {
                    goto label_100;
                }
                else {
                    w0 w00 = v0.movableContentStateResolve$runtime_release(x01);
                    if(w00 == null) {
                        x12 = x01.getSlotTable$runtime_release();
                    }
                    else {
                        x1 x11 = w00.getSlotTable$runtime_release();
                        if(x11 != null) {
                            x12 = x11;
                        }
                    }
                    if(w00 == null) {
                        d3 = x01.getAnchor$runtime_release();
                    }
                    else {
                        x1 x13 = w00.getSlotTable$runtime_release();
                        if(x13 != null) {
                            d d2 = x13.anchor(0);
                            if(d2 != null) {
                                d3 = d2;
                            }
                        }
                    }
                    List list1 = t.access$collectNodesFrom(x12, d3);
                    if(list1.isEmpty()) {
                        v4 = v1;
                    }
                    else {
                        c0.copyNodesToNewAnchorLocation(list1, d1);
                        v4 = v1;
                        if(A.areEqual(x00.getSlotTable$runtime_release(), x10)) {
                            int v5 = x10.anchorIndex(d0);
                            this.y(v5, this.B(v5) + list1.size());
                        }
                    }
                    c0.copySlotTableToAnchorLocation(w00, v0, x01, x00);
                    w10 = x12.openReader();
                    break;
                }
                goto label_117;
            }
        }
        catch(Throwable throwable0) {
            c0.setChangeList(a0);
            throw throwable0;
        }
        try {
            w11 = this.getReader$runtime_release();
            arr_v = this.n;
            a1 = this.v;
            this.n = null;
            this.v = null;
        }
        catch(Throwable throwable1) {
            goto label_96;
        }
        try {
            this.setReader$runtime_release(w10);
            int v6 = x12.anchorIndex(d3);
            w10.reposition(v6);
            c0.moveReaderToAbsolute(v6);
            a2 = new a();
            a3 = c0.getChangeList();
        }
        catch(Throwable throwable2) {
            a4 = a1;
            arr_v1 = arr_v;
            w12 = w11;
            goto label_87;
        }
        try {
            c0.setChangeList(a2);
        }
        catch(Throwable throwable3) {
            a4 = a1;
            arr_v1 = arr_v;
            w12 = w11;
            goto label_81;
        }
        try {
            c0.setImplicitRootStart(false);
            a4 = a1;
            arr_v1 = arr_v;
            z = c0.getImplicitRootStart();
            v7 = v2;
            w12 = w11;
            this.o(x01.getComposition$runtime_release(), x00.getComposition$runtime_release(), w10.getCurrentGroup(), x01.getInvalidations$runtime_release(), new ComposerImpl.insertMovableContentGuarded.1.1.2.1.1.1.1(this, x00));
            goto label_78;
        }
        catch(Throwable throwable4) {
            try {
                c0.setImplicitRootStart(z);
                throw throwable4;
            label_78:
                c0.setImplicitRootStart(z);
                goto label_83;
            }
            catch(Throwable throwable3) {
            }
        }
        try {
        label_81:
            c0.setChangeList(a3);
            throw throwable3;
        label_83:
            c0.setChangeList(a3);
            c0.includeOperationsIn(a2, d1);
            goto label_91;
        }
        catch(Throwable throwable2) {
        }
        try {
        label_87:
            this.setReader$runtime_release(w12);
            this.n = arr_v1;
            this.v = a4;
            throw throwable2;
        label_91:
            this.setReader$runtime_release(w12);
            this.n = arr_v1;
            this.v = a4;
            goto label_98;
        }
        catch(Throwable throwable1) {
            try {
            label_96:
                w10.close();
                throw throwable1;
            label_98:
                w10.close();
                goto label_117;
            label_100:
                if(A.areEqual(x00.getSlotTable$runtime_release(), this.I)) {
                    t.runtimeCheck(this.J.getClosed());
                    this.k();
                }
                w13 = x00.getSlotTable$runtime_release().openReader();
            }
            catch(Throwable throwable0) {
                c0.setChangeList(a0);
                throw throwable0;
            }
        }
        try {
            w13.reposition(v3);
            c0.moveReaderToAbsolute(v3);
            a a5 = new a();
            w14 = w13;
            this.o(null, null, null, h0.emptyList(), new ComposerImpl.insertMovableContentGuarded.1.1.1.1(this, a5, w13, x00));
            c0.includeOperationsIn(a5, d1);
            goto label_114;
        }
        catch(Throwable throwable5) {
            try {
                w14.close();
                throw throwable5;
            label_114:
                w14.close();
                v4 = v1;
                v7 = v2;
            label_117:
                c0.skipToEndOfCurrentGroup();
                v2 = v7 + 1;
                v1 = v4;
                goto label_8;
            label_121:
                c0.endMovableContentPlacement();
                c0.moveReaderToAbsolute(0);
                goto label_127;
            }
            catch(Throwable throwable0) {
            }
        }
        c0.setChangeList(a0);
        throw throwable0;
    label_127:
        c0.setChangeList(a0);
    }

    public final void m(v0 v00, S0 s00, Object object0, boolean z) {
        boolean z1;
        this.startMovableGroup(0x78CC281, v00);
        this.nextSlot();
        this.updateValue(object0);
        int v = this.getCompoundKeyHash();
        try {
            this.R = 0x78CC281;
            if(this.getInserting()) {
                C1.markGroup$default(this.J, 0, 1, null);
            }
            if(this.getInserting()) {
                z1 = false;
            }
            else if(!A.areEqual(this.H.getGroupAux(), s00)) {
                z1 = true;
            }
            else {
                z1 = false;
            }
            if(z1) {
                this.q(s00);
            }
            this.u(202, t.getCompositionLocalMap(), i0.Companion.getGroup-ULZAiWs(), s00);
            this.L = null;
            if(!this.getInserting() || z) {
                boolean z2 = this.w;
                this.w = z1;
                androidx.compose.runtime.c.invokeComposable(this, b.composableLambdaInstance(0x12D6006F, true, new ComposerImpl.invokeMovableContentLambda.1(v00, object0)));
                this.w = z2;
            }
            else {
                this.K = true;
                d d0 = this.J.anchor(this.J.parent(this.J.getParent()));
                x0 x00 = new x0(v00, object0, this.getComposition(), this.I, d0, h0.emptyList(), this.d());
                this.b.insertMovableContent$runtime_release(x00);
            }
        }
        catch(Throwable throwable0) {
            this.h(false);
            this.L = null;
            this.R = v;
            this.endMovableGroup();
            throw throwable0;
        }
        this.h(false);
        this.L = null;
        this.R = v;
        this.endMovableGroup();
    }

    public final int n(int v) {
        int v1 = this.H.parent(v) + 1;
        int v2 = 0;
        while(v1 < v) {
            if(!this.H.hasObjectKey(v1)) {
                ++v2;
            }
            v1 += this.H.groupSize(v1);
        }
        return v2;
    }

    public final Object nextSlot() {
        if(this.getInserting()) {
            if(this.r) {
                t.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
            }
            return o.Companion.getEmpty();
        }
        Object object0 = this.H.next();
        return !this.y || object0 instanceof s1 ? object0 : o.Companion.getEmpty();
    }

    public final Object nextSlotForCache() {
        if(this.getInserting()) {
            if(this.r) {
                t.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
            }
            return o.Companion.getEmpty();
        }
        Object object0 = this.H.next();
        if(this.y && !(object0 instanceof s1)) {
            return o.Companion.getEmpty();
        }
        return object0 instanceof q1 ? ((q1)object0).getWrapped() : object0;
    }

    public final Object o(N n0, N n1, Integer integer0, List list0, U7.a a0) {
        Object object1;
        int v;
        boolean z;
        try {
            z = this.F;
            v = this.j;
            this.F = true;
            this.j = 0;
            int v2 = list0.size();
            for(int v1 = 0; v1 < v2; ++v1) {
                Pair pair0 = (Pair)list0.get(v1);
                RecomposeScopeImpl recomposeScopeImpl0 = (RecomposeScopeImpl)pair0.component1();
                Object object0 = pair0.component2();
                if(object0 == null) {
                    this.tryImminentInvalidation$runtime_release(recomposeScopeImpl0, null);
                }
                else {
                    this.tryImminentInvalidation$runtime_release(recomposeScopeImpl0, object0);
                }
            }
            if(n0 == null) {
                object1 = a0.invoke();
            }
            else {
                object1 = ((z)n0).delegateInvalidations(n1, (integer0 == null ? -1 : ((int)integer0)), a0);
                if(object1 == null) {
                    object1 = a0.invoke();
                }
            }
            this.F = z;
            this.j = v;
            return object1;
        }
        catch(Throwable throwable0) {
        }
        this.F = z;
        this.j = v;
        throw throwable0;
    }

    public final void p() {
        boolean z = this.F;
        this.F = true;
        int v = this.H.getParent();
        int v1 = this.H.groupSize(v) + v;
        int v2 = this.j;
        int v3 = this.getCompoundKeyHash();
        int v4 = this.k;
        int v5 = this.l;
        ArrayList arrayList0 = this.s;
        m0 m00 = t.access$firstInRange(arrayList0, this.H.getCurrentGroup(), v1);
        int v6 = v;
        boolean z1 = false;
        while(m00 != null) {
            int v7 = m00.getLocation();
            t.access$removeLocation(arrayList0, v7);
            if(m00.isInvalid()) {
                this.H.reposition(v7);
                int v8 = this.H.getCurrentGroup();
                this.r(v6, v8, v);
                int v9;
                for(v9 = this.H.parent(v8); v9 != v && !this.H.isNode(v9); v9 = this.H.parent(v9)) {
                }
                int v10 = this.H.isNode(v9) ? 0 : v2;
                if(v9 != v8) {
                    int v11 = this.B(v9) - this.H.nodeCount(v8) + v10;
                label_26:
                    while(v10 < v11 && v9 != v7) {
                        ++v9;
                        while(true) {
                            if(v9 >= v7) {
                                break label_26;
                            }
                            int v12 = this.H.groupSize(v9) + v9;
                            if(v7 >= v12) {
                                v10 += (this.H.isNode(v9) ? 1 : this.B(v9));
                                v9 = v12;
                                continue;
                            }
                            if(false) {
                                break label_26;
                            }
                            continue label_26;
                        }
                    }
                }
                this.j = v10;
                this.l = this.n(v8);
                int v13 = this.H.parent(v8);
                this.R = this.c(v13, this.n(v13), v, v3);
                this.L = null;
                m00.getScope().compose(this);
                this.L = null;
                this.H.restoreParent(v);
                v6 = v8;
                z1 = true;
            }
            else {
                this.E.push(m00.getScope());
                m00.getScope().rereadTrackedInstances();
                this.E.pop();
            }
            m00 = t.access$firstInRange(arrayList0, this.H.getCurrentGroup(), v1);
        }
        if(z1) {
            this.r(v6, v, v);
            this.H.skipToGroupEnd();
            int v14 = this.B(v);
            this.j = v2 + v14;
            this.k = v4 + v14;
            this.l = v5;
        }
        else {
            this.k = this.H.getParentNodes();
            this.H.skipToGroupEnd();
        }
        this.R = v3;
        this.F = z;
    }

    // 去混淆评级： 低(20)
    public final int parentKey$runtime_release() {
        return this.getInserting() ? this.J.groupKey(this.J.getParent()) : this.H.groupKey(this.H.getParent());
    }

    public final void prepareCompose$runtime_release(U7.a a0) {
        if(this.F) {
            t.composeImmediateRuntimeError("Preparing a composition while composing is not supported");
        }
        try {
            this.F = true;
            a0.invoke();
            this.F = false;
        }
        catch(Throwable throwable0) {
            this.F = false;
            throw throwable0;
        }
    }

    public final void q(S0 s00) {
        androidx.compose.runtime.collection.a a0 = this.v;
        if(a0 == null) {
            a0 = new androidx.compose.runtime.collection.a(0, 1, null);
            this.v = a0;
        }
        a0.set(this.H.getCurrentGroup(), s00);
    }

    public final void r(int v, int v1, int v2) {
        w1 w10 = this.H;
        int v3 = t.access$nearestCommonRootOf(w10, v, v1, v2);
        while(v > 0 && v != v3) {
            if(w10.isNode(v)) {
                this.N.moveUp();
            }
            v = w10.parent(v);
        }
        this.g(v1, v3);
    }

    public final boolean recompose$runtime_release(androidx.compose.runtime.collection.h h0) {
        a a0 = this.e;
        if(!a0.isEmpty()) {
            t.composeImmediateRuntimeError("Expected applyChanges() to have been called");
        }
        if(h0.getSize() <= 0 && this.s.isEmpty() && !this.q) {
            return false;
        }
        this.f(h0, null);
        return a0.isNotEmpty();
    }

    @Override  // androidx.compose.runtime.o
    public void recordSideEffect(U7.a a0) {
        this.N.sideEffect(a0);
    }

    @Override  // androidx.compose.runtime.o
    public void recordUsed(b1 b10) {
        RecomposeScopeImpl recomposeScopeImpl0 = b10 instanceof RecomposeScopeImpl ? ((RecomposeScopeImpl)b10) : null;
        if(recomposeScopeImpl0 != null) {
            recomposeScopeImpl0.setUsed(true);
        }
    }

    @Override  // androidx.compose.runtime.o
    public Object rememberedValue() {
        return this.nextSlotForCache();
    }

    public final void s(int v) {
        s.t(this, v, false, 0);
        this.N.endNodeMovement();
    }

    public final void setDeferredChanges$runtime_release(a a0) {
        this.M = a0;
    }

    public final void setInsertTable$runtime_release(x1 x10) {
        this.I = x10;
    }

    public final void setReader$runtime_release(w1 w10) {
        this.H = w10;
    }

    @Override  // androidx.compose.runtime.o
    public void skipCurrentGroup() {
        int v3;
        if(this.s.isEmpty()) {
            int v = this.k;
            this.k = this.H.skipGroup() + v;
            return;
        }
        w1 w10 = this.H;
        int v1 = w10.getGroupKey();
        Object object0 = w10.getGroupObjectKey();
        Object object1 = w10.getGroupAux();
        int v2 = this.l;
        if(object0 != null) {
            this.R = Integer.rotateLeft((object0 instanceof Enum ? ((Enum)object0).ordinal() : object0.hashCode()) ^ Integer.rotateLeft(this.getCompoundKeyHash(), 3), 3);
        }
        else if(object1 != null && v1 == 0xCF && !A.areEqual(object1, o.Companion.getEmpty())) {
            this.R = Integer.rotateLeft(object1.hashCode() ^ Integer.rotateLeft(this.getCompoundKeyHash(), 3), 3) ^ v2;
        }
        else {
            this.R = Integer.rotateLeft(Integer.rotateLeft(this.getCompoundKeyHash(), 3) ^ v1, 3) ^ v2;
        }
        this.w(null, w10.isNode());
        this.p();
        w10.endGroup();
        if(object0 == null) {
            if(object1 != null && v1 == 0xCF && !A.areEqual(object1, o.Companion.getEmpty())) {
                this.R = Integer.rotateRight(object1.hashCode() ^ Integer.rotateRight(this.getCompoundKeyHash() ^ v2, 3), 3);
                return;
            }
            v3 = Integer.rotateRight(this.getCompoundKeyHash() ^ v2, 3) ^ v1;
        }
        else {
            v3 = (object0 instanceof Enum ? ((Enum)object0).ordinal() : object0.hashCode()) ^ Integer.rotateRight(this.getCompoundKeyHash(), 3);
        }
        this.R = Integer.rotateRight(v3, 3);
    }

    @Override  // androidx.compose.runtime.o
    public void skipToGroupEnd() {
        if(this.k != 0) {
            t.composeImmediateRuntimeError("No nodes can be emitted before calling skipAndEndGroup");
        }
        RecomposeScopeImpl recomposeScopeImpl0 = this.getCurrentRecomposeScope$runtime_release();
        if(recomposeScopeImpl0 != null) {
            recomposeScopeImpl0.scopeSkipped();
        }
        if(this.s.isEmpty()) {
            this.k = this.H.getParentNodes();
            this.H.skipToGroupEnd();
            return;
        }
        this.p();
    }

    @Override  // androidx.compose.runtime.o
    public void sourceInformation(String s) {
        if(this.getInserting() && this.C) {
            this.J.recordGroupSourceInformation(s);
        }
    }

    @Override  // androidx.compose.runtime.o
    public void sourceInformationMarkerEnd() {
        if(this.getInserting() && this.C) {
            this.J.recordGrouplessCallSourceInformationEnd();
        }
    }

    @Override  // androidx.compose.runtime.o
    public void sourceInformationMarkerStart(int v, String s) {
        if(this.getInserting() && this.C) {
            this.J.recordGrouplessCallSourceInformationStart(v, s);
        }
    }

    public final int stacksSize$runtime_release() {
        int v = this.E.getSize();
        int v1 = this.h.getSize();
        return this.m.getSize() + (v1 + (this.x.getSize() + (v + this.t.getSize())));
    }

    @Override  // androidx.compose.runtime.o
    public void startDefaults() {
        this.u(0xFFFFFF81, null, i0.Companion.getGroup-ULZAiWs(), null);
    }

    @Override  // androidx.compose.runtime.o
    public void startMovableGroup(int v, Object object0) {
        this.u(v, object0, i0.Companion.getGroup-ULZAiWs(), null);
    }

    @Override  // androidx.compose.runtime.o
    public void startNode() {
        this.u(0x7D, null, i0.Companion.getNode-ULZAiWs(), null);
        this.r = true;
    }

    @Override  // androidx.compose.runtime.o
    public void startProvider(a1 a10) {
        f2 f20;
        S0 s00 = this.d();
        this.v(201, t.getProvider());
        Object object0 = this.rememberedValue();
        if(A.areEqual(object0, o.Companion.getEmpty())) {
            f20 = null;
        }
        else {
            A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            f20 = (f2)object0;
        }
        B b0 = a10.getCompositionLocal();
        A.checkNotNull(b0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        A.checkNotNull(a10, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        f2 f21 = b0.updatedStateOf$runtime_release(a10, f20);
        boolean z = A.areEqual(f21, f20);
        if(!z) {
            this.updateRememberedValue(f21);
        }
        boolean z1 = true;
        boolean z2 = false;
        if(this.getInserting()) {
            if(a10.getCanOverride() || !G.contains(s00, b0)) {
                s00 = ((g)s00).putValue(b0, f21);
            }
            this.K = true;
        }
        else {
            Object object1 = this.H.groupAux(this.H.getCurrentGroup());
            A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            s00 = (!this.getSkipping() || !z) && (a10.getCanOverride() || !G.contains(s00, b0)) ? ((g)s00).putValue(b0, f21) : ((S0)object1);
            if(!this.y && ((S0)object1) == s00) {
                z1 = false;
            }
            z2 = z1;
        }
        if(z2 && !this.getInserting()) {
            this.q(s00);
        }
        this.x.push(this.w);
        this.w = z2;
        this.L = s00;
        this.u(202, t.getCompositionLocalMap(), i0.Companion.getGroup-ULZAiWs(), s00);
    }

    @Override  // androidx.compose.runtime.o
    public void startProviders(a1[] arr_a1) {
        S0 s01;
        S0 s00 = this.d();
        this.v(201, t.getProvider());
        boolean z = true;
        boolean z1 = false;
        if(this.getInserting()) {
            s01 = this.A(s00, G.updateCompositionMap$default(arr_a1, s00, null, 4, null));
            this.K = true;
        }
        else {
            Object object0 = this.H.groupGet(0);
            A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            Object object1 = this.H.groupGet(1);
            A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            S0 s02 = G.updateCompositionMap(arr_a1, s00, ((S0)object1));
            if(!this.getSkipping() || this.y || !A.areEqual(((S0)object1), s02)) {
                s01 = this.A(s00, s02);
                if(!this.y && A.areEqual(s01, ((S0)object0))) {
                    z = false;
                }
                z1 = z;
            }
            else {
                int v = this.k;
                this.k = this.H.skipGroup() + v;
                s01 = (S0)object0;
            }
        }
        if(z1 && !this.getInserting()) {
            this.q(s01);
        }
        this.x.push(this.w);
        this.w = z1;
        this.L = s01;
        this.u(202, t.getCompositionLocalMap(), i0.Companion.getGroup-ULZAiWs(), s01);
    }

    @Override  // androidx.compose.runtime.o
    public void startReplaceGroup(int v) {
        if(this.i != null) {
            this.u(v, null, i0.Companion.getGroup-ULZAiWs(), null);
            return;
        }
        if(this.r) {
            t.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        this.R = this.l ^ Integer.rotateLeft(Integer.rotateLeft(this.getCompoundKeyHash(), 3) ^ v, 3);
        ++this.l;
        w1 w10 = this.H;
        if(this.getInserting()) {
            w10.beginEmpty();
            this.J.startGroup(v, o.Companion.getEmpty());
            this.j(false, null);
            return;
        }
        if(w10.getGroupKey() == v && !w10.getHasObjectKey()) {
            w10.startGroup();
            this.j(false, null);
            return;
        }
        if(!w10.isGroupEnd()) {
            int v1 = this.j;
            this.s(this.H.getCurrentGroup());
            this.N.removeCurrentGroup();
            int v2 = w10.skipGroup();
            this.N.removeNode(v1, v2);
            t.access$removeRange(this.s, w10.getCurrentGroup(), w10.getCurrentGroup());
        }
        w10.beginEmpty();
        this.Q = true;
        this.L = null;
        if(this.J.getClosed()) {
            C1 c10 = this.I.openWriter();
            this.J = c10;
            c10.skipToGroupEnd();
            this.K = false;
            this.L = null;
        }
        C1 c11 = this.J;
        c11.beginInsert();
        c11.startGroup(v, o.Companion.getEmpty());
        this.O = c11.anchor(c11.getCurrentGroup());
        this.j(false, null);
    }

    @Override  // androidx.compose.runtime.o
    public void startReplaceableGroup(int v) {
        this.u(v, null, i0.Companion.getGroup-ULZAiWs(), null);
    }

    @Override  // androidx.compose.runtime.o
    public o startRestartGroup(int v) {
        boolean z1;
        RecomposeScopeImpl recomposeScopeImpl1;
        this.startReplaceGroup(v);
        Z1 z10 = this.E;
        if(this.getInserting()) {
            N n0 = this.getComposition();
            A.checkNotNull(n0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            RecomposeScopeImpl recomposeScopeImpl0 = new RecomposeScopeImpl(((z)n0));
            z10.push(recomposeScopeImpl0);
            this.updateValue(recomposeScopeImpl0);
            recomposeScopeImpl0.start(this.B);
            return this;
        }
        m0 m00 = t.access$removeLocation(this.s, this.H.getParent());
        Object object0 = this.H.next();
        if(A.areEqual(object0, o.Companion.getEmpty())) {
            N n1 = this.getComposition();
            A.checkNotNull(n1, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            recomposeScopeImpl1 = new RecomposeScopeImpl(((z)n1));
            this.updateValue(recomposeScopeImpl1);
        }
        else {
            A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            recomposeScopeImpl1 = (RecomposeScopeImpl)object0;
        }
        if(m00 == null) {
            boolean z = recomposeScopeImpl1.getForcedRecompose();
            z1 = false;
            if(z) {
                recomposeScopeImpl1.setForcedRecompose(false);
            }
            if(z) {
                z1 = true;
            }
        }
        else {
            z1 = true;
        }
        recomposeScopeImpl1.setRequiresRecompose(z1);
        z10.push(recomposeScopeImpl1);
        recomposeScopeImpl1.start(this.B);
        return this;
    }

    @Override  // androidx.compose.runtime.o
    public void startReusableGroup(int v, Object object0) {
        if(!this.getInserting() && this.H.getGroupKey() == v && !A.areEqual(this.H.getGroupAux(), object0) && this.z < 0) {
            this.z = this.H.getCurrentGroup();
            this.y = true;
        }
        this.u(v, null, i0.Companion.getGroup-ULZAiWs(), object0);
    }

    @Override  // androidx.compose.runtime.o
    public void startReusableNode() {
        this.u(0x7D, null, i0.Companion.getReusableNode-ULZAiWs(), null);
        this.r = true;
    }

    public final void startReuseFromRoot() {
        this.z = 100;
        this.y = true;
    }

    public static final int t(s s0, int v, boolean z, int v1) {
        w1 w10 = s0.H;
        c c0 = s0.N;
        if(w10.hasMark(v)) {
            int v2 = w10.groupKey(v);
            Object object0 = w10.groupObjectKey(v);
            v v3 = s0.b;
            if(v2 == 0x78CC281 && object0 instanceof v0) {
                Object object1 = w10.groupGet(v, 0);
                d d0 = w10.anchor(v);
                int v4 = w10.groupSize(v);
                List list0 = t.access$filterToRange(s0.s, v, v4 + v);
                ArrayList arrayList0 = new ArrayList(list0.size());
                int v5 = list0.size();
                for(int v6 = 0; v6 < v5; ++v6) {
                    m0 m00 = (m0)list0.get(v6);
                    arrayList0.add(kotlin.t.to(m00.getScope(), m00.getInstances()));
                }
                S0 s00 = s0.e(v);
                x0 x00 = new x0(((v0)object0), object1, s0.getComposition(), s0.c, d0, arrayList0, s00);
                v3.deletedMovableContent$runtime_release(x00);
                c0.recordSlotEditing();
                c0.releaseMovableGroupAtCurrent(s0.getComposition(), v3, x00);
                if(z) {
                    c0.endNodeMovementAndDeleteNode(v1, v);
                    return 0;
                }
                return w10.nodeCount(v);
            }
            if(v2 == 206 && A.areEqual(object0, t.getReference())) {
                Object object2 = w10.groupGet(v, 0);
                androidx.compose.runtime.p p0 = object2 instanceof androidx.compose.runtime.p ? ((androidx.compose.runtime.p)object2) : null;
                if(p0 != null) {
                    for(Object object3: p0.getRef().getComposers()) {
                        s s1 = (s)object3;
                        c c1 = s1.N;
                        x1 x10 = s1.c;
                        if(x10.containsMark()) {
                            a a0 = new a();
                            s1.M = a0;
                            w1 w11 = x10.openReader();
                            try {
                                s1.H = w11;
                                a a1 = c1.getChangeList();
                                try {
                                    c1.setChangeList(a0);
                                    s1.s(0);
                                    c1.releaseMovableContent();
                                }
                                catch(Throwable throwable1) {
                                    c1.setChangeList(a1);
                                    throw throwable1;
                                }
                                c1.setChangeList(a1);
                            }
                            catch(Throwable throwable0) {
                                TWR.safeClose$NT(w11, throwable0);
                                throw throwable0;
                            }
                            w11.close();
                        }
                        v3.reportRemovedComposition$runtime_release(s1.getComposition());
                    }
                }
                return w10.nodeCount(v);
            }
            return w10.isNode(v) ? 1 : w10.nodeCount(v);
        }
        if(w10.containsMark(v)) {
            int v7 = w10.groupSize(v);
            int v8 = v + 1;
            int v9 = 0;
            while(v8 < v7 + v) {
                boolean z1 = w10.isNode(v8);
                if(z1) {
                    c0.endNodeMovement();
                    c0.moveDown(w10.node(v8));
                }
                v9 += s.t(s0, v8, z1 || z, (z1 ? 0 : v1 + v9));
                if(z1) {
                    c0.endNodeMovement();
                    c0.moveUp();
                }
                v8 += w10.groupSize(v8);
            }
            return w10.isNode(v) ? 1 : v9;
        }
        return w10.isNode(v) ? 1 : w10.nodeCount(v);
    }

    public final boolean tryImminentInvalidation$runtime_release(RecomposeScopeImpl recomposeScopeImpl0, Object object0) {
        d d0 = recomposeScopeImpl0.getAnchor();
        if(d0 == null) {
            return false;
        }
        int v = d0.toIndexFor(this.H.getTable$runtime_release());
        if(this.F && v >= this.H.getCurrentGroup()) {
            t.access$insertIfMissing(this.s, v, recomposeScopeImpl0, object0);
            return true;
        }
        return false;
    }

    public final void u(int v, Object object0, int v1, Object object1) {
        Object object2 = object0;
        if(this.r) {
            t.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        }
        int v2 = this.l;
        if(object2 != null) {
            this.R = Integer.rotateLeft((object2 instanceof Enum ? ((Enum)object2).ordinal() : object0.hashCode()) ^ Integer.rotateLeft(this.getCompoundKeyHash(), 3), 3);
        }
        else if(object1 != null && v == 0xCF && !A.areEqual(object1, o.Companion.getEmpty())) {
            this.R = v2 ^ Integer.rotateLeft(object1.hashCode() ^ Integer.rotateLeft(this.getCompoundKeyHash(), 3), 3);
        }
        else {
            this.R = v2 ^ Integer.rotateLeft(Integer.rotateLeft(this.getCompoundKeyHash(), 3) ^ v, 3);
        }
        if(object2 == null) {
            ++this.l;
        }
        androidx.compose.runtime.h0 h00 = i0.Companion;
        int v3 = 0;
        boolean z = v1 != h00.getGroup-ULZAiWs();
        Pending pending0 = null;
        if(this.getInserting()) {
            this.H.beginEmpty();
            int v4 = this.J.getCurrentGroup();
            if(z) {
                this.J.startNode(v, o.Companion.getEmpty());
            }
            else if(object1 == null) {
                C1 c11 = this.J;
                if(object2 == null) {
                    object2 = o.Companion.getEmpty();
                }
                c11.startGroup(v, object2);
            }
            else {
                C1 c10 = this.J;
                if(object2 == null) {
                    object2 = o.Companion.getEmpty();
                }
                c10.startData(v, object2, object1);
            }
            Pending pending1 = this.i;
            if(pending1 != null) {
                o0 o00 = new o0(v, -1, -2 - v4, -1, 0);
                pending1.registerInsert(o00, this.j - pending1.getStartIndex());
                pending1.recordUsed(o00);
            }
            this.j(z, null);
            return;
        }
        boolean z1 = v1 == h00.getNode-ULZAiWs() && this.y;
        if(this.i == null) {
            if(z1 || this.H.getGroupKey() != v || !A.areEqual(object0, this.H.getGroupObjectKey())) {
                this.i = new Pending(this.H.extractKeys(), this.j);
            }
            else {
                this.w(object1, z);
            }
        }
        Pending pending2 = this.i;
        if(pending2 != null) {
            o0 o01 = pending2.getNext(v, object0);
            if(z1 || o01 == null) {
                this.H.beginEmpty();
                this.Q = true;
                this.L = null;
                if(this.J.getClosed()) {
                    C1 c12 = this.I.openWriter();
                    this.J = c12;
                    c12.skipToGroupEnd();
                    this.K = false;
                    this.L = null;
                }
                this.J.beginInsert();
                int v8 = this.J.getCurrentGroup();
                if(z) {
                    this.J.startNode(v, o.Companion.getEmpty());
                }
                else if(object1 == null) {
                    C1 c14 = this.J;
                    if(object2 == null) {
                        object2 = o.Companion.getEmpty();
                    }
                    c14.startGroup(v, object2);
                }
                else {
                    C1 c13 = this.J;
                    if(object2 == null) {
                        object2 = o.Companion.getEmpty();
                    }
                    c13.startData(v, object2, object1);
                }
                this.O = this.J.anchor(v8);
                o0 o02 = new o0(v, -1, -2 - v8, -1, 0);
                pending2.registerInsert(o02, this.j - pending2.getStartIndex());
                pending2.recordUsed(o02);
                ArrayList arrayList0 = new ArrayList();
                if(!z) {
                    v3 = this.j;
                }
                pending0 = new Pending(arrayList0, v3);
            }
            else {
                pending2.recordUsed(o01);
                int v5 = o01.getLocation();
                this.j = pending2.getStartIndex() + pending2.nodePositionOf(o01);
                int v6 = pending2.slotPositionOf(o01);
                int v7 = v6 - pending2.getGroupIndex();
                pending2.registerMoveSlot(v6, pending2.getGroupIndex());
                c c0 = this.N;
                c0.moveReaderRelativeTo(v5);
                this.H.reposition(v5);
                if(v7 > 0) {
                    c0.moveCurrentGroup(v7);
                }
                this.w(object1, z);
            }
        }
        this.j(z, pending0);
    }

    public final void updateCachedValue(Object object0) {
        int v2;
        int v5;
        if(object0 instanceof p1) {
            if(this.getInserting()) {
                this.N.remember(((p1)object0));
            }
            this.d.add(object0);
            d d0 = null;
            if(!this.getInserting()) {
                if(t.isAfterFirstChild(this.H)) {
                    int v3 = this.H.getCurrentGroup() - 1;
                    for(int v4 = this.H.parent(v3); true; v4 = this.H.parent(v3)) {
                        v5 = v3;
                        v3 = v4;
                        if(v3 == this.H.getParent() || v3 < 0) {
                            break;
                        }
                    }
                    d0 = this.H.anchor(v5);
                }
            }
            else if(t.isAfterFirstChild(this.J)) {
                int v = this.J.getCurrentGroup() - 1;
                for(int v1 = this.J.parent(v); true; v1 = this.J.parent(v)) {
                    v2 = v;
                    v = v1;
                    if(v == this.J.getParent() || v < 0) {
                        break;
                    }
                }
                d0 = this.J.anchor(v2);
            }
            object0 = new q1(((p1)object0), d0);
        }
        this.updateValue(object0);
    }

    @Override  // androidx.compose.runtime.o
    public void updateRememberedValue(Object object0) {
        this.updateCachedValue(object0);
    }

    public final void updateValue(Object object0) {
        if(this.getInserting()) {
            this.J.update(object0);
            return;
        }
        c c0 = this.N;
        if(this.H.getHadNext()) {
            int v = this.H.getGroupSlotIndex();
            if(c0.getPastParent()) {
                c0.updateAnchoredValue(object0, this.H.anchor(this.H.getParent()), v - 1);
                return;
            }
            c0.updateValue(object0, v - 1);
            return;
        }
        c0.appendValue(this.H.anchor(this.H.getParent()), object0);
    }

    @Override  // androidx.compose.runtime.o
    public void useNode() {
        if(!this.r) {
            t.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if(this.getInserting()) {
            t.composeImmediateRuntimeError("useNode() called while inserting");
        }
        Object object0 = this.H.node(this.H.getParent());
        c c0 = this.N;
        c0.moveDown(object0);
        if(this.y && object0 instanceof androidx.compose.runtime.l) {
            c0.useNode(object0);
        }
    }

    public final void v(int v, Object object0) {
        this.u(v, object0, i0.Companion.getGroup-ULZAiWs(), null);
    }

    public final void verifyConsistent$runtime_release() {
        this.I.verifyWellFormed();
    }

    public final void w(Object object0, boolean z) {
        if(z) {
            this.H.startNode();
            return;
        }
        if(object0 != null && this.H.getGroupAux() != object0) {
            this.N.updateAuxData(object0);
        }
        this.H.startGroup();
    }

    public final void x() {
        this.l = 0;
        x1 x10 = this.c;
        this.H = x10.openReader();
        androidx.compose.runtime.h0 h00 = i0.Companion;
        this.u(100, null, h00.getGroup-ULZAiWs(), null);
        v v0 = this.b;
        v0.startComposing$runtime_release();
        this.u = v0.getCompositionLocalScope$runtime_release();
        this.x.push(this.w);
        this.w = this.changed(this.u);
        this.L = null;
        if(!this.p) {
            this.p = v0.getCollectingParameterInformation$runtime_release();
        }
        if(!this.C) {
            this.C = v0.getCollectingSourceInformation$runtime_release();
        }
        Set set0 = (Set)G.read(this.u, androidx.compose.runtime.tooling.e.getLocalInspectionTables());
        if(set0 != null) {
            set0.add(x10);
            v0.recordInspectionTable$runtime_release(set0);
        }
        this.u(v0.getCompoundHashKey$runtime_release(), null, h00.getGroup-ULZAiWs(), null);
    }

    public final void y(int v, int v1) {
        if(this.B(v) != v1) {
            if(v < 0) {
                O o0 = this.o;
                if(o0 == null) {
                    o0 = new O(0, 1, null);
                    this.o = o0;
                }
                o0.set(v, v1);
                return;
            }
            int[] arr_v = this.n;
            if(arr_v == null) {
                arr_v = new int[this.H.getSize()];
                kotlin.collections.G.fill$default(arr_v, -1, 0, 0, 6, null);
                this.n = arr_v;
            }
            arr_v[v] = v1;
        }
    }

    public final void z(int v, int v1) {
        int v2 = this.B(v);
        if(v2 != v1) {
            Z1 z10 = this.h;
            int v3 = z10.getSize() - 1;
            while(v != -1) {
                int v4 = this.B(v) + (v1 - v2);
                this.y(v, v4);
                for(int v5 = v3; -1 < v5; --v5) {
                    Pending pending0 = (Pending)z10.peek(v5);
                    if(pending0 != null && pending0.updateNodeCount(v, v4)) {
                        v3 = v5 - 1;
                        break;
                    }
                }
                if(v < 0) {
                    v = this.H.getParent();
                }
                else {
                    if(this.H.isNode(v)) {
                        break;
                    }
                    v = this.H.parent(v);
                }
            }
        }
    }
}

