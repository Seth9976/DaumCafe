package androidx.compose.foundation.layout;

import U7.l;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.b;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.w;
import g0.E;
import g0.F;
import g0.c;
import g0.i;
import g0.j;
import kotlin.L;

public abstract class AlignmentLineKt {
    public static final o0 access$alignmentLineOffsetMeasure-tjqqzMA(q0 q00, b b0, float f, float f1, m0 m00, long v) {
        int v7;
        N0 n00 = m00.measure-BRTryo0((b0 instanceof I ? c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 11, null) : c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 14, null)));
        int v1 = n00.get(b0);
        if(v1 == 0x80000000) {
            v1 = 0;
        }
        int v2 = b0 instanceof I ? n00.getHeight() : n00.getWidth();
        int v3 = (b0 instanceof I ? c.getMaxHeight-impl(v) : c.getMaxWidth-impl(v)) - v2;
        int v4 = B.coerceIn((j.equals-impl0(f, j.Companion.getUnspecified-D9Ej5fM()) ? 0 : q00.roundToPx-0680j_4(f)) - v1, 0, v3);
        int v5 = B.coerceIn((j.equals-impl0(f1, j.Companion.getUnspecified-D9Ej5fM()) ? 0 : q00.roundToPx-0680j_4(f1)) - v2 + v1, 0, v3 - v4);
        int v6 = b0 instanceof I ? n00.getWidth() : Math.max(n00.getWidth() + v4 + v5, c.getMinWidth-impl(v));
        if(b0 instanceof I) {
            v7 = Math.max(n00.getHeight() + v4 + v5, c.getMinHeight-impl(v));
            return q0.layout$default(q00, v6, v7, null, new AlignmentLineKt.alignmentLineOffsetMeasure.1(b0, f, v4, v6, v5, n00, v7), 4, null);
        }
        v7 = n00.getHeight();
        return q0.layout$default(q00, v6, v7, null, new AlignmentLineKt.alignmentLineOffsetMeasure.1(b0, f, v4, v6, v5, n00, v7), 4, null);
    }

    public static final boolean access$getHorizontal(b b0) {
        return b0 instanceof I;
    }

    // 去混淆评级： 低(20)
    public static final w paddingFrom-4j6BHR0(w w0, b b0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new AlignmentLineOffsetDpElement(b0, f, f1, new l(b0, f, f1) {
            final float $after$inlined;
            final b $alignmentLine$inlined;
            final float $before$inlined;

            {
                this.$alignmentLine$inlined = b0;
                this.$before$inlined = f;
                this.$after$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.platform.N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.platform.N0 n00) {
                n00.setName("paddingFrom");
                n00.getProperties().set("alignmentLine", this.$alignmentLine$inlined);
                j0.j(this.$before$inlined, n00.getProperties(), "before", n00).set("after", j.box-impl(this.$after$inlined));
            }
        }, null)) : w0.then(new AlignmentLineOffsetDpElement(b0, f, f1, InspectableValueKt.getNoInspectorInfo(), null));
    }

    public static w paddingFrom-4j6BHR0$default(w w0, b b0, float f, float f1, int v, Object object0) {
        if((v & 2) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 4) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return AlignmentLineKt.paddingFrom-4j6BHR0(w0, b0, f, f1);
    }

    // 去混淆评级： 低(20)
    public static final w paddingFrom-Y_r0B1c(w w0, b b0, long v, long v1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new AlignmentLineOffsetTextUnitElement(b0, v, v1, new l(b0, v, v1) {
            final long $after$inlined;
            final b $alignmentLine$inlined;
            final long $before$inlined;

            {
                this.$alignmentLine$inlined = b0;
                this.$before$inlined = v;
                this.$after$inlined = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.platform.N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.platform.N0 n00) {
                n00.setName("paddingFrom");
                n00.getProperties().set("alignmentLine", this.$alignmentLine$inlined);
                n00.getProperties().set("before", E.box-impl(this.$before$inlined));
                n00.getProperties().set("after", E.box-impl(this.$after$inlined));
            }
        }, null)) : w0.then(new AlignmentLineOffsetTextUnitElement(b0, v, v1, InspectableValueKt.getNoInspectorInfo(), null));
    }

    public static w paddingFrom-Y_r0B1c$default(w w0, b b0, long v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = E.Companion.getUnspecified-XSAIIZE();
        }
        if((v2 & 4) != 0) {
            v1 = E.Companion.getUnspecified-XSAIIZE();
        }
        return AlignmentLineKt.paddingFrom-Y_r0B1c(w0, b0, v, v1);
    }

    public static final w paddingFromBaseline-VpY3zN4(w w0, float f, float f1) {
        i i0 = j.Companion;
        w w1 = j.equals-impl0(f, i0.getUnspecified-D9Ej5fM()) ? w.Companion : AlignmentLineKt.paddingFrom-4j6BHR0$default(w.Companion, androidx.compose.ui.layout.c.getFirstBaseline(), f, 0.0f, 4, null);
        w w2 = w0.then(w1);
        return j.equals-impl0(f1, i0.getUnspecified-D9Ej5fM()) ? w2.then(w.Companion) : w2.then(AlignmentLineKt.paddingFrom-4j6BHR0$default(w.Companion, androidx.compose.ui.layout.c.getLastBaseline(), 0.0f, f1, 2, null));
    }

    public static w paddingFromBaseline-VpY3zN4$default(w w0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v & 2) != 0) {
            f1 = j.Companion.getUnspecified-D9Ej5fM();
        }
        return AlignmentLineKt.paddingFromBaseline-VpY3zN4(w0, f, f1);
    }

    public static final w paddingFromBaseline-wCyjxdI(w w0, long v, long v1) {
        w w1 = F.isUnspecified--R2X_6o(v) ? w.Companion : AlignmentLineKt.paddingFrom-Y_r0B1c$default(w.Companion, androidx.compose.ui.layout.c.getFirstBaseline(), v, 0L, 4, null);
        w w2 = w0.then(w1);
        return F.isUnspecified--R2X_6o(v1) ? w2.then(w.Companion) : w2.then(AlignmentLineKt.paddingFrom-Y_r0B1c$default(w.Companion, androidx.compose.ui.layout.c.getLastBaseline(), 0L, v1, 2, null));
    }

    public static w paddingFromBaseline-wCyjxdI$default(w w0, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = E.Companion.getUnspecified-XSAIIZE();
        }
        if((v2 & 2) != 0) {
            v1 = E.Companion.getUnspecified-XSAIIZE();
        }
        return AlignmentLineKt.paddingFromBaseline-wCyjxdI(w0, v, v1);
    }
}

