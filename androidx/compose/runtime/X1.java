package androidx.compose.runtime;

import B.e;
import U7.l;
import V7.a;
import androidx.collection.Q;
import androidx.collection.S;
import androidx.compose.runtime.tooling.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import jeb.synthetic.TWR;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.text.N;
import kotlin.text.T;

public final class x1 implements a, androidx.compose.runtime.tooling.a, Iterable {
    public static final int $stable = 8;
    public int[] b;
    public int c;
    public Object[] d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public ArrayList i;
    public HashMap j;
    public Q k;

    public x1() {
        super();
        this.b = new int[0];
        this.d = new Object[0];
        this.i = new ArrayList();
    }

    public final int a(StringBuilder stringBuilder0, int v, int v1) {
        for(int v2 = 0; v2 < v1; ++v2) {
            stringBuilder0.append(' ');
        }
        stringBuilder0.append("Group(");
        stringBuilder0.append(v);
        stringBuilder0.append(")");
        j0 j00 = this.sourceInformationOf(v);
        if(j00 != null) {
            String s = j00.getSourceInformation();
            if(s != null && (N.startsWith$default(s, "C(", false, 2, null) || N.startsWith$default(s, "CC(", false, 2, null))) {
                int v3 = T.indexOf$default(s, "(", 0, false, 6, null);
                int v4 = T.indexOf$default(s, ')', 0, false, 6, null);
                stringBuilder0.append(" ");
                String s1 = s.substring(v3 + 1, v4);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                stringBuilder0.append(s1);
                stringBuilder0.append("()");
            }
        }
        stringBuilder0.append(" key=");
        stringBuilder0.append(z1.access$key(this.b, v));
        int v5 = z1.access$groupSize(this.b, v);
        stringBuilder0.append(", nodes=");
        stringBuilder0.append(z1.access$nodeCount(this.b, v));
        stringBuilder0.append(", size=");
        stringBuilder0.append(v5);
        if(z1.access$hasMark(this.b, v)) {
            stringBuilder0.append(", mark");
        }
        if(z1.access$containsMark(this.b, v)) {
            stringBuilder0.append(", contains mark");
        }
        int v6 = v < this.c ? z1.access$dataAnchor(this.b, v) : this.e;
        int v7 = v + 1;
        int v8 = v7 < this.c ? z1.access$dataAnchor(this.b, v7) : this.e;
        if(v6 < 0 || v6 > v8 || v8 > this.e) {
            stringBuilder0.append(", *invalid data offsets " + v6 + '-' + v8 + '*');
        }
        else {
            if(z1.access$hasObjectKey(this.b, v)) {
                stringBuilder0.append(" objectKey=" + z1.access$summarize(String.valueOf(this.d[z1.access$objectKeyIndex(this.b, v)]), 10));
            }
            if(z1.access$isNode(this.b, v)) {
                stringBuilder0.append(" node=" + z1.access$summarize(String.valueOf(this.d[z1.access$nodeIndex(this.b, v)]), 10));
            }
            if(z1.access$hasAux(this.b, v)) {
                stringBuilder0.append(" aux=" + z1.access$summarize(String.valueOf(this.d[z1.access$auxIndex(this.b, v)]), 10));
            }
            int v9 = z1.access$slotAnchor(this.b, v);
            if(v9 < v8) {
                stringBuilder0.append(", slots=[");
                stringBuilder0.append(v9);
                stringBuilder0.append(": ");
                for(int v10 = v9; v10 < v8; ++v10) {
                    if(v10 != v9) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(z1.access$summarize(String.valueOf(this.d[v10]), 10));
                }
                stringBuilder0.append("]");
            }
        }
        stringBuilder0.append('\n');
        while(v7 < v + v5) {
            v7 += this.a(stringBuilder0, v7, v1 + 1);
        }
        return v5;
    }

