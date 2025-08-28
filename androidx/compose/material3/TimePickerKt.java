package androidx.compose.material3;

import B.k;
import G.f0;
import G.g0;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.collection.P;
import androidx.collection.t;
import androidx.collection.u;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.D;
import androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.O;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.X;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.r;
import androidx.compose.ui.text.style.v;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;

public abstract class TimePickerKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final t j;
    public static final t k;
    public static final P l;
    public static final float m;

    static {
        TimePickerKt.a = 101.0f;
        TimePickerKt.b = 69.0f;
        TimePickerKt.c = 36.0f;
        TimePickerKt.d = 24.0f;
        TimePickerKt.e = 24.0f;
        TimePickerKt.f = 7.0f;
        TimePickerKt.g = 24.0f;
        TimePickerKt.h = 74.0f;
        TimePickerKt.i = 48.0f;
        TimePickerKt.j = u.intListOf(new int[]{0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55});
        t t0 = u.intListOf(new int[]{12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11});
        TimePickerKt.k = t0;
        P p0 = new P(t0.getSize());
        int[] arr_v = t0.content;
        int v1 = t0._size;
        for(int v = 0; v < v1; ++v) {
            p0.add(arr_v[v] % 12 + 12);
        }
        TimePickerKt.l = p0;
        TimePickerKt.m = 12.0f;
    }

    public static final void ClockFace(AnalogTimePickerState analogTimePickerState0, F2 f20, boolean z, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1170157036);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(analogTimePickerState0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w0 = i.drawWithContent(SizeKt.size-3ABfNKs(BackgroundKt.background-bw27NRU(w.Companion, f20.getClockDialColor-0d7_KjU(), k.getCircleShape()).then(new ClockDialModifier(analogTimePickerState0, z, analogTimePickerState0.getSelection-yecRtBI(), null)), g0.INSTANCE.getClockDialContainerSize-D9Ej5fM()), new TimePickerKt.drawSelector.1(analogTimePickerState0, f20));
            CrossfadeKt.Crossfade(analogTimePickerState0.getClockFaceValues(), w0, f.tween$default(200, 0, null, 6, null), null, b.rememberComposableLambda(-1022006568, true, new q(f20, analogTimePickerState0, z) {
                final boolean $autoSwitchToMinute;
                final F2 $colors;
                final AnalogTimePickerState $state;

                {
                    this.$colors = f20;
                    this.$state = analogTimePickerState0;
                    this.$autoSwitchToMinute = z;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((t)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(t t0, o o0, int v) {
                    TimePickerKt.access$CircularLayout-uFdPcIQ(androidx.compose.ui.semantics.q.semantics$default(SizeKt.size-3ABfNKs(w.Companion, g0.INSTANCE.getClockDialContainerSize-D9Ej5fM()), false, androidx.compose.material3.TimePickerKt.ClockFace.1.1.INSTANCE, 1, null), TimePickerKt.access$getOuterCircleSizeRadius$p(), b.rememberComposableLambda(0xECE87D10, true, new p(t0, this.$state, this.$autoSwitchToMinute) {
                        final boolean $autoSwitchToMinute;
                        final F2 $colors;
                        final t $screen;
                        final AnalogTimePickerState $state;

                        {
                            this.$colors = f20;
                            this.$screen = t0;
                            this.$state = analogTimePickerState0;
                            this.$autoSwitchToMinute = z;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(this.$colors.clockDialContentColor-vNxB06k$material3_release(false))), b.rememberComposableLambda(1992872400, true, new p(this.$state, this.$autoSwitchToMinute) {
                                final boolean $autoSwitchToMinute;
                                final t $screen;
                                final AnalogTimePickerState $state;

                                {
                                    this.$screen = t0;
                                    this.$state = analogTimePickerState0;
                                    this.$autoSwitchToMinute = z;
                                    super(2);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    this.invoke(((o)object0), ((Number)object1).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(o o0, int v) {
                                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                        ((s)o0).skipToGroupEnd();
                                        return;
                                    }
                                    ((s)o0).startReplaceGroup(0x5C360FD6);
                                    int v1 = this.$screen.getSize();
                                    AnalogTimePickerState analogTimePickerState0 = this.$state;
                                    t t0 = this.$screen;
                                    boolean z = this.$autoSwitchToMinute;
                                    for(int v2 = 0; v2 < v1; ++v2) {
                                        int v3 = !analogTimePickerState0.is24hour() || K2.equals-impl0(analogTimePickerState0.getSelection-yecRtBI(), K2.Companion.getMinute-yecRtBI()) ? t0.get(v2) : t0.get(v2) % 12;
                                        androidx.compose.ui.t t1 = w.Companion;
                                        boolean z1 = ((s)o0).changed(v2);
                                        Object object0 = ((s)o0).rememberedValue();
                                        if(z1 || object0 == o.Companion.getEmpty()) {
                                            object0 = new l() {
                                                final int $index;

                                                {
                                                    this.$index = v;
                                                    super(1);
                                                }

                                                @Override  // U7.l
                                                public Object invoke(Object object0) {
                                                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                                                    return L.INSTANCE;
                                                }

                                                public final void invoke(androidx.compose.ui.semantics.w w0) {
                                                    SemanticsPropertiesKt.setTraversalIndex(w0, ((float)this.$index));
                                                }
                                            };
                                            ((s)o0).updateRememberedValue(object0);
                                        }
                                        TimePickerKt.access$ClockText(androidx.compose.ui.semantics.q.semantics$default(t1, false, ((l)object0), 1, null), analogTimePickerState0, v3, z, ((s)o0), 0);
                                    }
                                    ((s)o0).endReplaceGroup();
                                    if(K2.equals-impl0(this.$state.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI()) && this.$state.is24hour()) {
                                        TimePickerKt.access$CircularLayout-uFdPcIQ(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(androidx.compose.ui.layout.P.layoutId(w.Companion, LayoutId.InnerCircle), g0.INSTANCE.getClockDialContainerSize-D9Ej5fM()), b0.Companion.getTransparent-0d7_KjU(), k.getCircleShape()), TimePickerKt.access$getInnerCircleRadius$p(), b.rememberComposableLambda(0xF3C0DCA3, true, new p(this.$autoSwitchToMinute) {
                                            final boolean $autoSwitchToMinute;
                                            final AnalogTimePickerState $state;

                                            {
                                                this.$state = analogTimePickerState0;
                                                this.$autoSwitchToMinute = z;
                                                super(2);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                this.invoke(((o)object0), ((Number)object1).intValue());
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(o o0, int v) {
                                                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                                    ((s)o0).skipToGroupEnd();
                                                    return;
                                                }
                                                int v1 = TimePickerKt.access$getExtraHours$p().getSize();
                                                AnalogTimePickerState analogTimePickerState0 = this.$state;
                                                boolean z = this.$autoSwitchToMinute;
                                                for(int v2 = 0; v2 < v1; ++v2) {
                                                    int v3 = TimePickerKt.access$getExtraHours$p().get(v2);
                                                    androidx.compose.ui.t t0 = w.Companion;
                                                    boolean z1 = ((s)o0).changed(v2);
                                                    Object object0 = ((s)o0).rememberedValue();
                                                    if(z1 || object0 == o.Companion.getEmpty()) {
                                                        object0 = new l() {
                                                            final int $index;

                                                            {
                                                                this.$index = v;
                                                                super(1);
                                                            }

                                                            @Override  // U7.l
                                                            public Object invoke(Object object0) {
                                                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                                                return L.INSTANCE;
                                                            }

                                                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                                                SemanticsPropertiesKt.setTraversalIndex(w0, 12.0f + ((float)this.$index));
                                                            }
                                                        };
                                                        ((s)o0).updateRememberedValue(object0);
                                                    }
                                                    TimePickerKt.access$ClockText(androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object0), 1, null), analogTimePickerState0, v3, z, ((s)o0), 0);
                                                }
                                            }
                                        }, ((s)o0), 54), ((s)o0), 0x1B0, 0);
                                    }
                                }
                            }, o0, 54), o0, a1.$stable | 0x30);
                        }
                    }, o0, 54), o0, 0x1B0, 0);

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.TimePickerKt.ClockFace.1.1 extends Lambda implements l {
                        public static final androidx.compose.material3.TimePickerKt.ClockFace.1.1 INSTANCE;

                        static {
                            androidx.compose.material3.TimePickerKt.ClockFace.1.1.INSTANCE = new androidx.compose.material3.TimePickerKt.ClockFace.1.1();
                        }

                        public androidx.compose.material3.TimePickerKt.ClockFace.1.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                            SemanticsPropertiesKt.selectableGroup(w0);
                        }
                    }

                }
            }, o1, 54), o1, 0x6180, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(analogTimePickerState0, f20, z, v) {
                final int $$changed;
                final boolean $autoSwitchToMinute;
                final F2 $colors;
                final AnalogTimePickerState $state;

                {
                    this.$state = analogTimePickerState0;
                    this.$colors = f20;
                    this.$autoSwitchToMinute = z;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TimePickerKt.ClockFace(this.$state, this.$colors, this.$autoSwitchToMinute, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void HorizontalTimePicker(AnalogTimePickerState analogTimePickerState0, w w0, F2 f20, boolean z, o o0, int v, int v1) {
        w w1;
        w w2;
        int v3;
        F2 f21;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x555F4751);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(analogTimePickerState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                f21 = f20;
                v3 = ((s)o1).changed(f21) ? 0x100 : 0x80;
            }
            else {
                f21 = f20;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            f21 = f20;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    f21 = G2.INSTANCE.colors(((s)o1), 6);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            w w3 = PaddingKt.padding-qDBjuR0$default(w2, 0.0f, 0.0f, 0.0f, TimePickerKt.d, 7, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), ((s)o1), 0x30);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            int v5 = v2 & 14 | v2 >> 3 & 0x70;
            TimePickerKt.b(analogTimePickerState0, f21, ((s)o1), v5);
            i1.Spacer(SizeKt.width-3ABfNKs(w.Companion, TimePickerKt.c), ((s)o1), 6);
            TimePickerKt.ClockFace(analogTimePickerState0, f21, z, ((s)o1), v5 | v2 >> 3 & 0x380);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(analogTimePickerState0, w1, f21, z, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $autoSwitchToMinute;
                final F2 $colors;
                final w $modifier;
                final AnalogTimePickerState $state;

                {
                    this.$state = analogTimePickerState0;
                    this.$modifier = w0;
                    this.$colors = f20;
                    this.$autoSwitchToMinute = z;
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
                    TimePickerKt.HorizontalTimePicker(this.$state, this.$modifier, this.$colors, this.$autoSwitchToMinute, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TimeInput(L2 l20, w w0, F2 f20, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(-760850373);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(f20) ? 0x80 : 0x100);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w0 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    f20 = G2.INSTANCE.colors(((s)o1), 6);
                    v2 &= -897;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
            }
            ((s)o1).endDefaults();
            TimePickerKt.e(w0, f20, l20, ((s)o1), v2 >> 3 & 0x7E | v2 << 6 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l20, w0, f20, v, v1) {
                final int $$changed;
                final int $$default;
                final F2 $colors;
                final w $modifier;
                final L2 $state;

                {
                    this.$state = l20;
                    this.$modifier = w0;
                    this.$colors = f20;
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
                    TimePickerKt.TimeInput(this.$state, this.$modifier, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TimePicker-mT9BvqQ(L2 l20, w w0, F2 f20, int v, o o0, int v1, int v2) {
        w w1;
        w w2;
        int v6;
        int v5;
        int v4;
        F2 f21;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xDB16704C);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((v1 & 8) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                f21 = f20;
                v4 = ((s)o1).changed(f21) ? 0x100 : 0x80;
            }
            else {
                f21 = f20;
                v4 = 0x80;
            }
            v3 |= v4;
        }
        else {
            f21 = f20;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x800 : 0x400;
            }
            else {
                v5 = v;
                v6 = 0x400;
            }
            v3 |= v6;
        }
        else {
            v5 = v;
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 2) == 0 ? w0 : w.Companion;
                if((v2 & 4) != 0) {
                    v3 &= -897;
                    f21 = G2.INSTANCE.colors(((s)o1), 6);
                }
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                    v5 = G2.INSTANCE.layoutType-sDNSZnc(((s)o1), 6);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            boolean z = false;
            a2 a20 = AccessibilityServiceStateProvider_androidKt.rememberAccessibilityServiceState(false, false, ((s)o1), 0, 3);
            if((v3 & 14) == 4 || (v3 & 8) != 0 && ((s)o1).changed(l20)) {
                z = true;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new AnalogTimePickerState(l20);
                ((s)o1).updateRememberedValue(object0);
            }
            if(I2.equals-impl0(v5, I2.Companion.getVertical-QJTpgSE())) {
                ((s)o1).startReplaceGroup(0xEBE63222);
                TimePickerKt.VerticalTimePicker(((AnalogTimePickerState)object0), w2, f21, !((Boolean)a20.getValue()).booleanValue(), ((s)o1), v3 & 0x3F0, 0);
            }
            else {
                ((s)o1).startReplaceGroup(-337036960);
                TimePickerKt.HorizontalTimePicker(((AnalogTimePickerState)object0), w2, f21, !((Boolean)a20.getValue()).booleanValue(), ((s)o1), v3 & 0x3F0, 0);
            }
            ((s)o1).endReplaceGroup();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l20, w1, f21, v5, v1, v2) {
                final int $$changed;
                final int $$default;
                final F2 $colors;
                final int $layoutType;
                final w $modifier;
                final L2 $state;

                {
                    this.$state = l20;
                    this.$modifier = w0;
                    this.$colors = f20;
                    this.$layoutType = v;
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
                    TimePickerKt.TimePicker-mT9BvqQ(this.$state, this.$modifier, this.$colors, this.$layoutType, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final L2 TimePickerState(int v, int v1, boolean z) {
        return new M2(v, v1, z);
    }

    public static final void VerticalTimePicker(AnalogTimePickerState analogTimePickerState0, w w0, F2 f20, boolean z, o o0, int v, int v1) {
        w w1;
        w w2;
        int v3;
        F2 f21;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x4A7B40BF);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(analogTimePickerState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                f21 = f20;
                v3 = ((s)o1).changed(f21) ? 0x100 : 0x80;
            }
            else {
                f21 = f20;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            f21 = f20;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    f21 = G2.INSTANCE.colors(s0, 6);
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
            }
            s0.endDefaults();
            w w3 = androidx.compose.ui.semantics.q.semantics$default(w2, false, androidx.compose.material3.TimePickerKt.VerticalTimePicker.1.INSTANCE, 1, null);
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getCenterHorizontally(), s0, 0x30);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            int v5 = v2 & 14 | v2 >> 3 & 0x70;
            TimePickerKt.h(analogTimePickerState0, f21, s0, v5);
            i1.Spacer(SizeKt.height-3ABfNKs(w.Companion, TimePickerKt.c), s0, 6);
            TimePickerKt.ClockFace(analogTimePickerState0, f21, z, s0, v5 | v2 >> 3 & 0x380);
            i1.Spacer(SizeKt.height-3ABfNKs(w.Companion, TimePickerKt.d), s0, 6);
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(analogTimePickerState0, w1, f21, z, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $autoSwitchToMinute;
                final F2 $colors;
                final w $modifier;
                final AnalogTimePickerState $state;

                {
                    this.$state = analogTimePickerState0;
                    this.$modifier = w0;
                    this.$colors = f20;
                    this.$autoSwitchToMinute = z;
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
                    TimePickerKt.VerticalTimePicker(this.$state, this.$modifier, this.$colors, this.$autoSwitchToMinute, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TimePickerKt.VerticalTimePicker.1 extends Lambda implements l {
            public static final androidx.compose.material3.TimePickerKt.VerticalTimePicker.1 INSTANCE;

            static {
                androidx.compose.material3.TimePickerKt.VerticalTimePicker.1.INSTANCE = new androidx.compose.material3.TimePickerKt.VerticalTimePicker.1();
            }

            public androidx.compose.material3.TimePickerKt.VerticalTimePicker.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setTraversalGroup(w0, true);
            }
        }

    }

    public static final void a(L2 l20, F2 f20, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC84BBA8B);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(new a1[]{TextKt.getLocalTextStyle().provides(a3.getValue(g0.INSTANCE.getTimeSelectorLabelTextFont(), o1, 6)), CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr)}, b.rememberComposableLambda(0xE3839F4B, true, new TimePickerKt.ClockDisplayNumbers.1(l20, f20), o1, 54), o1, a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.ClockDisplayNumbers.2(l20, f20, v));
        }
    }

    public static final void access$CircularLayout-uFdPcIQ(w w0, float f, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x5C474950);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((v2 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                object0 = new TimePickerKt.CircularLayout.1.1(f);
                ((s)o1).updateRememberedValue(object0);
            }
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p1 = z.e(f2, o2, ((n0)object0), o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            Updater.set-impl(((s)o2), w1, f2.getSetModifier());
            p0.invoke(((s)o1), ((int)(((v2 >> 6 & 14 | v2 << 3 & 0x70) << 6 & 0x380 | 6) >> 6 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.CircularLayout.2(w0, f, p0, v, v1));
        }
    }

    public static final void access$ClockDisplayNumbers(L2 l20, F2 f20, o o0, int v) {
        TimePickerKt.a(l20, f20, o0, v);
    }

    public static final void access$ClockText(w w0, AnalogTimePickerState analogTimePickerState0, int v, boolean z, o o0, int v1) {
        g g1;
        String s3;
        w w3;
        D0 d01;
        D0 d00;
        o o1 = ((s)o0).startRestartGroup(-206784607);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(analogTimePickerState0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            k0 k00 = a3.getValue(g0.INSTANCE.getClockDialLabelTextFont(), o1, 6);
            s s0 = (s)o1;
            float f = ((e)s0.consume(CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(TimePickerKt.h);
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(O.i.box-impl(O.i.Companion.getZero-F1C5BW0()), null, 2, null);
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(g0.u.box-impl(g0.u.Companion.getZero-nOcc-ac()), null, 2, null);
                s0.updateRememberedValue(object1);
            }
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            V v3 = ((I)object2).getCoroutineScope();
            String s1 = TimePickerKt.numberContentDescription-dSwYdS4(analogTimePickerState0.getSelection-yecRtBI(), analogTimePickerState0.is24hour(), v, s0, v2 & 0x380);
            String s2 = androidx.compose.material3.s.toLocalString$default(v, 0, 0, false, 7, null);
            boolean z1 = K2.equals-impl0(analogTimePickerState0.getSelection-yecRtBI(), K2.Companion.getMinute-yecRtBI()) ? A.areEqual(androidx.compose.material3.s.toLocalString$default(analogTimePickerState0.getMinute(), 0, 0, false, 7, null), s2) : A.areEqual(androidx.compose.material3.s.toLocalString$default(analogTimePickerState0.getHour(), 0, 0, false, 7, null), s2);
            g g0 = g.Companion.getCenter();
            w w1 = SizeKt.size-3ABfNKs(O0.minimumInteractiveComponentSize(w0), TimePickerKt.i);
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                d00 = (D0)object1;
                d01 = (D0)object0;
                object3 = new TimePickerKt.ClockText.1.1(d00, d01);
                s0.updateRememberedValue(object3);
            }
            else {
                d00 = (D0)object1;
                d01 = (D0)object0;
            }
            w w2 = FocusableKt.focusable$default(B0.onGloballyPositioned(w1, ((l)object3)), false, null, 3, null);
            boolean z2 = s0.changedInstance(v3);
            boolean z3 = s0.changedInstance(analogTimePickerState0);
            boolean z4 = s0.changed(f);
            boolean z5 = s0.changed(z1);
            Object object4 = s0.rememberedValue();
            if((z2 | z3 | z4 | ((v2 & 0x1C00) == 0x800 ? 1 : 0) | z5) != 0 || object4 == n0.getEmpty()) {
                w3 = w2;
                g1 = g0;
                s3 = s2;
                TimePickerKt.ClockText.2.1 timePickerKt$ClockText$2$10 = new TimePickerKt.ClockText.2.1(z1, v3, analogTimePickerState0, f, z, d01, d00);
                s0.updateRememberedValue(timePickerKt$ClockText$2$10);
                object4 = timePickerKt$ClockText$2$10;
            }
            else {
                w3 = w2;
                s3 = s2;
                g1 = g0;
            }
            w w4 = androidx.compose.ui.semantics.q.semantics(w3, true, ((l)object4));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g1, false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f1 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            androidx.compose.ui.node.f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p0 = z.e(f2, s0, n00, s0, f1);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w5, f2.getSetModifier());
            androidx.compose.ui.t t0 = w.Companion;
            boolean z6 = s0.changed(s1);
            Object object5 = s0.rememberedValue();
            if(z6 || object5 == n0.getEmpty()) {
                object5 = new TimePickerKt.ClockText.3.1.1(s1);
                s0.updateRememberedValue(object5);
            }
            TextKt.Text--4IGK_g(s3, androidx.compose.ui.semantics.q.clearAndSetSemantics(t0, ((l)object5)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFFC);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.ClockText.4(w0, analogTimePickerState0, v, z, v1));
        }
    }

    public static final long access$ClockText$lambda$29(D0 d00) {
        return ((O.i)d00.getValue()).unbox-impl();
    }

    public static final void access$ClockText$lambda$30(D0 d00, long v) {
        d00.setValue(O.i.box-impl(v));
    }

    public static final long access$ClockText$lambda$32(D0 d00) {
        return ((g0.u)d00.getValue()).unbox-impl();
    }

    public static final void access$ClockText$lambda$33(D0 d00, long v) {
        d00.setValue(g0.u.box-impl(v));
    }

    public static final void access$DisplaySeparator(w w0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(2100674302);
        if((((v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            k0 k00 = k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, x.Companion.getCenter-e0LSkKk(), 0, 0L, null, null, new v(r.Companion.getCenter-PIaL0Z0(), androidx.compose.ui.text.style.u.Companion.getBoth-EVpEnUU(), null), 0, 0, null, 0xEF7FFF, null);
            w w1 = androidx.compose.ui.semantics.q.clearAndSetSemantics(w0, TimePickerKt.DisplaySeparator.1.INSTANCE);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            TextKt.Text--4IGK_g(":", null, androidx.compose.material3.I.getValue(f0.INSTANCE.getTimeFieldSeparatorColor(), ((s)o1), 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), 6, 0, 0xFFFA);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.DisplaySeparator.3(w0, v));
        }
    }

    public static final void access$HorizontalClockDisplay(L2 l20, F2 f20, o o0, int v) {
        TimePickerKt.b(l20, f20, o0, v);
    }

    public static final void access$HorizontalPeriodToggle(w w0, L2 l20, F2 f20, o o0, int v) {
        TimePickerKt.c(w0, f20, l20, o0, v);
    }

    public static final void access$PeriodToggleImpl(w w0, L2 l20, F2 f20, n0 n00, w1 w10, w1 w11, o o0, int v) {
        TimePickerKt.d(w0, l20, f20, n00, w10, w11, o0, v);
    }

    public static final void access$TimeInputImpl(w w0, F2 f20, L2 l20, o o0, int v) {
        TimePickerKt.e(w0, f20, l20, o0, v);
    }

    public static final void access$TimeInputImpl$lambda$10(D0 d00, Y y0) {
        d00.setValue(y0);
    }

    public static final Y access$TimeInputImpl$lambda$6(D0 d00) {
        return (Y)d00.getValue();
    }

    public static final void access$TimeInputImpl$lambda$7(D0 d00, Y y0) {
        d00.setValue(y0);
    }

    public static final Y access$TimeInputImpl$lambda$9(D0 d00) {
        return (Y)d00.getValue();
    }

    public static final void access$TimePickerTextField-1vLObsk(w w0, Y y0, l l0, L2 l20, int v, D d0, B b0, F2 f20, o o0, int v1, int v2) {
        B b1;
        D d1;
        androidx.compose.foundation.interaction.o o2;
        int v9;
        FocusRequester focusRequester1;
        boolean z1;
        TextFieldColors textFieldColors1;
        FocusRequester focusRequester0;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x4D6FCE7E);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((2 & v2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((v1 & 0x1000) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 0x800 : 0x400);
        }
        if((16 & v2) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(d0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v3 |= (((s)o1).changed(b0) ? 0x100000 : 0x80000);
        }
        if((0x80 & v2) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(f20) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            d1 = (v2 & 0x20) == 0 ? d0 : D.Companion.getDefault();
            B b2 = (v2 & 0x40) == 0 ? b0 : B.Companion.getDefault();
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new FocusRequester();
                s0.updateRememberedValue(object1);
            }
            long v4 = f20.timeSelectorContainerColor-vNxB06k$material3_release(true);
            long v5 = f20.timeSelectorContainerColor-vNxB06k$material3_release(true);
            long v6 = f20.timeSelectorContentColor-vNxB06k$material3_release(true);
            TextFieldColors textFieldColors0 = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(v6, 0L, 0L, 0L, v4, v5, 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, s0, 0, 0, 0, 0, 0xC00, 0x7FFFFFCE, 0xFFF);
            boolean z = K2.equals-impl0(v, l20.getSelection-yecRtBI());
            d d2 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d2.getStart(), s0, 0);
            int v7 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                focusRequester0 = (FocusRequester)object1;
                z.w(v7, s0, v7, p0);
            }
            else {
                Object object2 = s0.rememberedValue();
                focusRequester0 = (FocusRequester)object1;
                if(!A.areEqual(object2, v7)) {
                    z.w(v7, s0, v7, p0);
                }
            }
            B.e.B(f1, s0, w1, s0, 2011386807);
            if(z) {
                textFieldColors1 = textFieldColors0;
                z1 = true;
                v9 = v3;
                focusRequester1 = focusRequester0;
                o2 = (androidx.compose.foundation.interaction.o)object0;
            }
            else {
                w w2 = SizeKt.size-VpY3zN4(w.Companion, f0.INSTANCE.getTimeFieldContainerWidth-D9Ej5fM(), f0.INSTANCE.getTimeFieldContainerHeight-D9Ej5fM());
                int v8 = K2.equals-impl0(v, K2.Companion.getHour-yecRtBI()) ? TimePickerKt.getHourForDisplay(l20) : l20.getMinute();
                textFieldColors1 = textFieldColors0;
                z1 = false;
                focusRequester1 = focusRequester0;
                v9 = v3;
                o2 = (androidx.compose.foundation.interaction.o)object0;
                TimePickerKt.f(w2, v8, l20, v, f20, s0, v3 >> 3 & 0x1C00 | (v3 >> 3 & 0x380 | 6) | v3 >> 9 & 0xE000);
            }
            s0.endReplaceGroup();
            J2 j20 = K2.Companion;
            String s1 = androidx.compose.material3.internal.P.getString-2EP1pXo((K2.equals-impl0(v, j20.getMinute-yecRtBI()) ? G1.m3c_time_picker_minute_text_field : G1.m3c_time_picker_hour_text_field), s0, 0);
            androidx.compose.ui.t t0 = w.Companion;
            l l1 = InspectableValueKt.isDebugInspectorInfoEnabled() ? new TimePickerKt.visible..inlined.debugInspectorInfo.1(z1) : InspectableValueKt.getNoInspectorInfo();
            w w3 = t0.then(new VisibleModifier(z1, l1));
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d2.getTopStart(), false);
            int v10 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v10)) {
                z.w(v10, s0, v10, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            w w5 = androidx.compose.ui.focus.A.focusRequester(t0, focusRequester1);
            f0 f00 = f0.INSTANCE;
            w w6 = SizeKt.size-VpY3zN4(w5, f00.getTimeFieldContainerWidth-D9Ej5fM(), f00.getTimeFieldContainerHeight-D9Ej5fM());
            boolean z2 = s0.changed(s1);
            Object object3 = s0.rememberedValue();
            if(z2 || object3 == n0.getEmpty()) {
                object3 = new TimePickerKt.TimePickerTextField.1.1.1.1(s1);
                s0.updateRememberedValue(object3);
            }
            w w7 = androidx.compose.ui.semantics.q.semantics$default(w6, false, ((l)object3), 1, null);
            Object object4 = s0.consume(TextKt.getLocalTextStyle());
            Pair[] arr_pair = {kotlin.t.to(0.0f, b0.box-impl(b0.Companion.getTransparent-0d7_KjU())), kotlin.t.to(0.1f, b0.box-impl(b0.Companion.getTransparent-0d7_KjU())), kotlin.t.to(0.1f, b0.box-impl(androidx.compose.material3.W0.INSTANCE.getColorScheme(s0, 6).getPrimary-0d7_KjU())), kotlin.t.to(0.9f, b0.box-impl(androidx.compose.material3.W0.INSTANCE.getColorScheme(s0, 6).getPrimary-0d7_KjU())), kotlin.t.to(0.9f, b0.box-impl(b0.Companion.getTransparent-0d7_KjU())), kotlin.t.to(1.0f, b0.box-impl(b0.Companion.getTransparent-0d7_KjU()))};
            BasicTextFieldKt.BasicTextField(y0, l0, w7, true, false, ((k0)object4), d1, b2, true, 0, 0, null, null, o2, O.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.P.Companion, arr_pair, 0.0f, 0.0f, 0, 14, null), b.rememberComposableLambda(825138052, true, new TimePickerKt.TimePickerTextField.1.1.2(y0, o2, textFieldColors1), s0, 54), s0, v9 >> 3 & 0x70 | (v9 >> 3 & 14 | 0x6000C00) | 0x380000 & v9 << 3 | v9 << 3 & 0x1C00000, 0x30C00, 0x1E10);
            s0.endNode();
            int v11 = 1;
            w w8 = androidx.compose.ui.semantics.q.clearAndSetSemantics(OffsetKt.offset-VpY3zN4$default(t0, 0.0f, TimePickerKt.f, 1, null), TimePickerKt.TimePickerTextField.1.2.INSTANCE);
            TextKt.Text--4IGK_g(androidx.compose.material3.internal.P.getString-2EP1pXo((K2.equals-impl0(v, j20.getHour-yecRtBI()) ? G1.m3c_time_picker_hour : G1.m3c_time_picker_minute), s0, 0), w8, androidx.compose.material3.I.getValue(f00.getTimeFieldSupportingTextColor(), s0, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a3.getValue(f00.getTimeFieldSupportingTextFont(), s0, 6), s0, 0, 0, 0xFFF8);
            s0.endNode();
            K2 k20 = K2.box-impl(l20.getSelection-yecRtBI());
            int v12 = (v9 & 0x1C00) == 0x800 || (v9 & 0x1000) != 0 && s0.changedInstance(l20) ? 1 : 0;
            if((v9 & 0xE000) != 0x4000) {
                v11 = 0;
            }
            Object object5 = s0.rememberedValue();
            if((v12 | v11) != 0 || object5 == n0.getEmpty()) {
                object5 = new TimePickerKt.TimePickerTextField.2.1(l20, v, focusRequester1, null);
                s0.updateRememberedValue(object5);
            }
            EffectsKt.LaunchedEffect(k20, ((p)object5), s0, 0);
            b1 = b2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            d1 = d0;
            b1 = b0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.TimePickerTextField.3(w0, y0, l0, l20, v, d1, b1, f20, v1, v2));
        }
    }

    public static final void access$TimeSelector-SAnMeKU(w w0, int v, L2 l20, int v1, F2 f20, o o0, int v2) {
        TimePickerKt.f(w0, v, l20, v1, f20, o0, v2);
    }

    public static final void access$ToggleItem(boolean z, w1 w10, a a0, F2 f20, q q0, o o0, int v) {
        TimePickerKt.g(z, w10, a0, f20, q0, o0, v);
    }

    public static final void access$VerticalClockDisplay(L2 l20, F2 f20, o o0, int v) {
        TimePickerKt.h(l20, f20, o0, v);
    }

    public static final void access$VerticalPeriodToggle(w w0, L2 l20, F2 f20, o o0, int v) {
        TimePickerKt.i(w0, f20, l20, o0, v);
    }

    public static final float access$atan(float f, float f1) {
        float f2 = ((float)Math.atan2(f, f1)) - 1.570796f;
        return f2 < 0.0f ? f2 + 6.283185f : f2;
    }

    public static final float access$getDisplaySeparatorWidth$p() {
        return TimePickerKt.e;
    }

    public static final t access$getExtraHours$p() {
        return TimePickerKt.l;
    }

    public static final t access$getHours$p() {
        return TimePickerKt.k;
    }

    public static final float access$getInnerCircleRadius$p() {
        return TimePickerKt.b;
    }

    public static final float access$getMaxDistance$p() {
        return TimePickerKt.h;
    }

    public static final t access$getMinutes$p() {
        return TimePickerKt.j;
    }

    public static final float access$getOuterCircleSizeRadius$p() {
        return TimePickerKt.a;
    }

    public static final void access$moveSelector-d3b8Pxo(L2 l20, float f, float f1, float f2, long v) {
        TimePickerKt.j(l20, f, f1, f2, v);
    }

    public static final Object access$onTap-rOwcSBo(AnalogTimePickerState analogTimePickerState0, float f, float f1, float f2, boolean z, long v, kotlin.coroutines.d d0) {
        AnalogTimePickerState analogTimePickerState1;
        boolean z1;
        float f5;
        float f4;
        TimePickerKt.onTap.1 timePickerKt$onTap$10;
        if(d0 instanceof TimePickerKt.onTap.1) {
            timePickerKt$onTap$10 = (TimePickerKt.onTap.1)d0;
            int v1 = timePickerKt$onTap$10.label;
            if((v1 & 0x80000000) == 0) {
                timePickerKt$onTap$10 = new TimePickerKt.onTap.1(d0);
            }
            else {
                timePickerKt$onTap$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            timePickerKt$onTap$10 = new TimePickerKt.onTap.1(d0);
        }
        Object object0 = timePickerKt$onTap$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(timePickerKt$onTap$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                float f3 = ((float)Math.atan2(f1 - ((float)g0.u.getY-impl(v)), f - ((float)g0.u.getX-impl(v)))) - 1.570796f;
                f3 = f3 < 0.0f ? f3 + 6.283185f : ((float)Math.atan2(f1 - ((float)g0.u.getY-impl(v)), f - ((float)g0.u.getX-impl(v)))) - 1.570796f;
                if(K2.equals-impl0(analogTimePickerState0.getSelection-yecRtBI(), K2.Companion.getMinute-yecRtBI())) {
                    f4 = 0.10472f;
                    f5 = ((float)Math.rint(f3 / 0.10472f / 5.0f)) * 5.0f;
                }
                else {
                    f4 = 0.523599f;
                    f5 = (float)Math.rint(f3 / 0.523599f);
                }
                TimePickerKt.j(analogTimePickerState0, f, f1, f2, v);
                timePickerKt$onTap$10.L$0 = analogTimePickerState0;
                z1 = z;
                timePickerKt$onTap$10.Z$0 = z1;
                timePickerKt$onTap$10.label = 1;
                if(analogTimePickerState0.rotateTo(f5 * f4, true, timePickerKt$onTap$10) == object1) {
                    return object1;
                }
                analogTimePickerState1 = analogTimePickerState0;
                goto label_34;
            }
            case 1: {
                boolean z2 = timePickerKt$onTap$10.Z$0;
                analogTimePickerState1 = (AnalogTimePickerState)timePickerKt$onTap$10.L$0;
                kotlin.r.throwOnFailure(object0);
                z1 = z2;
            label_34:
                if(K2.equals-impl0(analogTimePickerState1.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI()) && z1) {
                    timePickerKt$onTap$10.L$0 = analogTimePickerState1;
                    timePickerKt$onTap$10.Z$0 = true;
                    timePickerKt$onTap$10.label = 2;
                    if(DelayKt.delay(100L, timePickerKt$onTap$10) != object1) {
                        z1 = true;
                        break;
                    }
                    return object1;
                }
                break;
            }
            case 2: {
                boolean z3 = timePickerKt$onTap$10.Z$0;
                analogTimePickerState1 = (AnalogTimePickerState)timePickerKt$onTap$10.L$0;
                kotlin.r.throwOnFailure(object0);
                z1 = z3;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(z1) {
            analogTimePickerState1.setSelection-6_8s6DQ(K2.Companion.getMinute-yecRtBI());
        }
        return L.INSTANCE;
    }

    public static final void access$timeInputOnChange-z7XvuPQ(int v, L2 l20, Y y0, Y y1, int v1, l l0) {
        if(A.areEqual(y0.getText(), y1.getText())) {
            l0.invoke(y0);
            return;
        }
        if(y0.getText().length() == 0) {
            if(K2.equals-impl0(v, K2.Companion.getHour-yecRtBI())) {
                l20.setHour(0);
            }
            else {
                l20.setMinute(0);
            }
            l0.invoke(Y.copy-3r_uNRQ$default(y0, "", 0L, null, 6, null));
            return;
        }
        try {
            int v2 = y0.getText().length() != 3 || h0.getStart-impl(y0.getSelection-d9O1mEE()) != 1 ? Integer.parseInt(y0.getText()) : kotlin.text.d.digitToInt(y0.getText().charAt(0));
            if(v2 <= v1) {
                J2 j20 = K2.Companion;
                if(K2.equals-impl0(v, j20.getHour-yecRtBI())) {
                    l20.setHour(v2);
                    if(v2 > 1 && !l20.is24hour()) {
                        l20.setSelection-6_8s6DQ(j20.getMinute-yecRtBI());
                    }
                }
                else {
                    l20.setMinute(v2);
                }
                if(y0.getText().length() > 2) {
                    y0 = Y.copy-3r_uNRQ$default(y0, String.valueOf(y0.getText().charAt(0)), 0L, null, 6, null);
                }
                l0.invoke(y0);
            }
        }
        catch(NumberFormatException | IllegalArgumentException unused_ex) {
        }
    }

    public static final void b(L2 l20, F2 f20, o o0, int v) {
        s s0;
        o o1 = ((s)o0).startRestartGroup(0x2D089E69);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            androidx.compose.ui.t t0 = w.Companion;
            d d0 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), d0.getStart(), o1, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o1), t0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w0, f1.getSetModifier());
            TimePickerKt.a(l20, f20, ((s)o1), v1 & 0x7E);
            ((s)o1).startReplaceGroup(0x36D091DC);
            if(l20.is24hour()) {
                s0 = (s)o1;
            }
            else {
                s0 = (s)o1;
                w w1 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, TimePickerKt.m, 0.0f, 0.0f, 13, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(s0, w1);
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
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p1);
                }
                Updater.set-impl(s0, w2, f1.getSetModifier());
                TimePickerKt.c(SizeKt.size-VpY3zN4(t0, g0.INSTANCE.getPeriodSelectorHorizontalContainerWidth-D9Ej5fM(), g0.INSTANCE.getPeriodSelectorHorizontalContainerHeight-D9Ej5fM()), f20, l20, s0, v1 << 3 & 0x380 | (v1 << 3 & 0x70 | 6));
                s0.endNode();
            }
            boolean z = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.HorizontalClockDisplay.2(l20, f20, v));
        }
    }

    public static final void c(w w0, F2 f20, L2 l20, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x4B2CA0B7);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((v & 0x40) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = TimePickerKt.HorizontalPeriodToggle.measurePolicy.1.1.INSTANCE;
                ((s)o1).updateRememberedValue(object0);
            }
            w1 w10 = f2.getValue(g0.INSTANCE.getPeriodSelectorContainerShape(), ((s)o1), 6);
            A.checkNotNull(w10, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            TimePickerKt.d(w0, l20, f20, ((n0)object0), f2.start(((B.a)w10)), f2.end(((B.a)w10)), ((s)o1), v1 & 14 | 0xC00 | v1 & 0x70 | v1 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.HorizontalPeriodToggle.1(w0, l20, f20, v));
        }
    }

    public static final void d(w w0, L2 l20, F2 f20, n0 n00, w1 w10, w1 w11, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1374241901);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((v & 0x40) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(n00) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(w10) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(w11) ? 0x20000 : 0x10000);
        }
        if((74899 & v1) != 74898 || !((s)o1).getSkipping()) {
            androidx.compose.foundation.r r0 = androidx.compose.foundation.s.BorderStroke-cXLIe8U(g0.INSTANCE.getPeriodSelectorOutlineWidth-D9Ej5fM(), f20.getPeriodSelectorBorderColor-0d7_KjU());
            w1 w12 = f2.getValue(g0.INSTANCE.getPeriodSelectorContainerShape(), o1, 6);
            A.checkNotNull(w12, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            String s = androidx.compose.material3.internal.P.getString-2EP1pXo(G1.m3c_time_picker_period_toggle_description, o1, 0);
            boolean z = ((s)o1).changed(s);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new TimePickerKt.PeriodToggleImpl.1.1(s);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = androidx.compose.foundation.p.border(SelectableGroupKt.selectableGroup(androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object0), 1, null)), r0, ((B.a)w12));
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            boolean z1 = l20.isAfternoon();
            boolean z2 = (v1 & 0x70) == 0x20 || (v1 & 0x40) != 0 && ((s)o1).changedInstance(l20);
            Object object1 = ((s)o1).rememberedValue();
            if(z2 || object1 == o.Companion.getEmpty()) {
                object1 = new TimePickerKt.PeriodToggleImpl.2.1.1(l20);
                ((s)o1).updateRememberedValue(object1);
            }
            androidx.compose.material3.Y y0 = androidx.compose.material3.Y.INSTANCE;
            int v3 = v1 << 3 & 0x1C00;
            TimePickerKt.g(!z1, w10, ((a)object1), f20, y0.getLambda-1$material3_release(), ((s)o1), v1 >> 9 & 0x70 | 0x6000 | v3);
            i1.Spacer(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(androidx.compose.ui.F.zIndex(androidx.compose.ui.layout.P.layoutId(w.Companion, "Spacer"), 2.0f), 0.0f, 1, null), f20.getPeriodSelectorBorderColor-0d7_KjU(), null, 2, null), ((s)o1), 0);
            boolean z3 = l20.isAfternoon();
            boolean z4 = (v1 & 0x70) == 0x20 || (v1 & 0x40) != 0 && ((s)o1).changedInstance(l20);
            Object object2 = ((s)o1).rememberedValue();
            if(z4 || object2 == o.Companion.getEmpty()) {
                object2 = new TimePickerKt.PeriodToggleImpl.2.2.1(l20);
                ((s)o1).updateRememberedValue(object2);
            }
            TimePickerKt.g(z3, w11, ((a)object2), f20, y0.getLambda-2$material3_release(), ((s)o1), v1 >> 12 & 0x70 | 0x6000 | v3);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.PeriodToggleImpl.3(w0, l20, f20, n00, w10, w11, v));
        }
    }

    public static final void e(w w0, F2 f20, L2 l20, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xE3A608FB);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((v & 0x200) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            X x0 = Y.Companion;
            androidx.compose.runtime.saveable.i i0 = x0.getSaver();
            boolean z = (v1 & 0x380) == 0x100 || (v1 & 0x200) != 0 && ((s)o1).changedInstance(l20);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new TimePickerKt.TimeInputImpl.hourValue.2.1(l20);
                ((s)o1).updateRememberedValue(object0);
            }
            D0 d00 = RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o1), 0, 4);
            androidx.compose.runtime.saveable.i i1 = x0.getSaver();
            boolean z1 = (v1 & 0x380) == 0x100 || (v1 & 0x200) != 0 && ((s)o1).changedInstance(l20);
            Object object1 = ((s)o1).rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new TimePickerKt.TimeInputImpl.minuteValue.2.1(l20);
                ((s)o1).updateRememberedValue(object1);
            }
            D0 d01 = RememberSaveableKt.rememberSaveable(new Object[0], i1, null, ((a)object1), ((s)o1), 0, 4);
            s s0 = (s)o1;
            w w1 = PaddingKt.padding-qDBjuR0$default(w0, 0.0f, 0.0f, 0.0f, TimePickerKt.g, 7, null);
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getTop(), s0, 0x30);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            f0 f00 = f0.INSTANCE;
            CompositionLocalKt.CompositionLocalProvider(new a1[]{TextKt.getLocalTextStyle().provides(k0.copy-p1EtxEg$default(a3.getValue(f00.getTimeFieldLabelTextFont(), s0, 6), f20.timeSelectorContentColor-vNxB06k$material3_release(true), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, x.Companion.getCenter-e0LSkKk(), 0, 0L, null, null, null, 0, 0, null, 0xFF7FFE, null)), CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr)}, b.rememberComposableLambda(1306700887, true, new TimePickerKt.TimeInputImpl.1.1(d00, l20, f20, d01), s0, 54), s0, a1.$stable | 0x30);
            s0.startReplaceGroup(0x1E7C012A);
            if(!l20.is24hour()) {
                androidx.compose.ui.t t0 = w.Companion;
                w w3 = PaddingKt.padding-qDBjuR0$default(t0, TimePickerKt.m, 0.0f, 0.0f, 0.0f, 14, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w4 = n.materializeModifier(s0, w3);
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
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p1);
                }
                Updater.set-impl(s0, w4, f1.getSetModifier());
                TimePickerKt.i(SizeKt.size-VpY3zN4(t0, f00.getPeriodSelectorContainerWidth-D9Ej5fM(), f00.getPeriodSelectorContainerHeight-D9Ej5fM()), f20, l20, s0, v1 >> 3 & 0x70 | 6 | v1 << 3 & 0x380);
                s0.endNode();
            }
            boolean z2 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.TimeInputImpl.2(w0, f20, l20, v));
        }
    }

    public static final void f(w w0, int v, L2 l20, int v1, F2 f20, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0xBB920EAF);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((v2 & 0x200) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(f20) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            boolean z = K2.equals-impl0(l20.getSelection-yecRtBI(), v1);
            String s = androidx.compose.material3.internal.P.getString-2EP1pXo((K2.equals-impl0(v1, K2.Companion.getHour-yecRtBI()) ? G1.m3c_time_picker_hour_selection : G1.m3c_time_picker_minute_selection), o1, 0);
            long v4 = f20.timeSelectorContainerColor-vNxB06k$material3_release(z);
            long v5 = f20.timeSelectorContentColor-vNxB06k$material3_release(z);
            boolean z1 = ((s)o1).changed(s);
            Object object0 = ((s)o1).rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new TimePickerKt.TimeSelector.1.1(s);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = androidx.compose.ui.semantics.q.semantics(w0, true, ((l)object0));
            w1 w10 = f2.getValue(g0.INSTANCE.getTimeSelectorContainerShape(), ((s)o1), 6);
            int v6 = (v3 & 0x380) == 0x100 || (v3 & 0x200) != 0 && ((s)o1).changedInstance(l20) ? 1 : 0;
            Object object1 = ((s)o1).rememberedValue();
            if((((v3 & 0x1C00) == 0x800 ? 1 : 0) | v6) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new TimePickerKt.TimeSelector.2.1(v1, l20);
                ((s)o1).updateRememberedValue(object1);
            }
            SurfaceKt.Surface-d85dljk(z, ((a)object1), w1, false, w10, v4, 0L, 0.0f, 0.0f, null, null, b.rememberComposableLambda(0xA7F27559, true, new TimePickerKt.TimeSelector.3(v1, l20, v, v5), ((s)o1), 54), ((s)o1), 0, 0x30, 0x7C8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.TimeSelector.4(w0, v, l20, v1, f20, v2));
        }
    }

    public static final void g(boolean z, w1 w10, a a0, F2 f20, q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1937408098);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(w10) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            long v2 = f20.periodSelectorContentColor-vNxB06k$material3_release(z);
            long v3 = f20.periodSelectorContainerColor-vNxB06k$material3_release(z);
            w w0 = SizeKt.fillMaxSize$default(androidx.compose.ui.F.zIndex(w.Companion, (z ? 0.0f : 1.0f)), 0.0f, 1, null);
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new TimePickerKt.ToggleItem.1.1(z);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object0), 1, null);
            androidx.compose.foundation.layout.O0 o00 = PaddingKt.PaddingValues-0680j_4(0.0f);
            ButtonKt.TextButton(a0, w1, false, w10, androidx.compose.material3.o.INSTANCE.textButtonColors-ro_MJ88(v3, v2, 0L, 0L, ((s)o1), 0x6000, 12), null, null, o00, null, q0, ((s)o1), v1 >> 6 & 14 | 0xC00000 | v1 << 6 & 0x1C00 | v1 << 15 & 0x70000000, 356);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.ToggleItem.2(z, w10, a0, f20, q0, v));
        }
    }

    public static final int getHourForDisplay(L2 l20) {
        if(l20.is24hour()) {
            return l20.getHour() % 24;
        }
        if(l20.getHour() % 12 == 0) {
            return 12;
        }
        return l20.isAfternoon() ? l20.getHour() - 12 : l20.getHour();
    }

    public static final long getSelectorPos(AnalogTimePickerState analogTimePickerState0) {
        float f = j.constructor-impl(g0.INSTANCE.getClockDialSelectorHandleContainerSize-D9Ej5fM() / 2.0f);
        float f1 = (!analogTimePickerState0.is24hour() || !analogTimePickerState0.isAfternoon() || !K2.equals-impl0(analogTimePickerState0.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI()) ? TimePickerKt.a : TimePickerKt.b) - f + f;
        return g0.k.DpOffset-YgX7TsA(j.constructor-impl(g0.INSTANCE.getClockDialContainerSize-D9Ej5fM() / 2.0f + j.constructor-impl(((float)Math.cos(analogTimePickerState0.getCurrentAngle())) * f1)), j.constructor-impl(g0.INSTANCE.getClockDialContainerSize-D9Ej5fM() / 2.0f + j.constructor-impl(f1 * ((float)Math.sin(analogTimePickerState0.getCurrentAngle())))));
    }

    public static final void h(L2 l20, F2 f20, o o0, int v) {
        s s0;
        o o1 = ((s)o0).startRestartGroup(2054675515);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            androidx.compose.ui.t t0 = w.Companion;
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), d0.getTop(), o1, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o1), t0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w0, f1.getSetModifier());
            TimePickerKt.a(l20, f20, ((s)o1), v1 & 0x7E);
            ((s)o1).startReplaceGroup(-709485014);
            if(l20.is24hour()) {
                s0 = (s)o1;
            }
            else {
                s0 = (s)o1;
                w w1 = PaddingKt.padding-qDBjuR0$default(t0, TimePickerKt.m, 0.0f, 0.0f, 0.0f, 14, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(s0, w1);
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
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p1);
                }
                Updater.set-impl(s0, w2, f1.getSetModifier());
                TimePickerKt.i(SizeKt.size-VpY3zN4(t0, g0.INSTANCE.getPeriodSelectorVerticalContainerWidth-D9Ej5fM(), g0.INSTANCE.getPeriodSelectorVerticalContainerHeight-D9Ej5fM()), f20, l20, s0, v1 << 3 & 0x380 | (v1 << 3 & 0x70 | 6));
                s0.endNode();
            }
            boolean z = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.VerticalClockDisplay.2(l20, f20, v));
        }
    }

    public static final void i(w w0, F2 f20, L2 l20, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x8ED0CF25);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((v & 0x40) == 0 ? ((s)o1).changed(l20) : ((s)o1).changedInstance(l20)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(f20) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = TimePickerKt.VerticalPeriodToggle.measurePolicy.1.1.INSTANCE;
                ((s)o1).updateRememberedValue(object0);
            }
            w1 w10 = f2.getValue(g0.INSTANCE.getPeriodSelectorContainerShape(), ((s)o1), 6);
            A.checkNotNull(w10, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            TimePickerKt.d(w0, l20, f20, ((n0)object0), f2.top(((B.a)w10)), f2.bottom(((B.a)w10)), ((s)o1), v1 & 14 | 0xC00 | v1 & 0x70 | v1 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TimePickerKt.VerticalPeriodToggle.1(w0, l20, f20, v));
        }
    }

    public static final void j(L2 l20, float f, float f1, float f2, long v) {
        if(K2.equals-impl0(l20.getSelection-yecRtBI(), K2.Companion.getHour-yecRtBI()) && l20.is24hour()) {
            l20.setAfternoon(((float)Math.hypot(((float)g0.u.getX-impl(v)) - f, ((float)g0.u.getY-impl(v)) - f1)) < f2);
        }
    }

    public static final String numberContentDescription-dSwYdS4(int v, boolean z, int v1, o o0, int v2) {
        if(K2.equals-impl0(v, K2.Companion.getMinute-yecRtBI())) {
            return androidx.compose.material3.internal.P.getString-qBjtwXw(G1.m3c_time_picker_minute_suffix, new Object[]{v1}, o0, 0);
        }
        return z ? androidx.compose.material3.internal.P.getString-qBjtwXw(G1.m3c_time_picker_hour_24h_suffix, new Object[]{v1}, o0, 0) : androidx.compose.material3.internal.P.getString-qBjtwXw(G1.m3c_time_picker_hour_suffix, new Object[]{v1}, o0, 0);
    }

    public static final L2 rememberTimePickerState(int v, int v1, boolean z, o o0, int v2, int v3) {
        int v4 = 0;
        int v5 = (v3 & 1) == 0 ? v : 0;
        int v6 = (v3 & 2) == 0 ? v1 : 0;
        boolean z1 = (v3 & 4) == 0 ? z : E2.is24HourFormat(o0, 0);
        androidx.compose.runtime.saveable.i i0 = M2.Companion.Saver();
        int v7 = ((v2 & 14 ^ 6) <= 4 || !((s)o0).changed(v5)) && (v2 & 6) != 4 ? 0 : 1;
        int v8 = ((v2 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(v6)) && (v2 & 0x30) != 0x20 ? 0 : 1;
        if((v2 & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(z1) || (v2 & 0x180) == 0x100) {
            v4 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v7 | v8 | v4) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(v5, v6, z1) {
                final int $initialHour;
                final int $initialMinute;
                final boolean $is24Hour;

                {
                    this.$initialHour = v;
                    this.$initialMinute = v1;
                    this.$is24Hour = z;
                    super(0);
                }

                public final M2 invoke() {
                    return new M2(this.$initialHour, this.$initialMinute, this.$is24Hour);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (M2)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);
    }
}

