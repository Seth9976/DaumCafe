package androidx.compose.runtime.changelist;

import androidx.compose.animation.j0;
import androidx.compose.runtime.C1;
import androidx.compose.runtime.N;
import androidx.compose.runtime.d;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.p1;
import androidx.compose.runtime.u;
import androidx.compose.runtime.v;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.x0;
import androidx.compose.runtime.x1;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class a extends W {
    public static final int $stable = 8;
    public final V a;

    public a() {
        super();
        this.a = new V();
    }

    public final void clear() {
        this.a.clear();
    }

    public final void executeAndFlushAllPendingChanges(f f0, C1 c10, o1 o10) {
        this.a.executeAndFlushAllPendingOperations(f0, c10, o10);
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.a.isNotEmpty();
    }

    public final void pushAdvanceSlotsBy(int v) {
        e e0 = e.INSTANCE;
        V v1 = this.a;
        v1.pushOp(e0);
        U.setInt-A6tL2VI(v1, 0, v);
        if(v1.g != V.access$createExpectedArgMask(v1, e0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, e0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = e0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(e0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = e0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(e0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(e0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushAppendValue(d d0, Object object0) {
        androidx.compose.runtime.changelist.f f0 = androidx.compose.runtime.changelist.f.INSTANCE;
        V v0 = this.a;
        v0.pushOp(f0);
        U.setObject-DKhxnng(v0, 0, d0);
        U.setObject-DKhxnng(v0, 1, object0);
        if(v0.g != V.access$createExpectedArgMask(v0, f0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, f0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = f0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(f0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = f0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(f0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(f0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushCopyNodesToNewAnchorLocation(List list0, androidx.compose.runtime.internal.d d0) {
        if(!list0.isEmpty()) {
            h h0 = h.INSTANCE;
            V v0 = this.a;
            v0.pushOp(h0);
            U.setObject-DKhxnng(v0, 1, list0);
            U.setObject-DKhxnng(v0, 0, d0);
            if(v0.g != V.access$createExpectedArgMask(v0, h0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, h0.getObjects())) {
                StringBuilder stringBuilder0 = new StringBuilder();
                int v2 = h0.getInts();
                int v4 = 0;
                for(int v3 = 0; v3 < v2; ++v3) {
                    if((1 << v3 & v0.g) != 0) {
                        if(v4 > 0) {
                            stringBuilder0.append(", ");
                        }
                        stringBuilder0.append(h0.intParamName-w8GmfQM(v3));
                        ++v4;
                    }
                }
                String s = stringBuilder0.toString();
                StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
                int v5 = h0.getObjects();
                int v6 = 0;
                for(int v1 = 0; v1 < v5; ++v1) {
                    if((1 << v1 & v0.h) != 0) {
                        if(v4 > 0) {
                            stringBuilder1.append(", ");
                        }
                        stringBuilder1.append(h0.objectParamName-31yXWZQ(v1));
                        ++v6;
                    }
                }
                String s1 = stringBuilder1.toString();
                A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
                StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
                stringBuilder2.append(h0);
                stringBuilder2.append(". Not all arguments were provided. Missing ");
                j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
                j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
            }
        }
    }

    public final void pushCopySlotTableToAnchorLocation(w0 w00, v v0, x0 x00, x0 x01) {
        i i0 = i.INSTANCE;
        V v1 = this.a;
        v1.pushOp(i0);
        U.setObject-DKhxnng(v1, 0, w00);
        U.setObject-DKhxnng(v1, 1, v0);
        U.setObject-DKhxnng(v1, 3, x01);
        U.setObject-DKhxnng(v1, 2, x00);
        if(v1.g != V.access$createExpectedArgMask(v1, i0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, i0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = i0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(i0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = i0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(i0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(i0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushDeactivateCurrentGroup() {
        this.a.push(j.INSTANCE);
    }

    public final void pushDetermineMovableContentNodeIndex(androidx.compose.runtime.internal.d d0, d d1) {
        k k0 = k.INSTANCE;
        V v0 = this.a;
        v0.pushOp(k0);
        U.setObject-DKhxnng(v0, 0, d0);
        U.setObject-DKhxnng(v0, 1, d1);
        if(v0.g != V.access$createExpectedArgMask(v0, k0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, k0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = k0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(k0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = k0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(k0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(k0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushDowns(Object[] arr_object) {
        if(arr_object.length != 0) {
            l l0 = l.INSTANCE;
            V v1 = this.a;
            v1.pushOp(l0);
            U.setObject-DKhxnng(v1, 0, arr_object);
            if(v1.g != V.access$createExpectedArgMask(v1, l0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, l0.getObjects())) {
                StringBuilder stringBuilder0 = new StringBuilder();
                int v2 = l0.getInts();
                int v4 = 0;
                for(int v3 = 0; v3 < v2; ++v3) {
                    if((1 << v3 & v1.g) != 0) {
                        if(v4 > 0) {
                            stringBuilder0.append(", ");
                        }
                        stringBuilder0.append(l0.intParamName-w8GmfQM(v3));
                        ++v4;
                    }
                }
                String s = stringBuilder0.toString();
                StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
                int v5 = l0.getObjects();
                int v6 = 0;
                for(int v = 0; v < v5; ++v) {
                    if((1 << v & v1.h) != 0) {
                        if(v4 > 0) {
                            stringBuilder1.append(", ");
                        }
                        stringBuilder1.append(l0.objectParamName-31yXWZQ(v));
                        ++v6;
                    }
                }
                String s1 = stringBuilder1.toString();
                A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
                StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
                stringBuilder2.append(l0);
                stringBuilder2.append(". Not all arguments were provided. Missing ");
                j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
                j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
            }
        }
    }

    public final void pushEndCompositionScope(U7.l l0, u u0) {
        m m0 = m.INSTANCE;
        V v0 = this.a;
        v0.pushOp(m0);
        U.setObject-DKhxnng(v0, 0, l0);
        U.setObject-DKhxnng(v0, 1, u0);
        if(v0.g != V.access$createExpectedArgMask(v0, m0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, m0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = m0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(m0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = m0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(m0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(m0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushEndCurrentGroup() {
        this.a.push(n.INSTANCE);
    }

    public final void pushEndMovableContentPlacement() {
        this.a.push(o.INSTANCE);
    }

    public final void pushEnsureGroupStarted(d d0) {
        p p0 = p.INSTANCE;
        V v0 = this.a;
        v0.pushOp(p0);
        U.setObject-DKhxnng(v0, 0, d0);
        if(v0.g != V.access$createExpectedArgMask(v0, p0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, p0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = p0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(p0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = p0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(p0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(p0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushEnsureRootStarted() {
        this.a.push(q.INSTANCE);
    }

    public final void pushExecuteOperationsIn(a a0, androidx.compose.runtime.internal.d d0) {
        if(a0.isNotEmpty()) {
            g g0 = g.INSTANCE;
            V v0 = this.a;
            v0.pushOp(g0);
            U.setObject-DKhxnng(v0, 0, a0);
            U.setObject-DKhxnng(v0, 1, d0);
            if(v0.g != V.access$createExpectedArgMask(v0, g0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, g0.getObjects())) {
                StringBuilder stringBuilder0 = new StringBuilder();
                int v2 = g0.getInts();
                int v4 = 0;
                for(int v3 = 0; v3 < v2; ++v3) {
                    if((1 << v3 & v0.g) != 0) {
                        if(v4 > 0) {
                            stringBuilder0.append(", ");
                        }
                        stringBuilder0.append(g0.intParamName-w8GmfQM(v3));
                        ++v4;
                    }
                }
                String s = stringBuilder0.toString();
                StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
                int v5 = g0.getObjects();
                int v6 = 0;
                for(int v1 = 0; v1 < v5; ++v1) {
                    if((1 << v1 & v0.h) != 0) {
                        if(v4 > 0) {
                            stringBuilder1.append(", ");
                        }
                        stringBuilder1.append(g0.objectParamName-31yXWZQ(v1));
                        ++v6;
                    }
                }
                String s1 = stringBuilder1.toString();
                A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
                StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
                stringBuilder2.append(g0);
                stringBuilder2.append(". Not all arguments were provided. Missing ");
                j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
                j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
            }
        }
    }

    public static void pushExecuteOperationsIn$default(a a0, a a1, androidx.compose.runtime.internal.d d0, int v, Object object0) {
        if((v & 2) != 0) {
            d0 = null;
        }
        a0.pushExecuteOperationsIn(a1, d0);
    }

    public final void pushInsertSlots(d d0, x1 x10) {
        s s0 = s.INSTANCE;
        V v0 = this.a;
        v0.pushOp(s0);
        U.setObject-DKhxnng(v0, 0, d0);
        U.setObject-DKhxnng(v0, 1, x10);
        if(v0.g != V.access$createExpectedArgMask(v0, s0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, s0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = s0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(s0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s1 = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s1, "StringBuilder().apply(builderAction).toString()");
            int v5 = s0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(s0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s2 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(s0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s1, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s2, ").", stringBuilder2);
        }
    }

    public final void pushInsertSlots(d d0, x1 x10, androidx.compose.runtime.changelist.d d1) {
        t t0 = t.INSTANCE;
        V v0 = this.a;
        v0.pushOp(t0);
        U.setObject-DKhxnng(v0, 0, d0);
        U.setObject-DKhxnng(v0, 1, x10);
        U.setObject-DKhxnng(v0, 2, d1);
        if(v0.g != V.access$createExpectedArgMask(v0, t0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, t0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = t0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(t0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = t0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(t0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(t0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushMoveCurrentGroup(int v) {
        androidx.compose.runtime.changelist.v v1 = androidx.compose.runtime.changelist.v.INSTANCE;
        V v2 = this.a;
        v2.pushOp(v1);
        U.setInt-A6tL2VI(v2, 0, v);
        if(v2.g != V.access$createExpectedArgMask(v2, v1.getInts()) || v2.h != V.access$createExpectedArgMask(v2, v1.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v4 = v1.getInts();
            int v6 = 0;
            for(int v5 = 0; v5 < v4; ++v5) {
                if((1 << v5 & v2.g) != 0) {
                    if(v6 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(v1.intParamName-w8GmfQM(v5));
                    ++v6;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v7 = v1.getObjects();
            int v8 = 0;
            for(int v3 = 0; v3 < v7; ++v3) {
                if((1 << v3 & v2.h) != 0) {
                    if(v6 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(v1.objectParamName-31yXWZQ(v3));
                    ++v8;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(v1);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v6, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v8, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushMoveNode(int v, int v1, int v2) {
        w w0 = w.INSTANCE;
        V v3 = this.a;
        v3.pushOp(w0);
        U.setInt-A6tL2VI(v3, 1, v);
        U.setInt-A6tL2VI(v3, 0, v1);
        U.setInt-A6tL2VI(v3, 2, v2);
        if(v3.g != V.access$createExpectedArgMask(v3, w0.getInts()) || v3.h != V.access$createExpectedArgMask(v3, w0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v5 = w0.getInts();
            int v7 = 0;
            for(int v6 = 0; v6 < v5; ++v6) {
                if((1 << v6 & v3.g) != 0) {
                    if(v7 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(w0.intParamName-w8GmfQM(v6));
                    ++v7;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v8 = w0.getObjects();
            int v9 = 0;
            for(int v4 = 0; v4 < v8; ++v4) {
                if((1 << v4 & v3.h) != 0) {
                    if(v7 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(w0.objectParamName-31yXWZQ(v4));
                    ++v9;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(w0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v7, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v9, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushReleaseMovableGroupAtCurrent(N n0, v v0, x0 x00) {
        z z0 = z.INSTANCE;
        V v1 = this.a;
        v1.pushOp(z0);
        U.setObject-DKhxnng(v1, 0, n0);
        U.setObject-DKhxnng(v1, 1, v0);
        U.setObject-DKhxnng(v1, 2, x00);
        if(v1.g != V.access$createExpectedArgMask(v1, z0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, z0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = z0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(z0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = z0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(z0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(z0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushRemember(p1 p10) {
        androidx.compose.runtime.changelist.A a0 = androidx.compose.runtime.changelist.A.INSTANCE;
        V v0 = this.a;
        v0.pushOp(a0);
        U.setObject-DKhxnng(v0, 0, p10);
        if(v0.g != V.access$createExpectedArgMask(v0, a0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, a0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = a0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(a0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = a0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(a0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(a0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushRemoveCurrentGroup() {
        this.a.push(B.INSTANCE);
    }

    public final void pushRemoveNode(int v, int v1) {
        C c0 = C.INSTANCE;
        V v2 = this.a;
        v2.pushOp(c0);
        U.setInt-A6tL2VI(v2, 0, v);
        U.setInt-A6tL2VI(v2, 1, v1);
        if(v2.g != V.access$createExpectedArgMask(v2, c0.getInts()) || v2.h != V.access$createExpectedArgMask(v2, c0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v4 = c0.getInts();
            int v6 = 0;
            for(int v5 = 0; v5 < v4; ++v5) {
                if((1 << v5 & v2.g) != 0) {
                    if(v6 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(c0.intParamName-w8GmfQM(v5));
                    ++v6;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v7 = c0.getObjects();
            int v8 = 0;
            for(int v3 = 0; v3 < v7; ++v3) {
                if((1 << v3 & v2.h) != 0) {
                    if(v6 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(c0.objectParamName-31yXWZQ(v3));
                    ++v8;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(c0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v6, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v8, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushResetSlots() {
        this.a.push(D.INSTANCE);
    }

    public final void pushSideEffect(U7.a a0) {
        E e0 = E.INSTANCE;
        V v0 = this.a;
        v0.pushOp(e0);
        U.setObject-DKhxnng(v0, 0, a0);
        if(v0.g != V.access$createExpectedArgMask(v0, e0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, e0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = e0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(e0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = e0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(e0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(e0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushSkipToEndOfCurrentGroup() {
        this.a.push(F.INSTANCE);
    }

    public final void pushTrimValues(int v) {
        G g0 = G.INSTANCE;
        V v1 = this.a;
        v1.pushOp(g0);
        U.setInt-A6tL2VI(v1, 0, v);
        if(v1.g != V.access$createExpectedArgMask(v1, g0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, g0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = g0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(g0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = g0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(g0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(g0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushUpdateAnchoredValue(Object object0, d d0, int v) {
        H h0 = H.INSTANCE;
        V v1 = this.a;
        v1.pushOp(h0);
        U.setObject-DKhxnng(v1, 0, object0);
        U.setObject-DKhxnng(v1, 1, d0);
        U.setInt-A6tL2VI(v1, 0, v);
        if(v1.g != V.access$createExpectedArgMask(v1, h0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, h0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = h0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(h0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = h0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(h0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(h0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushUpdateAuxData(Object object0) {
        I i0 = I.INSTANCE;
        V v0 = this.a;
        v0.pushOp(i0);
        U.setObject-DKhxnng(v0, 0, object0);
        if(v0.g != V.access$createExpectedArgMask(v0, i0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, i0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = i0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(i0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = i0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(i0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(i0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushUpdateNode(Object object0, U7.p p0) {
        J j0 = J.INSTANCE;
        V v0 = this.a;
        v0.pushOp(j0);
        U.setObject-DKhxnng(v0, 0, object0);
        A.checkNotNull(p0, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        U.setObject-DKhxnng(v0, 1, ((U7.p)M.beforeCheckcastToFunctionOfArity(p0, 2)));
        if(v0.g != V.access$createExpectedArgMask(v0, j0.getInts()) || v0.h != V.access$createExpectedArgMask(v0, j0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = j0.getInts();
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                if((1 << v3 & v0.g) != 0) {
                    if(v4 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(j0.intParamName-w8GmfQM(v3));
                    ++v4;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v5 = j0.getObjects();
            int v6 = 0;
            for(int v1 = 0; v1 < v5; ++v1) {
                if((1 << v1 & v0.h) != 0) {
                    if(v4 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(j0.objectParamName-31yXWZQ(v1));
                    ++v6;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(j0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v4, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v6, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushUpdateValue(Object object0, int v) {
        K k0 = K.INSTANCE;
        V v1 = this.a;
        v1.pushOp(k0);
        U.setObject-DKhxnng(v1, 0, object0);
        U.setInt-A6tL2VI(v1, 0, v);
        if(v1.g != V.access$createExpectedArgMask(v1, k0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, k0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = k0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(k0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = k0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(k0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(k0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushUps(int v) {
        L l0 = L.INSTANCE;
        V v1 = this.a;
        v1.pushOp(l0);
        U.setInt-A6tL2VI(v1, 0, v);
        if(v1.g != V.access$createExpectedArgMask(v1, l0.getInts()) || v1.h != V.access$createExpectedArgMask(v1, l0.getObjects())) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v3 = l0.getInts();
            int v5 = 0;
            for(int v4 = 0; v4 < v3; ++v4) {
                if((1 << v4 & v1.g) != 0) {
                    if(v5 > 0) {
                        stringBuilder0.append(", ");
                    }
                    stringBuilder0.append(l0.intParamName-w8GmfQM(v4));
                    ++v5;
                }
            }
            String s = stringBuilder0.toString();
            StringBuilder stringBuilder1 = j0.t(s, "StringBuilder().apply(builderAction).toString()");
            int v6 = l0.getObjects();
            int v7 = 0;
            for(int v2 = 0; v2 < v6; ++v2) {
                if((1 << v2 & v1.h) != 0) {
                    if(v5 > 0) {
                        stringBuilder1.append(", ");
                    }
                    stringBuilder1.append(l0.objectParamName-31yXWZQ(v2));
                    ++v7;
                }
            }
            String s1 = stringBuilder1.toString();
            A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
            StringBuilder stringBuilder2 = new StringBuilder("Error while pushing ");
            stringBuilder2.append(l0);
            stringBuilder2.append(". Not all arguments were provided. Missing ");
            j0.y(v5, " int arguments (", s, ") and ", stringBuilder2);
            j0.D(v7, " object arguments (", s1, ").", stringBuilder2);
        }
    }

    public final void pushUseNode(Object object0) {
        if(object0 instanceof androidx.compose.runtime.l) {
            this.a.push(androidx.compose.runtime.changelist.M.INSTANCE);
        }
    }

    @Override  // androidx.compose.runtime.changelist.W
    public String toDebugString(String s) {
        StringBuilder stringBuilder0 = j0.s("ChangeList instance containing ");
        stringBuilder0.append(this.getSize());
        stringBuilder0.append(" operations");
        if(stringBuilder0.length() > 0) {
            stringBuilder0.append(":\n");
            stringBuilder0.append(this.a.toDebugString(s));
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }
}

