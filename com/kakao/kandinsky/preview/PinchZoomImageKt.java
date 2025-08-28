package com.kakao.kandinsky.preview;

import O.i;
import O.j;
import U7.l;
import U7.p;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.TransformGestureDetectorKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0012\u001A)\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001Aw\u0010\u0016\u001A\u00020\u000F2\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\t\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000F0\u000E2\u0012\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000F0\u000E2\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000F0\u000E2\u0006\u0010\u0015\u001A\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001A:\u0010\u001F\u001A\u00020\u00112\u0006\u0010\u0018\u001A\u00020\u00022\u0006\u0010\u0019\u001A\u00020\u00112\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001D\u0010\u001E\u001AB\u0010%\u001A\u00020\u00112\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010 \u001A\u00020\u00022\u0006\u0010!\u001A\u00020\u00112\u0006\u0010\"\u001A\u00020\u00112\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006&²\u0006\u000E\u0010\u0018\u001A\u00020\u00028\n@\nX\u008A\u008E\u0002²\u0006\u000E\u0010\"\u001A\u00020\u00118\n@\nX\u008A\u008E\u0002²\u0006\u000E\u0010\u001B\u001A\u00020\u00008\n@\nX\u008A\u008E\u0002²\u0006\u000E\u0010\u001C\u001A\u00020\u00008\n@\nX\u008A\u008E\u0002²\u0006\u000E\u0010\u001A\u001A\u00020\u00008\n@\nX\u008A\u008E\u0002"}, d2 = {"LO/l;", "originRect", "", "scaleChange", "Lkotlin/Pair;", "getIncrements", "(LO/l;F)Lkotlin/Pair;", "Landroidx/compose/ui/w;", "modifier", "buttonModifier", "Landroidx/compose/ui/graphics/A0;", "bitmap", "", "contentDescription", "Lkotlin/Function1;", "Lkotlin/L;", "setScale", "LO/i;", "setTranslation", "setBounds", "", "isZoomPossible", "PinchZoomImage", "(Landroidx/compose/ui/w;Landroidx/compose/ui/w;Landroidx/compose/ui/graphics/A0;Ljava/lang/String;LU7/l;LU7/l;LU7/l;ZLandroidx/compose/runtime/o;II)V", "scale", "pan", "parentSize", "currentBounds", "originBounds", "moveImage-YqVAtuI", "(FJLO/l;LO/l;LO/l;)J", "moveImage", "newScale", "centroid", "translation", "scaleAndMoveImage-pGV3PM0", "(FFJJLO/l;LO/l;)J", "scaleAndMoveImage", "preview_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class PinchZoomImageKt {
    public static final void PinchZoomImage(w w0, w w1, A0 a00, String s, l l0, l l1, l l2, boolean z, o o0, int v, int v1) {
        w w6;
        Pair pair0;
        A.checkNotNullParameter(w0, "modifier");
        A.checkNotNullParameter(w1, "buttonModifier");
        A.checkNotNullParameter(a00, "bitmap");
        A.checkNotNullParameter(l0, "setScale");
        A.checkNotNullParameter(l1, "setTranslation");
        A.checkNotNullParameter(l2, "setBounds");
        String s1 = (v1 & 8) == 0 ? s : null;
        s s2 = (s)((s)o0).startRestartGroup(1110553146);
        s2.startReplaceGroup(0x3A47E2BF);
        boolean z1 = s2.changed(a00);
        Object object0 = s2.rememberedValue();
        if(z1 || object0 == o.Companion.getEmpty()) {
            object0 = (float)(((float)((androidx.compose.ui.graphics.l)a00).getWidth()) / ((float)((androidx.compose.ui.graphics.l)a00).getHeight()));
            s2.updateRememberedValue(object0);
        }
        float f = ((Number)object0).floatValue();
        s2.endReplaceGroup();
        s2.startReplaceGroup(0x3A47E324);
        Object object1 = s2.rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = S1.mutableStateOf$default(1.0f, null, 2, null);
            s2.updateRememberedValue(object1);
        }
        s2.endReplaceGroup();
        l0.invoke(((D0)object1).getValue());
        s2.startReplaceGroup(0x3A47E375);
        Object object2 = s2.rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(i.box-impl(i.Companion.getZero-F1C5BW0()), null, 2, null);
            s2.updateRememberedValue(object2);
        }
        s2.endReplaceGroup();
        l1.invoke(((D0)object2).getValue());
        s2.startReplaceGroup(0x3A47E3D7);
        Object object3 = s2.rememberedValue();
        if(object3 == n0.getEmpty()) {
            object3 = S1.mutableStateOf$default(O.l.Companion.getZero(), null, 2, null);
            s2.updateRememberedValue(object3);
        }
        s2.endReplaceGroup();
        l2.invoke(((D0)object3).getValue());
        s2.startReplaceGroup(977790001);
        Object object4 = s2.rememberedValue();
        if(object4 == n0.getEmpty()) {
            object4 = S1.mutableStateOf$default(O.l.Companion.getZero(), null, 2, null);
            s2.updateRememberedValue(object4);
        }
        s2.endReplaceGroup();
        s2.startReplaceGroup(977790062);
        Object object5 = s2.rememberedValue();
        if(object5 == n0.getEmpty()) {
            D0 d00 = S1.mutableStateOf$default(O.l.Companion.getZero(), null, 2, null);
            s2.updateRememberedValue(d00);
            object5 = d00;
        }
        s2.endReplaceGroup();
        if(Float.compare(f, 1.0f) >= 0) {
            w w2 = SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null);
            pair0 = t.to(B.Companion.getFillWidth(), w2);
        }
        else {
            w w3 = SizeKt.fillMaxHeight$default(w0, 0.0f, 1, null);
            pair0 = t.to(B.Companion.getFillHeight(), w3);
        }
        Object object6 = pair0.component1();
        Object object7 = pair0.component2();
        s2.startReplaceGroup(977790298);
        if(z) {
            w w4 = w0.graphicsLayer-Ap8cVGQ$default(((w)object7), PinchZoomImageKt.PinchZoomImage$lambda$3(((D0)object1)), PinchZoomImageKt.PinchZoomImage$lambda$3(((D0)object1)), 0.0f, i.getX-impl(PinchZoomImageKt.PinchZoomImage$lambda$7(((D0)object2))), i.getY-impl(PinchZoomImageKt.PinchZoomImage$lambda$7(((D0)object2))), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFE4, null);
            s2.startReplaceGroup(977790561);
            boolean z2 = s2.changed(((D0)object3));
            Object object8 = s2.rememberedValue();
            if(z2 || object8 == n0.getEmpty()) {
                object8 = new l(((D0)object5), ((D0)object4), ((D0)object3)) {
                    final D0 $currentBounds$delegate;
                    final D0 $originBounds$delegate;
                    final D0 $parentSize$delegate;

                    {
                        this.$parentSize$delegate = d00;
                        this.$originBounds$delegate = d01;
                        this.$currentBounds$delegate = d02;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((N)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(N n0) {
                        O.l l0;
                        A.checkNotNullParameter(n0, "it");
                        D0 d00 = this.$parentSize$delegate;
                        N n1 = n0.getParentLayoutCoordinates();
                        if(n1 == null) {
                            l0 = O.l.Companion.getZero();
                        }
                        else {
                            l0 = O.boundsInParent(n1);
                            if(l0 == null) {
                                l0 = O.l.Companion.getZero();
                            }
                        }
                        PinchZoomImageKt.access$PinchZoomImage$lambda$18(d00, l0);
                        if(A.areEqual(PinchZoomImageKt.access$PinchZoomImage$lambda$14(this.$originBounds$delegate), O.l.Companion.getZero())) {
                            O.l l1 = O.boundsInParent(n0);
                            PinchZoomImageKt.access$PinchZoomImage$lambda$15(this.$originBounds$delegate, l1);
                        }
                        O.l l2 = O.boundsInParent(n0);
                        PinchZoomImageKt.access$PinchZoomImage$lambda$12(this.$currentBounds$delegate, l2);
                    }
                };
                s2.updateRememberedValue(object8);
            }
            s2.endReplaceGroup();
            w w5 = androidx.compose.ui.layout.D0.onPlaced(w4, ((l)object8));
            L l3 = L.INSTANCE;
            s2.startReplaceGroup(977790830);
            boolean z3 = s2.changed(((D0)object1));
            boolean z4 = s2.changed(((D0)object3));
            boolean z5 = s2.changed(((D0)object2));
            Object object9 = s2.rememberedValue();
            if((z3 | z4 | z5) != 0 || object9 == n0.getEmpty()) {
                object9 = new p(5.0f, ((D0)object1), ((D0)object5), ((D0)object3), ((D0)object4), ((D0)object2), null) {
                    final D0 $currentBounds$delegate;
                    final float $maxScale;
                    final D0 $originBounds$delegate;
                    final D0 $parentSize$delegate;
                    final D0 $scale$delegate;
                    final D0 $translation$delegate;
                    private Object L$0;
                    int label;

                    {
                        this.$maxScale = f;
                        this.$scale$delegate = d00;
                        this.$parentSize$delegate = d01;
                        this.$currentBounds$delegate = d02;
                        this.$originBounds$delegate = d03;
                        this.$translation$delegate = d04;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new com.kakao.kandinsky.preview.PinchZoomImageKt.PinchZoomImage.zoomModifier.2.1(this.$maxScale, this.$scale$delegate, this.$parentSize$delegate, this.$currentBounds$delegate, this.$originBounds$delegate, this.$translation$delegate, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((com.kakao.kandinsky.preview.PinchZoomImageKt.PinchZoomImage.zoomModifier.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                com.kakao.kandinsky.preview.PinchZoomImageKt.PinchZoomImage.zoomModifier.2.1.1 pinchZoomImageKt$PinchZoomImage$zoomModifier$2$1$10 = new U7.r(this.$scale$delegate, this.$parentSize$delegate, this.$currentBounds$delegate, this.$originBounds$delegate, this.$translation$delegate) {
                                    final D0 $currentBounds$delegate;
                                    final float $maxScale;
                                    final D0 $originBounds$delegate;
                                    final D0 $parentSize$delegate;
                                    final D0 $scale$delegate;
                                    final D0 $translation$delegate;

                                    {
                                        this.$maxScale = f;
                                        this.$scale$delegate = d00;
                                        this.$parentSize$delegate = d01;
                                        this.$currentBounds$delegate = d02;
                                        this.$originBounds$delegate = d03;
                                        this.$translation$delegate = d04;
                                        super(4);
                                    }

                                    @Override  // U7.r
                                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                                        this.invoke-jyLRC_s(((i)object0).unbox-impl(), ((i)object1).unbox-impl(), ((Number)object2).floatValue(), ((Number)object3).floatValue());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-jyLRC_s(long v, long v1, float f, float f1) {
                                        float f2 = Z7.B.coerceIn(PinchZoomImageKt.access$PinchZoomImage$lambda$3(this.$scale$delegate) * f, 1.0f, this.$maxScale);
                                        float f3 = f2 - PinchZoomImageKt.access$PinchZoomImage$lambda$3(this.$scale$delegate);
                                        long v2 = f3 == 0.0f ? PinchZoomImageKt.access$moveImage-YqVAtuI(PinchZoomImageKt.access$PinchZoomImage$lambda$3(this.$scale$delegate), v1, PinchZoomImageKt.access$PinchZoomImage$lambda$17(this.$parentSize$delegate), PinchZoomImageKt.access$PinchZoomImage$lambda$11(this.$currentBounds$delegate), PinchZoomImageKt.access$PinchZoomImage$lambda$14(this.$originBounds$delegate)) : PinchZoomImageKt.access$scaleAndMoveImage-pGV3PM0(f3, f2, v, PinchZoomImageKt.access$PinchZoomImage$lambda$7(this.$translation$delegate), PinchZoomImageKt.access$PinchZoomImage$lambda$11(this.$currentBounds$delegate), PinchZoomImageKt.access$PinchZoomImage$lambda$14(this.$originBounds$delegate));
                                        PinchZoomImageKt.access$PinchZoomImage$lambda$4(this.$scale$delegate, f2);
                                        long v3 = i.plus-MK-Hz9U(PinchZoomImageKt.access$PinchZoomImage$lambda$7(this.$translation$delegate), v2);
                                        PinchZoomImageKt.access$PinchZoomImage$lambda$8(this.$translation$delegate, v3);
                                    }
                                };
                                this.label = 1;
                                return TransformGestureDetectorKt.detectTransformGestures$default(h0, false, pinchZoomImageKt$PinchZoomImage$zoomModifier$2$1$10, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
                s2.updateRememberedValue(object9);
            }
            s2.endReplaceGroup();
            w6 = Q.pointerInput(w5, l3, ((p)object9));
        }
        else {
            w6 = (w)object7;
        }
        s2.endReplaceGroup();
        ImageKt.Image-5h-nEew(a00, s1, w6, null, ((B)object6), 0.0f, null, 0, s2, v >> 6 & 0x70 | 8, 0xE8);
        if(z && (PinchZoomImageKt.PinchZoomImage$lambda$3(((D0)object1)) != 1.0f || !i.equals-impl0(PinchZoomImageKt.PinchZoomImage$lambda$7(((D0)object2)), i.Companion.getZero-F1C5BW0()))) {
            w w7 = PaddingKt.padding-qDBjuR0$default(w1, 0.0f, 0.0f, 10.0f, 10.0f, 3, null);
            s2.startReplaceGroup(0x3A47ED40);
            boolean z6 = s2.changed(((D0)object1));
            boolean z7 = s2.changed(((D0)object2));
            Object object10 = s2.rememberedValue();
            if((z6 | z7) != 0 || object10 == n0.getEmpty()) {
                object10 = new U7.a(((D0)object1), ((D0)object2)) {
                    final D0 $scale$delegate;
                    final D0 $translation$delegate;

                    {
                        this.$scale$delegate = d00;
                        this.$translation$delegate = d01;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        PinchZoomImageKt.access$PinchZoomImage$lambda$4(this.$scale$delegate, 1.0f);
                        PinchZoomImageKt.access$PinchZoomImage$lambda$8(this.$translation$delegate, i.Companion.getZero-F1C5BW0());
                    }
                };
                s2.updateRememberedValue(object10);
            }
            s2.endReplaceGroup();
            ButtonKt.Button(((U7.a)object10), w7, false, null, null, null, null, null, null, ComposableSingletons.PinchZoomImageKt.INSTANCE.getLambda-1$preview_release(), s2, 0x30000000, 508);
        }
        u1 u10 = s2.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, w1, a00, s1, l0, l1, l2, z, v, v1) {
                final int $$changed;
                final int $$default;
                final A0 $bitmap;
                final w $buttonModifier;
                final String $contentDescription;
                final boolean $isZoomPossible;
                final w $modifier;
                final l $setBounds;
                final l $setScale;
                final l $setTranslation;

                {
                    this.$modifier = w0;
                    this.$buttonModifier = w1;
                    this.$bitmap = a00;
                    this.$contentDescription = s;
                    this.$setScale = l0;
                    this.$setTranslation = l1;
                    this.$setBounds = l2;
                    this.$isZoomPossible = z;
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
                    PinchZoomImageKt.PinchZoomImage(this.$modifier, this.$buttonModifier, this.$bitmap, this.$contentDescription, this.$setScale, this.$setTranslation, this.$setBounds, this.$isZoomPossible, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final O.l PinchZoomImage$lambda$11(D0 d00) {
        return (O.l)d00.getValue();
    }

    private static final void PinchZoomImage$lambda$12(D0 d00, O.l l0) {
        d00.setValue(l0);
    }

    private static final O.l PinchZoomImage$lambda$14(D0 d00) {
        return (O.l)d00.getValue();
    }

    private static final void PinchZoomImage$lambda$15(D0 d00, O.l l0) {
        d00.setValue(l0);
    }

    private static final O.l PinchZoomImage$lambda$17(D0 d00) {
        return (O.l)d00.getValue();
    }

    private static final void PinchZoomImage$lambda$18(D0 d00, O.l l0) {
        d00.setValue(l0);
    }

    private static final float PinchZoomImage$lambda$3(D0 d00) {
        return ((Number)d00.getValue()).floatValue();
    }

    private static final void PinchZoomImage$lambda$4(D0 d00, float f) {
        d00.setValue(f);
    }

    private static final long PinchZoomImage$lambda$7(D0 d00) {
        return ((i)d00.getValue()).unbox-impl();
    }

    private static final void PinchZoomImage$lambda$8(D0 d00, long v) {
        d00.setValue(i.box-impl(v));
    }

    public static final O.l access$PinchZoomImage$lambda$11(D0 d00) {
        return PinchZoomImageKt.PinchZoomImage$lambda$11(d00);
    }

    public static final void access$PinchZoomImage$lambda$12(D0 d00, O.l l0) {
        PinchZoomImageKt.PinchZoomImage$lambda$12(d00, l0);
    }

    public static final O.l access$PinchZoomImage$lambda$14(D0 d00) {
        return PinchZoomImageKt.PinchZoomImage$lambda$14(d00);
    }

    public static final void access$PinchZoomImage$lambda$15(D0 d00, O.l l0) {
        PinchZoomImageKt.PinchZoomImage$lambda$15(d00, l0);
    }

    public static final O.l access$PinchZoomImage$lambda$17(D0 d00) {
        return PinchZoomImageKt.PinchZoomImage$lambda$17(d00);
    }

    public static final void access$PinchZoomImage$lambda$18(D0 d00, O.l l0) {
        PinchZoomImageKt.PinchZoomImage$lambda$18(d00, l0);
    }

    public static final float access$PinchZoomImage$lambda$3(D0 d00) {
        return PinchZoomImageKt.PinchZoomImage$lambda$3(d00);
    }

    public static final void access$PinchZoomImage$lambda$4(D0 d00, float f) {
        PinchZoomImageKt.PinchZoomImage$lambda$4(d00, f);
    }

    public static final long access$PinchZoomImage$lambda$7(D0 d00) {
        return PinchZoomImageKt.PinchZoomImage$lambda$7(d00);
    }

    public static final void access$PinchZoomImage$lambda$8(D0 d00, long v) {
        PinchZoomImageKt.PinchZoomImage$lambda$8(d00, v);
    }

    public static final long access$moveImage-YqVAtuI(float f, long v, O.l l0, O.l l1, O.l l2) {
        return PinchZoomImageKt.moveImage-YqVAtuI(f, v, l0, l1, l2);
    }

    public static final long access$scaleAndMoveImage-pGV3PM0(float f, float f1, long v, long v1, O.l l0, O.l l1) {
        return PinchZoomImageKt.scaleAndMoveImage-pGV3PM0(f, f1, v, v1, l0, l1);
    }

    public static final Pair getIncrements(O.l l0, float f) {
        A.checkNotNullParameter(l0, "originRect");
        float[] arr_f = I0.constructor-impl$default(null, 1, null);
        I0.scale-impl$default(arr_f, f, f, 0.0f, 4, null);
        O.l l1 = I0.map-impl(arr_f, l0);
        int v = Float.compare(f, 0.0f);
        float f1 = l1.getWidth();
        if(v <= 0) {
            f1 = -f1;
        }
        float f2 = l1.getHeight();
        return v <= 0 ? t.to(((float)(f1 / 2.0f)), ((float)(-f2 / 2.0f))) : t.to(((float)(f1 / 2.0f)), ((float)(f2 / 2.0f)));
    }

    private static final long moveImage-YqVAtuI(float f, long v, O.l l0, O.l l1, O.l l2) {
        float f2;
        if(f == 1.0f) {
            l1 = l2;
        }
        float f1 = 0.0f;
        if(i.getX-impl(v) <= 0.0f || l1.getLeft() >= 0.0f) {
            f2 = i.getX-impl(v) >= 0.0f || l1.getRight() <= l0.getRight() ? 0.0f : Float.max(l0.getRight() + -l1.getRight(), i.getX-impl(v) * f);
        }
        else {
            f2 = Float.min(-l1.getLeft(), i.getX-impl(v) * f);
        }
        if(i.getY-impl(v) > 0.0f && l1.getTop() < 0.0f) {
            return j.Offset(f2, Float.min(-l1.getTop(), i.getY-impl(v) * f));
        }
        if(i.getY-impl(v) < 0.0f && l1.getBottom() > l0.getBottom()) {
            f1 = Float.max(l0.getBottom() + -l1.getBottom(), i.getY-impl(v) * f);
        }
        return j.Offset(f2, f1);
    }

    private static final long scaleAndMoveImage-pGV3PM0(float f, float f1, long v, long v1, O.l l0, O.l l1) {
        Pair pair0 = PinchZoomImageKt.getIncrements(l1, f);
        float f2 = ((Number)pair0.component1()).floatValue();
        float f3 = ((Number)pair0.component2()).floatValue();
        O.l l2 = new O.l(l0.getLeft() - f2, l0.getTop() - f3, l0.getRight() + f2, l0.getBottom() + f3);
        if(f1 == 1.0f) {
            return j.Offset(-i.getX-impl(v1), -i.getY-impl(v1));
        }
        if(f > 0.0f) {
            return j.Offset((1.0f - i.getX-impl(v) / i.getX-impl(l1.getCenter-F1C5BW0())) * f2, (1.0f - i.getY-impl(v) / i.getY-impl(l1.getCenter-F1C5BW0())) * f3);
        }
        float f4 = i.getX-impl(l1.getCenter-F1C5BW0()) - i.getX-impl(l2.getCenter-F1C5BW0());
        float f5 = i.getY-impl(l1.getCenter-F1C5BW0()) - i.getY-impl(l2.getCenter-F1C5BW0());
        if(Math.abs(f4) < Math.abs(f2)) {
            f2 = f4;
        }
        else if(f4 >= 0.0f) {
            f2 = -f2;
        }
        if(Math.abs(f5) < Math.abs(f3)) {
            return j.Offset(f2, f5);
        }
        if(f5 >= 0.0f) {
            f3 = -f3;
        }
        return j.Offset(f2, f3);
    }
}

