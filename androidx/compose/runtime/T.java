package androidx.compose.runtime;

import D0.d;
import U7.a;
import U7.p;
import androidx.collection.l0;
import androidx.collection.y0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import jeb.synthetic.TWR;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class t {
    public static final G0 a = null;
    public static final G0 b = null;
    public static final G0 c = null;
    public static final int compositionLocalMapKey = 202;
    public static final G0 d = null;
    public static final G0 e = null;
    public static final G0 f = null;
    public static final d g = null;
    public static final int invocationKey = 200;
    public static final int providerKey = 201;
    public static final int providerMapsKey = 204;
    public static final int providerValuesKey = 203;
    public static final int referenceKey = 206;
    public static final int reuseKey = 0xCF;

    static {
        t.a = new G0("provider");
        t.b = new G0("provider");
        t.c = new G0("compositionLocalMap");
        t.d = new G0("providerValues");
        t.e = new G0("providers");
        t.f = new G0("reference");
        t.g = new d(3);
    }

    public static final void a(w1 w10, ArrayList arrayList0, int v) {
        if(w10.isNode(v)) {
            arrayList0.add(w10.node(v));
            return;
        }
        int v1 = v + 1;
        int v2 = w10.groupSize(v);
        while(v1 < v2 + v) {
            t.a(w10, arrayList0, v1);
            v1 += w10.groupSize(v1);
        }
    }

    public static final boolean access$asBool(int v) {
        return v != 0;
    }

    public static final int access$asInt(boolean z) [...] // Inlined contents

    public static final List access$collectNodesFrom(x1 x10, androidx.compose.runtime.d d0) {
        List list0 = new ArrayList();
        w1 w10 = x10.openReader();
        try {
            t.a(w10, ((ArrayList)list0), x10.anchorIndex(d0));
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(w10, throwable0);
            throw throwable0;
        }
        w10.close();
        return list0;
    }

    public static final List access$filterToRange(List list0, int v, int v1) {
        List list1 = new ArrayList();
        int v2 = t.b(v, list0);
        if(v2 < 0) {
            v2 = -(v2 + 1);
        }
        while(v2 < list0.size()) {
            m0 m00 = (m0)list0.get(v2);
            if(m00.getLocation() >= v1) {
                break;
            }
            ((ArrayList)list1).add(m00);
            ++v2;
        }
        return list1;
    }

    public static final m0 access$firstInRange(List list0, int v, int v1) {
        int v2 = t.b(v, list0);
        if(v2 < 0) {
            v2 = -(v2 + 1);
        }
        if(v2 < list0.size()) {
            m0 m00 = (m0)list0.get(v2);
            return m00.getLocation() < v1 ? m00 : null;
        }
        return null;
    }

    public static final Comparator access$getInvalidationLocationAscending$p() {
        return t.g;
    }

    public static final Object access$getJoinedKey(o0 o00) {
        return o00.getObjectKey() != null ? new n0(o00.getKey(), o00.getObjectKey()) : o00.getKey();
    }

    public static final Object access$getKey(Object object0, Object object1, Object object2) {
        return t.c(object0, object1, object2);
    }

    public static final void access$insertIfMissing(List list0, int v, RecomposeScopeImpl recomposeScopeImpl0, Object object0) {
        int v1 = t.b(v, list0);
        if(v1 < 0) {
            if(!(object0 instanceof V)) {
                object0 = null;
            }
            list0.add(-(v1 + 1), new m0(recomposeScopeImpl0, v, object0));
            return;
        }
        m0 m00 = (m0)list0.get(v1);
        if(object0 instanceof V) {
            Object object1 = m00.getInstances();
            if(object1 == null) {
                m00.setInstances(object0);
                return;
            }
            if(object1 instanceof androidx.collection.o0) {
                ((androidx.collection.o0)object1).add(object0);
                return;
            }
            m00.setInstances(y0.mutableScatterSetOf(object1, object0));
            return;
        }
        m00.setInstances(null);
    }

    public static final l0 access$multiMap(int v) {
        return C0.constructor-impl(new l0(v));
    }

    public static final int access$nearestCommonRootOf(w1 w10, int v, int v1, int v2) {
        if(v != v1) {
            if(v == v2 || v1 == v2) {
                return v2;
            }
            if(w10.parent(v) == v1) {
                return v1;
            }
            if(w10.parent(v1) != v) {
                if(w10.parent(v) == w10.parent(v1)) {
                    return w10.parent(v);
                }
                int v4 = v;
                int v5;
                for(v5 = 0; v4 > 0 && v4 != v2; ++v5) {
                    v4 = w10.parent(v4);
                }
                int v6 = v1;
                int v7;
                for(v7 = 0; v6 > 0 && v6 != v2; ++v7) {
                    v6 = w10.parent(v6);
                }
                for(int v8 = 0; v8 < v5 - v7; ++v8) {
                    v = w10.parent(v);
                }
                for(int v3 = 0; v3 < v7 - v5; ++v3) {
                    v1 = w10.parent(v1);
                }
                while(v != v1) {
                    v = w10.parent(v);
                    v1 = w10.parent(v1);
                }
                return v;
            }
        }
        return v;
    }

    public static final m0 access$removeLocation(List list0, int v) {
        int v1 = t.b(v, list0);
        return v1 < 0 ? null : ((m0)list0.remove(v1));
    }

    public static final void access$removeRange(List list0, int v, int v1) {
        int v2 = t.b(v, list0);
        if(v2 < 0) {
            v2 = -(v2 + 1);
        }
        while(v2 < list0.size() && ((m0)list0.get(v2)).getLocation() < v1) {
            list0.remove(v2);
        }
    }

    public static final void access$setCompositionTracer$p(L l0) {
    }

    public static final int b(int v, List list0) {
        int v1 = list0.size() - 1;
        int v2 = 0;
        while(v2 <= v1) {
            int v3 = v2 + v1 >>> 1;
            int v4 = A.compare(((m0)list0.get(v3)).getLocation(), v);
            if(v4 < 0) {
                v2 = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v1 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v2 + 1);
    }

    public static final Object c(Object object0, Object object1, Object object2) {
        n0 n00 = object0 instanceof n0 ? ((n0)object0) : null;
        if(n00 != null) {
            if(!A.areEqual(n00.getLeft(), object1) || !A.areEqual(n00.getRight(), object2)) {
                object0 = t.c(n00.getLeft(), object1, object2);
                return object0 == null ? t.c(n00.getRight(), object1, object2) : object0;
            }
            return object0;
        }
        return null;
    }

    public static final Object cache(o o0, boolean z, a a0) {
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = a0.invoke();
            ((s)o0).updateRememberedValue(object0);
        }
        return object0;
    }

    public static final void composeImmediateRuntimeError(String s) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + s + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void composeRuntimeError(String s) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + s + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void deactivateCurrentGroup(C1 c10, o1 o10) {
        int v8;
        int v7;
        int v = c10.getCurrentGroup();
        int v1 = c10.getCurrentGroupEnd();
        while(v < v1) {
            Object object0 = c10.node(v);
            if(object0 instanceof l) {
                ((x)o10).deactivating(((l)object0), c10.getSlotsSize() - c10.slotsStartIndex$runtime_release(v), -1, -1);
            }
            int v2 = C1.access$slotIndex(c10, c10.b, c10.g(v));
            int v3 = C1.access$dataIndex(c10, c10.b, c10.g(v + 1));
            for(int v4 = v2; v4 < v3; ++v4) {
                int v5 = v4 - v2;
                Object object1 = c10.c[c10.b(v4)];
                if(object1 instanceof q1) {
                    p1 p10 = ((q1)object1).getWrapped();
                    if(!(p10 instanceof s1)) {
                        if(object1 != c10.set(v, v5, o.Companion.getEmpty())) {
                            t.composeImmediateRuntimeError("Slot table is out of sync");
                        }
                        int v6 = c10.getSlotsSize();
                        androidx.compose.runtime.d d0 = ((q1)object1).getAfter();
                        if(d0 == null || !d0.getValid()) {
                            v7 = -1;
                            v8 = -1;
                        }
                        else {
                            v7 = c10.anchorIndex(d0);
                            v8 = c10.getSlotsSize() - c10.slotsEndAllIndex$runtime_release(v7);
                        }
                        ((x)o10).forgetting(p10, v6 - v5, v7, v8);
                    }
                }
                else if(object1 instanceof RecomposeScopeImpl) {
                    if(object1 != c10.set(v, v5, o.Companion.getEmpty())) {
                        t.composeImmediateRuntimeError("Slot table is out of sync");
                    }
                    ((RecomposeScopeImpl)object1).release();
                }
            }
            ++v;
        }
    }

    public static final Object getCompositionLocalMap() {
        return t.c;
    }

    public static void getCompositionLocalMap$annotations() {
    }

    public static void getCompositionLocalMapKey$annotations() {
    }

    public static final Object getInvocation() {
        return t.a;
    }

    public static void getInvocation$annotations() {
    }

    public static void getInvocationKey$annotations() {
    }

    public static final Object getProvider() {
        return t.b;
    }

    public static void getProvider$annotations() {
    }

    public static void getProviderKey$annotations() {
    }

    public static final Object getProviderMaps() {
        return t.e;
    }

    public static void getProviderMaps$annotations() {
    }

    public static void getProviderMapsKey$annotations() {
    }

    public static final Object getProviderValues() {
        return t.d;
    }

    public static void getProviderValues$annotations() {
    }

    public static void getProviderValuesKey$annotations() {
    }

    public static final Object getReference() {
        return t.f;
    }

    public static void getReference$annotations() {
    }

    public static void getReferenceKey$annotations() {
    }

    public static void getReuseKey$annotations() {
    }

    public static final boolean isAfterFirstChild(C1 c10) {
        return c10.getCurrentGroup() > c10.getParent() + 1;
    }

    public static final boolean isAfterFirstChild(w1 w10) {
        return w10.getCurrentGroup() > w10.getParent() + 1;
    }

    public static final boolean isTraceInProgress() [...] // Inlined contents

    public static final void removeCurrentGroup(C1 c10, o1 o10) {
        int v4;
        int v = C1.access$dataIndex(c10, c10.b, c10.g(c10.getCurrentGroup()));
        int v1 = C1.access$dataIndex(c10, c10.b, c10.g(c10.groupSize(c10.getCurrentGroup()) + c10.getCurrentGroup()));
        while(v < v1) {
            Object object0 = c10.c[c10.b(v)];
            int v2 = -1;
            if(object0 instanceof l) {
                ((x)o10).releasing(((l)object0), c10.getSlotsSize() - v, -1, -1);
            }
            if(object0 instanceof q1) {
                int v3 = c10.getSlotsSize();
                androidx.compose.runtime.d d0 = ((q1)object0).getAfter();
                if(d0 == null || !d0.getValid()) {
                    v4 = -1;
                }
                else {
                    v2 = c10.anchorIndex(d0);
                    v4 = c10.getSlotsSize() - c10.slotsEndAllIndex$runtime_release(v2);
                }
                ((x)o10).forgetting(((q1)object0).getWrapped(), v3 - v, v2, v4);
            }
            if(object0 instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl)object0).release();
            }
            ++v;
        }
        c10.removeGroup();
    }

    public static final void runtimeCheck(boolean z) {
        if(!z) {
            t.composeImmediateRuntimeError("Check failed");
        }
    }

    public static final void runtimeCheck(boolean z, a a0) {
        if(!z) {
            t.composeImmediateRuntimeError(((String)a0.invoke()));
        }
    }

    public static final void sourceInformation(o o0, String s) {
        ((s)o0).sourceInformation(s);
    }

    public static final void sourceInformationMarkerEnd(o o0) {
        ((s)o0).sourceInformationMarkerEnd();
    }

    public static final void sourceInformationMarkerStart(o o0, int v, String s) {
        ((s)o0).sourceInformationMarkerStart(v, s);
    }

    public static final void traceEventEnd() {
    }

    public static final void traceEventStart(int v, int v1, int v2, String s) {
    }

    @f
    public static final void traceEventStart(int v, String s) {
    }

    public static final void withAfterAnchorInfo(C1 c10, androidx.compose.runtime.d d0, p p0) {
        int v1;
        int v;
        if(d0 == null || !d0.getValid()) {
            v = -1;
            v1 = -1;
        }
        else {
            v = c10.anchorIndex(d0);
            v1 = c10.getSlotsSize() - c10.slotsEndAllIndex$runtime_release(v);
        }
        p0.invoke(v, v1);
    }
}

