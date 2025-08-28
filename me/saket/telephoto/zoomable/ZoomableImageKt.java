package me.saket.telephoto.zoomable;

import O.r;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p1;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import me.saket.telephoto.subsamplingimage.SubSamplingImageKt;
import me.saket.telephoto.subsamplingimage.SubSamplingImageState;
import me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt;

public abstract class ZoomableImageKt {
    public static final void ZoomableImage(w w0, String s, androidx.compose.ui.w w1, x x0, float f, d0 d00, g g0, B b0, boolean z, l l0, l l1, boolean z1, o o0, int v, int v1, int v2) {
        boolean z3;
        l l3;
        l l2;
        boolean z2;
        B b1;
        g g1;
        d0 d01;
        float f1;
        x x1;
        androidx.compose.ui.w w2;
        androidx.compose.ui.w w7;
        boolean z7;
        boolean z5;
        int v5;
        boolean z4;
        l l5;
        l l4;
        B b2;
        g g2;
        d0 d02;
        float f2;
        x x2;
        androidx.compose.ui.w w3;
        int v4;
        int v3;
        A.checkNotNullParameter(w0, "image");
        o o1 = ((s)o0).startRestartGroup(-2091798174);
        if((v2 & 1) == 0) {
            v3 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v3 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v3 |= ((v2 & 8) != 0 || !((s)o1).changed(x0) ? 0x400 : 0x800);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0xE000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x70000) == 0) {
            v3 |= (((s)o1).changed(d00) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x380000) == 0) {
            v3 |= (((s)o1).changed(g0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0x1C00000) == 0) {
            v3 |= (((s)o1).changed(b0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0xE000000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x70000000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v4 = (v1 & 14) == 0 ? v1 | (((s)o1).changedInstance(l1) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v2 & 0x800) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x70) == 0) {
            v4 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v3 & 0x5B6DB6DB) != 306783378 || (v4 & 91) != 18 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            s1.startDefaults();
            if((v & 1) == 0 || s1.getDefaultsInvalid()) {
                androidx.compose.ui.w w4 = (v2 & 4) == 0 ? w1 : androidx.compose.ui.w.Companion;
                if((v2 & 8) == 0) {
                    x2 = x0;
                }
                else {
                    x2 = y.rememberZoomableImageState(ZoomableStateKt.rememberZoomableState(null, false, s1, 0, 3), s1, 0, 0);
                    v3 &= 0xFFFFE3FF;
                }
                f2 = (v2 & 16) == 0 ? f : 1.0f;
                d02 = (v2 & 0x20) == 0 ? d00 : null;
                g2 = (v2 & 0x40) == 0 ? g0 : g.Companion.getCenter();
                b2 = (v2 & 0x80) == 0 ? b0 : B.Companion.getFit();
                l4 = (v2 & 0x200) == 0 ? l0 : null;
                l5 = (v2 & 0x400) == 0 ? l1 : null;
                if((v2 & 0x800) == 0) {
                    z4 = z1;
                    v5 = v3;
                }
                else {
                    v5 = v3;
                    z4 = true;
                }
                z5 = (v2 & 0x100) == 0 ? z : true;
                w3 = w4;
            }
            else {
                s1.skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                w3 = w1;
                x2 = x0;
                f2 = f;
                d02 = d00;
                g2 = g0;
                b2 = b0;
                l4 = l0;
                l5 = l1;
                z4 = z1;
                v5 = v3;
                z5 = z;
            }
            s1.endDefaults();
            ZoomableState zoomableState0 = x2.getZoomableState();
            zoomableState0.setContentAlignment(g2);
            zoomableState0.setContentScale(b2);
            s1.startReplaceableGroup(0xE2A708A4);
            Object object0 = s1.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(r.box-impl(r.Companion.getUnspecified-NH-jbRc()), null, 2, null);
                s1.updateRememberedValue(object0);
            }
            s1.endReplaceableGroup();
            s1.startMovableGroup(1525534406, w0);
            s1.startReplaceableGroup(0xE2A708A4);
            Object object1 = s1.rememberedValue();
            if(object1 == n0.getEmpty()) {
                q q0 = new q(N1.snapshotFlow(new a(((D0)object0)) {
                    final D0 $canvasSize$delegate;

                    {
                        this.$canvasSize$delegate = d00;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return r.box-impl(this.invoke-NH-jbRc());
                    }

                    public final long invoke-NH-jbRc() {
                        return ZoomableImageKt.access$ZoomableImage$lambda$2(this.$canvasSize$delegate);
                    }
                }));
                s1.updateRememberedValue(q0);
                object1 = q0;
            }
            s1.endReplaceableGroup();
            u u0 = ((me.saket.telephoto.zoomable.coil.a)w0).resolve(((h)object1), s1, v5 << 3 & 0x70 | 8);
            s1.endMovableGroup();
            s1.startReplaceableGroup(0x44FAF204);
            boolean z6 = s1.changed(((D0)object0));
            Object object2 = s1.rememberedValue();
            if(z6 || object2 == n0.getEmpty()) {
                object2 = new l(((D0)object0)) {
                    final D0 $canvasSize$delegate;

                    {
                        this.$canvasSize$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-uvyYCjk(((r)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-uvyYCjk(long v) {
                        ZoomableImageKt.access$ZoomableImage$lambda$3(this.$canvasSize$delegate, v);
                    }
                };
                s1.updateRememberedValue(object2);
            }
            s1.endReplaceableGroup();
            androidx.compose.ui.w w5 = W.layout(w3, new ZoomableImageKt.onMeasure.1(((l)object2)));
            s1.startReplaceableGroup(0x2BB5B5D7);
            n0 n00 = BoxKt.rememberBoxMeasurePolicy(g.Companion.getTopStart(), true, s1, 0x30);
            s1.startReplaceableGroup(-1323940314);
            int v6 = k.getCurrentCompositeKeyHash(s1, 0);
            F f3 = s1.getCurrentCompositionLocalMap();
            d d0 = g.Companion;
            f f4 = androidx.compose.ui.node.g.Companion;
            a a0 = f4.getConstructor();
            U7.q q1 = LayoutKt.modifierMaterializerOf(w5);
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a0);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f4, s1, n00, s1, f3);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
                z.w(v6, s1, v6, p0);
            }
            q1.invoke(v1.box-impl(s1), s1, 0);
            s1.startReplaceableGroup(2058660585);
            me.saket.telephoto.zoomable.s s2 = u0.getDelegate();
            if(!(s2 instanceof t)) {
                if(s2 instanceof v) {
                    SubSamplingImageState subSamplingImageState0 = x2.getSubSamplingState$core_release();
                    z7 = subSamplingImageState0 == null ? false : subSamplingImageState0.isImageLoaded();
                }
                else {
                    z7 = false;
                }
            }
            else if(((t)u0.getDelegate()).unbox-impl() != null) {
                z7 = true;
            }
            else {
                z7 = false;
            }
            x2.setImageDisplayed(z7);
            a2 a20 = AnimateAsStateKt.animateFloatAsState((x2.isImageDisplayed() ? 1.0f : 0.0f), androidx.compose.animation.core.f.tween$default(((int)kotlin.time.g.getInWholeMilliseconds-impl(u0.getCrossfadeDuration-UwyO8pc())), 0, null, 6, null), 0.0f, "Crossfade animation", null, s1, 0xC00, 20);
            D0 d03 = (D0)RememberSaveableKt.rememberSaveable(new Object[0], null, null, me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.wasImageZoomedIn.2.INSTANCE, s1, 3080, 6);
            Float float0 = x2.getZoomableState().getZoomFraction();
            if((float0 == null ? 0.0f : ((float)float0)) > 0.0f) {
                d03.setValue(Boolean.TRUE);
            }
            x2.setPlaceholderDisplayed(u0.getPlaceholder() != null && ((Number)a20.getValue()).floatValue() < 1.0f);
            s1.startReplaceableGroup(0xA6B70E53);
            if(x2.isPlaceholderDisplayed() && !((Boolean)d03.getValue()).booleanValue()) {
                Painter painter0 = u0.getPlaceholder();
                A.checkNotNull(painter0);
                ImageKt.Image(e.scaledToMatch-x_KDEd0(ZoomableImageKt.a(painter0, s1), x2.getZoomableState().getContentTransformation().getContentSize-NH-jbRc(), s1, 8), s, null, g2, b2, f2, d02, s1, 8 | v5 & 0x70 | v5 >> 9 & 0x1C00 | v5 >> 9 & 0xE000 | v5 << 3 & 0x70000 | v5 << 3 & 0x380000, 4);
            }
            s1.endReplaceableGroup();
            boolean z8 = z5 && !x2.isPlaceholderDisplayed();
            androidx.compose.ui.w w6 = ZoomableKt.zoomable(androidx.compose.ui.w.Companion, x2.getZoomableState(), z8, l4, l5, z4);
            me.saket.telephoto.zoomable.s s3 = u0.getDelegate();
            if(s3 == null) {
                s1.startReplaceableGroup(0xA6B711CB);
                w7 = w3;
                BoxKt.Box(w7, s1, v5 >> 6 & 14);
            }
            else {
                w7 = w3;
                if(s3 instanceof t) {
                    s1.startReplaceableGroup(0xA6B7121C);
                    Painter painter1 = ((t)s3).unbox-impl();
                    if(painter1 == null) {
                        painter1 = c.INSTANCE;
                    }
                    EffectsKt.LaunchedEffect(r.box-impl(painter1.getIntrinsicSize-NH-jbRc()), new p(x2, painter1, null) {
                        final Painter $painter;
                        final x $state;
                        int label;

                        {
                            this.$state = x0;
                            this.$painter = painter0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            return new me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.1(this.$state, this.$painter, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                            return ((me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    r r0 = r.box-impl(this.$painter.getIntrinsicSize-NH-jbRc());
                                    m m0 = m.Companion.scaledInsideAndCenterAligned-iaC8Vc4(r0);
                                    this.label = 1;
                                    return this.$state.getZoomableState().setContentLocation(m0, this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    }, s1, 0x40);
                    Painter painter2 = ZoomableImageKt.a(painter1, s1);
                    float f5 = ((Number)a20.getValue()).floatValue();
                    ImageKt.Image(painter2, s, w6, d0.getCenter(), B.Companion.getInside(), f5 * f2, d02, s1, v5 << 3 & 0x380000 | (v5 & 0x70 | 0x6C08), 0);
                }
                else if(s3 instanceof v) {
                    s1.startReplaceableGroup(-1497951073);
                    SubSamplingImageState subSamplingImageState1 = SubSamplingImageStateKt.rememberSubSamplingImageState(((v)s3).getSource(), x2.getZoomableState(), ((v)s3).getImageOptions(), null, s1, 8, 8);
                    s1.startReplaceableGroup(0x1E7B2B64);
                    boolean z9 = s1.changed(x2);
                    boolean z10 = s1.changed(subSamplingImageState1);
                    Object object3 = s1.rememberedValue();
                    if((z9 | z10) != 0 || object3 == n0.getEmpty()) {
                        object3 = new l(x2, subSamplingImageState1) {
                            final x $state;
                            final SubSamplingImageState $subSamplingState;

                            {
                                this.$state = x0;
                                this.$subSamplingState = subSamplingImageState0;
                                super(1);
                            }

                            public final Y invoke(a0 a00) {
                                A.checkNotNullParameter(a00, "$this$DisposableEffect");
                                this.$state.setSubSamplingState$core_release(this.$subSamplingState);
                                return new me.saket.telephoto.zoomable.p(this.$state);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((a0)object0));
                            }
                        };
                        s1.updateRememberedValue(object3);
                    }
                    s1.endReplaceableGroup();
                    EffectsKt.DisposableEffect(subSamplingImageState1, ((l)object3), s1, 0);
                    SubSamplingImageKt.SubSamplingImage(subSamplingImageState1, w6, s, ((Number)a20.getValue()).floatValue() * f2, d02, s1, v5 << 3 & 0x380 | v5 >> 3 & 0xE000, 0);
                }
                else {
                    s1.startReplaceableGroup(-1497950436);
                }
            }
            s1.endReplaceableGroup();
            s1.endReplaceableGroup();
            s1.endNode();
            s1.endReplaceableGroup();
            s1.endReplaceableGroup();
            g1 = g2;
            z3 = z4;
            l3 = l5;
            b1 = b2;
            f1 = f2;
            l2 = l4;
            z2 = z5;
            w2 = w7;
            d01 = d02;
            x1 = x2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            x1 = x0;
            f1 = f;
            d01 = d00;
            g1 = g0;
            b1 = b0;
            z2 = z;
            l2 = l0;
            l3 = l1;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, s, w2, x1, f1, d01, g1, b1, z2, l2, l3, z3, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final g $alignment;
                final float $alpha;
                final boolean $clipToBounds;
                final d0 $colorFilter;
                final String $contentDescription;
                final B $contentScale;
                final boolean $gesturesEnabled;
                final w $image;
                final androidx.compose.ui.w $modifier;
                final l $onClick;
                final l $onLongClick;
                final x $state;

                {
                    this.$image = w0;
                    this.$contentDescription = s;
                    this.$modifier = w1;
                    this.$state = x0;
                    this.$alpha = f;
                    this.$colorFilter = d00;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$gesturesEnabled = z;
                    this.$onClick = l0;
                    this.$onLongClick = l1;
                    this.$clipToBounds = z1;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ZoomableImageKt.ZoomableImage(this.$image, this.$contentDescription, this.$modifier, this.$state, this.$alpha, this.$colorFilter, this.$alignment, this.$contentScale, this.$gesturesEnabled, this.$onClick, this.$onLongClick, this.$clipToBounds, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/D0;", "", "invoke", "()Landroidx/compose/runtime/D0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.wasImageZoomedIn.2 extends Lambda implements a {
            public static final me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.wasImageZoomedIn.2 INSTANCE;

            static {
                me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.wasImageZoomedIn.2.INSTANCE = new me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.wasImageZoomedIn.2();
            }

            public me.saket.telephoto.zoomable.ZoomableImageKt.ZoomableImage.3.wasImageZoomedIn.2() {
                super(0);
            }

            public final D0 invoke() {
                return S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final Painter a(Painter painter0, s s0) {
        s0.startReplaceableGroup(0x5F7FED25);
        if(painter0 instanceof p1) {
            s0.startReplaceableGroup(0x44FAF204);
            boolean z = s0.changed(painter0);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                s0.updateRememberedValue(painter0);
            }
            else {
                painter0 = object0;
            }
            s0.endReplaceableGroup();
            s0.endReplaceableGroup();
            return painter0;
        }
        s0.endReplaceableGroup();
        return painter0;
    }

    public static final long access$ZoomableImage$lambda$2(D0 d00) {
        return ((r)d00.getValue()).unbox-impl();
    }

    public static final void access$ZoomableImage$lambda$3(D0 d00, long v) {
        d00.setValue(r.box-impl(v));
    }
}

