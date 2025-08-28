package androidx.compose.foundation.layout;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.collection.P;
import androidx.collection.Q;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.w0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Ref.ObjectRef;

public abstract class FlowLayoutKt {
    public static final c0 a;
    public static final c0 b;

    static {
        FlowLayoutKt.a = c0.Companion.vertical$foundation_layout_release(g.Companion.getTop());
        FlowLayoutKt.b = c0.Companion.horizontal$foundation_layout_release(g.Companion.getStart());
    }

    public static final void FlowColumn(w w0, A a0, s s0, int v, int v1, j0 j00, q q0, o o0, int v2, int v3) {
        int v8;
        int v7;
        s s2;
        A a2;
        j0 j01;
        w w1;
        j0 j03;
        int v6;
        int v5;
        s s1;
        A a1;
        int v4;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x9A620FF8);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
            a1 = a0;
        }
        else if((v2 & 0x30) == 0) {
            a1 = a0;
            v4 |= (((androidx.compose.runtime.s)o1).changed(a1) ? 0x20 : 16);
        }
        else {
            a1 = a0;
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            s1 = s0;
        }
        else if((v2 & 0x180) == 0) {
            s1 = s0;
            v4 |= (((androidx.compose.runtime.s)o1).changed(s1) ? 0x100 : 0x80);
        }
        else {
            s1 = s0;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            v5 = v;
        }
        else if((v2 & 0xC00) == 0) {
            v5 = v;
            v4 |= (((androidx.compose.runtime.s)o1).changed(v5) ? 0x800 : 0x400);
        }
        else {
            v5 = v;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            v6 = v1;
        }
        else if((v2 & 0x6000) == 0) {
            v6 = v1;
            v4 |= (((androidx.compose.runtime.s)o1).changed(v6) ? 0x4000 : 0x2000);
        }
        else {
            v6 = v1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(j00) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            w w2 = (v3 & 1) == 0 ? w0 : w.Companion;
            if((v3 & 2) != 0) {
                a1 = Arrangement.INSTANCE.getTop();
            }
            if((v3 & 4) != 0) {
                s1 = Arrangement.INSTANCE.getStart();
            }
            if((v3 & 8) != 0) {
                v5 = 0x7FFFFFFF;
            }
            if((v3 & 16) != 0) {
                v6 = 0x7FFFFFFF;
            }
            j0 j02 = (v3 & 0x20) == 0 ? j00 : j0.Companion.getClip();
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((0x70000 & v4) == 0x20000 || object0 == o.Companion.getEmpty()) {
                object0 = j02.createOverflowState$foundation_layout_release();
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            w0 w00 = FlowLayoutKt.columnMeasurementMultiContentHelper(a1, s1, v5, v6, ((FlowLayoutOverflowState)object0), ((androidx.compose.runtime.s)o1), v4 >> 3 & 0x1FFE);
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((((v4 & 0x380000) == 0x100000 ? 1 : 0) | ((0x70000 & v4) == 0x20000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new ArrayList();
                ((List)object1).add(b.composableLambdaInstance(0x3AC36FC9, true, new p(q0) {
                    final q $content;

                    {
                        this.$content = q0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                            return;
                        }
                        this.$content.invoke(n0.INSTANCE, o0, 6);
                    }
                }));
                j02.addOverflowComposables$foundation_layout_release(((FlowLayoutOverflowState)object0), ((List)object1));
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            p p0 = LayoutKt.combineAsVirtualLayouts(((List)object1));
            boolean z = ((androidx.compose.runtime.s)o1).changed(w00);
            Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(z || object2 == o.Companion.getEmpty()) {
                object2 = y0.createMeasurePolicy(w00);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object2);
            }
            int v9 = k.getCurrentCompositeKeyHash(((androidx.compose.runtime.s)o1), 0);
            F f0 = ((androidx.compose.runtime.s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((androidx.compose.runtime.s)o1), w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(((androidx.compose.runtime.s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((androidx.compose.runtime.s)o1).startReusableNode();
            if(((androidx.compose.runtime.s)o1).getInserting()) {
                ((androidx.compose.runtime.s)o1).createNode(a3);
            }
            else {
                ((androidx.compose.runtime.s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((androidx.compose.runtime.s)o1));
            p p1 = z.e(f1, o2, ((androidx.compose.ui.layout.n0)object2), o2, f0);
            if(((androidx.compose.runtime.s)o2).getInserting()) {
                j03 = j02;
                z.w(v9, ((androidx.compose.runtime.s)o2), v9, p1);
            }
            else {
                j03 = j02;
                if(!kotlin.jvm.internal.A.areEqual(((androidx.compose.runtime.s)o2).rememberedValue(), v9)) {
                    z.w(v9, ((androidx.compose.runtime.s)o2), v9, p1);
                }
            }
            boolean z1 = !androidx.compose.animation.j0.A(p0, ((androidx.compose.runtime.s)o1), e.g(f1, ((androidx.compose.runtime.s)o2), w3, 0));
            j01 = j03;
            a2 = a1;
            s2 = s1;
            v7 = v5;
            v8 = v6;
            w1 = w2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            j01 = j00;
            a2 = a1;
            s2 = s1;
            v7 = v5;
            v8 = v6;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, a2, s2, v7, v8, j01, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final s $horizontalArrangement;
                final int $maxItemsInEachColumn;
                final int $maxLines;
                final w $modifier;
                final j0 $overflow;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$verticalArrangement = a0;
                    this.$horizontalArrangement = s0;
                    this.$maxItemsInEachColumn = v;
                    this.$maxLines = v1;
                    this.$overflow = j00;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    FlowLayoutKt.FlowColumn(this.$modifier, this.$verticalArrangement, this.$horizontalArrangement, this.$maxItemsInEachColumn, this.$maxLines, this.$overflow, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void FlowRow(w w0, s s0, A a0, int v, int v1, androidx.compose.foundation.layout.y0 y00, q q0, o o0, int v2, int v3) {
        int v8;
        int v7;
        A a2;
        s s2;
        androidx.compose.foundation.layout.y0 y01;
        w w1;
        androidx.compose.foundation.layout.y0 y03;
        int v6;
        int v5;
        A a1;
        s s1;
        int v4;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(437853230);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
            s1 = s0;
        }
        else if((v2 & 0x30) == 0) {
            s1 = s0;
            v4 |= (((androidx.compose.runtime.s)o1).changed(s1) ? 0x20 : 16);
        }
        else {
            s1 = s0;
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            a1 = a0;
        }
        else if((v2 & 0x180) == 0) {
            a1 = a0;
            v4 |= (((androidx.compose.runtime.s)o1).changed(a1) ? 0x100 : 0x80);
        }
        else {
            a1 = a0;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            v5 = v;
        }
        else if((v2 & 0xC00) == 0) {
            v5 = v;
            v4 |= (((androidx.compose.runtime.s)o1).changed(v5) ? 0x800 : 0x400);
        }
        else {
            v5 = v;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            v6 = v1;
        }
        else if((v2 & 0x6000) == 0) {
            v6 = v1;
            v4 |= (((androidx.compose.runtime.s)o1).changed(v6) ? 0x4000 : 0x2000);
        }
        else {
            v6 = v1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changed(y00) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            w w2 = (v3 & 1) == 0 ? w0 : w.Companion;
            if((v3 & 2) != 0) {
                s1 = Arrangement.INSTANCE.getStart();
            }
            if((v3 & 4) != 0) {
                a1 = Arrangement.INSTANCE.getTop();
            }
            if((v3 & 8) != 0) {
                v5 = 0x7FFFFFFF;
            }
            if((v3 & 16) != 0) {
                v6 = 0x7FFFFFFF;
            }
            androidx.compose.foundation.layout.y0 y02 = (v3 & 0x20) == 0 ? y00 : androidx.compose.foundation.layout.y0.Companion.getClip();
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((0x70000 & v4) == 0x20000 || object0 == o.Companion.getEmpty()) {
                object0 = y02.createOverflowState$foundation_layout_release();
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            w0 w00 = FlowLayoutKt.rowMeasurementMultiContentHelper(s1, a1, v5, v6, ((FlowLayoutOverflowState)object0), ((androidx.compose.runtime.s)o1), v4 >> 3 & 0x1FFE);
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((((v4 & 0x380000) == 0x100000 ? 1 : 0) | ((0x70000 & v4) == 0x20000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new ArrayList();
                ((List)object1).add(b.composableLambdaInstance(-139531073, true, new p(q0) {
                    final q $content;

                    {
                        this.$content = q0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                            return;
                        }
                        this.$content.invoke(C0.INSTANCE, o0, 6);
                    }
                }));
                y02.addOverflowComposables$foundation_layout_release(((FlowLayoutOverflowState)object0), ((List)object1));
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            p p0 = LayoutKt.combineAsVirtualLayouts(((List)object1));
            boolean z = ((androidx.compose.runtime.s)o1).changed(w00);
            Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(z || object2 == o.Companion.getEmpty()) {
                object2 = y0.createMeasurePolicy(w00);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object2);
            }
            int v9 = k.getCurrentCompositeKeyHash(((androidx.compose.runtime.s)o1), 0);
            F f0 = ((androidx.compose.runtime.s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((androidx.compose.runtime.s)o1), w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(((androidx.compose.runtime.s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((androidx.compose.runtime.s)o1).startReusableNode();
            if(((androidx.compose.runtime.s)o1).getInserting()) {
                ((androidx.compose.runtime.s)o1).createNode(a3);
            }
            else {
                ((androidx.compose.runtime.s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((androidx.compose.runtime.s)o1));
            p p1 = z.e(f1, o2, ((androidx.compose.ui.layout.n0)object2), o2, f0);
            if(((androidx.compose.runtime.s)o2).getInserting()) {
                y03 = y02;
                z.w(v9, ((androidx.compose.runtime.s)o2), v9, p1);
            }
            else {
                y03 = y02;
                if(!kotlin.jvm.internal.A.areEqual(((androidx.compose.runtime.s)o2).rememberedValue(), v9)) {
                    z.w(v9, ((androidx.compose.runtime.s)o2), v9, p1);
                }
            }
            boolean z1 = !androidx.compose.animation.j0.A(p0, ((androidx.compose.runtime.s)o1), e.g(f1, ((androidx.compose.runtime.s)o2), w3, 0));
            y01 = y03;
            s2 = s1;
            a2 = a1;
            v7 = v5;
            v8 = v6;
            w1 = w2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            y01 = y00;
            s2 = s1;
            a2 = a1;
            v7 = v5;
            v8 = v6;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, s2, a2, v7, v8, y01, q0, v2, v3) {
                final int $$changed;
                final int $$default;
                final q $content;
                final s $horizontalArrangement;
                final int $maxItemsInEachRow;
                final int $maxLines;
                final w $modifier;
                final androidx.compose.foundation.layout.y0 $overflow;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$horizontalArrangement = s0;
                    this.$verticalArrangement = a0;
                    this.$maxItemsInEachRow = v;
                    this.$maxLines = v1;
                    this.$overflow = y00;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    FlowLayoutKt.FlowRow(this.$modifier, this.$horizontalArrangement, this.$verticalArrangement, this.$maxItemsInEachRow, this.$maxLines, this.$overflow, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final long a(List list0, q q0, q q1, int v, int v1, int v2, int v3, int v4, FlowLayoutOverflowState flowLayoutOverflowState0) {
        int v22;
        if(list0.isEmpty()) {
            return androidx.collection.s.constructor-impl(0, 0);
        }
        q0 q00 = new q0(v3, flowLayoutOverflowState0, N0.constructor-impl(0, v, 0, 0x7FFFFFFF), v4, v1, v2, null);
        J j0 = (J)s0.getOrNull(list0, 0);
        int v5 = j0 == null ? 0 : ((Number)q1.invoke(j0, 0, v)).intValue();
        int v6 = j0 == null ? 0 : ((Number)q0.invoke(j0, 0, v5)).intValue();
        boolean z = true;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;
        if(q00.getWrapInfo-OpUlnko(list0.size() > 1, 0, androidx.collection.s.constructor-impl(v, 0x7FFFFFFF), (j0 == null ? null : androidx.collection.s.box-impl(androidx.collection.s.constructor-impl(v6, v5))), 0, 0, 0, false, false).isLastItemInContainer()) {
            if(j0 == null) {
                z = false;
            }
            androidx.collection.s s0 = flowLayoutOverflowState0.ellipsisSize-F35zm-w$foundation_layout_release(z, 0, 0);
            return s0 == null ? androidx.collection.s.constructor-impl(0, 0) : androidx.collection.s.constructor-impl(androidx.collection.s.getSecond-impl(s0.unbox-impl()), 0);
        }
        int v10 = list0.size();
        int v11 = v;
        int v12 = 0;
        int v13 = 0;
        int v14 = 0;
        while(v12 < v10) {
            int v15 = v11 - v6;
            int v16 = Math.max(v9, v5);
            J j1 = (J)s0.getOrNull(list0, v12 + 1);
            int v17 = j1 == null ? 0 : ((Number)q1.invoke(j1, ((int)(v12 + 1)), v)).intValue();
            int v18 = j1 == null ? 0 : ((Number)q0.invoke(j1, ((int)(v12 + 1)), v17)).intValue() + v1;
            int v19 = v12 + 1 - v14;
            p0 p00 = q00.getWrapInfo-OpUlnko(v12 + 2 < list0.size(), v19, androidx.collection.s.constructor-impl(v15, 0x7FFFFFFF), (j1 == null ? null : androidx.collection.s.box-impl(androidx.collection.s.constructor-impl(v18, v17))), v7, v8, v16, false, false);
            if(p00.isLastItemInLine()) {
                int v20 = v16 + v2 + v8;
                o0 o00 = q00.getWrapEllipsisInfo(p00, j1 != null, v7, v20, v15, v19);
                ++v7;
                if(p00.isLastItemInContainer()) {
                    if(o00 != null) {
                        long v21 = o00.getEllipsisSize-OO21N7I();
                        if(!o00.getPlaceEllipsisOnLastContentLine()) {
                            v20 += androidx.collection.s.getSecond-impl(v21) + v2;
                        }
                    }
                    return androidx.collection.s.constructor-impl(v20 - v2, v12 + 1);
                }
                v8 = v20;
                v6 = v18 - v1;
                v14 = v12 + 1;
                v9 = 0;
                v22 = v;
            }
            else {
                v9 = v16;
                v22 = v15;
                v6 = v18;
            }
            ++v12;
            v13 = v12;
            v11 = v22;
            v5 = v17;
        }
        return androidx.collection.s.constructor-impl(v8 - v2, v13);
    }

    public static final int access$maxIntrinsicMainAxisSize(List list0, q q0, int v, int v1, int v2) {
        int v3 = list0.size();
        int v5 = 0;
        int v6 = 0;
        int v7 = 0;
        for(int v4 = 0; v4 < v3; ++v4) {
            int v8 = ((Number)q0.invoke(((J)list0.get(v4)), v4, v)).intValue() + v1;
            if(v4 + 1 - v6 == v2 || v4 + 1 == list0.size()) {
                v5 = Math.max(v5, v7 + v8 - v1);
                v7 = 0;
                v6 = v4;
            }
            else {
                v7 += v8;
            }
        }
        return v5;
    }

    public static final int access$minIntrinsicMainAxisSize(List list0, q q0, q q1, int v, int v1, int v2, int v3, int v4, FlowLayoutOverflowState flowLayoutOverflowState0) {
        int v13;
        int v11;
        if(!list0.isEmpty()) {
            int v5 = list0.size();
            int[] arr_v = new int[v5];
            for(int v6 = 0; v6 < v5; ++v6) {
                arr_v[v6] = 0;
            }
            int v7 = list0.size();
            int[] arr_v1 = new int[v7];
            for(int v8 = 0; v8 < v7; ++v8) {
                arr_v1[v8] = 0;
            }
            int v9 = list0.size();
            for(int v10 = 0; true; ++v10) {
                v11 = 0x7FFFFFFF;
                if(v10 >= v9) {
                    break;
                }
                J j0 = (J)list0.get(v10);
                int v12 = ((Number)q0.invoke(j0, v10, v)).intValue();
                arr_v[v10] = v12;
                arr_v1[v10] = ((Number)q1.invoke(j0, v10, v12)).intValue();
            }
            if(v4 != 0x7FFFFFFF && v3 != 0x7FFFFFFF) {
                v11 = v3 * v4;
            }
            if(v11 < list0.size() && (flowLayoutOverflowState0.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandIndicator || flowLayoutOverflowState0.getType$foundation_layout_release() == FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator)) {
                v13 = 1;
            }
            else if(v11 < list0.size() || v4 < flowLayoutOverflowState0.getMinLinesToShowCollapse$foundation_layout_release() || flowLayoutOverflowState0.getType$foundation_layout_release() != FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator) {
                v13 = 0;
            }
            else {
                v13 = 1;
            }
            int v14 = Math.min(v11 - v13, list0.size());
            int v15 = b0.sum(arr_v);
            int v16 = list0.size();
            if(v7 == 0) {
                throw new NoSuchElementException();
            }
            int v17 = arr_v1[0];
            A0 a00 = new Z7.q(1, b0.getLastIndex(arr_v1)).iterator();
            while(a00.hasNext()) {
                int v18 = arr_v1[a00.nextInt()];
                if(v17 < v18) {
                    v17 = v18;
                }
            }
            if(v5 == 0) {
                throw new NoSuchElementException();
            }
            int v19 = arr_v[0];
            A0 a01 = new Z7.q(1, b0.getLastIndex(arr_v)).iterator();
            while(a01.hasNext()) {
                int v20 = arr_v[a01.nextInt()];
                if(v19 < v20) {
                    v19 = v20;
                }
            }
            int v21 = v19;
            int v22 = (v16 - 1) * v1 + v15;
            int v23 = v22;
            while(v21 <= v23 && v17 != v) {
                int v24 = (v21 + v23) / 2;
                long v25 = FlowLayoutKt.a(list0, new FlowLayoutKt.intrinsicCrossAxisSize.1(arr_v), new FlowLayoutKt.intrinsicCrossAxisSize.2(arr_v1), v24, v1, v2, v3, v4, flowLayoutOverflowState0);
                v17 = androidx.collection.s.getFirst-impl(v25);
                if(v17 <= v && androidx.collection.s.getSecond-impl(v25) >= v14) {
                    if(v17 < v) {
                        v23 = v24 - 1;
                        v22 = v24;
                        continue;
                    }
                    return v24;
                }
                v21 = v24 + 1;
                if(v21 > v23) {
                    return v21;
                }
                v22 = v24;
            }
            return v22;
        }
        return 0;
    }

    public static final m0 b(Iterator iterator0, x0 x00) {
        try {
            if(iterator0 instanceof O) {
                kotlin.jvm.internal.A.checkNotNull(x00);
                return ((O)iterator0).getNext$foundation_layout_release(x00);
            }
            return iterator0.next();
        }
        catch(IndexOutOfBoundsException unused_ex) {
            return null;
        }
    }

    public static final androidx.compose.ui.layout.o0 breakDownItems-di9J0FM(androidx.compose.ui.layout.q0 q00, FlowLineMeasurePolicy flowLineMeasurePolicy0, Iterator iterator0, float f, float f1, long v, int v1, int v2, FlowLayoutOverflowState flowLayoutOverflowState0) {
        int v56;
        int v55;
        Q q2;
        ArrayList arrayList3;
        int v41;
        o0 o03;
        int v40;
        int v39;
        P p5;
        int v38;
        int v37;
        int v36;
        int v35;
        int v34;
        int v33;
        P p4;
        androidx.collection.s s2;
        androidx.collection.s s1;
        long v30;
        int v29;
        int v28;
        int v27;
        ArrayList arrayList2;
        Q q1;
        int v26;
        int v25;
        o0 o00;
        P p3;
        ArrayList arrayList1;
        P p2;
        long v11;
        androidx.compose.runtime.collection.e e0 = new androidx.compose.runtime.collection.e(new androidx.compose.ui.layout.o0[16], 0);
        int v3 = c.getMaxWidth-impl(v);
        int v4 = c.getMinWidth-impl(v);
        int v5 = c.getMaxHeight-impl(v);
        Q q0 = androidx.collection.w.mutableIntObjectMapOf();
        ArrayList arrayList0 = new ArrayList();
        int v6 = (int)(((float)Math.ceil(q00.toPx-0680j_4(f))));
        int v7 = (int)(((float)Math.ceil(q00.toPx-0680j_4(f1))));
        long v8 = N0.constructor-impl(0, v3, 0, v5);
        long v9 = N0.toBoxConstraints-OenEA2s(N0.copy-yUG9Ft0$default(v8, 0, 0, 0, 0, 14, null), (flowLineMeasurePolicy0.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical));
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        int v10 = 0;
        x0 x00 = iterator0 instanceof O ? new x0(0, 0, q00.toDp-u2uoSUM(v3), q00.toDp-u2uoSUM(v5), null) : null;
        m0 m00 = iterator0.hasNext() ? FlowLayoutKt.b(iterator0, x00) : null;
        androidx.collection.s s0 = m00 == null ? null : androidx.collection.s.box-impl(FlowLayoutKt.measureAndCache-rqJ1uqs(m00, flowLineMeasurePolicy0, v9, new l(ref$ObjectRef0) {
            final Ref.ObjectRef $placeableItem;

            {
                this.$placeableItem = ref$ObjectRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.layout.N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.N0 n00) {
                this.$placeableItem.element = n00;
            }
        }));
        Integer integer0 = s0 == null ? null : androidx.collection.s.getFirst-impl(s0.unbox-impl());
        Integer integer1 = s0 == null ? null : androidx.collection.s.getSecond-impl(s0.unbox-impl());
        P p0 = new P(0, 1, null);
        P p1 = new P(0, 1, null);
        q0 q01 = new q0(v1, flowLayoutOverflowState0, v, v2, v6, v7, null);
        p0 p00 = q01.getWrapInfo-OpUlnko(iterator0.hasNext(), 0, androidx.collection.s.constructor-impl(v3, v5), s0, 0, 0, 0, false, false);
        if(p00.isLastItemInContainer()) {
            v11 = v9;
            p2 = p0;
            arrayList1 = arrayList0;
            p3 = p1;
            o00 = q01.getWrapEllipsisInfo(p00, s0 != null, -1, 0, v3, 0);
        }
        else {
            arrayList1 = arrayList0;
            v11 = v9;
            p2 = p0;
            p3 = p1;
            o00 = null;
        }
        int v12 = v3;
        o0 o01 = o00;
        m0 m01 = m00;
        int v13 = v4;
        int v14 = 0;
        int v15 = 0;
        int v16 = 0;
        int v17 = 0;
        int v18 = 0;
        int v19 = v5;
        while(!p00.isLastItemInContainer() && m01 != null) {
            kotlin.jvm.internal.A.checkNotNull(integer0);
            int v20 = (int)integer0;
            kotlin.jvm.internal.A.checkNotNull(integer1);
            int v21 = v17 + v20;
            int v22 = Math.max(v18, ((int)integer1));
            int v23 = v12 - v20;
            flowLayoutOverflowState0.setItemShown$foundation_layout_release(v15 + 1);
            arrayList1.add(m01);
            q0.set(v15, ref$ObjectRef0.element);
            int v24 = v15 + 1 - v16;
            boolean z = v24 < v1;
            if(x00 == null) {
                v28 = v15 + 1;
                v25 = v16;
                q1 = q0;
                arrayList2 = arrayList1;
            }
            else {
                if(z) {
                    v25 = v16;
                    v26 = v10;
                }
                else {
                    v25 = v16;
                    v26 = v10 + 1;
                }
                if(z) {
                    q1 = q0;
                    arrayList2 = arrayList1;
                    v27 = B.coerceAtLeast(v23 - v6, 0);
                }
                else {
                    q1 = q0;
                    arrayList2 = arrayList1;
                    v27 = v3;
                }
                float f2 = q00.toDp-u2uoSUM(v27);
                if(z) {
                    v28 = v15 + 1;
                    v29 = v5;
                }
                else {
                    v28 = v15 + 1;
                    v29 = B.coerceAtLeast(v5 - v22 - v7, 0);
                }
                x00.update-4j6BHR0$foundation_layout_release(v26, (z ? v24 : 0), f2, q00.toDp-u2uoSUM(v29));
            }
            m0 m02 = iterator0.hasNext() ? FlowLayoutKt.b(iterator0, x00) : null;
            ref$ObjectRef0.element = null;
            if(m02 == null) {
                v30 = v11;
                s1 = null;
            }
            else {
                v30 = v11;
                s1 = androidx.collection.s.box-impl(FlowLayoutKt.measureAndCache-rqJ1uqs(m02, flowLineMeasurePolicy0, v30, new l(ref$ObjectRef0) {
                    final Ref.ObjectRef $placeableItem;

                    {
                        this.$placeableItem = ref$ObjectRef0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.layout.N0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.layout.N0 n00) {
                        this.$placeableItem.element = n00;
                    }
                }));
            }
            Integer integer2 = s1 == null ? null : ((int)(androidx.collection.s.getFirst-impl(s1.unbox-impl()) + v6));
            Integer integer3 = s1 == null ? null : androidx.collection.s.getSecond-impl(s1.unbox-impl());
            boolean z1 = iterator0.hasNext();
            long v31 = androidx.collection.s.constructor-impl(v23, v5);
            if(s1 == null) {
                s2 = null;
            }
            else {
                kotlin.jvm.internal.A.checkNotNull(integer2);
                kotlin.jvm.internal.A.checkNotNull(integer3);
                s2 = androidx.collection.s.box-impl(androidx.collection.s.constructor-impl(((int)integer2), ((int)integer3)));
            }
            p0 p01 = q01.getWrapInfo-OpUlnko(z1, v24, v31, s2, v10, v14, v22, false, false);
            if(p01.isLastItemInLine()) {
                int v32 = v14 + v22;
                o0 o02 = q01.getWrapEllipsisInfo(p01, s1 != null, v10, v32, v23, v24);
                p4 = p3;
                p4.add(v22);
                v33 = v28;
                p2.add(v33);
                ++v10;
                v34 = v3;
                v35 = v19 - v32 - v7;
                v36 = v33;
                integer0 = integer2 == null ? null : ((int)(((int)integer2) - v6));
                v37 = 0;
                p00 = p01;
                v38 = Math.min(Math.max(v13, v21), v3);
                p5 = p2;
                v39 = 0;
                v40 = v32 + v7;
                o03 = o02;
                v41 = v34;
            }
            else {
                p4 = p3;
                v41 = v3;
                v36 = v28;
                p00 = p01;
                p5 = p2;
                v35 = v5;
                v34 = v23;
                integer0 = integer2;
                v33 = v25;
                v37 = v22;
                v39 = v21;
                v38 = v13;
                v40 = v14;
                o03 = o01;
            }
            p2 = p5;
            o01 = o03;
            v14 = v40;
            v16 = v33;
            integer1 = integer3;
            p3 = p4;
            v13 = v38;
            v17 = v39;
            v18 = v37;
            v11 = v30;
            v5 = v35;
            q0 = q1;
            arrayList1 = arrayList2;
            m01 = m02;
            v3 = v41;
            v15 = v36;
            v12 = v34;
        }
        if(o01 == null) {
            q2 = q0;
            arrayList3 = arrayList1;
        }
        else {
            arrayList3 = arrayList1;
            arrayList3.add(o01.getEllipsis());
            q2 = q0;
            q2.set(arrayList3.size() - 1, o01.getPlaceable());
            int v42 = p2._size - 1;
            if(o01.getPlaceEllipsisOnLastContentLine()) {
                p3.set(v42, Math.max(p3.get(v42), androidx.collection.s.getSecond-impl(o01.getEllipsisSize-OO21N7I())));
                p2.set(p2.getSize() - 1, p2.last() + 1);
            }
            else {
                p3.add(androidx.collection.s.getSecond-impl(o01.getEllipsisSize-OO21N7I()));
                p2.add(p2.last() + 1);
            }
        }
        int v43 = arrayList3.size();
        androidx.compose.ui.layout.N0[] arr_n0 = new androidx.compose.ui.layout.N0[v43];
        for(int v44 = 0; v44 < v43; ++v44) {
            arr_n0[v44] = q2.get(v44);
        }
        int v45 = p2.getSize();
        int[] arr_v = new int[v45];
        for(int v46 = 0; v46 < v45; ++v46) {
            arr_v[v46] = 0;
        }
        int v47 = p2.getSize();
        int[] arr_v1 = new int[v47];
        for(int v48 = 0; v48 < v47; ++v48) {
            arr_v1[v48] = 0;
        }
        int[] arr_v2 = p2.content;
        int v49 = p2._size;
        int v50 = v13;
        int v52 = 0;
        int v53 = 0;
        for(int v51 = 0; v51 < v49; ++v51) {
            int v54 = arr_v2[v51];
            androidx.compose.ui.layout.o0 o04 = U0.measure(flowLineMeasurePolicy0, v50, c.getMinHeight-impl(v8), c.getMaxWidth-impl(v8), p3.get(v51), v6, q00, arrayList3, arr_n0, v53, v54, arr_v, v51);
            if(flowLineMeasurePolicy0.isHorizontal()) {
                v55 = o04.getWidth();
                v56 = o04.getHeight();
            }
            else {
                v55 = o04.getHeight();
                v56 = o04.getWidth();
            }
            arr_v1[v51] = v56;
            v52 += v56;
            v50 = Math.max(v50, v55);
            e0.add(o04);
            v53 = v54;
        }
        return e0.isEmpty() ? FlowLayoutKt.placeHelper-BmaY500(q00, v, 0, 0, arr_v1, e0, flowLineMeasurePolicy0, arr_v) : FlowLayoutKt.placeHelper-BmaY500(q00, v, v50, v52, arr_v1, e0, flowLineMeasurePolicy0, arr_v);
    }

    public static final androidx.compose.ui.layout.n0 columnMeasurementHelper(A a0, s s0, int v, o o0, int v1) {
        int v2 = 0;
        int v3 = ((v1 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(a0)) && (v1 & 6) != 4 ? 0 : 1;
        int v4 = ((v1 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(s0)) && (v1 & 0x30) != 0x20 ? 0 : 1;
        if((v1 & 0x380 ^ 0x180) > 0x100 && ((androidx.compose.runtime.s)o0).changed(v) || (v1 & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v3 | v4 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            FlowLayoutOverflowState flowLayoutOverflowState0 = androidx.compose.foundation.layout.y0.Companion.getVisible().createOverflowState$foundation_layout_release();
            object0 = new androidx.compose.foundation.layout.s0(new FlowMeasurePolicy(false, s0, a0, a0.getSpacing-D9Ej5fM(), FlowLayoutKt.b, s0.getSpacing-D9Ej5fM(), v, 0x7FFFFFFF, flowLayoutOverflowState0, null));
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (androidx.compose.ui.layout.n0)object0;
    }

    public static final w0 columnMeasurementMultiContentHelper(A a0, s s0, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0, o o0, int v2) {
        int v3 = 0;
        int v4 = ((v2 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(a0)) && (v2 & 6) != 4 ? 0 : 1;
        int v5 = ((v2 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(s0)) && (v2 & 0x30) != 0x20 ? 0 : 1;
        int v6 = ((v2 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o0).changed(v)) && (v2 & 0x180) != 0x100 ? 0 : 1;
        if((v2 & 0x1C00 ^ 0xC00) > 0x800 && ((androidx.compose.runtime.s)o0).changed(v1) || (v2 & 0xC00) == 0x800) {
            v3 = 1;
        }
        boolean z = ((androidx.compose.runtime.s)o0).changed(flowLayoutOverflowState0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v4 | v5 | v6 | v3 | z) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new FlowMeasurePolicy(false, s0, a0, a0.getSpacing-D9Ej5fM(), FlowLayoutKt.b, s0.getSpacing-D9Ej5fM(), v, v1, flowLayoutOverflowState0, null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (FlowMeasurePolicy)object0;
    }

    // 去混淆评级： 低(20)
    public static final int crossAxisMin(J j0, boolean z, int v) {
        return z ? j0.minIntrinsicHeight(v) : j0.minIntrinsicWidth(v);
    }

    public static final c0 getCROSS_AXIS_ALIGNMENT_START() {
        return FlowLayoutKt.b;
    }

    public static final c0 getCROSS_AXIS_ALIGNMENT_TOP() {
        return FlowLayoutKt.a;
    }

    // 去混淆评级： 低(20)
    public static final int mainAxisMin(J j0, boolean z, int v) {
        return z ? j0.minIntrinsicWidth(v) : j0.minIntrinsicHeight(v);
    }

    public static final long measureAndCache-rqJ1uqs(m0 m00, FlowLineMeasurePolicy flowLineMeasurePolicy0, long v, l l0) {
        Float float0;
        if(S0.getWeight(S0.getRowColumnParentData(m00)) == 0.0f) {
            V0 v00 = S0.getRowColumnParentData(m00);
            if(v00 == null) {
                float0 = null;
            }
            else {
                r0 r00 = v00.getFlowLayoutData();
                float0 = r00 == null ? null : r00.getFillCrossAxisFraction();
            }
            if(float0 == null) {
                androidx.compose.ui.layout.N0 n00 = m00.measure-BRTryo0(v);
                l0.invoke(n00);
                return androidx.collection.s.constructor-impl(flowLineMeasurePolicy0.mainAxisSize(n00), flowLineMeasurePolicy0.crossAxisSize(n00));
            }
        }
        int v1 = FlowLayoutKt.mainAxisMin(m00, flowLineMeasurePolicy0.isHorizontal(), 0x7FFFFFFF);
        return androidx.collection.s.constructor-impl(v1, FlowLayoutKt.crossAxisMin(m00, flowLineMeasurePolicy0.isHorizontal(), v1));
    }

    public static final androidx.compose.ui.layout.o0 placeHelper-BmaY500(androidx.compose.ui.layout.q0 q00, long v, int v1, int v2, int[] arr_v, androidx.compose.runtime.collection.e e0, FlowLineMeasurePolicy flowLineMeasurePolicy0, int[] arr_v1) {
        int v3;
        boolean z = flowLineMeasurePolicy0.isHorizontal();
        A a0 = flowLineMeasurePolicy0.getVerticalArrangement();
        s s0 = flowLineMeasurePolicy0.getHorizontalArrangement();
        if(z) {
            if(a0 == null) {
                throw new IllegalArgumentException("null verticalArrangement");
            }
            v3 = B.coerceIn((e0.getSize() - 1) * q00.roundToPx-0680j_4(a0.getSpacing-D9Ej5fM()) + v2, c.getMinHeight-impl(v), c.getMaxHeight-impl(v));
            a0.arrange(q00, v3, arr_v, arr_v1);
        }
        else {
            if(s0 == null) {
                throw new IllegalArgumentException("null horizontalArrangement");
            }
            int v4 = B.coerceIn((e0.getSize() - 1) * q00.roundToPx-0680j_4(s0.getSpacing-D9Ej5fM()) + v2, c.getMinHeight-impl(v), c.getMaxHeight-impl(v));
            s0.arrange(q00, v4, arr_v, q00.getLayoutDirection(), arr_v1);
            v3 = v4;
        }
        int v5 = B.coerceIn(v1, c.getMinWidth-impl(v), c.getMaxWidth-impl(v));
        if(!z) {
            int v6 = v3;
            v3 = v5;
            v5 = v6;
        }
        return androidx.compose.ui.layout.q0.layout$default(q00, v5, v3, null, new l(e0) {
            final androidx.compose.runtime.collection.e $items;

            {
                this.$items = e0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                androidx.compose.runtime.collection.e e0 = this.$items;
                int v = e0.getSize();
                if(v > 0) {
                    Object[] arr_object = e0.getContent();
                    int v1 = 0;
                    while(true) {
                        ((androidx.compose.ui.layout.o0)arr_object[v1]).placeChildren();
                        ++v1;
                        if(v1 >= v) {
                            break;
                        }
                    }
                }
            }
        }, 4, null);
    }

    public static final androidx.compose.ui.layout.n0 rowMeasurementHelper(s s0, A a0, int v, o o0, int v1) {
        int v2 = 0;
        int v3 = ((v1 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(s0)) && (v1 & 6) != 4 ? 0 : 1;
        int v4 = ((v1 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(a0)) && (v1 & 0x30) != 0x20 ? 0 : 1;
        if((v1 & 0x380 ^ 0x180) > 0x100 && ((androidx.compose.runtime.s)o0).changed(v) || (v1 & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v3 | v4 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            FlowLayoutOverflowState flowLayoutOverflowState0 = androidx.compose.foundation.layout.y0.Companion.getVisible().createOverflowState$foundation_layout_release();
            object0 = new t0(new FlowMeasurePolicy(true, s0, a0, s0.getSpacing-D9Ej5fM(), FlowLayoutKt.a, a0.getSpacing-D9Ej5fM(), v, 0x7FFFFFFF, flowLayoutOverflowState0, null));
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (androidx.compose.ui.layout.n0)object0;
    }

    public static final w0 rowMeasurementMultiContentHelper(s s0, A a0, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0, o o0, int v2) {
        int v3 = 0;
        int v4 = ((v2 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(s0)) && (v2 & 6) != 4 ? 0 : 1;
        int v5 = ((v2 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(a0)) && (v2 & 0x30) != 0x20 ? 0 : 1;
        int v6 = ((v2 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o0).changed(v)) && (v2 & 0x180) != 0x100 ? 0 : 1;
        if((v2 & 0x1C00 ^ 0xC00) > 0x800 && ((androidx.compose.runtime.s)o0).changed(v1) || (v2 & 0xC00) == 0x800) {
            v3 = 1;
        }
        boolean z = ((androidx.compose.runtime.s)o0).changed(flowLayoutOverflowState0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v4 | v5 | v6 | v3 | z) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new FlowMeasurePolicy(true, s0, a0, s0.getSpacing-D9Ej5fM(), FlowLayoutKt.a, a0.getSpacing-D9Ej5fM(), v, v1, flowLayoutOverflowState0, null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (FlowMeasurePolicy)object0;
    }
}