    public final d anchor(int v) {
        if(this.g) {
            t.composeImmediateRuntimeError("use active SlotWriter to create an anchor location instead");
        }
        if(v < 0 || v >= this.c) {
            T0.throwIllegalArgumentException("Parameter index is out of range");
        }
        ArrayList arrayList0 = this.i;
        int v1 = z1.access$search(arrayList0, v, this.c);
        if(v1 < 0) {
            d d0 = new d(v);
            arrayList0.add(-(v1 + 1), d0);
            return d0;
        }
        return (d)arrayList0.get(v1);
    }

    public final int anchorIndex(d d0) {
        if(this.g) {
            t.composeImmediateRuntimeError("Use active SlotWriter to determine anchor location instead");
        }
        if(!d0.getValid()) {
            T0.throwIllegalArgumentException("Anchor refers to a group that was removed");
        }
        return d0.getLocation$runtime_release();
    }

    public final RecomposeScopeImpl b(int v) {
        for(int v1 = v; v1 > 0; v1 = z1.access$parentAnchor(this.b, v1)) {
            for(Object object0: new O(this, v1)) {
                if(object0 instanceof RecomposeScopeImpl) {
                    if(((RecomposeScopeImpl)object0).getUsed() && v1 != v) {
                        return (RecomposeScopeImpl)object0;
                    }
                    ((RecomposeScopeImpl)object0).setForcedRecompose(true);
                }
            }
        }
        return null;
    }

    public final void close$runtime_release(C1 c10, int[] arr_v, int v, Object[] arr_object, int v1, ArrayList arrayList0, HashMap hashMap0, Q q0) {
        if(c10.getTable$runtime_release() != this || !this.g) {
            T0.throwIllegalArgumentException("Unexpected writer close()");
        }
        this.g = false;
        this.setTo$runtime_release(arr_v, v, arr_object, v1, arrayList0, hashMap0, q0);
    }

