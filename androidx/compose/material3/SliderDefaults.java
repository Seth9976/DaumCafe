package androidx.compose.material3;

import G.a0;
import O.c;
import O.i;
import O.j;
import O.m;
import U7.l;
import U7.p;
import Z7.A;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.T;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.h1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

public final class SliderDefaults {
    public static final int $stable;
    public static final SliderDefaults INSTANCE;
    public static final float a;
    public static final float b;
    public static final U0 c;

    static {
        SliderDefaults.INSTANCE = new SliderDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        SliderDefaults.a = a0.INSTANCE.getStopIndicatorSize-D9Ej5fM();
        SliderDefaults.b = a0.INSTANCE.getStopIndicatorSize-D9Ej5fM();
        SliderDefaults.c = B.Path();
    }

    public final void Thumb-9LiSoMs(o o0, w w0, j2 j20, boolean z, long v, androidx.compose.runtime.o o1, int v1, int v2) {
        boolean z2;
        j2 j21;
        w w1;
        long v5;
        long v7;
        long v6;
        j2 j22;
        w w2;
        long v4;
        boolean z1;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-290277409);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o2).changed(o0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o2).changed(j20) ? 0x80 : 0x100);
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
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            v4 = v;
        }
        else if((v1 & 0x6000) == 0) {
            v4 = v;
            v3 |= (((s)o2).changed(v4) ? 0x4000 : 0x2000);
        }
        else {
            v4 = v;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v3 |= (((s)o2).changed(this) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            boolean z3 = true;
            if((v1 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 2) == 0 ? w0 : w.Companion;
                if((v2 & 4) == 0) {
                    j22 = j20;
                }
                else {
                    j22 = this.colors(((s)o2), v3 >> 15 & 14);
                    v3 &= -897;
                }
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    v4 = SliderKt.access$getThumbSize$p();
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                j22 = j20;
            }
            ((s)o2).endDefaults();
            Object object0 = ((s)o2).rememberedValue();
            n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.mutableStateListOf();
                ((s)o2).updateRememberedValue(object0);
            }
            if((v3 & 14) != 4) {
                z3 = false;
            }
            Object object1 = ((s)o2).rememberedValue();
            if(z3 || object1 == n0.getEmpty()) {
                object1 = new p(((SnapshotStateList)object0), null) {
                    final o $interactionSource;
                    final SnapshotStateList $interactions;
                    int label;

                    {
                        this.$interactionSource = o0;
                        this.$interactions = snapshotStateList0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.SliderDefaults.Thumb.1.1(this.$interactionSource, this.$interactions, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.SliderDefaults.Thumb.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                h h0 = this.$interactionSource.getInteractions();
                                k2 k20 = new k2(this.$interactions);
                                this.label = 1;
                                return h0.collect(k20, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                ((s)o2).updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(o0, ((p)object1), ((s)o2), v3 & 14);
            if(((SnapshotStateList)object0).isEmpty()) {
                v6 = v4;
                v7 = v6;
            }
            else {
                v6 = v4;
                v7 = q.copy-DwJknco$default(v4, q.getWidth-D9Ej5fM(v4) / 2.0f, 0.0f, 2, null);
            }
            i1.Spacer(BackgroundKt.background-bw27NRU(T.hoverable$default(SizeKt.size-6HolHcs(w2, v7), o0, false, 2, null), j22.thumbColor-vNxB06k$material3_release(z1), f2.getValue(a0.INSTANCE.getHandleShape(), ((s)o2), 6)), ((s)o2), 0);
            w1 = w2;
            j21 = j22;
            z2 = z1;
            v5 = v6;
        }
        else {
            ((s)o2).skipToGroupEnd();
            v5 = v4;
            w1 = w0;
            j21 = j20;
            z2 = z1;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(o0, w1, j21, z2, v5, v1, v2) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final long $thumbSize;
                final SliderDefaults $tmp2_rcvr;

                {
                    this.$tmp2_rcvr = sliderDefaults0;
                    this.$interactionSource = o0;
                    this.$modifier = w0;
                    this.$colors = j20;
                    this.$enabled = z;
                    this.$thumbSize = v;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp2_rcvr.Thumb-9LiSoMs(this.$interactionSource, this.$modifier, this.$colors, this.$enabled, this.$thumbSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public final void Track(RangeSliderState rangeSliderState0, w w0, j2 j20, boolean z, androidx.compose.runtime.o o0, int v, int v1) {
        boolean z1;
        j2 j21;
        w w1;
        boolean z2;
        j2 j22;
        w w2;
        j2 j23;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x9F9146D7);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(rangeSliderState0) ? 4 : 2) | v : v;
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
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(j20) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    j23 = j20;
                }
                else {
                    j23 = this.colors(((s)o1), v2 >> 12 & 14);
                    v2 &= -897;
                }
                if((v1 & 8) == 0) {
                    w2 = w3;
                    j22 = j23;
                    z2 = z;
                }
                else {
                    w2 = w3;
                    z2 = true;
                    j22 = j23;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
                j22 = j20;
                z2 = z;
            }
            ((s)o1).endDefaults();
            this.Track-4EFweAY(rangeSliderState0, w2, z2, j22, null, null, SliderKt.access$getThumbTrackGapSize$p(), SliderKt.access$getTrackInsideCornerSize$p(), ((s)o1), v2 & 14 | 0xD80000 | v2 & 0x70 | v2 >> 3 & 0x380 | v2 << 3 & 0x1C00 | v2 << 12 & 0xE000000, 0x30);
            w1 = w2;
            j21 = j22;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            j21 = j20;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(rangeSliderState0, w1, j21, z1, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final w $modifier;
                final RangeSliderState $rangeSliderState;
                final SliderDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = sliderDefaults0;
                    this.$rangeSliderState = rangeSliderState0;
                    this.$modifier = w0;
                    this.$colors = j20;
                    this.$enabled = z;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp0_rcvr.Track(this.$rangeSliderState, this.$modifier, this.$colors, this.$enabled, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public final void Track(SliderState sliderState0, w w0, j2 j20, boolean z, androidx.compose.runtime.o o0, int v, int v1) {
        boolean z1;
        j2 j21;
        w w1;
        boolean z2;
        j2 j22;
        w w2;
        j2 j23;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x2360EB1E);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(sliderState0) ? 4 : 2) | v : v;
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
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(j20) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    j23 = j20;
                }
                else {
                    j23 = this.colors(((s)o1), v2 >> 12 & 14);
                    v2 &= -897;
                }
                if((v1 & 8) == 0) {
                    w2 = w3;
                    j22 = j23;
                    z2 = z;
                }
                else {
                    w2 = w3;
                    z2 = true;
                    j22 = j23;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                w2 = w0;
                j22 = j20;
                z2 = z;
            }
            ((s)o1).endDefaults();
            this.Track-4EFweAY(sliderState0, w2, z2, j22, null, null, SliderKt.access$getThumbTrackGapSize$p(), SliderKt.access$getTrackInsideCornerSize$p(), ((s)o1), v2 & 14 | 0xD80000 | v2 & 0x70 | v2 >> 3 & 0x380 | v2 << 3 & 0x1C00 | v2 << 12 & 0xE000000, 0x30);
            w1 = w2;
            j21 = j22;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            j21 = j20;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(sliderState0, w1, j21, z1, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final w $modifier;
                final SliderState $sliderState;
                final SliderDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = sliderDefaults0;
                    this.$sliderState = sliderState0;
                    this.$modifier = w0;
                    this.$colors = j20;
                    this.$enabled = z;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp0_rcvr.Track(this.$sliderState, this.$modifier, this.$colors, this.$enabled, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public final void Track(l2 l20, w w0, j2 j20, boolean z, androidx.compose.runtime.o o0, int v, int v1) {
        boolean z1;
        j2 j22;
        w w2;
        s s0;
        w w4;
        boolean z7;
        boolean z2;
        j2 j23;
        int v3;
        j2 j21;
        w w1;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0xA3CF0637);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(l20) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                j21 = j20;
                v3 = ((s)o1).changed(j21) ? 0x100 : 0x80;
            }
            else {
                j21 = j20;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            j21 = j20;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    j2 j24 = this.colors(((s)o1), v2 >> 12 & 14);
                    v2 &= -897;
                    j21 = j24;
                }
                if((v1 & 8) == 0) {
                    j23 = j21;
                    z2 = z;
                }
                else {
                    j23 = j21;
                    z2 = true;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                j23 = j21;
                z2 = z;
            }
            ((s)o1).endDefaults();
            long v4 = j23.trackColor-WaAFU9c$material3_release(z2, false);
            long v5 = j23.trackColor-WaAFU9c$material3_release(z2, true);
            long v6 = j23.tickColor-WaAFU9c$material3_release(z2, false);
            long v7 = j23.tickColor-WaAFU9c$material3_release(z2, true);
            w w3 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null), SliderKt.getTrackHeight());
            boolean z3 = ((s)o1).changed(v4);
            boolean z4 = ((s)o1).changed(v5);
            boolean z5 = ((s)o1).changed(v6);
            boolean z6 = ((s)o1).changed(v7);
            Object object0 = ((s)o1).rememberedValue();
            if((z3 | (v2 & 14) == 4 | z4 | z5 | z6) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                w4 = w3;
                z7 = z2;
                s0 = (s)o1;
                object0 = new l(l20, v5, v6, v7) {
                    final long $activeTickColor;
                    final long $activeTrackColor;
                    final long $inactiveTickColor;
                    final long $inactiveTrackColor;
                    final l2 $sliderPositions;

                    {
                        this.$inactiveTrackColor = v;
                        this.$sliderPositions = l20;
                        this.$activeTrackColor = v1;
                        this.$inactiveTickColor = v2;
                        this.$activeTickColor = v3;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        boolean z = drawScope0.getLayoutDirection() == LayoutDirection.Rtl;
                        long v = j.Offset(0.0f, i.getY-impl(drawScope0.getCenter-F1C5BW0()));
                        long v1 = j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
                        long v2 = z ? v1 : v;
                        long v3 = z ? v : v1;
                        float f = drawScope0.toPx-0680j_4(SliderDefaults.INSTANCE.getTickSize-D9Ej5fM());
                        float f1 = drawScope0.toPx-0680j_4(SliderKt.getTrackHeight());
                        int v4 = B1.Companion.getRound-KaPHkGw();
                        DrawScope.drawLine-NGM6Ib0$default(drawScope0, this.$inactiveTrackColor, v2, v3, f1, v4, null, 0.0f, null, 0, 480, null);
                        long v5 = j.Offset(((Number)this.$sliderPositions.getActiveRange().getEndInclusive()).floatValue() * (i.getX-impl(v3) - i.getX-impl(v2)) + i.getX-impl(v2), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
                        long v6 = j.Offset(((Number)this.$sliderPositions.getActiveRange().getStart()).floatValue() * (i.getX-impl(v3) - i.getX-impl(v2)) + i.getX-impl(v2), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
                        int v7 = B1.Companion.getRound-KaPHkGw();
                        DrawScope.drawLine-NGM6Ib0$default(drawScope0, this.$activeTrackColor, v6, v5, f1, v7, null, 0.0f, null, 0, 480, null);
                        float[] arr_f = this.$sliderPositions.getTickFractions();
                        l2 l20 = this.$sliderPositions;
                        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                        for(int v8 = 0; v8 < arr_f.length; ++v8) {
                            float f2 = arr_f[v8];
                            Boolean boolean0 = Boolean.valueOf(f2 > ((Number)l20.getActiveRange().getEndInclusive()).floatValue() || f2 < ((Number)l20.getActiveRange().getStart()).floatValue());
                            Object object0 = linkedHashMap0.get(boolean0);
                            if(object0 == null) {
                                object0 = new ArrayList();
                                linkedHashMap0.put(boolean0, object0);
                            }
                            ((List)object0).add(f2);
                        }
                        long v9 = this.$inactiveTickColor;
                        long v10 = this.$activeTickColor;
                        for(Object object1: linkedHashMap0.entrySet()) {
                            boolean z1 = ((Boolean)((Map.Entry)object1).getKey()).booleanValue();
                            List list0 = (List)((Map.Entry)object1).getValue();
                            ArrayList arrayList0 = new ArrayList(list0.size());
                            int v11 = list0.size();
                            for(int v12 = 0; v12 < v11; ++v12) {
                                arrayList0.add(i.box-impl(j.Offset(i.getX-impl(j.lerp-Wko1d7g(v2, v3, ((Number)list0.get(v12)).floatValue())), i.getY-impl(drawScope0.getCenter-F1C5BW0()))));
                            }
                            DrawScope.drawPoints-F8ZwMP8$default(drawScope0, arrayList0, h1.Companion.getPoints-r_lszbg(), (z1 ? v9 : v10), f, B1.Companion.getRound-KaPHkGw(), null, 0.0f, null, 0, 480, null);
                        }
                    }
                };
                s0.updateRememberedValue(object0);
            }
            else {
                z7 = z2;
                w4 = w3;
                s0 = (s)o1;
            }
            CanvasKt.Canvas(w4, ((l)object0), s0, 0);
            z1 = z7;
            w2 = w1;
            j22 = j23;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            j22 = j21;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l20, w2, j22, z1, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final boolean $enabled;
                final w $modifier;
                final l2 $sliderPositions;
                final SliderDefaults $tmp1_rcvr;

                {
                    this.$tmp1_rcvr = sliderDefaults0;
                    this.$sliderPositions = l20;
                    this.$modifier = w0;
                    this.$colors = j20;
                    this.$enabled = z;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp1_rcvr.Track(this.$sliderPositions, this.$modifier, this.$colors, this.$enabled, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void Track-4EFweAY(RangeSliderState rangeSliderState0, w w0, boolean z, j2 j20, p p0, U7.q q0, float f, float f1, androidx.compose.runtime.o o0, int v, int v1) {
        float f3;
        p p1;
        j2 j21;
        boolean z1;
        float f2;
        U7.q q1;
        w w1;
        int v9;
        w w4;
        p p3;
        float f5;
        p p2;
        j2 j22;
        int v3;
        float f4;
        U7.q q2;
        boolean z2;
        w w2;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0xDFB46B7C);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(rangeSliderState0) ? 4 : 2) | v : v;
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
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(j20) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changedInstance(p0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    j22 = j20;
                }
                else {
                    j22 = this.colors(((s)o1), v2 >> 24 & 14);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    p2 = p0;
                }
                else {
                    int v4 = ((v2 & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o1).changed(j22)) && (v2 & 0xC00) != 0x800 ? 0 : 1;
                    Object object0 = ((s)o1).rememberedValue();
                    if((((v2 & 0x380) == 0x100 ? 1 : 0) | v4) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = new p(z2) {
                            final j2 $colors;
                            final boolean $enabled;

                            {
                                this.$colors = j20;
                                this.$enabled = z;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke-Uv8p0NA(((DrawScope)object0), ((i)object1).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-Uv8p0NA(DrawScope drawScope0, long v) {
                                long v1 = this.$colors.trackColor-WaAFU9c$material3_release(this.$enabled, true);
                                float f = SliderDefaults.INSTANCE.getTrackStopIndicatorSize-D9Ej5fM();
                                SliderDefaults.access$drawStopIndicator-x3O1jOs(SliderDefaults.INSTANCE, drawScope0, v, f, v1);
                            }
                        };
                        ((s)o1).updateRememberedValue(object0);
                    }
                    p2 = (p)object0;
                    v2 &= 0xFFFF1FFF;
                }
                q2 = (v1 & 0x20) == 0 ? q0 : androidx.compose.material3.SliderDefaults.Track.10.INSTANCE;
                f4 = (v1 & 0x40) == 0 ? f : SliderKt.access$getThumbTrackGapSize$p();
                if((v1 & 0x80) == 0) {
                    v3 = v2;
                    f5 = f1;
                }
                else {
                    v3 = v2;
                    f5 = SliderKt.access$getTrackInsideCornerSize$p();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                w2 = w0;
                z2 = z;
                q2 = q0;
                f4 = f;
                v3 = v2;
                j22 = j20;
                p2 = p0;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            long v5 = j22.trackColor-WaAFU9c$material3_release(z2, false);
            long v6 = j22.trackColor-WaAFU9c$material3_release(z2, true);
            long v7 = j22.tickColor-WaAFU9c$material3_release(z2, false);
            long v8 = j22.tickColor-WaAFU9c$material3_release(z2, true);
            w w3 = androidx.compose.ui.draw.n.rotate(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), SliderKt.getTrackHeight()), (((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl ? 180.0f : 0.0f));
            boolean z3 = ((s)o1).changedInstance(rangeSliderState0);
            boolean z4 = ((s)o1).changed(v5);
            boolean z5 = ((s)o1).changed(v6);
            boolean z6 = ((s)o1).changed(v7);
            boolean z7 = ((s)o1).changed(v8);
            if((0xE000 & v3 ^ 0x6000) > 0x4000) {
                p3 = p2;
                if(((s)o1).changed(p3)) {
                    w4 = w2;
                    v9 = 1;
                }
                else {
                    w4 = w2;
                    v9 = (v3 & 0x6000) == 0x4000 ? 1 : 0;
                }
            }
            else {
                p3 = p2;
                w4 = w2;
                v9 = (v3 & 0x6000) == 0x4000 ? 1 : 0;
            }
            Object object1 = ((s)o1).rememberedValue();
            if((((0x380000 & v3) == 0x100000 ? 1 : 0) | (z3 | z4 | z5 | z6 | z7) | ((0x1C00000 & v3) == 0x800000 ? 1 : 0) | v9 | ((0x70000 & v3) == 0x20000 ? 1 : 0)) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object1 = new l(v5, v6, v7, v8, f4, f5, p3, q2) {
                    final long $activeTickColor;
                    final long $activeTrackColor;
                    final p $drawStopIndicator;
                    final U7.q $drawTick;
                    final long $inactiveTickColor;
                    final long $inactiveTrackColor;
                    final RangeSliderState $rangeSliderState;
                    final float $thumbTrackGapSize;
                    final float $trackInsideCornerSize;

                    {
                        this.$rangeSliderState = rangeSliderState0;
                        this.$inactiveTrackColor = v;
                        this.$activeTrackColor = v1;
                        this.$inactiveTickColor = v2;
                        this.$activeTickColor = v3;
                        this.$thumbTrackGapSize = f;
                        this.$trackInsideCornerSize = f1;
                        this.$drawStopIndicator = p0;
                        this.$drawTick = q0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = this.$rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release();
                        float f1 = this.$rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release();
                        float f2 = drawScope0.toDp-u2uoSUM(this.$rangeSliderState.getTrackHeight$material3_release());
                        float f3 = drawScope0.toDp-u2uoSUM(this.$rangeSliderState.getStartThumbWidth$material3_release());
                        float f4 = drawScope0.toDp-u2uoSUM(this.$rangeSliderState.getEndThumbWidth$material3_release());
                        SliderDefaults.access$drawTrack-ngJ0SCU(SliderDefaults.INSTANCE, drawScope0, this.$rangeSliderState.getTickFractions$material3_release(), f, f1, this.$inactiveTrackColor, this.$activeTrackColor, this.$inactiveTickColor, this.$activeTickColor, f2, f3, f4, this.$thumbTrackGapSize, this.$trackInsideCornerSize, this.$drawStopIndicator, this.$drawTick, true);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            CanvasKt.Canvas(w3, ((l)object1), ((s)o1), 0);
            f2 = f4;
            z1 = z2;
            j21 = j22;
            f3 = f5;
            p1 = p3;
            w1 = w4;
            q1 = q2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            q1 = q0;
            f2 = f;
            z1 = z;
            j21 = j20;
            p1 = p0;
            f3 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(rangeSliderState0, w1, z1, j21, p1, q1, f2, f3, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final p $drawStopIndicator;
                final U7.q $drawTick;
                final boolean $enabled;
                final w $modifier;
                final RangeSliderState $rangeSliderState;
                final float $thumbTrackGapSize;
                final SliderDefaults $tmp2_rcvr;
                final float $trackInsideCornerSize;

                {
                    this.$tmp2_rcvr = sliderDefaults0;
                    this.$rangeSliderState = rangeSliderState0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = j20;
                    this.$drawStopIndicator = p0;
                    this.$drawTick = q0;
                    this.$thumbTrackGapSize = f;
                    this.$trackInsideCornerSize = f1;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp2_rcvr.Track-4EFweAY(this.$rangeSliderState, this.$modifier, this.$enabled, this.$colors, this.$drawStopIndicator, this.$drawTick, this.$thumbTrackGapSize, this.$trackInsideCornerSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.SliderDefaults.Track.10 extends Lambda implements U7.q {
            public static final androidx.compose.material3.SliderDefaults.Track.10 INSTANCE;

            static {
                androidx.compose.material3.SliderDefaults.Track.10.INSTANCE = new androidx.compose.material3.SliderDefaults.Track.10();
            }

            public androidx.compose.material3.SliderDefaults.Track.10() {
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke-wPWG1Vc(((DrawScope)object0), ((i)object1).unbox-impl(), ((b0)object2).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-wPWG1Vc(DrawScope drawScope0, long v, long v1) {
                SliderDefaults.access$drawStopIndicator-x3O1jOs(SliderDefaults.INSTANCE, drawScope0, v, SliderDefaults.INSTANCE.getTickSize-D9Ej5fM(), v1);
            }
        }

    }

    public final void Track-4EFweAY(SliderState sliderState0, w w0, boolean z, j2 j20, p p0, U7.q q0, float f, float f1, androidx.compose.runtime.o o0, int v, int v1) {
        float f3;
        p p1;
        j2 j21;
        boolean z1;
        float f2;
        U7.q q1;
        w w1;
        int v9;
        w w4;
        p p3;
        float f5;
        p p2;
        j2 j22;
        int v3;
        float f4;
        U7.q q2;
        boolean z2;
        w w2;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x2FAB503);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(sliderState0) ? 4 : 2) | v : v;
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
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(j20) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changedInstance(p0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    j22 = j20;
                }
                else {
                    j22 = this.colors(((s)o1), v2 >> 24 & 14);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    p2 = p0;
                }
                else {
                    int v4 = ((v2 & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o1).changed(j22)) && (v2 & 0xC00) != 0x800 ? 0 : 1;
                    Object object0 = ((s)o1).rememberedValue();
                    if((((v2 & 0x380) == 0x100 ? 1 : 0) | v4) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = new p(z2) {
                            final j2 $colors;
                            final boolean $enabled;

                            {
                                this.$colors = j20;
                                this.$enabled = z;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke-Uv8p0NA(((DrawScope)object0), ((i)object1).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-Uv8p0NA(DrawScope drawScope0, long v) {
                                long v1 = this.$colors.trackColor-WaAFU9c$material3_release(this.$enabled, true);
                                SliderDefaults.access$drawStopIndicator-x3O1jOs(SliderDefaults.INSTANCE, drawScope0, v, SliderDefaults.INSTANCE.getTrackStopIndicatorSize-D9Ej5fM(), v1);
                            }
                        };
                        ((s)o1).updateRememberedValue(object0);
                    }
                    p2 = (p)object0;
                    v2 &= 0xFFFF1FFF;
                }
                q2 = (v1 & 0x20) == 0 ? q0 : androidx.compose.material3.SliderDefaults.Track.5.INSTANCE;
                f4 = (v1 & 0x40) == 0 ? f : SliderKt.access$getThumbTrackGapSize$p();
                if((v1 & 0x80) == 0) {
                    v3 = v2;
                    f5 = f1;
                }
                else {
                    v3 = v2;
                    f5 = SliderKt.access$getTrackInsideCornerSize$p();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                w2 = w0;
                z2 = z;
                q2 = q0;
                f4 = f;
                v3 = v2;
                j22 = j20;
                p2 = p0;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            long v5 = j22.trackColor-WaAFU9c$material3_release(z2, false);
            long v6 = j22.trackColor-WaAFU9c$material3_release(z2, true);
            long v7 = j22.tickColor-WaAFU9c$material3_release(z2, false);
            long v8 = j22.tickColor-WaAFU9c$material3_release(z2, true);
            w w3 = androidx.compose.ui.draw.n.rotate(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), SliderKt.getTrackHeight()), (((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection()) == LayoutDirection.Rtl ? 180.0f : 0.0f));
            boolean z3 = ((s)o1).changedInstance(sliderState0);
            boolean z4 = ((s)o1).changed(v5);
            boolean z5 = ((s)o1).changed(v6);
            boolean z6 = ((s)o1).changed(v7);
            boolean z7 = ((s)o1).changed(v8);
            if((0xE000 & v3 ^ 0x6000) > 0x4000) {
                p3 = p2;
                if(((s)o1).changed(p3)) {
                    w4 = w2;
                    v9 = 1;
                }
                else {
                    w4 = w2;
                    v9 = (v3 & 0x6000) == 0x4000 ? 1 : 0;
                }
            }
            else {
                p3 = p2;
                w4 = w2;
                v9 = (v3 & 0x6000) == 0x4000 ? 1 : 0;
            }
            Object object1 = ((s)o1).rememberedValue();
            if((((0x380000 & v3) == 0x100000 ? 1 : 0) | (z3 | z4 | z5 | z6 | z7) | ((0x1C00000 & v3) == 0x800000 ? 1 : 0) | v9 | ((0x70000 & v3) == 0x20000 ? 1 : 0)) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object1 = new l(v5, v6, v7, v8, f4, f5, p3, q2) {
                    final long $activeTickColor;
                    final long $activeTrackColor;
                    final p $drawStopIndicator;
                    final U7.q $drawTick;
                    final long $inactiveTickColor;
                    final long $inactiveTrackColor;
                    final SliderState $sliderState;
                    final float $thumbTrackGapSize;
                    final float $trackInsideCornerSize;

                    {
                        this.$sliderState = sliderState0;
                        this.$inactiveTrackColor = v;
                        this.$activeTrackColor = v1;
                        this.$inactiveTickColor = v2;
                        this.$activeTickColor = v3;
                        this.$thumbTrackGapSize = f;
                        this.$trackInsideCornerSize = f1;
                        this.$drawStopIndicator = p0;
                        this.$drawTick = q0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = this.$sliderState.getCoercedValueAsFraction$material3_release();
                        float f1 = drawScope0.toDp-u2uoSUM(this.$sliderState.getTrackHeight$material3_release());
                        float f2 = drawScope0.toDp-u2uoSUM(0);
                        float f3 = drawScope0.toDp-u2uoSUM(this.$sliderState.getThumbWidth$material3_release());
                        SliderDefaults.access$drawTrack-ngJ0SCU(SliderDefaults.INSTANCE, drawScope0, this.$sliderState.getTickFractions$material3_release(), 0.0f, f, this.$inactiveTrackColor, this.$activeTrackColor, this.$inactiveTickColor, this.$activeTickColor, f1, f2, f3, this.$thumbTrackGapSize, this.$trackInsideCornerSize, this.$drawStopIndicator, this.$drawTick, false);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            CanvasKt.Canvas(w3, ((l)object1), ((s)o1), 0);
            f2 = f4;
            z1 = z2;
            j21 = j22;
            f3 = f5;
            p1 = p3;
            w1 = w4;
            q1 = q2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            q1 = q0;
            f2 = f;
            z1 = z;
            j21 = j20;
            p1 = p0;
            f3 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(sliderState0, w1, z1, j21, p1, q1, f2, f3, v, v1) {
                final int $$changed;
                final int $$default;
                final j2 $colors;
                final p $drawStopIndicator;
                final U7.q $drawTick;
                final boolean $enabled;
                final w $modifier;
                final SliderState $sliderState;
                final float $thumbTrackGapSize;
                final SliderDefaults $tmp2_rcvr;
                final float $trackInsideCornerSize;

                {
                    this.$tmp2_rcvr = sliderDefaults0;
                    this.$sliderState = sliderState0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = j20;
                    this.$drawStopIndicator = p0;
                    this.$drawTick = q0;
                    this.$thumbTrackGapSize = f;
                    this.$trackInsideCornerSize = f1;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    this.$tmp2_rcvr.Track-4EFweAY(this.$sliderState, this.$modifier, this.$enabled, this.$colors, this.$drawStopIndicator, this.$drawTick, this.$thumbTrackGapSize, this.$trackInsideCornerSize, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.SliderDefaults.Track.5 extends Lambda implements U7.q {
            public static final androidx.compose.material3.SliderDefaults.Track.5 INSTANCE;

            static {
                androidx.compose.material3.SliderDefaults.Track.5.INSTANCE = new androidx.compose.material3.SliderDefaults.Track.5();
            }

            public androidx.compose.material3.SliderDefaults.Track.5() {
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke-wPWG1Vc(((DrawScope)object0), ((i)object1).unbox-impl(), ((b0)object2).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-wPWG1Vc(DrawScope drawScope0, long v, long v1) {
                SliderDefaults.access$drawStopIndicator-x3O1jOs(SliderDefaults.INSTANCE, drawScope0, v, SliderDefaults.INSTANCE.getTickSize-D9Ej5fM(), v1);
            }
        }

    }

    public static void a(DrawScope drawScope0, long v, long v1, long v2, float f, float f1) {
        long v3 = c.CornerRadius(f, f);
        long v4 = c.CornerRadius(f1, f1);
        O.o o0 = O.p.RoundRect-ZAM2FJo(m.Rect-tz77jQw(j.Offset(i.getX-impl(v), 0.0f), O.s.Size(O.r.getWidth-impl(v1), O.r.getHeight-impl(v1))), v3, v4, v4, v3);
        U0.addRoundRect$default(SliderDefaults.c, o0, null, 2, null);
        DrawScope.drawPath-LG529CI$default(drawScope0, SliderDefaults.c, v2, 0.0f, null, null, 0, 60, null);
        ((androidx.compose.ui.graphics.r)SliderDefaults.c).rewind();
    }

    public static final void access$drawStopIndicator-x3O1jOs(SliderDefaults sliderDefaults0, DrawScope drawScope0, long v, float f, long v1) {
        sliderDefaults0.getClass();
        DrawScope.drawCircle-VaOC9Bg$default(drawScope0, v1, drawScope0.toPx-0680j_4(f) / 2.0f, v, 0.0f, null, null, 0, 120, null);
    }

    public static final void access$drawTrack-ngJ0SCU(SliderDefaults sliderDefaults0, DrawScope drawScope0, float[] arr_f, float f, float f1, long v, long v1, long v2, long v3, float f2, float f3, float f4, float f5, float f6, p p0, U7.q q0, boolean z) {
        float f13;
        float f12;
        sliderDefaults0.getClass();
        long v4 = j.Offset(0.0f, i.getY-impl(drawScope0.getCenter-F1C5BW0()));
        long v5 = j.Offset(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc()), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
        float f7 = drawScope0.toPx-0680j_4(f2);
        long v6 = j.Offset((i.getX-impl(v5) - i.getX-impl(v4)) * f1 + i.getX-impl(v4), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
        long v7 = j.Offset((i.getX-impl(v5) - i.getX-impl(v4)) * f + i.getX-impl(v4), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
        float f8 = drawScope0.toPx-0680j_4(f6);
        if(g0.j.compareTo-0680j_4(f5, 0.0f) > 0) {
            float f9 = drawScope0.toPx-0680j_4(f3);
            float f10 = drawScope0.toPx-0680j_4(f5);
            float f11 = drawScope0.toPx-0680j_4(f4);
            f12 = drawScope0.toPx-0680j_4(f5) + f11 / 2.0f;
            f13 = f10 + f9 / 2.0f;
        }
        else {
            f12 = 0.0f;
            f13 = 0.0f;
        }
        if(z && i.getX-impl(v7) > i.getX-impl(v4) + f13 + f7 / 2.0f) {
            float f14 = i.getX-impl(v4);
            SliderDefaults.a(drawScope0, i.Companion.getZero-F1C5BW0(), O.s.Size(i.getX-impl(v7) - f13 - f14, f7), v, f7 / 2.0f, f8);
            if(p0 != null) {
                p0.invoke(drawScope0, i.box-impl(j.Offset(f14 + f7 / 2.0f, i.getY-impl(drawScope0.getCenter-F1C5BW0()))));
            }
        }
        if(i.getX-impl(v6) < i.getX-impl(v5) - f12 - f7 / 2.0f) {
            float f15 = i.getX-impl(v6) + f12;
            float f16 = i.getX-impl(v5);
            SliderDefaults.a(drawScope0, j.Offset(f15, 0.0f), O.s.Size(f16 - f15, f7), v, f8, f7 / 2.0f);
            if(p0 != null) {
                p0.invoke(drawScope0, i.box-impl(j.Offset(f16 - f7 / 2.0f, i.getY-impl(drawScope0.getCenter-F1C5BW0()))));
            }
        }
        float f17 = z ? i.getX-impl(v7) + f13 : 0.0f;
        float f18 = z ? f8 : f7 / 2.0f;
        float f19 = i.getX-impl(v6) - f12 - f17;
        if(f19 > f18) {
            SliderDefaults.a(drawScope0, j.Offset(f17, 0.0f), O.s.Size(f19, f7), v1, f18, f8);
        }
        long v8 = j.Offset(i.getX-impl(v4) + f7 / 2.0f, i.getY-impl(v4));
        long v9 = j.Offset(i.getX-impl(v5) - f7 / 2.0f, i.getY-impl(v5));
        Z7.h h0 = A.rangeTo(i.getX-impl(v7) - f13, i.getX-impl(v7) + f13);
        Z7.h h1 = A.rangeTo(i.getX-impl(v6) - f12, i.getX-impl(v6) + f12);
        int v10 = 0;
        for(int v11 = 0; v10 < arr_f.length; ++v11) {
            float f20 = arr_f[v10];
            boolean z1 = true;
            if(p0 == null || (!z || v11 != 0) && v11 != arr_f.length - 1) {
                if(f20 <= f1 && f20 >= f) {
                    z1 = false;
                }
                long v12 = j.Offset(i.getX-impl(j.lerp-Wko1d7g(v8, v9, f20)), i.getY-impl(drawScope0.getCenter-F1C5BW0()));
                if((!z || !h0.contains(i.getX-impl(v12))) && !h1.contains(i.getX-impl(v12))) {
                    q0.invoke(drawScope0, i.box-impl(v12), b0.box-impl((z1 ? v2 : v3)));
                }
            }
            ++v10;
        }
    }

    public final j2 colors(androidx.compose.runtime.o o0, int v) {
        return this.getDefaultSliderColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final j2 colors-q0g_0yA(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, androidx.compose.runtime.o o0, int v10, int v11, int v12) {
        long v13 = (v12 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v14 = (v12 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v15 = (v12 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v16 = (v12 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v17 = (v12 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        long v18 = (v12 & 0x20) == 0 ? v5 : b0.Companion.getUnspecified-0d7_KjU();
        long v19 = (v12 & 0x40) == 0 ? v6 : b0.Companion.getUnspecified-0d7_KjU();
        long v20 = (v12 & 0x80) == 0 ? v7 : b0.Companion.getUnspecified-0d7_KjU();
        long v21 = (v12 & 0x100) == 0 ? v8 : b0.Companion.getUnspecified-0d7_KjU();
        if((v12 & 0x200) != 0) {
            long v22 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultSliderColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy--K518z4(v13, v14, v15, v16, v17, v18, v19, v20, v21, v22);
        }
        return this.getDefaultSliderColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy--K518z4(v13, v14, v15, v16, v17, v18, v19, v20, v21, v9);
    }

    public final j2 getDefaultSliderColors$material3_release(G g0) {
        j2 j20 = g0.getDefaultSliderColorsCached$material3_release();
        if(j20 == null) {
            j20 = new j2(I.fromToken(g0, a0.INSTANCE.getHandleColor()), I.fromToken(g0, a0.INSTANCE.getActiveTrackColor()), I.fromToken(g0, a0.INSTANCE.getInactiveTrackColor()), I.fromToken(g0, a0.INSTANCE.getInactiveTrackColor()), I.fromToken(g0, a0.INSTANCE.getActiveTrackColor()), e0.compositeOver--OWjLjI(b0.copy-wmQWz5c$default(I.fromToken(g0, a0.INSTANCE.getDisabledHandleColor()), a0.INSTANCE.getDisabledHandleOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU()), b0.copy-wmQWz5c$default(I.fromToken(g0, a0.INSTANCE.getDisabledActiveTrackColor()), a0.INSTANCE.getDisabledActiveTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a0.INSTANCE.getDisabledInactiveTrackColor()), a0.INSTANCE.getDisabledInactiveTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a0.INSTANCE.getDisabledInactiveTrackColor()), a0.INSTANCE.getDisabledInactiveTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, a0.INSTANCE.getDisabledActiveTrackColor()), a0.INSTANCE.getDisabledActiveTrackOpacity(), 0.0f, 0.0f, 0.0f, 14, null), null);
            g0.setDefaultSliderColorsCached$material3_release(j20);
        }
        return j20;
    }

    public final float getTickSize-D9Ej5fM() {
        return SliderDefaults.b;
    }

    public final float getTrackStopIndicatorSize-D9Ej5fM() {
        return SliderDefaults.a;
    }
}

