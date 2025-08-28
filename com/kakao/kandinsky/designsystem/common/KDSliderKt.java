package com.kakao.kandinsky.designsystem.common;

import O.j;
import R.a;
import R.c;
import U7.l;
import U7.p;
import U7.q;
import Z7.h;
import android.util.Range;
import android.view.MotionEvent;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.D;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.theme.ColorKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import com.kakao.kandinsky.utils.NumberExtensionKt;
import g0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\r\u001A\u000F\u0010\u0001\u001A\u00020\u0000H\u0003\u00A2\u0006\u0004\b\u0001\u0010\u0002\u001A\u0091\u0001\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0002\u0010\u000B\u001A\u00020\u00072\u001A\b\u0002\u0010\u000E\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00000\f2\b\b\u0002\u0010\u000F\u001A\u00020\u00052\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0013\u001A\u00020\u00122\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0007\u00A2\u0006\u0004\b\u0016\u0010\u0017\u001A/\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0014\b\u0002\u0010\u0019\u001A\u000E\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00000\tH\u0007\u00A2\u0006\u0004\b\u001A\u0010\u001B\u001Am\u0010$\u001A\u00020\u00002\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u00052\u0006\u0010!\u001A\u00020\u00072\f\u0010#\u001A\b\u0012\u0004\u0012\u00020\u00070\"2\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00070\u00142\u0018\u0010\u000E\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00000\fH\u0003\u00A2\u0006\u0004\b$\u0010%\u001A?\u0010)\u001A\u00020\u0000*\u00020&2\u0006\u0010\b\u001A\u00020\u00072\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00070\"2\f\u0010(\u001A\b\u0012\u0004\u0012\u00020\u00120\'2\u0006\u0010\u001F\u001A\u00020\u001EH\u0002\u00A2\u0006\u0004\b)\u0010*\u001A#\u0010+\u001A\u00020\u0000*\u00020&2\u0006\u0010 \u001A\u00020\u00052\u0006\u0010\u001F\u001A\u00020\u001EH\u0002\u00A2\u0006\u0004\b+\u0010,\u001A+\u0010.\u001A\u00020\u0000*\u00020\u00182\u0006\u0010-\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u0003\u00A2\u0006\u0004\b.\u0010/\u00A8\u00064\u00B2\u0006\u000E\u00100\u001A\u00020\u00078\n@\nX\u008A\u008E\u0002\u00B2\u0006\f\u00101\u001A\u00020\u00078\nX\u008A\u0084\u0002\u00B2\u0006\u001A\u0010#\u001A\u0010\u0012\f\u0012\n 2*\u0004\u0018\u00010\u00070\u00070\"8\nX\u008A\u0084\u0002\u00B2\u0006\u000E\u0010!\u001A\u00020\u00078\n@\nX\u008A\u008E\u0002\u00B2\u0006\u000E\u00103\u001A\u00020\u00078\n@\nX\u008A\u008E\u0002"}, d2 = {"Lkotlin/L;", "PreviewSlider", "(Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "modifier", "", "enabled", "", "value", "Lkotlin/Function1;", "onValueChange", "defaultValue", "Lkotlin/Function2;", "Lkotlinx/coroutines/V;", "onDragStopped", "showNumber", "", "numberFormat", "", "roundAtDecimalPoint", "LZ7/h;", "valueRange", "KDSlider", "(Landroidx/compose/ui/w;ZFLU7/l;FLU7/p;ZLjava/lang/String;ILZ7/h;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/foundation/layout/C;", "content", "SliderBoundBox", "(Landroidx/compose/ui/w;LU7/q;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/foundation/gestures/D;", "draggableState", "Lcom/kakao/kandinsky/designsystem/common/TickSliderOptions;", "sliderOptions", "isChanged", "sliderOffset", "Landroid/util/Range;", "sliderRange", "Slider", "(Landroidx/compose/foundation/gestures/D;ZLcom/kakao/kandinsky/designsystem/common/TickSliderOptions;ZFLandroid/util/Range;LZ7/h;LU7/p;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "ticks", "drawSlider", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FLandroid/util/Range;Ljava/util/List;Lcom/kakao/kandinsky/designsystem/common/TickSliderOptions;)V", "drawCenterTick", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;ZLcom/kakao/kandinsky/designsystem/common/TickSliderOptions;)V", "clampedValue", "SliderNumber", "(Landroidx/compose/foundation/layout/C;FLjava/lang/String;ILandroidx/compose/runtime/o;I)V", "tickOffset", "termPerStep", "kotlin.jvm.PlatformType", "tickValue", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KDSliderKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[Orientation.values().length];
            try {
                arr_v[Orientation.Portrait.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Orientation.Landscape.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final void KDSlider(w w0, boolean z, float f, l l0, float f1, p p0, boolean z1, String s, int v, h h0, o o0, int v1, int v2) {
        int v4;
        String s1;
        boolean z3;
        p p1;
        float f2;
        boolean z2;
        w w1;
        w w3;
        int v3;
        A.checkNotNullParameter(l0, "onValueChange");
        A.checkNotNullParameter(h0, "valueRange");
        o o1 = ((s)o0).startRestartGroup(0xDAF9BFDD);
        if((v2 & 1) == 0) {
            v3 = (v1 & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x70) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x380) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0x1C00) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((0xE000 & v1) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v1 & 0x70000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x380000) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0x1C00000) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0xE000000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v1 & 0x70000000) == 0) {
            v3 |= (((s)o1).changed(h0) ? 0x20000000 : 0x10000000);
        }
        if((0x5B6DB6DB & v3) != 306783378 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            boolean z4 = (v2 & 2) == 0 ? z : true;
            float f3 = (v2 & 16) == 0 ? f1 : 0.0f;
            p p2 = (v2 & 0x20) == 0 ? p0 : com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.1.INSTANCE;
            boolean z5 = (v2 & 0x40) == 0 ? z1 : true;
            String s2 = (v2 & 0x80) == 0 ? s : "%s°";
            int v5 = (v2 & 0x100) == 0 ? v : 0;
            if(z4) {
                s s3 = (s)o1;
                s3.startReplaceGroup(0xA5CDA0B8);
                s3.startReplaceGroup(0xA5CDA0C8);
                Object object0 = s3.rememberedValue();
                n n0 = o.Companion;
                if(object0 == n0.getEmpty()) {
                    object0 = new TickSliderOptions(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, 0L, 0L, 0L, 0.0f, 0.0f, 0L, 0L, 0x1FFFF, null);
                    s3.updateRememberedValue(object0);
                }
                s3.endReplaceGroup();
                e e0 = (e)s3.consume(CompositionLocalsKt.getLocalDensity());
                s3.startReplaceGroup(0xA5CDA130);
                Object object1 = s3.rememberedValue();
                if(object1 == n0.getEmpty()) {
                    object1 = U0.mutableFloatStateOf(e0.toPx-0680j_4(((TickSliderOptions)object0).getTermPerTick-D9Ej5fM()) / ((float)((TickSliderOptions)object0).getDegreePerTick()));
                    s3.updateRememberedValue(object1);
                }
                s3.endReplaceGroup();
                s3.startReplaceGroup(-1513250170);
                Object object2 = s3.rememberedValue();
                if((v3 & 0x70000000) == 0x20000000 || object2 == n0.getEmpty()) {
                    object2 = S1.mutableStateOf$default(new Range(((float)(((Number)h0.getStart()).floatValue() * KDSliderKt.KDSlider$lambda$6(((z0)object1)))), ((float)(((Number)h0.getEndInclusive()).floatValue() * KDSliderKt.KDSlider$lambda$6(((z0)object1))))), null, 2, null);
                    s3.updateRememberedValue(object2);
                }
                s3.endReplaceGroup();
                s3.startReplaceGroup(0xA5CDA385);
                Object object3 = s3.rememberedValue();
                if(object3 == n0.getEmpty()) {
                    object3 = U0.mutableFloatStateOf(0.0f);
                    s3.updateRememberedValue(object3);
                }
                s3.endReplaceGroup();
                Float float0 = f;
                s3.startReplaceGroup(0xA5CDA3CF);
                Object object4 = s3.rememberedValue();
                if((((v3 & 0xE000000) == 0x4000000 ? 1 : 0) | ((v3 & 0x380) == 0x100 ? 1 : 0)) != 0 || object4 == n0.getEmpty()) {
                    object4 = new p(f, v5, ((z0)object3), ((z0)object1), null) {
                        final int $roundAtDecimalPoint;
                        final z0 $sliderOffset$delegate;
                        final z0 $termPerStep$delegate;
                        final float $value;
                        int label;

                        {
                            this.$value = f;
                            this.$roundAtDecimalPoint = v;
                            this.$sliderOffset$delegate = z00;
                            this.$termPerStep$delegate = z01;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.2.1(this.$value, this.$roundAtDecimalPoint, this.$sliderOffset$delegate, this.$termPerStep$delegate, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            if(KDSliderKt.access$KDSlider$offsetToValue(KDSliderKt.access$KDSlider$lambda$10(this.$sliderOffset$delegate), this.$roundAtDecimalPoint, this.$termPerStep$delegate) != NumberExtensionKt.round(this.$value, this.$roundAtDecimalPoint)) {
                                float f = KDSliderKt.access$KDSlider$valueToOffset(this.$value, this.$termPerStep$delegate);
                                KDSliderKt.access$KDSlider$lambda$11(this.$sliderOffset$delegate, f);
                            }
                            return L.INSTANCE;
                        }
                    };
                    s3.updateRememberedValue(object4);
                }
                s3.endReplaceGroup();
                EffectsKt.LaunchedEffect(float0, ((p)object4), s3, v3 >> 6 & 14 | 0x40);
                s3.startReplaceGroup(0xA5CDA4B4);
                Object object5 = s3.rememberedValue();
                if(object5 == n0.getEmpty()) {
                    object5 = U0.mutableFloatStateOf(0.0f);
                    s3.updateRememberedValue(object5);
                }
                s3.endReplaceGroup();
                D d0 = DraggableKt.rememberDraggableState(new l(((TickSliderOptions)object0), ((a)s3.consume(CompositionLocalsKt.getLocalHapticFeedback())), f, l0, ((D0)object2), ((z0)object3), v5, ((z0)object1), ((z0)object5)) {
                    final a $hapticFeedback;
                    final l $onValueChange;
                    final int $roundAtDecimalPoint;
                    final z0 $sliderOffset$delegate;
                    final TickSliderOptions $sliderOptions;
                    final D0 $sliderRange$delegate;
                    final z0 $termPerStep$delegate;
                    final z0 $tickValue$delegate;
                    final float $value;

                    {
                        this.$sliderOptions = tickSliderOptions0;
                        this.$hapticFeedback = a0;
                        this.$value = f;
                        this.$onValueChange = l0;
                        this.$sliderRange$delegate = d00;
                        this.$sliderOffset$delegate = z00;
                        this.$roundAtDecimalPoint = v;
                        this.$termPerStep$delegate = z01;
                        this.$tickValue$delegate = z02;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f) {
                        Comparable comparable0 = KDSliderKt.access$KDSlider$lambda$8(this.$sliderRange$delegate).clamp(((float)(KDSliderKt.access$KDSlider$lambda$10(this.$sliderOffset$delegate) + f)));
                        A.checkNotNullExpressionValue(comparable0, "clamp(...)");
                        KDSliderKt.access$KDSlider$lambda$11(this.$sliderOffset$delegate, ((Number)comparable0).floatValue());
                        float f1 = KDSliderKt.access$KDSlider$offsetToValue(KDSliderKt.access$KDSlider$lambda$10(this.$sliderOffset$delegate), this.$roundAtDecimalPoint, this.$termPerStep$delegate);
                        if(f1 % ((float)this.$sliderOptions.getDegreePerTick()) == 0.0f && KDSliderKt.access$KDSlider$lambda$14(this.$tickValue$delegate) != f1) {
                            int v = c.Companion.getTextHandleMove-5zf0vsI();
                            ((R.d)this.$hapticFeedback).performHapticFeedback-CdsT49E(v);
                            KDSliderKt.access$KDSlider$lambda$15(this.$tickValue$delegate, f1);
                        }
                        if(this.$value != f1) {
                            this.$onValueChange.invoke(f1);
                        }
                    }
                }, s3, 0);
                w w4 = SizeKt.wrapContentSize$default(w.Companion, null, false, 3, null);
                androidx.compose.ui.d d1 = g.Companion;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d1.getTopStart(), false);
                int v6 = k.getCurrentCompositeKeyHash(s3, 0);
                F f4 = s3.getCurrentCompositionLocalMap();
                w w5 = androidx.compose.ui.n.materializeModifier(s3, w4);
                f f5 = androidx.compose.ui.node.g.Companion;
                U7.a a0 = f5.getConstructor();
                if(s3.getApplier() == null) {
                    k.invalidApplier();
                }
                s3.startReusableNode();
                if(s3.getInserting()) {
                    s3.createNode(a0);
                }
                else {
                    s3.useNode();
                }
                p p3 = z.e(f5, s3, n00, s3, f4);
                if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v6)) {
                    z.w(v6, s3, v6, p3);
                }
                Updater.set-impl(s3, w5, f5.getSetModifier());
                BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
                w3 = w2;
                KDSliderKt.SliderBoundBox(PointerInteropFilter_androidKt.pointerInteropFilter$default(boxScopeInstance0.align(w3, d1.getCenter()), null, com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.3.1.INSTANCE, 1, null), b.rememberComposableLambda(0x4A19E99A, true, new q(f3, f, d0, true, ((TickSliderOptions)object0), h0, p2, ((z0)object1), ((D0)object2)) {
                    final float $defaultValue;
                    final D $draggableState;
                    final boolean $enabled;
                    final p $onDragStopped;
                    final TickSliderOptions $sliderOptions;
                    final D0 $sliderRange$delegate;
                    final z0 $termPerStep$delegate;
                    final float $value;
                    final h $valueRange;

                    {
                        this.$defaultValue = f;
                        this.$value = f1;
                        this.$draggableState = d0;
                        this.$enabled = z;
                        this.$sliderOptions = tickSliderOptions0;
                        this.$valueRange = h0;
                        this.$onDragStopped = p0;
                        this.$termPerStep$delegate = z00;
                        this.$sliderRange$delegate = d00;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(C c0, o o0, int v) {
                        A.checkNotNullParameter(c0, "$this$SliderBoundBox");
                        if((v & 81) == 16 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        ((s)o0).startMovableGroup(1026816200, ((s)o0).consume(OrientationKt.getLocalOrientation()));
                        float f = KDSliderKt.access$KDSlider$valueToOffset(this.$value, this.$termPerStep$delegate);
                        Range range0 = KDSliderKt.access$KDSlider$lambda$8(this.$sliderRange$delegate);
                        KDSliderKt.access$Slider(this.$draggableState, this.$enabled, this.$sliderOptions, ((boolean)((Float.compare(this.$defaultValue, this.$value) == 0 ? 1 : 0) ^ 1)), f, range0, this.$valueRange, this.$onDragStopped, ((s)o0), 0x40188);
                        ((s)o0).endMovableGroup();
                    }
                }, s3, 54), s3, 0x30, 0);
                s3.startReplaceGroup(-1513248205);
                if(z5) {
                    Comparable comparable0 = androidx.core.util.p.toRange(h0).clamp(f);
                    A.checkNotNullExpressionValue(comparable0, "clamp(...)");
                    KDSliderKt.SliderNumber(boxScopeInstance0, ((Number)comparable0).floatValue(), s2, v5, s3, v3 >> 15 & 0x380 | 6 | v3 >> 15 & 0x1C00);
                }
                s3.endReplaceGroup();
                s3.endNode();
                s3.endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(0xA5CDA08E);
                KDSliderKt.SliderBoundBox(null, null, ((s)o1), 0, 3);
                ((s)o1).endReplaceGroup();
                w3 = w2;
            }
            w1 = w3;
            z2 = z4;
            f2 = f3;
            p1 = p2;
            z3 = z5;
            s1 = s2;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            f2 = f1;
            p1 = p0;
            z3 = z1;
            s1 = s;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, z2, f, l0, f2, p1, z3, s1, v4, h0, v1, v2) {
                final int $$changed;
                final int $$default;
                final float $defaultValue;
                final boolean $enabled;
                final w $modifier;
                final String $numberFormat;
                final p $onDragStopped;
                final l $onValueChange;
                final int $roundAtDecimalPoint;
                final boolean $showNumber;
                final float $value;
                final h $valueRange;

                {
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$value = f;
                    this.$onValueChange = l0;
                    this.$defaultValue = f1;
                    this.$onDragStopped = p0;
                    this.$showNumber = z1;
                    this.$numberFormat = s;
                    this.$roundAtDecimalPoint = v;
                    this.$valueRange = h0;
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
                    KDSliderKt.KDSlider(this.$modifier, this.$enabled, this.$value, this.$onValueChange, this.$defaultValue, this.$onDragStopped, this.$showNumber, this.$numberFormat, this.$roundAtDecimalPoint, this.$valueRange, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.1 extends Lambda implements p {
            public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.1();
            }

            public com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((V)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(V v0, float f) {
                A.checkNotNullParameter(v0, "$this$null");
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/MotionEvent;", "invoke", "(Landroid/view/MotionEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.3.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.3.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.3.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.3.1();
            }

            public com.kakao.kandinsky.designsystem.common.KDSliderKt.KDSlider.3.1() {
                super(1);
            }

            public final Boolean invoke(MotionEvent motionEvent0) {
                A.checkNotNullParameter(motionEvent0, "it");
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((MotionEvent)object0));
            }
        }

    }

    private static final float KDSlider$lambda$10(z0 z00) {
        return z00.getFloatValue();
    }

    private static final void KDSlider$lambda$11(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    private static final float KDSlider$lambda$14(z0 z00) {
        return z00.getFloatValue();
    }

    private static final void KDSlider$lambda$15(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    private static final float KDSlider$lambda$6(z0 z00) {
        return z00.getFloatValue();
    }

    private static final Range KDSlider$lambda$8(D0 d00) {
        return (Range)d00.getValue();
    }

    private static final float KDSlider$offsetToValue(float f, int v, z0 z00) {
        return NumberExtensionKt.round(f / KDSliderKt.KDSlider$lambda$6(z00), v);
    }

    private static final float KDSlider$valueToOffset(float f, z0 z00) {
        return f * KDSliderKt.KDSlider$lambda$6(z00);
    }

    private static final void PreviewSlider(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xCD01BD95);
        if(v != 0 || !((s)o1).getSkipping()) {
            ((s)o1).startReplaceGroup(0xA0D9E42);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = S1.mutableStateOf$default(100.0f, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            ThemeKt.KandinskyTheme(b.rememberComposableLambda(0x748FA6EF, true, new p(((D0)object0)) {
                final D0 $tickOffset$delegate;

                {
                    this.$tickOffset$delegate = d00;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 11) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w0 = BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(w.Companion, 300.0f, 300.0f), ColorKt.getGray970(), null, 2, null);
                    D0 d00 = this.$tickOffset$delegate;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    CompositionLocalKt.CompositionLocalProvider(OrientationKt.getLocalOrientation().provides(Orientation.Landscape), b.rememberComposableLambda(0x991A6569, true, new p() {
                        final D0 $tickOffset$delegate;

                        {
                            this.$tickOffset$delegate = d00;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 11) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            float f = KDSliderKt.access$PreviewSlider$lambda$1(this.$tickOffset$delegate);
                            ((s)o0).startReplaceGroup(0xED586E39);
                            D0 d00 = this.$tickOffset$delegate;
                            Object object0 = ((s)o0).rememberedValue();
                            if(object0 == o.Companion.getEmpty()) {
                                object0 = new l() {
                                    final D0 $tickOffset$delegate;

                                    {
                                        this.$tickOffset$delegate = d00;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((Number)object0).floatValue());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(float f) {
                                        KDSliderKt.access$PreviewSlider$lambda$2(this.$tickOffset$delegate, f);
                                    }
                                };
                                ((s)o0).updateRememberedValue(object0);
                            }
                            ((s)o0).endReplaceGroup();
                            KDSliderKt.KDSlider(null, false, f, ((l)object0), 0.0f, null, true, null, 0, Z7.A.rangeTo(0.0f, 100.0f), ((s)o0), 0x6180C00, 0xB3);
                        }
                    }, ((s)o0), 54), ((s)o0), a1.$stable | 0x30);
                    CompositionLocalKt.CompositionLocalProvider(OrientationKt.getLocalOrientation().provides(Orientation.Portrait), b.rememberComposableLambda(349743250, true, new p() {
                        final D0 $tickOffset$delegate;

                        {
                            this.$tickOffset$delegate = d00;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 11) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            float f = KDSliderKt.access$PreviewSlider$lambda$1(this.$tickOffset$delegate);
                            ((s)o0).startReplaceGroup(0xED586FD8);
                            D0 d00 = this.$tickOffset$delegate;
                            Object object0 = ((s)o0).rememberedValue();
                            if(object0 == o.Companion.getEmpty()) {
                                object0 = new l() {
                                    final D0 $tickOffset$delegate;

                                    {
                                        this.$tickOffset$delegate = d00;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((Number)object0).floatValue());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(float f) {
                                        KDSliderKt.access$PreviewSlider$lambda$2(this.$tickOffset$delegate, f);
                                    }
                                };
                                ((s)o0).updateRememberedValue(object0);
                            }
                            ((s)o0).endReplaceGroup();
                            KDSliderKt.KDSlider(null, false, f, ((l)object0), 0.0f, null, true, null, 0, Z7.A.rangeTo(0.0f, 100.0f), ((s)o0), 0x6180C00, 0xB3);
                        }
                    }, ((s)o0), 54), ((s)o0), a1.$stable | 0x30);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;

                {
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    KDSliderKt.access$PreviewSlider(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final float PreviewSlider$lambda$1(D0 d00) {
        return ((Number)d00.getValue()).floatValue();
    }

    private static final void PreviewSlider$lambda$2(D0 d00, float f) {
        d00.setValue(f);
    }

    private static final void Slider(D d0, boolean z, TickSliderOptions tickSliderOptions0, boolean z1, float f, Range range0, h h0, p p0, o o0, int v) {
        androidx.compose.foundation.gestures.Orientation orientation0;
        o o1 = ((s)o0).startRestartGroup(1172130711);
        Object object0 = ((s)o1).consume(OrientationKt.getLocalOrientation());
        w w0 = OrientationKt.byOrientation(w.Companion, com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.1.INSTANCE, com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.2.INSTANCE);
        switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)object0).ordinal()]) {
            case 1: {
                orientation0 = androidx.compose.foundation.gestures.Orientation.Horizontal;
                break;
            }
            case 2: {
                orientation0 = androidx.compose.foundation.gestures.Orientation.Vertical;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        ((s)o1).startReplaceGroup(0x74F24BD0);
        boolean z2 = (0x1C00000 & v ^ 0xC00000) > 0x800000 && ((s)o1).changed(p0) || (v & 0xC00000) == 0x800000;
        Object object1 = ((s)o1).rememberedValue();
        if(z2 || object1 == o.Companion.getEmpty()) {
            object1 = new q(p0) {
                {
                    super(3, object0, kotlin.jvm.internal.z.class, "suspendConversion1", "Slider$suspendConversion1(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CoroutineScope;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((V)object0), ((Number)object1).floatValue(), ((d)object2));
                }

                public final Object invoke(V v0, float f, d d0) {
                    return KDSliderKt.access$Slider$suspendConversion1(((p)this.receiver), v0, f, d0);
                }
            };
            ((s)o1).updateRememberedValue(object1);
        }
        ((s)o1).endReplaceGroup();
        CanvasKt.Canvas(DraggableKt.draggable$default(w0, d0, orientation0, z, null, false, null, ((q)object1), ((Orientation)object0) == Orientation.Portrait, 56, null), new l(((Orientation)object0), h0, f, range0, tickSliderOptions0, z1) {
            final boolean $isChanged;
            final Orientation $orientation;
            final float $sliderOffset;
            final TickSliderOptions $sliderOptions;
            final Range $sliderRange;
            final h $valueRange;

            {
                this.$orientation = orientation0;
                this.$valueRange = h0;
                this.$sliderOffset = f;
                this.$sliderRange = range0;
                this.$sliderOptions = tickSliderOptions0;
                this.$isChanged = z;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                A.checkNotNullParameter(drawScope0, "$this$Canvas");
                float f = O.r.getHeight-impl(((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getSize-NH-jbRc());
                h h0 = this.$valueRange;
                float f1 = this.$sliderOffset;
                Range range0 = this.$sliderRange;
                TickSliderOptions tickSliderOptions0 = this.$sliderOptions;
                boolean z = this.$isChanged;
                long v = drawScope0.getCenter-F1C5BW0();
                androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext();
                long v1 = b0.getSize-NH-jbRc();
                b0.getCanvas().save();
                try {
                    ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).rotate-Uv8p0NA((this.$orientation == Orientation.Portrait ? 0.0f : -90.0f), v);
                    ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getTransform()).translate(0.0f, f / 2.0f);
                }
                catch(Throwable throwable0) {
                    B.e.A(b0, v1);
                    throw throwable0;
                }
                try {
                    Z7.q q0 = new Z7.q(((int)((Number)h0.getStart()).floatValue()), ((int)((Number)h0.getEndInclusive()).floatValue()));
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object0: q0) {
                        if(((Number)object0).intValue() % tickSliderOptions0.getDegreePerTick() == 0) {
                            arrayList0.add(object0);
                        }
                    }
                    KDSliderKt.access$drawSlider(drawScope0, f1, range0, arrayList0, tickSliderOptions0);
                    KDSliderKt.access$drawCenterTick(drawScope0, z, tickSliderOptions0);
                    goto label_27;
                }
                catch(Throwable throwable1) {
                }
                try {
                    ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getTransform()).translate(-0.0f, -(f / 2.0f));
                    throw throwable1;
                label_27:
                    ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getTransform()).translate(-0.0f, -(f / 2.0f));
                }
                catch(Throwable throwable0) {
                    B.e.A(b0, v1);
                    throw throwable0;
                }
                B.e.A(b0, v1);
            }
        }, ((s)o1), 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, z, tickSliderOptions0, z1, f, range0, h0, p0, v) {
                final int $$changed;
                final D $draggableState;
                final boolean $enabled;
                final boolean $isChanged;
                final p $onDragStopped;
                final float $sliderOffset;
                final TickSliderOptions $sliderOptions;
                final Range $sliderRange;
                final h $valueRange;

                {
                    this.$draggableState = d0;
                    this.$enabled = z;
                    this.$sliderOptions = tickSliderOptions0;
                    this.$isChanged = z1;
                    this.$sliderOffset = f;
                    this.$sliderRange = range0;
                    this.$valueRange = h0;
                    this.$onDragStopped = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    KDSliderKt.access$Slider(this.$draggableState, this.$enabled, this.$sliderOptions, this.$isChanged, this.$sliderOffset, this.$sliderRange, this.$valueRange, this.$onDragStopped, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.1();
            }

            public com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.1() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0x8189F41F);
                w w1 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w0, 28.0f), 0.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.2();
            }

            public com.kakao.kandinsky.designsystem.common.KDSliderKt.Slider.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0x8BA08720);
                w w1 = SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(w0, 28.0f), 0.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    private static final Object Slider$suspendConversion1(p p0, V v0, float f, d d0) {
        p0.invoke(v0, O7.a.boxFloat(f));
        return L.INSTANCE;
    }

    public static final void SliderBoundBox(w w0, q q0, o o0, int v, int v1) {
        g g0;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x26F185F8);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 2) != 0) {
                q0 = ComposableSingletons.KDSliderKt.INSTANCE.getLambda-1$designsystem_release();
            }
            w w1 = OrientationKt.byOrientation(w0, new q(52.0f) {
                final float $sliderSize;

                {
                    this.$sliderSize = f;
                    super(3);
                }

                public final w invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "$this$byOrientation");
                    ((s)o0).startReplaceGroup(0x93E48145);
                    w w1 = FadingEdgeBoxKt.horizontalFadingEdge-ziNgDLE$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w0, this.$sliderSize), 0.0f, 1, null), 24.0f, 0.0f, 2, null), 0.0f, false, false, 7, null);
                    ((s)o0).endReplaceGroup();
                    return w1;
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                }
            }, new q(52.0f) {
                final float $sliderSize;

                {
                    this.$sliderSize = f;
                    super(3);
                }

                public final w invoke(w w0, o o0, int v) {
                    A.checkNotNullParameter(w0, "$this$byOrientation");
                    ((s)o0).startReplaceGroup(0x5E9C2406);
                    w w1 = FadingEdgeBoxKt.verticalFadingEdge-ziNgDLE$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(w0, this.$sliderSize), 0.0f, 1, null), 0.0f, 24.0f, 1, null), 0.0f, false, false, 7, null);
                    ((s)o0).endReplaceGroup();
                    return w1;
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                }
            });
            switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)((s)o1).consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                case 1: {
                    g0 = g.Companion.getCenterEnd();
                    break;
                }
                case 2: {
                    g0 = g.Companion.getBottomCenter();
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g0, false);
            int v3 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            q0.invoke(BoxScopeInstance.INSTANCE, ((s)o1), ((int)((v2 << 6 & 0x1C00) >> 6 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$content = q0;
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
                    KDSliderKt.SliderBoundBox(this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void SliderNumber(C c0, float f, String s, int v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xA52FDCB3);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(c0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 0x1C00) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !((s)o1).getSkipping()) {
            w w0 = OrientationKt.byOrientation(c0.align(w.Companion, g.Companion.getCenter()), com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.1.INSTANCE, com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.INSTANCE);
            W0 w00 = W0.INSTANCE;
            int v3 = W0.$stable;
            w w1 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.wrapContentSize(BackgroundKt.background-bw27NRU(w0, w00.getColorScheme(o1, v3).getTertiaryContainer-0d7_KjU(), B.k.RoundedCornerShape-0680j_4(16.0f)), g.Companion.getCenter(), true), 32.0f), 16.0f, 0.0f, 2, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
            f f2 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f2.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w2, f2.getSetModifier());
            Integer integer0 = v == 0 ? W7.d.roundToInt(f) : NumberExtensionKt.round(f, v);
            String s1 = j0.n(1, s, "format(...)", new Object[]{integer0.toString()});
            k0 k00 = k0.copy-p1EtxEg$default(w00.getTypography(((s)o1), v3).getBodySmall(), 0L, 0L, T.Companion.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFB, null);
            TextKt.Text--4IGK_g(s1, null, w00.getColorScheme(((s)o1), v3).getOnTertiaryContainer-0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), 0, 0, 0xFFFA);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(c0, f, s, v, v1) {
                final int $$changed;
                final float $clampedValue;
                final String $numberFormat;
                final int $roundAtDecimalPoint;
                final C $this_SliderNumber;

                {
                    this.$this_SliderNumber = c0;
                    this.$clampedValue = f;
                    this.$numberFormat = s;
                    this.$roundAtDecimalPoint = v;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    KDSliderKt.access$SliderNumber(this.$this_SliderNumber, this.$clampedValue, this.$numberFormat, this.$roundAtDecimalPoint, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.1 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.1 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.1();
            }

            public com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.1() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0x99AF1D20);
                w w1 = OffsetKt.offset-VpY3zN4$default(w0, 0.0f, -35.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2 INSTANCE;

            static {
                com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2();
            }

            public com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0xD26AEA3F);
                w w1 = i.drawWithContent(OffsetKt.offset-VpY3zN4$default(w0, -16.0f, 0.0f, 2, null), com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.1.INSTANCE);
                ((s)o0).endReplaceGroup();
                return w1;

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                final class com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.1 extends Lambda implements l {
                    public static final com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.1 INSTANCE;

                    static {
                        com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.1.INSTANCE = new com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.1();
                    }

                    public com.kakao.kandinsky.designsystem.common.KDSliderKt.SliderNumber.2.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                        A.checkNotNullParameter(f0, "$this$drawWithContent");
                        Y y0 = (Y)f0;
                        float f1 = O.r.getWidth-impl(y0.getSize-NH-jbRc());
                        ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getTransform()).translate(-f1 / 2.0f, 0.0f);
                        try {
                            y0.drawContent();
                        }
                        catch(Throwable throwable0) {
                            ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getTransform()).translate(-(-f1 / 2.0f), -0.0f);
                            throw throwable0;
                        }
                        ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getTransform()).translate(-(-f1 / 2.0f), -0.0f);
                    }
                }

            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final float access$KDSlider$lambda$10(z0 z00) {
        return KDSliderKt.KDSlider$lambda$10(z00);
    }

    public static final void access$KDSlider$lambda$11(z0 z00, float f) {
        KDSliderKt.KDSlider$lambda$11(z00, f);
    }

    public static final float access$KDSlider$lambda$14(z0 z00) {
        return KDSliderKt.KDSlider$lambda$14(z00);
    }

    public static final void access$KDSlider$lambda$15(z0 z00, float f) {
        KDSliderKt.KDSlider$lambda$15(z00, f);
    }

    public static final Range access$KDSlider$lambda$8(D0 d00) {
        return KDSliderKt.KDSlider$lambda$8(d00);
    }

    public static final float access$KDSlider$offsetToValue(float f, int v, z0 z00) {
        return KDSliderKt.KDSlider$offsetToValue(f, v, z00);
    }

    public static final float access$KDSlider$valueToOffset(float f, z0 z00) {
        return KDSliderKt.KDSlider$valueToOffset(f, z00);
    }

    public static final void access$PreviewSlider(o o0, int v) {
        KDSliderKt.PreviewSlider(o0, v);
    }

    public static final float access$PreviewSlider$lambda$1(D0 d00) {
        return KDSliderKt.PreviewSlider$lambda$1(d00);
    }

    public static final void access$PreviewSlider$lambda$2(D0 d00, float f) {
        KDSliderKt.PreviewSlider$lambda$2(d00, f);
    }

    public static final void access$Slider(D d0, boolean z, TickSliderOptions tickSliderOptions0, boolean z1, float f, Range range0, h h0, p p0, o o0, int v) {
        KDSliderKt.Slider(d0, z, tickSliderOptions0, z1, f, range0, h0, p0, o0, v);
    }

    public static final Object access$Slider$suspendConversion1(p p0, V v0, float f, d d0) {
        return KDSliderKt.Slider$suspendConversion1(p0, v0, f, d0);
    }

    public static final void access$SliderNumber(C c0, float f, String s, int v, o o0, int v1) {
        KDSliderKt.SliderNumber(c0, f, s, v, o0, v1);
    }

    public static final void access$drawCenterTick(DrawScope drawScope0, boolean z, TickSliderOptions tickSliderOptions0) {
        KDSliderKt.drawCenterTick(drawScope0, z, tickSliderOptions0);
    }

    public static final void access$drawSlider(DrawScope drawScope0, float f, Range range0, List list0, TickSliderOptions tickSliderOptions0) {
        KDSliderKt.drawSlider(drawScope0, f, range0, list0, tickSliderOptions0);
    }

    private static final void drawCenterTick(DrawScope drawScope0, boolean z, TickSliderOptions tickSliderOptions0) {
        float f = O.r.getWidth-impl(((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getSize-NH-jbRc());
        float f1 = drawScope0.toPx-0680j_4(tickSliderOptions0.getCenterTickWidth-D9Ej5fM());
        float f2 = drawScope0.toPx-0680j_4(tickSliderOptions0.getCenterTickHeight-D9Ej5fM());
        DrawScope.drawRoundRect-u-Aw5IA$default(drawScope0, (z ? tickSliderOptions0.getChangedCenterTickColor-0d7_KjU() : tickSliderOptions0.getUnchangedCenterTickColor-0d7_KjU()), j.Offset(f / 2.0f - f1 / 2.0f, -f2 / 2.0f), O.s.Size(drawScope0.toPx-0680j_4(2.0f), f2), O.c.CornerRadius(drawScope0.toPx-0680j_4(1.0f), drawScope0.toPx-0680j_4(1.0f)), null, 0.0f, null, 0, 0xF0, null);
    }

    private static final void drawSlider(DrawScope drawScope0, float f, Range range0, List list0, TickSliderOptions tickSliderOptions0) {
        Triple triple0;
        float f1 = O.r.getWidth-impl(((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getSize-NH-jbRc());
        Comparable comparable0 = range0.getLower();
        A.checkNotNullExpressionValue(comparable0, "getLower(...)");
        float f2 = ((Number)comparable0).floatValue() + f1 / 2.0f - f;
        ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getTransform()).translate(f2, 0.0f);
        try {
            int v = 0;
            for(Object object0: list0) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                int v1 = ((Number)object0).intValue();
                if(v == 0 || v == h0.getLastIndex(list0)) {
                    triple0 = new Triple(b0.box-impl(tickSliderOptions0.getCenterTickColor-0d7_KjU()), g0.j.box-impl(tickSliderOptions0.getSideTickWidth-D9Ej5fM()), g0.j.box-impl(tickSliderOptions0.getSideTickHeight-D9Ej5fM()));
                }
                else if(v1 == 0) {
                    triple0 = new Triple(b0.box-impl(tickSliderOptions0.getCenterTickColor-0d7_KjU()), g0.j.box-impl(tickSliderOptions0.getCenterTickWidth-D9Ej5fM()), g0.j.box-impl(tickSliderOptions0.getCenterTickHeight-D9Ej5fM()));
                }
                else if(v1 % 10 == 0) {
                    triple0 = new Triple(b0.box-impl(tickSliderOptions0.getAccentTickColor-0d7_KjU()), g0.j.box-impl(tickSliderOptions0.getTickWidth-D9Ej5fM()), g0.j.box-impl(tickSliderOptions0.getTickHeight-D9Ej5fM()));
                }
                else {
                    triple0 = new Triple(b0.box-impl(tickSliderOptions0.getTickColor-0d7_KjU()), g0.j.box-impl(tickSliderOptions0.getTickWidth-D9Ej5fM()), g0.j.box-impl(tickSliderOptions0.getTickHeight-D9Ej5fM()));
                }
                float f3 = ((g0.j)triple0.component2()).unbox-impl();
                float f4 = ((g0.j)triple0.component3()).unbox-impl();
                DrawScope.drawRoundRect-u-Aw5IA$default(drawScope0, ((b0)triple0.component1()).unbox-impl(), j.Offset(drawScope0.toPx-0680j_4(tickSliderOptions0.getTermPerTick-D9Ej5fM()) * ((float)v) - drawScope0.toPx-0680j_4(f3) / 2.0f, -drawScope0.toPx-0680j_4(f4) / 2.0f), O.s.Size(drawScope0.toPx-0680j_4(f3), drawScope0.toPx-0680j_4(f4)), O.c.CornerRadius(drawScope0.toPx-0680j_4(1.0f), drawScope0.toPx-0680j_4(1.0f)), null, 0.0f, null, 0, 0xF0, null);
                ++v;
            }
        }
        catch(Throwable throwable0) {
            ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getTransform()).translate(-f2, -0.0f);
            throw throwable0;
        }
        ((androidx.compose.ui.graphics.drawscope.d)((androidx.compose.ui.graphics.drawscope.b)drawScope0.getDrawContext()).getTransform()).translate(-f2, -0.0f);
    }
}

