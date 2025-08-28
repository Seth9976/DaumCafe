package androidx.compose.foundation.layout;

import U7.p;
import U7.r;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;

public abstract class ContextualFlowLayoutKt {
    public static final void ContextualFlowColumn(int v, w w0, A a0, s s0, int v1, int v2, J j0, r r0, o o0, int v3, int v4) {
        int v7;
        s s1;
        A a1;
        J j1;
        int v6;
        w w1;
        int v5;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xDCEC8E21);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(s0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(v1) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(v2) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(j0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changedInstance(r0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v5) != 4793490 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            w w2 = (v4 & 2) == 0 ? w0 : w.Companion;
            A a2 = (v4 & 4) == 0 ? a0 : Arrangement.INSTANCE.getTop();
            s s2 = (v4 & 8) == 0 ? s0 : Arrangement.INSTANCE.getStart();
            v6 = 0x7FFFFFFF;
            int v8 = (v4 & 16) == 0 ? v1 : 0x7FFFFFFF;
            if((v4 & 0x20) == 0) {
                v6 = v2;
            }
            J j2 = (v4 & 0x40) == 0 ? j0 : J.Companion.getClip();
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((0x380000 & v5) == 0x100000 || object0 == o.Companion.getEmpty()) {
                object0 = j2.createOverflowState$foundation_layout_release();
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((0x380000 & v5) == 0x100000 || object1 == o.Companion.getEmpty()) {
                object1 = new ArrayList();
                j2.addOverflowComposables$foundation_layout_release(((FlowLayoutOverflowState)object0), ((List)object1));
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            SubcomposeLayoutKt.SubcomposeLayout(w2, ContextualFlowLayoutKt.contextualColumnMeasureHelper(a2, s2, v8, v6, ((FlowLayoutOverflowState)object0), v, ((List)object1), b.rememberComposableLambda(0x1206CBF6, true, new r(r0) {
                final r $content;

                {
                    this.$content = r0;
                    super(4);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    this.invoke(((Number)object0).intValue(), ((x0)object1), ((o)object2), ((Number)object3).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v, x0 x00, o o0, int v1) {
                    N n0 = new N(x00.getLineIndex$foundation_layout_release(), x00.getPositionInLine$foundation_layout_release(), x00.getMaxCrossAxisSize-D9Ej5fM$foundation_layout_release(), x00.getMaxMainAxisSize-D9Ej5fM$foundation_layout_release(), null);
                    this.$content.invoke(n0, v, o0, ((int)(v1 << 3 & 0x70)));
                }
            }, ((androidx.compose.runtime.s)o1), 54), ((androidx.compose.runtime.s)o1), v5 >> 6 & 0x1C00 | (v5 >> 6 & 14 | 0xC00000 | v5 >> 6 & 0x70 | v5 >> 6 & 0x380) | v5 << 15 & 0x70000), ((androidx.compose.runtime.s)o1), v5 >> 3 & 14, 0);
            w1 = w2;
            s1 = s2;
            v7 = v8;
            j1 = j2;
            a1 = a2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            v6 = v2;
            j1 = j0;
            a1 = a0;
            s1 = s0;
            v7 = v1;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, a1, s1, v7, v6, j1, r0, v3, v4) {
                final int $$changed;
                final int $$default;
                final r $content;
                final s $horizontalArrangement;
                final int $itemCount;
                final int $maxItemsInEachColumn;
                final int $maxLines;
                final w $modifier;
                final J $overflow;
                final A $verticalArrangement;

                {
                    this.$itemCount = v;
                    this.$modifier = w0;
                    this.$verticalArrangement = a0;
                    this.$horizontalArrangement = s0;
                    this.$maxItemsInEachColumn = v1;
                    this.$maxLines = v2;
                    this.$overflow = j0;
                    this.$content = r0;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ContextualFlowLayoutKt.ContextualFlowColumn(this.$itemCount, this.$modifier, this.$verticalArrangement, this.$horizontalArrangement, this.$maxItemsInEachColumn, this.$maxLines, this.$overflow, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ContextualFlowRow(int v, w w0, s s0, A a0, int v1, int v2, P p0, r r0, o o0, int v3, int v4) {
        int v7;
        A a1;
        s s1;
        P p1;
        int v6;
        w w1;
        int v5;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xEBA0FE3F);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(s0) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(a0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(v1) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(v2) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changed(p0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((androidx.compose.runtime.s)o1).changedInstance(r0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v5) != 4793490 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            w w2 = (v4 & 2) == 0 ? w0 : w.Companion;
            s s2 = (v4 & 4) == 0 ? s0 : Arrangement.INSTANCE.getStart();
            A a2 = (v4 & 8) == 0 ? a0 : Arrangement.INSTANCE.getTop();
            v6 = 0x7FFFFFFF;
            int v8 = (v4 & 16) == 0 ? v1 : 0x7FFFFFFF;
            if((v4 & 0x20) == 0) {
                v6 = v2;
            }
            P p2 = (v4 & 0x40) == 0 ? p0 : P.Companion.getClip();
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((0x380000 & v5) == 0x100000 || object0 == o.Companion.getEmpty()) {
                object0 = p2.createOverflowState$foundation_layout_release();
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((0x380000 & v5) == 0x100000 || object1 == o.Companion.getEmpty()) {
                object1 = new ArrayList();
                p2.addOverflowComposables$foundation_layout_release(((FlowLayoutOverflowState)object0), ((List)object1));
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            SubcomposeLayoutKt.SubcomposeLayout(w2, ContextualFlowLayoutKt.contextualRowMeasurementHelper(s2, a2, v8, v6, ((FlowLayoutOverflowState)object0), v, ((List)object1), b.rememberComposableLambda(-8464804, true, new r(r0) {
                final r $content;

                {
                    this.$content = r0;
                    super(4);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    this.invoke(((Number)object0).intValue(), ((x0)object1), ((o)object2), ((Number)object3).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v, x0 x00, o o0, int v1) {
                    U u0 = new U(x00.getLineIndex$foundation_layout_release(), x00.getPositionInLine$foundation_layout_release(), x00.getMaxMainAxisSize-D9Ej5fM$foundation_layout_release(), x00.getMaxCrossAxisSize-D9Ej5fM$foundation_layout_release(), null);
                    this.$content.invoke(u0, v, o0, ((int)(v1 << 3 & 0x70)));
                }
            }, ((androidx.compose.runtime.s)o1), 54), ((androidx.compose.runtime.s)o1), v5 >> 6 & 0x1C00 | (v5 >> 6 & 14 | 0xC00000 | v5 >> 6 & 0x70 | v5 >> 6 & 0x380) | v5 << 15 & 0x70000), ((androidx.compose.runtime.s)o1), v5 >> 3 & 14, 0);
            w1 = w2;
            a1 = a2;
            v7 = v8;
            p1 = p2;
            s1 = s2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            v6 = v2;
            p1 = p0;
            s1 = s0;
            a1 = a0;
            v7 = v1;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, s1, a1, v7, v6, p1, r0, v3, v4) {
                final int $$changed;
                final int $$default;
                final r $content;
                final s $horizontalArrangement;
                final int $itemCount;
                final int $maxItemsInEachRow;
                final int $maxLines;
                final w $modifier;
                final P $overflow;
                final A $verticalArrangement;

                {
                    this.$itemCount = v;
                    this.$modifier = w0;
                    this.$horizontalArrangement = s0;
                    this.$verticalArrangement = a0;
                    this.$maxItemsInEachRow = v1;
                    this.$maxLines = v2;
                    this.$overflow = p0;
                    this.$content = r0;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ContextualFlowLayoutKt.ContextualFlowRow(this.$itemCount, this.$modifier, this.$horizontalArrangement, this.$verticalArrangement, this.$maxItemsInEachRow, this.$maxLines, this.$overflow, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final p contextualColumnMeasureHelper(A a0, s s0, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0, int v2, List list0, r r0, o o0, int v3) {
        int v4 = 0;
        int v5 = ((v3 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(a0)) && (v3 & 6) != 4 ? 0 : 1;
        int v6 = ((v3 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(s0)) && (v3 & 0x30) != 0x20 ? 0 : 1;
        int v7 = ((v3 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o0).changed(v)) && (v3 & 0x180) != 0x100 ? 0 : 1;
        int v8 = ((v3 & 0x1C00 ^ 0xC00) <= 0x800 || !((androidx.compose.runtime.s)o0).changed(v1)) && (v3 & 0xC00) != 0x800 ? 0 : 1;
        boolean z = ((androidx.compose.runtime.s)o0).changed(flowLayoutOverflowState0);
        int v9 = ((0x70000 & v3 ^ 0x30000) <= 0x20000 || !((androidx.compose.runtime.s)o0).changed(v2)) && (v3 & 0x30000) != 0x20000 ? 0 : 1;
        if((0x1C00000 & v3 ^ 0xC00000) > 0x800000 && ((androidx.compose.runtime.s)o0).changed(r0) || (v3 & 0xC00000) == 0x800000) {
            v4 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v5 | v6 | v7 | v8 | z | v9 | v4) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new FlowMeasureLazyPolicy(false, s0, a0, a0.getSpacing-D9Ej5fM(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_START(), s0.getSpacing-D9Ej5fM(), v2, v1, v, flowLayoutOverflowState0, list0, r0, null).getMeasurePolicy();
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (p)object0;
    }

    public static final p contextualRowMeasurementHelper(s s0, A a0, int v, int v1, FlowLayoutOverflowState flowLayoutOverflowState0, int v2, List list0, r r0, o o0, int v3) {
        int v4 = 0;
        int v5 = ((v3 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(s0)) && (v3 & 6) != 4 ? 0 : 1;
        int v6 = ((v3 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(a0)) && (v3 & 0x30) != 0x20 ? 0 : 1;
        int v7 = ((v3 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o0).changed(v)) && (v3 & 0x180) != 0x100 ? 0 : 1;
        int v8 = ((v3 & 0x1C00 ^ 0xC00) <= 0x800 || !((androidx.compose.runtime.s)o0).changed(v1)) && (v3 & 0xC00) != 0x800 ? 0 : 1;
        boolean z = ((androidx.compose.runtime.s)o0).changed(flowLayoutOverflowState0);
        int v9 = ((0x70000 & v3 ^ 0x30000) <= 0x20000 || !((androidx.compose.runtime.s)o0).changed(v2)) && (v3 & 0x30000) != 0x20000 ? 0 : 1;
        if((0x1C00000 & v3 ^ 0xC00000) > 0x800000 && ((androidx.compose.runtime.s)o0).changed(r0) || (v3 & 0xC00000) == 0x800000) {
            v4 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v5 | v6 | v7 | v8 | z | v9 | v4) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new FlowMeasureLazyPolicy(true, s0, a0, s0.getSpacing-D9Ej5fM(), FlowLayoutKt.getCROSS_AXIS_ALIGNMENT_TOP(), a0.getSpacing-D9Ej5fM(), v2, v1, v, flowLayoutOverflowState0, list0, r0, null).getMeasurePolicy();
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        return (p)object0;
    }
}

