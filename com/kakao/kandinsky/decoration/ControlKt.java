package com.kakao.kandinsky.decoration;

import B.j;
import O.c;
import O.i;
import O.m;
import O.r;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.graphics.BlurMaskFilter.Blur;
import android.graphics.BlurMaskFilter;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.S0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.designsystem.common.ModifierKt;
import com.kakao.kandinsky.designsystem.theme.ColorKt;
import com.kakao.kandinsky.designsystem.util.DpExtensionKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001AM\u0010\b\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u00002\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001A+\u0010\u000B\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00030\u0000H\u0001¢\u0006\u0004\b\u000B\u0010\f\u001Aj\u0010\u0019\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\u00112\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00130\u00002\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001AL\u0010$\u001A\u00020\r*\u00020\r2\u0012\u0010\u001A\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00062\b\b\u0002\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u001D2\b\b\u0002\u0010 \u001A\u00020\u001F2\u0006\u0010!\u001A\u00020\u001Dø\u0001\u0000¢\u0006\u0004\b\"\u0010#\"\u0014\u0010%\u001A\u00020\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\'"}, d2 = {"Lkotlin/Function0;", "LO/i;", "offsetProvider", "Lkotlin/L;", "onDragStart", "onDragEnd", "Lkotlin/Function1;", "onDrag", "RotateScaleControl", "(LU7/a;LU7/a;LU7/a;LU7/l;Landroidx/compose/runtime/o;I)V", "onClickDelete", "DeleteControl", "(LU7/a;LU7/a;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "modifier", "", "enabled", "LO/r;", "size", "", "rotateProvider", "scaleProvider", "content", "ContentMoveControl-dBrA5TM", "(Landroidx/compose/ui/w;ZJLU7/a;LU7/a;LU7/a;LU7/q;Landroidx/compose/runtime/o;II)V", "ContentMoveControl", "sizeProvider", "", "radiusPercent", "Landroidx/compose/ui/graphics/b0;", "shadowColor", "Lg0/j;", "borderWidth", "borderColor", "drawControlBound-qFH2uYw", "(Landroidx/compose/ui/w;LU7/l;IJFJ)Landroidx/compose/ui/w;", "drawControlBound", "controlSizeDp", "F", "decoration_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ControlKt {
    private static final float controlSizeDp;

    static {
        ControlKt.controlSizeDp = 40.0f;
    }

    public static final void ContentMoveControl-dBrA5TM(w w0, boolean z, long v, a a0, a a1, a a2, q q0, o o0, int v1, int v2) {
        w w1;
        w w5;
        int v3;
        A.checkNotNullParameter(a0, "rotateProvider");
        A.checkNotNullParameter(a1, "scaleProvider");
        A.checkNotNullParameter(a2, "offsetProvider");
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(1841400201);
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
            v3 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0x1C00) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0xE000) == 0) {
            v3 |= (((s)o1).changedInstance(a1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x70000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(a2) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x380000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x2DB6DB & v3) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            t t0 = w.Companion;
            d d0 = g.Companion;
            w w3 = ModifierKt.centerOffset(SizeKt.wrapContentSize(t0, d0.getTopStart(), true), a2);
            s s0 = (s)o1;
            s0.startReplaceGroup(-784066450);
            Object object0 = s0.rememberedValue();
            if((v3 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new l(a0) {
                    final a $rotateProvider;

                    {
                        this.$rotateProvider = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(x0 x00) {
                        A.checkNotNullParameter(x00, "$this$graphicsLayer");
                        ((q1)x00).setRotationZ(((Number)this.$rotateProvider.invoke()).floatValue());
                    }
                };
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            w w4 = w0.graphicsLayer(w3, ((l)object0));
            s0.startReplaceGroup(-784066382);
            if(z) {
                long v4 = W0.INSTANCE.getColorScheme(s0, W0.$stable).getOnBackground-0d7_KjU();
                long v5 = ColorKt.getShadow(W0.INSTANCE.getColorScheme(s0, W0.$stable));
                s0.startReplaceGroup(-784066281);
                Object object1 = s0.rememberedValue();
                if((((v3 & 0x380) == 0x100 ? 1 : 0) | ((v3 & 0xE000) == 0x4000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new l(a1, v) {
                        final a $scaleProvider;
                        final long $size;

                        {
                            this.$scaleProvider = a0;
                            this.$size = v;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return r.box-impl(this.invoke-E7KxVPU(((r)object0).unbox-impl()));
                        }

                        public final long invoke-E7KxVPU(long v) {
                            long v1 = ((i)this.$scaleProvider.invoke()).unbox-impl();
                            return RectExtensionKt.mapRect(x0.g.scaleMatrix(i.getX-impl(v1), i.getY-impl(v1)), O.s.toRect-uvyYCjk(this.$size)).getSize-NH-jbRc();
                        }
                    };
                    s0.updateRememberedValue(object1);
                }
                s0.endReplaceGroup();
                w5 = ControlKt.drawControlBound-qFH2uYw$default(t0, ((l)object1), 8, v5, 0.0f, v4, 8, null);
            }
            else {
                w5 = t0;
            }
            s0.endReplaceGroup();
            w w6 = w4.then(w5);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, w6);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p0);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            long v7 = ((i)a1.invoke()).unbox-impl();
            j j0 = z ? B.k.RoundedCornerShape$default(0, 8, 0, 8, 5, null) : B.k.RoundedCornerShape(8);
            int v8 = v3 >> 6 & 14;
            w w8 = SizeKt.size-6HolHcs(t0, DpExtensionKt.toDpSize-Pq9zytI(v, s0, v8));
            s0.startReplaceGroup(0xA2FC4EF7);
            boolean z1 = s0.changed(v7);
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new l(v7) {
                    final long $scale;

                    {
                        this.$scale = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(x0 x00) {
                        A.checkNotNullParameter(x00, "$this$graphicsLayer");
                        ((q1)x00).setScaleX(i.getX-impl(this.$scale));
                        ((q1)x00).setScaleY(i.getY-impl(this.$scale));
                    }
                };
                s0.updateRememberedValue(object2);
            }
            s0.endReplaceGroup();
            w w9 = androidx.compose.ui.draw.f.clip(w0.graphicsLayer(w8, ((l)object2)), j0).then(w2);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v9 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w10 = n.materializeModifier(s0, w9);
            a a4 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a4);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v9)) {
                z.w(v9, s0, v9, p1);
            }
            Updater.set-impl(s0, w10, f1.getSetModifier());
            q0.invoke(r.box-impl(v), s0, ((int)(v3 >> 15 & 0x70 | v8)));
            s0.endNode();
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, z, v, a0, a1, a2, q0, v1, v2) {
                final int $$changed;
                final int $$default;
                final q $content;
                final boolean $enabled;
                final w $modifier;
                final a $offsetProvider;
                final a $rotateProvider;
                final a $scaleProvider;
                final long $size;

                {
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$size = v;
                    this.$rotateProvider = a0;
                    this.$scaleProvider = a1;
                    this.$offsetProvider = a2;
                    this.$content = q0;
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
                    ControlKt.ContentMoveControl-dBrA5TM(this.$modifier, this.$enabled, this.$size, this.$rotateProvider, this.$scaleProvider, this.$offsetProvider, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void DeleteControl(a a0, a a1, o o0, int v) {
        A.checkNotNullParameter(a0, "offsetProvider");
        A.checkNotNullParameter(a1, "onClickDelete");
        o o1 = ((s)o0).startRestartGroup(0x76A90505);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !((s)o1).getSkipping()) {
            KDButtonKt.KDIconButton(a1, ModifierKt.centerOffset(SizeKt.size-3ABfNKs(w.Companion, ControlKt.controlSizeDp), a0), false, null, null, ComposableSingletons.ControlKt.INSTANCE.getLambda-1$decoration_release(), o1, v1 >> 3 & 14 | 0x30000, 28);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, a1, v) {
                final int $$changed;
                final a $offsetProvider;
                final a $onClickDelete;

                {
                    this.$offsetProvider = a0;
                    this.$onClickDelete = a1;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ControlKt.DeleteControl(this.$offsetProvider, this.$onClickDelete, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void RotateScaleControl(a a0, a a1, a a2, l l0, o o0, int v) {
        A.checkNotNullParameter(a0, "offsetProvider");
        A.checkNotNullParameter(a1, "onDragStart");
        A.checkNotNullParameter(a2, "onDragEnd");
        A.checkNotNullParameter(l0, "onDrag");
        o o1 = ((s)o0).startRestartGroup(0x712F77B6);
        int v1 = (v & 14) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a2) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            w w0 = ModifierKt.centerOffset(SizeKt.size-3ABfNKs(w.Companion, ControlKt.controlSizeDp), a0);
            ((s)o1).startReplaceGroup(-1837704411);
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 0x380) == 0x100 ? 1 : 0) | ((v1 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new p(a2, a1, l0, null) {
                    final l $onDrag;
                    final a $onDragEnd;
                    final a $onDragStart;
                    private Object L$0;
                    int label;

                    {
                        this.$onDragEnd = a0;
                        this.$onDragStart = a1;
                        this.$onDrag = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new com.kakao.kandinsky.decoration.ControlKt.RotateScaleControl.1.1(this.$onDragEnd, this.$onDragStart, this.$onDrag, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, kotlin.coroutines.d d0) {
                        return ((com.kakao.kandinsky.decoration.ControlKt.RotateScaleControl.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                com.kakao.kandinsky.decoration.ControlKt.RotateScaleControl.1.1.1 controlKt$RotateScaleControl$1$1$10 = new l() {
                                    final a $onDragStart;

                                    {
                                        this.$onDragStart = a0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        this.$onDragStart.invoke();
                                    }
                                };
                                com.kakao.kandinsky.decoration.ControlKt.RotateScaleControl.1.1.2 controlKt$RotateScaleControl$1$1$20 = new p() {
                                    final l $onDrag;

                                    {
                                        this.$onDrag = l0;
                                        super(2);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-Uv8p0NA(y y0, long v) {
                                        A.checkNotNullParameter(y0, "<anonymous parameter 0>");
                                        i i0 = i.box-impl(v);
                                        this.$onDrag.invoke(i0);
                                    }
                                };
                                this.label = 1;
                                return DragGestureDetectorKt.detectDragGestures(h0, controlKt$RotateScaleControl$1$1$10, this.$onDragEnd, this.$onDragEnd, controlKt$RotateScaleControl$1$1$20, this) == object1 ? object1 : L.INSTANCE;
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
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w1 = Q.pointerInput(w0, null, ((p)object0));
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v2 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a3);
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
            ImageKt.Image(Z.g.painterResource(drawable.toolbox_handle, ((s)o1), 0), null, null, null, null, 0.0f, null, ((s)o1), 56, 0x7C);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, a1, a2, l0, v) {
                final int $$changed;
                final a $offsetProvider;
                final l $onDrag;
                final a $onDragEnd;
                final a $onDragStart;

                {
                    this.$offsetProvider = a0;
                    this.$onDragStart = a1;
                    this.$onDragEnd = a2;
                    this.$onDrag = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ControlKt.RotateScaleControl(this.$offsetProvider, this.$onDragStart, this.$onDragEnd, this.$onDrag, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final w drawControlBound-qFH2uYw(w w0, l l0, int v, long v1, float f, long v2) {
        A.checkNotNullParameter(w0, "$this$drawControlBound");
        A.checkNotNullParameter(l0, "sizeProvider");
        return androidx.compose.ui.draw.i.drawWithCache(w0, new l(f, v1, l0, v, v2) {
            final long $borderColor;
            final float $borderWidth;
            final int $radiusPercent;
            final long $shadowColor;
            final l $sizeProvider;

            {
                this.$borderWidth = f;
                this.$shadowColor = v;
                this.$sizeProvider = l0;
                this.$radiusPercent = v1;
                this.$borderColor = v2;
                super(1);
            }

            public final androidx.compose.ui.draw.j invoke(CacheDrawScope cacheDrawScope0) {
                A.checkNotNullParameter(cacheDrawScope0, "$this$drawWithCache");
                float f = cacheDrawScope0.toPx-0680j_4(this.$borderWidth);
                U0 u00 = B.Path();
                Q0 q00 = androidx.compose.ui.graphics.q.Paint();
                ((androidx.compose.ui.graphics.o)q00).setStyle-k9PVt8s(S0.Companion.getStroke-TiuSbCo());
                ((androidx.compose.ui.graphics.o)q00).setColor-8_81llA(this.$shadowColor);
                ((androidx.compose.ui.graphics.o)q00).asFrameworkPaint().setMaskFilter(new BlurMaskFilter(cacheDrawScope0.toPx-0680j_4(1.0f), BlurMaskFilter.Blur.NORMAL));
                return cacheDrawScope0.onDrawWithContent(new l(this.$radiusPercent, u00, this.$borderColor, f, ((androidx.compose.ui.graphics.o)q00)) {
                    final long $borderColor;
                    final float $borderWidthPx;
                    final Q0 $paint;
                    final U0 $path;
                    final int $radiusPercent;
                    final l $sizeProvider;

                    {
                        this.$sizeProvider = l0;
                        this.$radiusPercent = v;
                        this.$path = u00;
                        this.$borderColor = v1;
                        this.$borderWidthPx = f;
                        this.$paint = q00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                        A.checkNotNullParameter(f0, "$this$onDrawWithContent");
                        r r0 = r.box-impl(((Y)f0).getSize-NH-jbRc());
                        long v = ((r)this.$sizeProvider.invoke(r0)).unbox-impl();
                        long v1 = O.j.Offset(i.getX-impl(((Y)f0).getCenter-F1C5BW0()) - r.getWidth-impl(v) / 2.0f, i.getY-impl(((Y)f0).getCenter-F1C5BW0()) - r.getHeight-impl(v) / 2.0f);
                        ((Y)f0).drawContent();
                        float f1 = r.getMinDimension-impl(v) * ((float)this.$radiusPercent) / 100.0f;
                        long v2 = c.CornerRadius(f1, f1);
                        ((androidx.compose.ui.graphics.r)this.$path).reset();
                        O.o o0 = O.p.RoundRect-ZAM2FJo$default(m.Rect-tz77jQw(v1, v), 0L, v2, 0L, v2, 10, null);
                        U0.addRoundRect$default(this.$path, o0, null, 2, null);
                        androidx.compose.ui.graphics.drawscope.o o1 = new androidx.compose.ui.graphics.drawscope.o(this.$borderWidthPx, 0.0f, 0, 0, null, 30, null);
                        DrawScope.drawPath-LG529CI$default(((Y)f0), this.$path, this.$borderColor, 0.0f, o1, null, 0, 52, null);
                        ((b)((Y)f0).getDrawContext()).getCanvas().drawPath(this.$path, this.$paint);
                    }
                });
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((CacheDrawScope)object0));
            }
        });
    }

    public static w drawControlBound-qFH2uYw$default(w w0, l l0, int v, long v1, float f, long v2, int v3, Object object0) {
        int v4 = (v3 & 2) == 0 ? v : 5;
        return (v3 & 8) == 0 ? ControlKt.drawControlBound-qFH2uYw(w0, l0, v4, v1, f, v2) : ControlKt.drawControlBound-qFH2uYw(w0, l0, v4, v1, 1.0f, v2);
    }
}