    public final void close$runtime_release(w1 w10, HashMap hashMap0) {
        if(w10.getTable$runtime_release() != this || this.f <= 0) {
            t.composeImmediateRuntimeError("Unexpected reader close()");
        }
        --this.f;
        if(hashMap0 != null) {
            __monitor_enter(this);
            try {
                HashMap hashMap1 = this.j;
                if(hashMap1 == null) {
                    this.j = hashMap0;
                }
                else {
                    hashMap1.putAll(hashMap0);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
    }

    public final void collectCalledByInformation() {
        this.k = new Q(0, 1, null);
    }

    public final void collectSourceInformation() {
        this.j = new HashMap();
    }

    public final boolean containsMark() {
        return this.c > 0 && z1.access$containsMark(this.b, 0);
    }

    public static final void e(w1 w10, S s0, ArrayList arrayList0, Ref.BooleanRef ref$BooleanRef0, x1 x10, ArrayList arrayList1) {
        int v = w10.getGroupKey();
        if(s0.contains(v)) {
            if(v != -3) {
                arrayList0.add(w1.anchor$default(w10, 0, 1, null));
            }
            if(ref$BooleanRef0.element) {
                RecomposeScopeImpl recomposeScopeImpl0 = x10.b(w10.getCurrentGroup());
                if(recomposeScopeImpl0 == null) {
                    ref$BooleanRef0.element = false;
                    arrayList1.clear();
                }
                else {
                    arrayList1.add(recomposeScopeImpl0);
                    d d0 = recomposeScopeImpl0.getAnchor();
                    if(d0 != null && d0.getLocation$runtime_release() == w10.getCurrentGroup()) {
                        RecomposeScopeImpl recomposeScopeImpl1 = x10.b(w10.getParent());
                        if(recomposeScopeImpl1 != null) {
                            arrayList1.add(recomposeScopeImpl1);
                        }
                    }
                }
            }
            w10.skipGroup();
            return;
        }
        w10.startGroup();
        while(!w10.isGroupEnd()) {
            x1.e(w10, s0, arrayList0, ref$BooleanRef0, x10, arrayList1);
        }
        w10.endGroup();
    }

    public static final int f(Ref.IntRef ref$IntRef0, x1 x10, int v, int v1) {
        int v2 = ref$IntRef0.element;
        ref$IntRef0.element = v2 + 1;
        int v3 = z1.access$parentAnchor(x10.b, v2);
        if(v3 != v) {
            StringBuilder stringBuilder0 = e.t(v2, v, "Invalid parent index detected at ", ", expected parent index to be ", " found ");
            stringBuilder0.append(v3);
            T0.throwIllegalStateException(stringBuilder0.toString());
        }
        int v4 = z1.access$groupSize(x10.b, v2) + v2;
        if(v4 > x10.c) {
            T0.throwIllegalStateException(("A group extends past the end of the table at " + v2));
        }
        if(v4 > v1) {
            T0.throwIllegalStateException(("A group extends past its parent group at " + v2));
        }
        int v5 = z1.access$dataAnchor(x10.b, v2);
        int v6 = v2 < x10.c - 1 ? z1.access$dataAnchor(x10.b, v2 + 1) : x10.e;
        if(v6 > x10.d.length) {
            T0.throwIllegalStateException(("Slots for " + v2 + " extend past the end of the slot table"));
        }
        if(v5 > v6) {
            T0.throwIllegalStateException(("Invalid data anchor at " + v2));
        }
        if(z1.access$slotAnchor(x10.b, v2) > v6) {
            T0.throwIllegalStateException(("Slots start out of range at " + v2));
        }
        int v7 = z1.access$isNode(x10.b, v2);
        int v8 = z1.access$hasObjectKey(x10.b, v2);
        if(v6 - v5 < z1.access$hasAux(x10.b, v2) + (v8 + v7)) {
            T0.throwIllegalStateException(("Not enough slots added for group " + v2));
        }
        boolean z = z1.access$isNode(x10.b, v2);
        if(z && x10.d[z1.access$nodeIndex(x10.b, v2)] == null) {
            T0.throwIllegalStateException(("No node recorded for a node group at " + v2));
        }
        int v9;
        for(v9 = 0; ref$IntRef0.element < v4; v9 += x1.f(ref$IntRef0, x10, v2, v4)) {
        }
        int v10 = z1.access$nodeCount(x10.b, v2);
        int v11 = z1.access$groupSize(x10.b, v2);
        if(v10 != v9) {
            StringBuilder stringBuilder1 = e.t(v2, v10, "Incorrect node count detected at ", ", expected ", ", received ");
            stringBuilder1.append(v9);
            T0.throwIllegalStateException(stringBuilder1.toString());
        }
        int v12 = ref$IntRef0.element - v2;
        if(v11 != v12) {
            StringBuilder stringBuilder2 = e.t(v2, v11, "Incorrect slot count detected at ", ", expected ", ", received ");
            stringBuilder2.append(v12);
            T0.throwIllegalStateException(stringBuilder2.toString());
        }
        if(z1.access$containsAnyMark(x10.b, v2) && v2 > 0 && !z1.access$containsMark(x10.b, v)) {
            T0.throwIllegalStateException(("Expected group " + v + " to record it contains a mark because " + v2 + " does"));
        }
        return z ? 1 : v9;
    }

    @Override  // androidx.compose.runtime.tooling.a
    public b find(Object object0) {
        return new y1(this, 0, 0, 4, null).find(object0);
    }

    public static final void g(x1 x10, j0 j00) {
        ArrayList arrayList0 = j00.getGroups();
        if(arrayList0 != null) {
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = arrayList0.get(v1);
                if(object0 instanceof d) {
                    if(!((d)object0).getValid()) {
                        T0.throwIllegalArgumentException("Source map contains invalid anchor");
                    }
                    if(!x10.ownsAnchor(((d)object0))) {
                        T0.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                    }
                }
                else if(object0 instanceof j0) {
                    x1.g(x10, ((j0)object0));
                }
            }
        }
    }

    public final ArrayList getAnchors$runtime_release() {
        return this.i;
    }

    public final Q getCalledByMap$runtime_release() {
        return this.k;
    }

    @Override  // androidx.compose.runtime.tooling.a
    public Iterable getCompositionGroups() {
        return this;
    }

    public final int[] getGroups() {
        return this.b;
    }

    public final int getGroupsSize() {
        return this.c;
    }

    public final Object[] getSlots() {
        return this.d;
    }

    public final int getSlotsSize() {
        return this.e;
    }

    public final HashMap getSourceInformationMap$runtime_release() {
        return this.j;
    }

    public final int getVersion$runtime_release() {
        return this.h;
    }

    public final boolean getWriter$runtime_release() {
        return this.g;
    }

    public final boolean groupContainsAnchor(int v, d d0) {
        if(this.g) {
            t.composeImmediateRuntimeError("Writer is active");
        }
        if(v < 0 || v >= this.c) {
            t.composeImmediateRuntimeError("Invalid group index");
        }
        if(this.ownsAnchor(d0)) {
            int v1 = z1.access$groupSize(this.b, v);
            int v2 = d0.getLocation$runtime_release();
            return v <= v2 && v2 < v1 + v;
        }
        return false;
    }

    public final List invalidateGroupsWithKey$runtime_release(int v) {
        ArrayList arrayList0 = new ArrayList();
        List list0 = new ArrayList();
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ref$BooleanRef0.element = true;
        S s0 = new S(0, 1, null);
        s0.add(v);
        s0.add(-3);
        Q q0 = this.k;
        if(q0 != null) {
            S s1 = (S)q0.get(v);
            if(s1 != null) {
                s0.addAll(s1);
            }
        }
        w1 w10 = this.openReader();
        try {
            x1.e(w10, s0, arrayList0, ref$BooleanRef0, this, ((ArrayList)list0));
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(w10, throwable0);
            throw throwable0;
        }
        w10.close();
        C1 c10 = this.openWriter();
        try {
            c10.startGroup();
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                d d0 = (d)arrayList0.get(v2);
                if(d0.toIndexFor(c10) >= c10.getCurrentGroup()) {
                    c10.seek(d0);
                    c10.bashCurrentGroup();
                }
            }
            c10.skipToGroupEnd();
            c10.endGroup();
        }
        catch(Throwable throwable1) {
            c10.close(false);
            throw throwable1;
        }
        c10.close(true);
        return ref$BooleanRef0.element ? list0 : null;
    }

    @Override  // androidx.compose.runtime.tooling.a
    public boolean isEmpty() {
        return this.c == 0;
    }

    @Override
    public Iterator iterator() {
        return new g0(this, 0, this.c);
    }

    public final w1 openReader() {
        if(this.g) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        ++this.f;
        return new w1(this);
    }

    public final C1 openWriter() {
        if(this.g) {
            t.composeImmediateRuntimeError("Cannot start a writer when another writer is pending");
        }
        if(this.f > 0) {
            t.composeImmediateRuntimeError("Cannot start a writer when a reader is pending");
        }
        this.g = true;
        ++this.h;
        return new C1(this);
    }

    public final boolean ownsAnchor(d d0) {
        if(d0.getValid()) {
            int v = z1.access$search(this.i, d0.getLocation$runtime_release(), this.c);
            return v >= 0 && A.areEqual(this.i.get(v), d0);
        }
        return false;
    }

    public final Object read(l l0) {
        Object object0;
        w1 w10 = this.openReader();
        try {
            object0 = l0.invoke(w10);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(w10, throwable0);
            throw throwable0;
        }
        w10.close();
        return object0;
    }

    public final void setAnchors$runtime_release(ArrayList arrayList0) {
        this.i = arrayList0;
    }

    public final void setCalledByMap$runtime_release(Q q0) {
        this.k = q0;
    }

    public final void setSourceInformationMap$runtime_release(HashMap hashMap0) {
        this.j = hashMap0;
    }

    public final void setTo$runtime_release(int[] arr_v, int v, Object[] arr_object, int v1, ArrayList arrayList0, HashMap hashMap0, Q q0) {
        this.b = arr_v;
        this.c = v;
        this.d = arr_object;
        this.e = v1;
        this.i = arrayList0;
        this.j = hashMap0;
        this.k = q0;
    }

    public final void setVersion$runtime_release(int v) {
        this.h = v;
    }

    public final Object slot$runtime_release(int v, int v1) {
        int v2 = z1.access$slotAnchor(this.b, v);
        return v1 < 0 || v1 >= (v + 1 >= this.c ? this.d.length : z1.access$dataAnchor(this.b, v + 1)) - v2 ? o.Companion.getEmpty() : this.d[v2 + v1];
    }

    public final List slotsOf$runtime_release(int v) {
        int v2;
        int v1 = z1.access$dataAnchor(this.b, v);
        if(v + 1 < this.c) {
            v2 = z1.access$dataAnchor(this.b, v + 1);
            return b0.toList(this.d).subList(v1, v2);
        }
        v2 = this.d.length;
        return b0.toList(this.d).subList(v1, v2);
    }

    public final j0 sourceInformationOf(int v) {
        HashMap hashMap0 = this.j;
        if(hashMap0 != null) {
            if(this.g) {
                t.composeImmediateRuntimeError("use active SlotWriter to crate an anchor for location instead");
            }
            if(v >= 0) {
                int v1 = this.c;
                if(v < v1) {
                    d d0 = z1.access$find(this.i, v, v1);
                    return d0 == null ? null : ((j0)hashMap0.get(d0));
                }
            }
            return null;
        }
        return null;
    }

    public final String toDebugString() {
        if(this.g) {
            return this.toString();
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.toString());
        stringBuilder0.append('\n');
        int v = this.c;
        if(v > 0) {
            for(int v1 = 0; v1 < v; v1 += this.a(stringBuilder0, v1, 0)) {
            }
        }
        else {
            stringBuilder0.append("<EMPTY>");
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final void verifyWellFormed() {
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        if(this.c > 0) {
            while(true) {
                int v1 = ref$IntRef0.element;
                int v2 = this.c;
                if(v1 >= v2) {
                    break;
                }
                x1.f(ref$IntRef0, this, -1, z1.access$groupSize(this.b, v1) + v1);
            }
            if(v1 != v2) {
                T0.throwIllegalStateException(("Incomplete group at root " + ref$IntRef0.element + " expected to be " + this.c));
            }
        }
        for(int v3 = this.e; v3 < this.d.length; ++v3) {
            if(this.d[v3] != null) {
                T0.throwIllegalStateException(("Non null value in the slot gap at index " + v3));
            }
        }
        ArrayList arrayList0 = this.i;
        int v4 = arrayList0.size();
        int v5 = 0;
        for(int v = -1; v5 < v4; v = v6) {
            int v6 = ((d)arrayList0.get(v5)).toIndexFor(this);
            if(v6 < 0 || v6 > this.c) {
                T0.throwIllegalArgumentException("Invalid anchor, location out of bound");
            }
            if(v >= v6) {
                T0.throwIllegalArgumentException("Anchor is out of order");
            }
            ++v5;
        }
        HashMap hashMap0 = this.j;
        if(hashMap0 != null) {
            for(Object object0: hashMap0.entrySet()) {
                d d0 = (d)((Map.Entry)object0).getKey();
                j0 j00 = (j0)((Map.Entry)object0).getValue();
                if(!d0.getValid()) {
                    T0.throwIllegalArgumentException("Source map contains invalid anchor");
                }
                if(!this.ownsAnchor(d0)) {
                    T0.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                }
                x1.g(this, j00);
            }
        }
    }

    public final Object write(l l0) {
        Object object0;
        C1 c10 = this.openWriter();
        try {
            object0 = l0.invoke(c10);
        }
        catch(Throwable throwable0) {
            c10.close(false);
            throw throwable0;
        }
        c10.close(true);
        return object0;
    }
}

