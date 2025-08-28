package androidx.compose.material3;

import G.a0;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z7.A;
import Z7.B;
import Z7.h;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.DragGestureDetectorCopyKt;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.c;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.C;
import androidx.compose.ui.d;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.layout.F0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.k;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;

public abstract class SliderKt {
    public static final float a;
    public static final float b;
    public static final long c;
    public static final float d;
    public static final float e;

    static {
        SliderKt.a = a0.INSTANCE.getInactiveTrackHeight-D9Ej5fM();
        float f = a0.INSTANCE.getHandleWidth-D9Ej5fM();
        SliderKt.b = f;
        SliderKt.c = k.DpSize-YgX7TsA(f, a0.INSTANCE.getHandleHeight-D9Ej5fM());
        SliderKt.d = a0.INSTANCE.getActiveHandleLeadingSpace-D9Ej5fM();
        SliderKt.e = 2.0f;
    }

    public static final void RangeSlider(h h0, l l0, w w0, boolean z, h h1, int v, a a0, j2 j20, o o0, int v1, int v2) {
        a a1;
        int v6;
        h h3;
        boolean z2;
        w w2;
        j2 j21;
        j2 j22;
        a a2;
        int v5;
        int v4;
        h h2;
        boolean z1;
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-743091416);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(h0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                h2 = h1;
                v4 = ((s)o1).changed(h2) ? 0x4000 : 0x2000;
            }
            else {
                h2 = h1;
                v4 = 0x2000;
            }
            v3 |= v4;
        }
        else {
            h2 = h1;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
            v5 = v;
        }
        else if((0x30000 & v1) == 0) {
            v5 = v;
            v3 |= (((s)o1).changed(v5) ? 0x20000 : 0x10000);
        }
        else {
            v5 = v;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o1).changed(j20) ? 0x400000 : 0x800000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                    h2 = A.rangeTo(0.0f, 1.0f);
                }
                if((v2 & 0x20) != 0) {
                    v5 = 0;
                }
                a a3 = (v2 & 0x40) == 0 ? a0 : null;
                if((v2 & 0x80) == 0) {
                    j22 = j20;
                    a2 = a3;
                }
                else {
                    v3 &= 0xFE3FFFFF;
                    a2 = a3;
                    j22 = SliderDefaults.INSTANCE.colors(((s)o1), 6);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                a2 = a0;
                j22 = j20;
            }
            v6 = v5;
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                ((s)o1).updateRememberedValue(object1);
            }
            SliderKt.RangeSlider(h0, l0, w1, z1, h2, a2, null, ((androidx.compose.foundation.interaction.o)object0), ((androidx.compose.foundation.interaction.o)object1), b.rememberComposableLambda(0xCFA03A4B, true, new q(((androidx.compose.foundation.interaction.o)object0), j22, z1) {
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $startInteractionSource;

                {
                    this.$startInteractionSource = o0;
                    this.$colors = j20;
                    this.$enabled = z;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                    SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$startInteractionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30006, 18);
                }
            }, ((s)o1), 54), b.rememberComposableLambda(-1832060001, true, new q(((androidx.compose.foundation.interaction.o)object1), j22, z1) {
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $endInteractionSource;

                {
                    this.$endInteractionSource = o0;
                    this.$colors = j20;
                    this.$enabled = z;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                    SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$endInteractionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30006, 18);
                }
            }, ((s)o1), 54), b.rememberComposableLambda(377064480, true, new q(z1, j22) {
                final j2 $colors;
                final boolean $enabled;

                {
                    this.$enabled = z;
                    this.$colors = j20;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                    SliderDefaults.INSTANCE.Track-4EFweAY(rangeSliderState0, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, o0, v & 14 | 0x6000000, 0xF2);
                }
            }, ((s)o1), 54), v6, ((s)o1), v3 & 14 | 0x36C00000 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0xE000 & v3 | v3 >> 3 & 0x70000, v3 >> 9 & 0x380 | 54, 0x40);
            w2 = w1;
            a1 = a2;
            j21 = j22;
            h3 = h2;
            z2 = z1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            j21 = j20;
            w2 = w1;
            z2 = z1;
            h3 = h2;
            v6 = v5;
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(h0, l0, w2, z2, h3, v6, a1, j21, v1, v2) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final w $modifier;
                final l $onValueChange;
                final a $onValueChangeFinished;
                final int $steps;
                final h $value;
                final h $valueRange;

                {
                    this.$value = h0;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$valueRange = h1;
                    this.$steps = v;
                    this.$onValueChangeFinished = a0;
                    this.$colors = j20;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SliderKt.RangeSlider(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$valueRange, this.$steps, this.$onValueChangeFinished, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void RangeSlider(h h0, l l0, w w0, boolean z, h h1, a a0, j2 j20, androidx.compose.foundation.interaction.o o0, androidx.compose.foundation.interaction.o o1, q q0, q q1, q q2, int v, o o2, int v1, int v2, int v3) {
        int v7;
        q q5;
        q q4;
        q q3;
        androidx.compose.foundation.interaction.o o5;
        androidx.compose.foundation.interaction.o o4;
        j2 j21;
        a a1;
        h h2;
        boolean z1;
        w w1;
        androidx.compose.foundation.interaction.o o7;
        int v9;
        int v8;
        q q8;
        q q7;
        q q6;
        androidx.compose.foundation.interaction.o o6;
        j2 j22;
        a a2;
        h h3;
        boolean z3;
        w w2;
        q q9;
        int v10;
        androidx.compose.foundation.interaction.o o8;
        a a4;
        int v5;
        int v4;
        o o3 = ((s)o2).startRestartGroup(-1048796133);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o3).changed(h0) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o3).changedInstance(l0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((s)o3).changed(w0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o3).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v4 |= ((v3 & 16) != 0 || !((s)o3).changed(h1) ? 0x2000 : 0x4000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v4 |= (((s)o3).changedInstance(a0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v4 |= ((v3 & 0x40) != 0 || !((s)o3).changed(j20) ? 0x80000 : 0x100000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o3).changed(o0) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o3).changed(o1) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((s)o3).changedInstance(q0) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v5 = (v2 & 6) == 0 ? v2 | (((s)o3).changedInstance(q1) ? 4 : 2) : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v3 & 0x800) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o3).changedInstance(q2) ? 0x20 : 16);
        }
        int v6 = v5;
        if((v3 & 0x1000) != 0) {
            v6 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v6 |= (((s)o3).changed(v) ? 0x100 : 0x80);
        }
        if((306783379 & v4) != 306783378 || (v6 & 0x93) != 0x92 || !((s)o3).getSkipping()) {
            ((s)o3).startDefaults();
            boolean z2 = false;
            if((v1 & 1) == 0 || ((s)o3).getDefaultsInvalid()) {
                w w3 = (v3 & 4) == 0 ? w0 : w.Companion;
                z3 = (v3 & 8) == 0 ? z : true;
                if((v3 & 16) == 0) {
                    h3 = h1;
                }
                else {
                    h3 = A.rangeTo(0.0f, 1.0f);
                    v4 &= 0xFFFF1FFF;
                }
                a a3 = (v3 & 0x20) == 0 ? a0 : null;
                if((v3 & 0x40) == 0) {
                    a4 = a3;
                    j22 = j20;
                }
                else {
                    a4 = a3;
                    j22 = SliderDefaults.INSTANCE.colors(((s)o3), 6);
                    v4 &= 0xFFC7FFFF;
                }
                if((v3 & 0x80) == 0) {
                    o6 = o0;
                }
                else {
                    Object object0 = ((s)o3).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o3).updateRememberedValue(object0);
                    }
                    o6 = (androidx.compose.foundation.interaction.o)object0;
                }
                if((v3 & 0x100) == 0) {
                    o8 = o1;
                }
                else {
                    Object object1 = ((s)o3).rememberedValue();
                    if(object1 == o.Companion.getEmpty()) {
                        object1 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o3).updateRememberedValue(object1);
                    }
                    o8 = (androidx.compose.foundation.interaction.o)object1;
                }
                if((v3 & 0x200) == 0) {
                    v10 = v4;
                    w2 = w3;
                    q9 = q0;
                }
                else {
                    v10 = v4;
                    w2 = w3;
                    q9 = b.rememberComposableLambda(-1963073082, true, new q(o6, j22, z3) {
                        final j2 $colors;
                        final boolean $enabled;
                        final androidx.compose.foundation.interaction.o $startInteractionSource;

                        {
                            this.$startInteractionSource = o0;
                            this.$colors = j20;
                            this.$enabled = z;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                            SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$startInteractionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                        }
                    }, ((s)o3), 54);
                }
                q q10 = (v3 & 0x400) == 0 ? q1 : b.rememberComposableLambda(1908709951, true, new q(o8, j22, z3) {
                    final j2 $colors;
                    final boolean $enabled;
                    final androidx.compose.foundation.interaction.o $endInteractionSource;

                    {
                        this.$endInteractionSource = o0;
                        this.$colors = j20;
                        this.$enabled = z;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$endInteractionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                    }
                }, ((s)o3), 54);
                q q11 = (v3 & 0x800) == 0 ? q2 : b.rememberComposableLambda(0xE66B080F, true, new q(z3, j22) {
                    final j2 $colors;
                    final boolean $enabled;

                    {
                        this.$enabled = z;
                        this.$colors = j20;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Track-4EFweAY(rangeSliderState0, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, o0, v & 14 | 0x6000000, 0xF2);
                    }
                }, ((s)o3), 54);
                v9 = v10;
                if((v3 & 0x1000) == 0) {
                    v8 = v;
                    q8 = q11;
                }
                else {
                    q8 = q11;
                    v8 = 0;
                }
                q7 = q10;
                q6 = q9;
                o7 = o8;
                a2 = a4;
            }
            else {
                ((s)o3).skipToGroupEnd();
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x40) != 0) {
                    v4 &= 0xFFC7FFFF;
                }
                w2 = w0;
                z3 = z;
                h3 = h1;
                a2 = a0;
                j22 = j20;
                o6 = o0;
                q6 = q0;
                q7 = q1;
                q8 = q2;
                v8 = v;
                v9 = v4;
                o7 = o1;
            }
            ((s)o3).endDefaults();
            int v11 = ((0xE000 & v9 ^ 0x6000) <= 0x4000 || !((s)o3).changed(h3)) && (v9 & 0x6000) != 0x4000 ? 0 : 1;
            Object object2 = ((s)o3).rememberedValue();
            if((((v6 & 0x380) == 0x100 ? 1 : 0) | v11) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new RangeSliderState(((Number)h0.getStart()).floatValue(), ((Number)h0.getEndInclusive()).floatValue(), v8, a2, h3);
                ((s)o3).updateRememberedValue(object2);
            }
            ((RangeSliderState)object2).setOnValueChangeFinished(a2);
            if((v9 & 0x70) == 0x20) {
                z2 = true;
            }
            Object object3 = ((s)o3).rememberedValue();
            if(z2 || object3 == o.Companion.getEmpty()) {
                object3 = new l(l0) {
                    final l $onValueChange;

                    {
                        this.$onValueChange = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-If1S1O4(((n2)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-If1S1O4(long v) {
                        h h0 = A.rangeTo(n2.getStart-impl(v), n2.getEndInclusive-impl(v));
                        this.$onValueChange.invoke(h0);
                    }
                };
                ((s)o3).updateRememberedValue(object3);
            }
            ((RangeSliderState)object2).setOnValueChange$material3_release(((l)object3));
            ((RangeSliderState)object2).setActiveRangeStart(((Number)h0.getStart()).floatValue());
            ((RangeSliderState)object2).setActiveRangeEnd(((Number)h0.getEndInclusive()).floatValue());
            SliderKt.RangeSlider(((RangeSliderState)object2), w2, z3, null, o6, o7, q6, q7, q8, ((s)o3), v9 >> 3 & 0x3F0 | v9 >> 9 & 0xE000 | v9 >> 9 & 0x70000 | v9 >> 9 & 0x380000 | 0x1C00000 & v6 << 21 | v6 << 21 & 0xE000000, 8);
            o5 = o7;
            h2 = h3;
            w1 = w2;
            j21 = j22;
            v7 = v8;
            q4 = q7;
            a1 = a2;
            q3 = q6;
            z1 = z3;
            q5 = q8;
            o4 = o6;
        }
        else {
            ((s)o3).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            h2 = h1;
            a1 = a0;
            j21 = j20;
            o4 = o0;
            o5 = o1;
            q3 = q0;
            q4 = q1;
            q5 = q2;
            v7 = v;
        }
        u1 u10 = ((s)o3).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(h0, l0, w1, z1, h2, a1, j21, o4, o5, q3, q4, q5, v7, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $endInteractionSource;
                final q $endThumb;
                final w $modifier;
                final l $onValueChange;
                final a $onValueChangeFinished;
                final androidx.compose.foundation.interaction.o $startInteractionSource;
                final q $startThumb;
                final int $steps;
                final q $track;
                final h $value;
                final h $valueRange;

                {
                    this.$value = h0;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$valueRange = h1;
                    this.$onValueChangeFinished = a0;
                    this.$colors = j20;
                    this.$startInteractionSource = o0;
                    this.$endInteractionSource = o1;
                    this.$startThumb = q0;
                    this.$endThumb = q1;
                    this.$track = q2;
                    this.$steps = v;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SliderKt.RangeSlider(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$valueRange, this.$onValueChangeFinished, this.$colors, this.$startInteractionSource, this.$endInteractionSource, this.$startThumb, this.$endThumb, this.$track, this.$steps, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void RangeSlider(RangeSliderState rangeSliderState0, w w0, boolean z, j2 j20, androidx.compose.foundation.interaction.o o0, androidx.compose.foundation.interaction.o o1, q q0, q q1, q q2, o o2, int v, int v1) {
        q q8;
        androidx.compose.foundation.interaction.o o7;
        androidx.compose.foundation.interaction.o o6;
        j2 j22;
        int v3;
        q q7;
        q q6;
        boolean z2;
        w w2;
        q q5;
        androidx.compose.foundation.interaction.o o5;
        androidx.compose.foundation.interaction.o o4;
        j2 j21;
        q q4;
        q q3;
        boolean z1;
        w w1;
        int v2;
        o o3 = ((s)o2).startRestartGroup(511405654);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o3).changedInstance(rangeSliderState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o3).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o3).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o3).changed(j20) ? 0x400 : 0x800);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o3).changed(o0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o3).changed(o1) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o3).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o3).changedInstance(q1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o3).changedInstance(q2) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) == 0x2492492 && ((s)o3).getSkipping()) {
            ((s)o3).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            q3 = q0;
            q4 = q1;
            j21 = j20;
            o4 = o0;
            o5 = o1;
            q5 = q2;
        }
        else {
            ((s)o3).startDefaults();
            if((v & 1) == 0 || ((s)o3).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    j22 = j20;
                }
                else {
                    j22 = SliderDefaults.INSTANCE.colors(((s)o3), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    o6 = o0;
                }
                else {
                    Object object0 = ((s)o3).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o3).updateRememberedValue(object0);
                    }
                    o6 = (androidx.compose.foundation.interaction.o)object0;
                }
                if((v1 & 0x20) == 0) {
                    o7 = o1;
                }
                else {
                    Object object1 = ((s)o3).rememberedValue();
                    if(object1 == o.Companion.getEmpty()) {
                        object1 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o3).updateRememberedValue(object1);
                    }
                    o7 = (androidx.compose.foundation.interaction.o)object1;
                }
                q q9 = (v1 & 0x40) == 0 ? q0 : b.rememberComposableLambda(0x704EB24B, true, new q(o6, j22, z2) {
                    final j2 $colors;
                    final boolean $enabled;
                    final androidx.compose.foundation.interaction.o $startInteractionSource;

                    {
                        this.$startInteractionSource = o0;
                        this.$colors = j20;
                        this.$enabled = z;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$startInteractionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                    }
                }, ((s)o3), 54);
                q q10 = (v1 & 0x80) == 0 ? q1 : b.rememberComposableLambda(1016457138, true, new q(o7, j22, z2) {
                    final j2 $colors;
                    final boolean $enabled;
                    final androidx.compose.foundation.interaction.o $endInteractionSource;

                    {
                        this.$endInteractionSource = o0;
                        this.$colors = j20;
                        this.$enabled = z;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$endInteractionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                    }
                }, ((s)o3), 54);
                q7 = (v1 & 0x100) == 0 ? q2 : b.rememberComposableLambda(0x9F98CFE2, true, new q(z2, j22) {
                    final j2 $colors;
                    final boolean $enabled;

                    {
                        this.$enabled = z;
                        this.$colors = j20;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((RangeSliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(RangeSliderState rangeSliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Track-4EFweAY(rangeSliderState0, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, o0, v & 14 | 0x6000000, 0xF2);
                    }
                }, ((s)o3), 54);
                v3 = v2;
                q8 = q10;
                q6 = q9;
            }
            else {
                ((s)o3).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                w2 = w0;
                z2 = z;
                q6 = q0;
                q7 = q2;
                v3 = v2;
                j22 = j20;
                o6 = o0;
                o7 = o1;
                q8 = q1;
            }
            ((s)o3).endDefaults();
            if(rangeSliderState0.getSteps() < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            SliderKt.a(w2, rangeSliderState0, z2, o6, o7, q6, q8, q7, ((s)o3), v3 & 0x380 | (v3 >> 3 & 14 | v3 << 3 & 0x70) | v3 >> 3 & 0x1C00 | 0xE000 & v3 >> 3 | 0x70000 & v3 >> 3 | 0x380000 & v3 >> 3 | v3 >> 3 & 0x1C00000);
            o5 = o7;
            q5 = q7;
            z1 = z2;
            o4 = o6;
            q3 = q6;
            q4 = q8;
            w1 = w2;
            j21 = j22;
        }
        u1 u10 = ((s)o3).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(rangeSliderState0, w1, z1, j21, o4, o5, q3, q4, q5, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $endInteractionSource;
                final q $endThumb;
                final w $modifier;
                final androidx.compose.foundation.interaction.o $startInteractionSource;
                final q $startThumb;
                final RangeSliderState $state;
                final q $track;

                {
                    this.$state = rangeSliderState0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = j20;
                    this.$startInteractionSource = o0;
                    this.$endInteractionSource = o1;
                    this.$startThumb = q0;
                    this.$endThumb = q1;
                    this.$track = q2;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SliderKt.RangeSlider(this.$state, this.$modifier, this.$enabled, this.$colors, this.$startInteractionSource, this.$endInteractionSource, this.$startThumb, this.$endThumb, this.$track, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Slider(float f, l l0, w w0, boolean z, a a0, j2 j20, androidx.compose.foundation.interaction.o o0, int v, q q0, q q1, h h0, o o1, int v1, int v2, int v3) {
        h h1;
        q q3;
        q q2;
        int v6;
        androidx.compose.foundation.interaction.o o3;
        j2 j21;
        a a1;
        boolean z1;
        w w1;
        h h2;
        int v10;
        int v9;
        q q5;
        q q4;
        int v8;
        androidx.compose.foundation.interaction.o o4;
        j2 j22;
        a a2;
        boolean z2;
        w w2;
        q q6;
        int v13;
        int v12;
        int v4;
        o o2 = ((s)o1).startRestartGroup(0x46FFD149);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o2).changed(f) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((s)o2).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v4 |= ((v3 & 0x20) != 0 || !((s)o2).changed(j20) ? 0x10000 : 0x20000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o2).changed(v) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o2).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((s)o2).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        int v5 = (v2 & 6) == 0 ? v2 | ((v3 & 0x400) != 0 || !((s)o2).changed(h0) ? 2 : 4) : v2;
        if((v4 & 306783379) != 306783378 || (v5 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            int v7 = 0;
            if((v1 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v3 & 4) == 0 ? w0 : w.Companion;
                z2 = (v3 & 8) == 0 ? z : true;
                a2 = (v3 & 16) == 0 ? a0 : null;
                if((v3 & 0x20) == 0) {
                    j22 = j20;
                }
                else {
                    j22 = SliderDefaults.INSTANCE.colors(((s)o2), 6);
                    v4 &= 0xFFF8FFFF;
                }
                if((v3 & 0x40) == 0) {
                    o4 = o0;
                }
                else {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    o4 = (androidx.compose.foundation.interaction.o)object0;
                }
                int v11 = (v3 & 0x80) == 0 ? v : 0;
                if((v3 & 0x100) == 0) {
                    v12 = v11;
                    v13 = v4;
                    q6 = q0;
                }
                else {
                    v12 = v11;
                    v13 = v4;
                    q6 = b.rememberComposableLambda(0x97509619, true, new q(o4, j22, z2) {
                        final j2 $colors;
                        final boolean $enabled;
                        final androidx.compose.foundation.interaction.o $interactionSource;

                        {
                            this.$interactionSource = o0;
                            this.$colors = j20;
                            this.$enabled = z;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((SliderState)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(SliderState sliderState0, o o0, int v) {
                            SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$interactionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                        }
                    }, ((s)o2), 54);
                }
                q q7 = (v3 & 0x200) == 0 ? q1 : b.rememberComposableLambda(2083675534, true, new q(z2, j22) {
                    final j2 $colors;
                    final boolean $enabled;

                    {
                        this.$enabled = z;
                        this.$colors = j20;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((SliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(SliderState sliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Track-4EFweAY(sliderState0, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, o0, v & 14 | 0x6000000, 0xF2);
                    }
                }, ((s)o2), 54);
                if((v3 & 0x400) == 0) {
                    v9 = v13;
                    q5 = q7;
                    v10 = v5;
                    h2 = h0;
                }
                else {
                    v9 = v13;
                    v10 = v5 & -15;
                    h2 = A.rangeTo(0.0f, 1.0f);
                    q5 = q7;
                }
                q4 = q6;
                v8 = v12;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                if((v3 & 0x400) != 0) {
                    v5 &= -15;
                }
                w2 = w0;
                z2 = z;
                a2 = a0;
                j22 = j20;
                o4 = o0;
                v8 = v;
                q4 = q0;
                q5 = q1;
                v9 = v4;
                v10 = v5;
                h2 = h0;
            }
            ((s)o2).endDefaults();
            if((v10 & 14 ^ 6) > 4 && ((s)o2).changed(h2) || (v10 & 6) == 4) {
                v7 = 1;
            }
            Object object1 = ((s)o2).rememberedValue();
            if((((0x1C00000 & v9) == 0x800000 ? 1 : 0) | v7) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new SliderState(f, v8, a2, h2);
                ((s)o2).updateRememberedValue(object1);
            }
            ((SliderState)object1).setOnValueChangeFinished(a2);
            ((SliderState)object1).setOnValueChange$material3_release(l0);
            ((SliderState)object1).setValue(f);
            SliderKt.Slider(((SliderState)object1), w2, z2, null, o4, q4, q5, ((s)o2), v9 >> 3 & 0x3F0 | v9 >> 6 & 0xE000 | 0x70000 & v9 >> 9 | v9 >> 9 & 0x380000, 8);
            z1 = z2;
            h1 = h2;
            v6 = v8;
            q2 = q4;
            w1 = w2;
            a1 = a2;
            o3 = o4;
            q3 = q5;
            j21 = j22;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            a1 = a0;
            j21 = j20;
            o3 = o0;
            v6 = v;
            q2 = q0;
            q3 = q1;
            h1 = h0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, l0, w1, z1, a1, j21, o3, v6, q2, q3, h1, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final w $modifier;
                final l $onValueChange;
                final a $onValueChangeFinished;
                final int $steps;
                final q $thumb;
                final q $track;
                final float $value;
                final h $valueRange;

                {
                    this.$value = f;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$onValueChangeFinished = a0;
                    this.$colors = j20;
                    this.$interactionSource = o0;
                    this.$steps = v;
                    this.$thumb = q0;
                    this.$track = q1;
                    this.$valueRange = h0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SliderKt.Slider(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$onValueChangeFinished, this.$colors, this.$interactionSource, this.$steps, this.$thumb, this.$track, this.$valueRange, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void Slider(float f, l l0, w w0, boolean z, h h0, int v, a a0, j2 j20, androidx.compose.foundation.interaction.o o0, o o1, int v1, int v2) {
        androidx.compose.foundation.interaction.o o3;
        a a1;
        int v6;
        h h2;
        boolean z2;
        w w2;
        j2 j21;
        androidx.compose.foundation.interaction.o o4;
        j2 j22;
        a a2;
        j2 j23;
        int v5;
        int v4;
        h h1;
        boolean z1;
        w w1;
        int v3;
        o o2 = ((s)o1).startRestartGroup(-202044027);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o2).changed(f) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o2).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                h1 = h0;
                v4 = ((s)o2).changed(h1) ? 0x4000 : 0x2000;
            }
            else {
                h1 = h0;
                v4 = 0x2000;
            }
            v3 |= v4;
        }
        else {
            h1 = h0;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
            v5 = v;
        }
        else if((0x30000 & v1) == 0) {
            v5 = v;
            v3 |= (((s)o2).changed(v5) ? 0x20000 : 0x10000);
        }
        else {
            v5 = v;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= ((v2 & 0x80) != 0 || !((s)o2).changed(j20) ? 0x400000 : 0x800000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v3) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v1 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                    h1 = A.rangeTo(0.0f, 1.0f);
                }
                if((v2 & 0x20) != 0) {
                    v5 = 0;
                }
                if((v2 & 0x80) == 0) {
                    j23 = j20;
                }
                else {
                    j23 = SliderDefaults.INSTANCE.colors(((s)o2), 6);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    o4 = o0;
                }
                else {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    o4 = (androidx.compose.foundation.interaction.o)object0;
                }
                j22 = j23;
                a2 = (v2 & 0x40) == 0 ? a0 : null;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                if((v2 & 0x80) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                a2 = a0;
                j22 = j20;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            SliderKt.Slider(f, l0, w1, z1, a2, j22, o4, v5, b.rememberComposableLambda(308249025, true, new q(o4, j22, z1) {
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;

                {
                    this.$interactionSource = o0;
                    this.$colors = j20;
                    this.$enabled = z;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((SliderState)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(SliderState sliderState0, o o0, int v) {
                    SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$interactionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                }
            }, ((s)o2), 54), b.rememberComposableLambda(-1843234110, true, new q(z1, j22) {
                final j2 $colors;
                final boolean $enabled;

                {
                    this.$enabled = z;
                    this.$colors = j20;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((SliderState)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(SliderState sliderState0, o o0, int v) {
                    SliderDefaults.INSTANCE.Track-4EFweAY(sliderState0, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, o0, v & 14 | 0x6000000, 0xF2);
                }
            }, ((s)o2), 54), h1, ((s)o2), v3 & 14 | 0x36000000 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0xE000 & v3 >> 6 | 0x70000 & v3 >> 6 | v3 >> 6 & 0x380000 | v3 << 6 & 0x1C00000, v3 >> 12 & 14, 0);
            h2 = h1;
            v6 = v5;
            w2 = w1;
            a1 = a2;
            z2 = z1;
            o3 = o4;
            j21 = j22;
        }
        else {
            ((s)o2).skipToGroupEnd();
            j21 = j20;
            w2 = w1;
            z2 = z1;
            h2 = h1;
            v6 = v5;
            a1 = a0;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, l0, w2, z2, h2, v6, a1, j21, o3, v1, v2) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final w $modifier;
                final l $onValueChange;
                final a $onValueChangeFinished;
                final int $steps;
                final float $value;
                final h $valueRange;

                {
                    this.$value = f;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$valueRange = h0;
                    this.$steps = v;
                    this.$onValueChangeFinished = a0;
                    this.$colors = j20;
                    this.$interactionSource = o0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SliderKt.Slider(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$valueRange, this.$steps, this.$onValueChangeFinished, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Slider(SliderState sliderState0, w w0, boolean z, j2 j20, androidx.compose.foundation.interaction.o o0, q q0, q q1, o o1, int v, int v1) {
        q q4;
        androidx.compose.foundation.interaction.o o4;
        j2 j22;
        w w2;
        q q3;
        q q2;
        androidx.compose.foundation.interaction.o o3;
        int v3;
        j2 j21;
        boolean z1;
        w w1;
        int v2;
        o o2 = ((s)o1).startRestartGroup(0xB2484F2E);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(sliderState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o2).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            z1 = z;
        }
        else if((v & 0x180) == 0) {
            z1 = z;
            v2 |= (((s)o2).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                j21 = j20;
                v3 = ((s)o2).changed(j21) ? 0x800 : 0x400;
            }
            else {
                j21 = j20;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            j21 = j20;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            o3 = o0;
        }
        else if((v & 0x6000) == 0) {
            o3 = o0;
            v2 |= (((s)o2).changed(o3) ? 0x4000 : 0x2000);
        }
        else {
            o3 = o0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            q2 = q0;
        }
        else if((0x30000 & v) == 0) {
            q2 = q0;
            v2 |= (((s)o2).changedInstance(q2) ? 0x20000 : 0x10000);
        }
        else {
            q2 = q0;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changedInstance(q1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) == 0x92492 && ((s)o2).getSkipping()) {
            ((s)o2).skipToGroupEnd();
            q3 = q1;
            w2 = w1;
            j22 = j21;
            o4 = o3;
            q4 = q2;
        }
        else {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    j21 = SliderDefaults.INSTANCE.colors(((s)o2), 6);
                }
                if((v1 & 16) != 0) {
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    o3 = (androidx.compose.foundation.interaction.o)object0;
                }
                if((v1 & 0x20) != 0) {
                    q2 = b.rememberComposableLambda(0x55032C5E, true, new q(o3, j21, z1) {
                        final j2 $colors;
                        final boolean $enabled;
                        final androidx.compose.foundation.interaction.o $interactionSource;

                        {
                            this.$interactionSource = o0;
                            this.$colors = j20;
                            this.$enabled = z;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((SliderState)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(SliderState sliderState0, o o0, int v) {
                            SliderDefaults.INSTANCE.Thumb-9LiSoMs(this.$interactionSource, null, this.$colors, this.$enabled, 0L, o0, 0x30000, 18);
                        }
                    }, ((s)o2), 54);
                }
                q3 = (v1 & 0x40) == 0 ? q1 : b.rememberComposableLambda(0x2264E809, true, new q(z1, j21) {
                    final j2 $colors;
                    final boolean $enabled;

                    {
                        this.$enabled = z;
                        this.$colors = j20;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((SliderState)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(SliderState sliderState0, o o0, int v) {
                        SliderDefaults.INSTANCE.Track-4EFweAY(sliderState0, null, this.$enabled, this.$colors, null, null, 0.0f, 0.0f, o0, v & 14 | 0x6000000, 0xF2);
                    }
                }, ((s)o2), 54);
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                q3 = q1;
            }
            ((s)o2).endDefaults();
            if(sliderState0.getSteps() < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            SliderKt.b(w1, sliderState0, z1, o3, q2, q3, ((s)o2), v2 & 0x380 | (v2 >> 3 & 14 | v2 << 3 & 0x70) | v2 >> 3 & 0x1C00 | 0xE000 & v2 >> 3 | v2 >> 3 & 0x70000);
            j22 = j21;
            w2 = w1;
            q4 = q2;
            o4 = o3;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(sliderState0, w2, z1, j22, o4, q4, q3, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final w $modifier;
                final SliderState $state;
                final q $thumb;
                final q $track;

                {
                    this.$state = sliderState0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = j20;
                    this.$interactionSource = o0;
                    this.$thumb = q0;
                    this.$track = q1;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SliderKt.Slider(this.$state, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, this.$thumb, this.$track, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final long SliderRange(float f, float f1) {
        if((!Float.isNaN(f) || !Float.isNaN(f1)) && ((double)f) > ((double)f1) + 0.0001) {
            throw new IllegalArgumentException(("start(" + f + ") must be <= endInclusive(" + f1 + ')').toString());
        }
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static final long SliderRange(h h0) {
        float f = ((Number)h0.getStart()).floatValue();
        float f1 = ((Number)h0.getEndInclusive()).floatValue();
        if((!Float.isNaN(f) || !Float.isNaN(f1)) && ((double)f) > ((double)f1) + 0.0001) {
            throw new IllegalArgumentException(("ClosedFloatingPointRange<Float>.start(" + f + ") must be <= ClosedFloatingPoint.endInclusive(" + f1 + ')').toString());
        }
        return ((long)Float.floatToRawIntBits(f)) << 0x20 | ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL;
    }

    public static final void a(w w0, RangeSliderState rangeSliderState0, boolean z, androidx.compose.foundation.interaction.o o0, androidx.compose.foundation.interaction.o o1, q q0, q q1, q q2, o o2, int v) {
        w w1;
        o o3 = ((s)o2).startRestartGroup(0xABDAC693);
        int v1 = (v & 6) == 0 ? (((s)o3).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o3).changedInstance(rangeSliderState0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o3).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o3).changed(o0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o3).changed(o1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o3).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o3).changedInstance(q1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o3).changedInstance(q2) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v1) != 4793490 || !((s)o3).getSkipping()) {
            s s0 = (s)o3;
            rangeSliderState0.setRtl$material3_release(s0.consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl);
            t t0 = w.Companion;
            if(z) {
                SliderKt.rangeSliderPressDragModifier.1 sliderKt$rangeSliderPressDragModifier$10 = new SliderKt.rangeSliderPressDragModifier.1(rangeSliderState0, o0, o1, null);
                w1 = Q.pointerInput(t0, new Object[]{o0, o1, rangeSliderState0}, sliderKt$rangeSliderPressDragModifier$10);
            }
            else {
                w1 = t0;
            }
            String s1 = P.getString-2EP1pXo(C.range_start, s0, 0);
            String s2 = P.getString-2EP1pXo(C.range_end, s0, 0);
            w w2 = SizeKt.requiredSizeIn-qDBjuR0$default(O0.minimumInteractiveComponentSize(w0), SliderKt.b, SliderKt.a, 0.0f, 0.0f, 12, null).then(w1);
            boolean z1 = s0.changedInstance(rangeSliderState0);
            Object object0 = s0.rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new SliderKt.RangeSliderImpl.2.1(rangeSliderState0);
                s0.updateRememberedValue(object0);
            }
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
            f f1 = g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, ((n0)object0), s0, f0);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            w w4 = SizeKt.wrapContentWidth$default(androidx.compose.ui.layout.P.layoutId(t0, RangeSliderComponents.STARTTHUMB), null, false, 3, null);
            boolean z2 = s0.changedInstance(rangeSliderState0);
            Object object1 = s0.rememberedValue();
            if(z2 || object1 == o.Companion.getEmpty()) {
                object1 = new SliderKt.RangeSliderImpl.1.1.1(rangeSliderState0);
                s0.updateRememberedValue(object1);
            }
            w w5 = F0.onSizeChanged(w4, ((l)object1));
            h h0 = A.rangeTo(((Number)rangeSliderState0.getValueRange().getStart()).floatValue(), rangeSliderState0.getActiveRangeEnd());
            w w6 = ProgressSemanticsKt.progressSemantics(androidx.compose.ui.semantics.q.semantics$default(w5, false, new SliderKt.rangeSliderStartThumbSemantics.1(z, h0, rangeSliderState0), 1, null).then(c.getIncreaseHorizontalSemanticsBounds()), rangeSliderState0.getActiveRangeStart(), h0, rangeSliderState0.getStartSteps$material3_release());
            boolean z3 = s0.changed(s1);
            Object object2 = s0.rememberedValue();
            if(z3 || object2 == o.Companion.getEmpty()) {
                object2 = new SliderKt.RangeSliderImpl.1.2.1(s1);
                s0.updateRememberedValue(object2);
            }
            w w7 = FocusableKt.focusable(androidx.compose.ui.semantics.q.semantics(w6, true, ((l)object2)), z, o0);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w8 = androidx.compose.ui.n.materializeModifier(s0, w7);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n00, s0, f2);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            int v4 = v1 >> 3 & 14;
            q0.invoke(rangeSliderState0, s0, ((int)(v1 >> 12 & 0x70 | v4)));
            s0.endNode();
            w w9 = SizeKt.wrapContentWidth$default(androidx.compose.ui.layout.P.layoutId(t0, RangeSliderComponents.ENDTHUMB), null, false, 3, null);
            boolean z4 = s0.changedInstance(rangeSliderState0);
            Object object3 = s0.rememberedValue();
            if(z4 || object3 == o.Companion.getEmpty()) {
                object3 = new SliderKt.RangeSliderImpl.1.4.1(rangeSliderState0);
                s0.updateRememberedValue(object3);
            }
            w w10 = F0.onSizeChanged(w9, ((l)object3));
            h h1 = A.rangeTo(rangeSliderState0.getActiveRangeStart(), ((Number)rangeSliderState0.getValueRange().getEndInclusive()).floatValue());
            w w11 = ProgressSemanticsKt.progressSemantics(androidx.compose.ui.semantics.q.semantics$default(w10, false, new SliderKt.rangeSliderEndThumbSemantics.1(z, h1, rangeSliderState0), 1, null).then(c.getIncreaseHorizontalSemanticsBounds()), rangeSliderState0.getActiveRangeEnd(), h1, rangeSliderState0.getEndSteps$material3_release());
            boolean z5 = s0.changed(s2);
            Object object4 = s0.rememberedValue();
            if(z5 || object4 == o.Companion.getEmpty()) {
                object4 = new SliderKt.RangeSliderImpl.1.5.1(s2);
                s0.updateRememberedValue(object4);
            }
            w w12 = FocusableKt.focusable(androidx.compose.ui.semantics.q.semantics(w11, true, ((l)object4)), z, o1);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w13 = androidx.compose.ui.n.materializeModifier(s0, w12);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n01, s0, f3);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p2);
            }
            Updater.set-impl(s0, w13, f1.getSetModifier());
            q1.invoke(rangeSliderState0, s0, ((int)(v1 >> 15 & 0x70 | v4)));
            s0.endNode();
            w w14 = androidx.compose.ui.layout.P.layoutId(t0, RangeSliderComponents.TRACK);
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w15 = androidx.compose.ui.n.materializeModifier(s0, w14);
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n02, s0, f4);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p3);
            }
            Updater.set-impl(s0, w15, f1.getSetModifier());
            q2.invoke(rangeSliderState0, s0, ((int)(v4 | v1 >> 18 & 0x70)));
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o3).skipToGroupEnd();
        }
        u1 u10 = ((s)o3).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SliderKt.RangeSliderImpl.3(w0, rangeSliderState0, z, o0, o1, q0, q1, q2, v));
        }
    }

    public static final void access$RangeSliderImpl(w w0, RangeSliderState rangeSliderState0, boolean z, androidx.compose.foundation.interaction.o o0, androidx.compose.foundation.interaction.o o1, q q0, q q1, q q2, o o2, int v) {
        SliderKt.a(w0, rangeSliderState0, z, o0, o1, q0, q1, q2, o2, v);
    }

    public static final void access$SliderImpl(w w0, SliderState sliderState0, boolean z, androidx.compose.foundation.interaction.o o0, q q0, q q1, o o1, int v) {
        SliderKt.b(w0, sliderState0, z, o0, q0, q1, o1, v);
    }

    public static final Object access$awaitSlop-8vUncbI(androidx.compose.ui.input.pointer.c c0, long v, int v1, kotlin.coroutines.d d0) {
        SliderKt.awaitSlop.1 sliderKt$awaitSlop$10;
        if(d0 instanceof SliderKt.awaitSlop.1) {
            sliderKt$awaitSlop$10 = (SliderKt.awaitSlop.1)d0;
            int v2 = sliderKt$awaitSlop$10.label;
            if((v2 & 0x80000000) == 0) {
                sliderKt$awaitSlop$10 = new SliderKt.awaitSlop.1(d0);
            }
            else {
                sliderKt$awaitSlop$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            sliderKt$awaitSlop$10 = new SliderKt.awaitSlop.1(d0);
        }
        Object object0 = sliderKt$awaitSlop$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(sliderKt$awaitSlop$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                SliderKt.awaitSlop.postPointerSlop.1 sliderKt$awaitSlop$postPointerSlop$10 = new SliderKt.awaitSlop.postPointerSlop.1(ref$FloatRef0);
                sliderKt$awaitSlop$10.L$0 = ref$FloatRef0;
                sliderKt$awaitSlop$10.label = 1;
                Object object2 = DragGestureDetectorCopyKt.awaitHorizontalPointerSlopOrCancellation-gDDlDlE(c0, v, v1, sliderKt$awaitSlop$postPointerSlop$10, sliderKt$awaitSlop$10);
                if(object2 != object1) {
                    return ((y)object2) == null ? null : kotlin.t.to(((y)object2), O7.a.boxFloat(ref$FloatRef0.element));
                }
                return object1;
            }
            case 1: {
                Ref.FloatRef ref$FloatRef1 = (Ref.FloatRef)sliderKt$awaitSlop$10.L$0;
                r.throwOnFailure(object0);
                return ((y)object0) == null ? null : kotlin.t.to(((y)object0), O7.a.boxFloat(ref$FloatRef1.element));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final float access$calcFraction(float f, float f1, float f2) {
        float f3 = f1 - f;
        return f3 == 0.0f ? B.coerceIn(0.0f, 0.0f, 1.0f) : B.coerceIn((f2 - f) / f3, 0.0f, 1.0f);
    }

    public static final long access$getThumbSize$p() {
        return SliderKt.c;
    }

    public static final float access$getThumbTrackGapSize$p() {
        return SliderKt.d;
    }

    public static final float access$getTrackInsideCornerSize$p() {
        return SliderKt.e;
    }

    public static final float access$scale(float f, float f1, float f2, float f3, float f4) {
        float f5 = f1 - f;
        return f5 == 0.0f ? i0.b.lerp(f3, f4, B.coerceIn(0.0f, 0.0f, 1.0f)) : i0.b.lerp(f3, f4, B.coerceIn((f2 - f) / f5, 0.0f, 1.0f));
    }

    public static final long access$scale-ziovWd0(float f, float f1, long v, float f2, float f3) {
        float f4 = f1 - f;
        int v1 = Float.compare(f4, 0.0f);
        float f5 = i0.b.lerp(f2, f3, B.coerceIn((v1 == 0 ? 0.0f : (n2.getStart-impl(v) - f) / f4), 0.0f, 1.0f));
        return v1 == 0 ? SliderKt.SliderRange(f5, i0.b.lerp(f2, f3, B.coerceIn(0.0f, 0.0f, 1.0f))) : SliderKt.SliderRange(f5, i0.b.lerp(f2, f3, B.coerceIn((n2.getEndInclusive-impl(v) - f) / f4, 0.0f, 1.0f)));
    }

    public static final float access$snapValueToTick(float f, float[] arr_f, float f1, float f2) {
        Float float0;
        if(arr_f.length == 0) {
            throw new NullPointerException();
        }
        float f3 = arr_f[0];
        int v = b0.getLastIndex(arr_f);
        if(v == 0) {
            float0 = f3;
            return float0 == null ? f : i0.b.lerp(f1, f2, float0.floatValue());
        }
        float f4 = Math.abs(f3 * f2 + (1.0f - f3) * f1 - f);
        A0 a00 = new Z7.q(1, v).iterator();
        while(a00.hasNext()) {
            float f5 = arr_f[a00.nextInt()];
            float f6 = Math.abs(f5 * f2 + (1.0f - f5) * f1 - f);
            if(Float.compare(f4, f6) > 0) {
                f3 = f5;
                f4 = f6;
            }
        }
        float0 = f3;
        return float0 == null ? f : i0.b.lerp(f1, f2, float0.floatValue());
    }

    public static final float[] access$stepsToTickFractions(int v) {
        if(v == 0) {
            return new float[0];
        }
        float[] arr_f = new float[v + 2];
        for(int v1 = 0; v1 < v + 2; ++v1) {
            arr_f[v1] = ((float)v1) / ((float)(v + 1));
        }
        return arr_f;
    }

    public static final void b(w w0, SliderState sliderState0, boolean z, androidx.compose.foundation.interaction.o o0, q q0, q q1, o o1, int v) {
        o o2 = ((s)o1).startRestartGroup(1390990089);
        int v1 = (v & 6) == 0 ? (((s)o2).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o2).changedInstance(sliderState0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o2).changed(o0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o2).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o2).changedInstance(q1) ? 0x20000 : 0x10000);
        }
        if((74899 & v1) != 74898 || !((s)o2).getSkipping()) {
            sliderState0.setRtl$material3_release(((s)o2).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl);
            t t0 = w.Companion;
            w w1 = z ? Q.pointerInput(t0, sliderState0, o0, new SliderKt.sliderTapModifier.1(sliderState0, null)) : t0;
            Orientation orientation0 = Orientation.Horizontal;
            boolean z1 = sliderState0.isRtl$material3_release();
            boolean z2 = sliderState0.isDragging$material3_release();
            boolean z3 = ((s)o2).changedInstance(sliderState0);
            Object object0 = ((s)o2).rememberedValue();
            if(z3 || object0 == o.Companion.getEmpty()) {
                object0 = new SliderKt.SliderImpl.drag.1.1(sliderState0, null);
                ((s)o2).updateRememberedValue(object0);
            }
            w w2 = DraggableKt.draggable$default(t0, sliderState0, orientation0, z, o0, z2, null, ((q)object0), z1, 0x20, null);
            w w3 = FocusableKt.focusable(ProgressSemanticsKt.progressSemantics(androidx.compose.ui.semantics.q.semantics$default(SizeKt.requiredSizeIn-qDBjuR0$default(O0.minimumInteractiveComponentSize(w0), SliderKt.b, SliderKt.a, 0.0f, 0.0f, 12, null), false, new SliderKt.sliderSemantics.1(z, sliderState0), 1, null).then(c.getIncreaseHorizontalSemanticsBounds()), sliderState0.getValue(), A.rangeTo(((Number)sliderState0.getValueRange().getStart()).floatValue(), ((Number)sliderState0.getValueRange().getEndInclusive()).floatValue()), sliderState0.getSteps()), z, o0).then(w1).then(w2);
            s s0 = (s)o2;
            boolean z4 = s0.changedInstance(sliderState0);
            Object object1 = s0.rememberedValue();
            if(z4 || object1 == o.Companion.getEmpty()) {
                object1 = new SliderKt.SliderImpl.2.1(sliderState0);
                s0.updateRememberedValue(object1);
            }
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
            f f1 = g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, ((n0)object1), s0, f0);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            w w5 = SizeKt.wrapContentWidth$default(androidx.compose.ui.layout.P.layoutId(t0, SliderComponents.THUMB), null, false, 3, null);
            boolean z5 = s0.changedInstance(sliderState0);
            Object object2 = s0.rememberedValue();
            if(z5 || object2 == o.Companion.getEmpty()) {
                object2 = new SliderKt.SliderImpl.1.1.1(sliderState0);
                s0.updateRememberedValue(object2);
            }
            w w6 = F0.onSizeChanged(w5, ((l)object2));
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n00, s0, f2);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            int v4 = v1 >> 3 & 14;
            q0.invoke(sliderState0, s0, ((int)(v1 >> 9 & 0x70 | v4)));
            s0.endNode();
            w w8 = androidx.compose.ui.layout.P.layoutId(t0, SliderComponents.TRACK);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w9 = androidx.compose.ui.n.materializeModifier(s0, w8);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n01, s0, f3);
            if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p2);
            }
            Updater.set-impl(s0, w9, f1.getSetModifier());
            q1.invoke(sliderState0, s0, ((int)(v4 | v1 >> 12 & 0x70)));
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SliderKt.SliderImpl.3(w0, sliderState0, z, o0, q0, q1, v));
        }
    }

    public static final float getThumbWidth() {
        return SliderKt.b;
    }

    public static final float getTrackHeight() {
        return SliderKt.a;
    }

    public static final boolean isSpecified-If1S1O4(long v) {
        return v != n2.Companion.getUnspecified-FYbKRX4();
    }

    public static void isSpecified-If1S1O4$annotations(long v) {
    }
}

