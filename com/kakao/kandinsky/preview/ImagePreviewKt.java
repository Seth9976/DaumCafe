package com.kakao.kandinsky.preview;

import D8.e;
import O.i;
import O.l;
import U7.a;
import U7.p;
import android.graphics.Matrix;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Decoration.Relative;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.gesture.GestureInteractionKt;
import com.kakao.kandinsky.preview.ui.PreviewTextureLoader;
import com.kakao.kandinsky.preview.ui.PreviewTextureViewKt;
import com.kakao.kandinsky.utils.MatrixValues;
import java.util.Comparator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A¡\u0001\u0010\u0019\u001A\u00020\u00112\u0006\u0010\u0001\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\n2$\u0010\u0012\u001A \u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\f2\u001E\u0010\u0015\u001A\u001A\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00132\u0012\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001A\u001A5\u0010\u001F\u001A\u00020\u00112\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u001B\u001A\u00020\r2\u0006\u0010\u001C\u001A\u00020\u00102\f\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00110\u001DH\u0003¢\u0006\u0004\b\u001F\u0010 \u001A\u001B\u0010\"\u001A\u00020!*\u00020!2\u0006\u0010\u001C\u001A\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006\'²\u0006\f\u0010%\u001A\u00020$8\nX\u008A\u0084\u0002²\u0006\f\u0010&\u001A\u00020\u00108\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/preview/PreviewUiState;", "previewUiState", "Lcom/kakao/kandinsky/preview/PreviewAnimator;", "previewAnimator", "Lcom/kakao/kandinsky/preview/ui/PreviewTextureLoader;", "previewTextureLoader", "Lcom/kakao/kandinsky/preview/DimState;", "dimState", "", "gestureEnabled", "Lcom/kakao/kandinsky/preview/PreviewGestureController;", "gestureController", "Lkotlin/Function4;", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "Lcom/kakao/kandinsky/utils/MatrixValues;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "LO/l;", "Lkotlin/L;", "decorationContent", "Lkotlin/Function3;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Relative;", "relativeDecorationContent", "Lkotlin/Function1;", "LO/i;", "onClickEmptyArea", "ImagePreview", "(Lcom/kakao/kandinsky/preview/PreviewUiState;Lcom/kakao/kandinsky/preview/PreviewAnimator;Lcom/kakao/kandinsky/preview/ui/PreviewTextureLoader;Lcom/kakao/kandinsky/preview/DimState;ZLcom/kakao/kandinsky/preview/PreviewGestureController;LU7/t;LU7/s;LU7/l;Landroidx/compose/runtime/o;II)V", "status", "rect", "Lkotlin/Function0;", "content", "ClippedBox", "(Lcom/kakao/kandinsky/preview/DimState;Lcom/kakao/kandinsky/decoration/DecorationStatus;LO/l;LU7/p;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/ui/w;", "clipToRect", "(Landroidx/compose/ui/w;LO/l;)Landroidx/compose/ui/w;", "Lcom/kakao/kandinsky/preview/ImagePreviewGestureInteraction;", "gestureInteraction", "relativeRect", "preview_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ImagePreviewKt {
    private static final void ClippedBox(DimState dimState0, DecorationStatus decorationStatus0, l l0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x467A297E);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(dimState0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(decorationStatus0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(l0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = dimState0 == DimState.None || decorationStatus0 == DecorationStatus.Selected ? t0 : ImagePreviewKt.clipToRect(t0, l0);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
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
            p p1 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p1);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            p0.invoke(((s)o1), ((int)(v1 >> 9 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(dimState0, decorationStatus0, l0, p0, v) {
                final int $$changed;
                final p $content;
                final DimState $dimState;
                final l $rect;
                final DecorationStatus $status;

                {
                    this.$dimState = dimState0;
                    this.$status = decorationStatus0;
                    this.$rect = l0;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ImagePreviewKt.access$ClippedBox(this.$dimState, this.$status, this.$rect, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void ImagePreview(PreviewUiState previewUiState0, PreviewAnimator previewAnimator0, PreviewTextureLoader previewTextureLoader0, DimState dimState0, boolean z, PreviewGestureController previewGestureController0, U7.t t0, U7.s s0, U7.l l0, o o0, int v, int v1) {
        PreviewAnimator previewAnimator2;
        DimState dimState2;
        boolean z2;
        PreviewGestureController previewGestureController1;
        int v13;
        PreviewGestureController previewGestureController4;
        PreviewGestureController previewGestureController3;
        PreviewGestureController previewGestureController2;
        boolean z1;
        DimState dimState1;
        int v3;
        PreviewAnimator previewAnimator1;
        int v2;
        A.checkNotNullParameter(previewUiState0, "previewUiState");
        A.checkNotNullParameter(previewTextureLoader0, "previewTextureLoader");
        A.checkNotNullParameter(t0, "decorationContent");
        A.checkNotNullParameter(s0, "relativeDecorationContent");
        A.checkNotNullParameter(l0, "onClickEmptyArea");
        o o1 = ((s)o0).startRestartGroup(0x3706904A);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? v | (((s)o1).changed(previewUiState0) ? 4 : 2) : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x70) == 0) {
            if((v1 & 2) == 0) {
                previewAnimator1 = previewAnimator0;
                v3 = ((s)o1).changed(previewAnimator1) ? 0x20 : 16;
            }
            else {
                previewAnimator1 = previewAnimator0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            previewAnimator1 = previewAnimator0;
        }
        int v4 = v2;
        if((v1 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v4 |= (((s)o1).changed(previewTextureLoader0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v4 |= 0xC00;
            dimState1 = dimState0;
        }
        else if((v & 0x1C00) == 0) {
            dimState1 = dimState0;
            v4 |= (((s)o1).changed(dimState1) ? 0x800 : 0x400);
        }
        else {
            dimState1 = dimState0;
        }
        if((16 & v1) != 0) {
            v4 |= 0x6000;
            z1 = z;
        }
        else if((0xE000 & v) == 0) {
            z1 = z;
            v4 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v & 0x70000) == 0) {
            v4 |= (((s)o1).changed(previewGestureController0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((0x380000 & v) == 0) {
            v4 |= (((s)o1).changedInstance(t0) ? 0x100000 : 0x80000);
        }
        if((0x80 & v1) != 0) {
            v4 |= 0xC00000;
        }
        else if((0x1C00000 & v) == 0) {
            v4 |= (((s)o1).changedInstance(s0) ? 0x800000 : 0x400000);
        }
        if((0x100 & v1) != 0) {
            v4 |= 0x6000000;
        }
        else if((v & 0xE000000) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x4000000 : 0x2000000);
        }
        if((0xB6DB6DB & v4) != 0x2492492 || !((s)o1).getSkipping()) {
            s s1 = (s)o1;
            s1.startDefaults();
            if((v & 1) == 0 || s1.getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                    previewAnimator1 = new PreviewAnimator();
                }
                if((v1 & 8) != 0) {
                    dimState1 = DimState.Decoration;
                }
                if((16 & v1) != 0) {
                    z1 = true;
                }
                if((v1 & 0x20) == 0) {
                    previewGestureController2 = previewGestureController0;
                }
                else {
                    s1.startReplaceGroup(-890401548);
                    Object object0 = s1.rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = new PreviewGestureController();
                        s1.updateRememberedValue(object0);
                    }
                    s1.endReplaceGroup();
                    previewGestureController2 = (PreviewGestureController)object0;
                }
            }
            else {
                s1.skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                previewGestureController2 = previewGestureController0;
            }
            z2 = z1;
            s1.endDefaults();
            s1.startReplaceGroup(-890401215);
            int v5 = v4 & 0x70 ^ 0x30;
            int v6 = (v5 <= 0x20 || !s1.changed(previewAnimator1)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            Object object1 = s1.rememberedValue();
            if((v6 | ((v4 & 0x70000) == 0x20000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                previewAnimator1.updateGestureMatrix(previewGestureController2.getGestureMatrix(), true);
                object1 = N1.derivedStateOf(new a(previewGestureController2, previewAnimator1) {
                    final PreviewGestureController $gestureController;
                    final PreviewAnimator $previewAnimator;

                    {
                        this.$gestureController = previewGestureController0;
                        this.$previewAnimator = previewAnimator0;
                        super(0);
                    }

                    public final ImagePreviewGestureInteraction invoke() {
                        return new ImagePreviewGestureInteraction(this.$gestureController, this.$previewAnimator);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s1.updateRememberedValue(object1);
            }
            s1.endReplaceGroup();
            String s2 = previewUiState0.getPhoto().getOriginalUri();
            s1.startReplaceGroup(-890400914);
            int v7 = (v5 <= 0x20 || !s1.changed(previewAnimator1)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            Object object2 = s1.rememberedValue();
            if((v7 | ((v4 & 14) == 4 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new p(previewAnimator1, previewUiState0, null) {
                    final PreviewAnimator $previewAnimator;
                    final PreviewUiState $previewUiState;
                    int label;

                    {
                        this.$previewAnimator = previewAnimator0;
                        this.$previewUiState = previewUiState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.2.1(this.$previewAnimator, this.$previewUiState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        Matrix matrix0 = this.$previewUiState.getPreviewMatrix();
                        l l0 = this.$previewUiState.getContentBounds();
                        this.$previewAnimator.init(matrix0, l0);
                        return L.INSTANCE;
                    }
                };
                s1.updateRememberedValue(object2);
            }
            s1.endReplaceGroup();
            EffectsKt.LaunchedEffect(s2, ((p)object2), s1, 0x40);
            Matrix matrix0 = previewUiState0.getPreviewMatrix();
            s1.startReplaceGroup(0xCAED9001);
            int v8 = (v5 <= 0x20 || !s1.changed(previewAnimator1)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            Object object3 = s1.rememberedValue();
            if((v8 | ((v4 & 14) == 4 ? 1 : 0)) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new p(previewAnimator1, previewUiState0, null) {
                    final PreviewAnimator $previewAnimator;
                    final PreviewUiState $previewUiState;
                    int label;

                    {
                        this.$previewAnimator = previewAnimator0;
                        this.$previewUiState = previewUiState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.3.1(this.$previewAnimator, this.$previewUiState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        Matrix matrix0 = this.$previewUiState.getPreviewMatrix();
                        this.$previewAnimator.updateAbsoluteMatrix(matrix0);
                        return L.INSTANCE;
                    }
                };
                s1.updateRememberedValue(object3);
            }
            s1.endReplaceGroup();
            EffectsKt.LaunchedEffect(matrix0, ((p)object3), s1, 72);
            O.r r0 = O.r.box-impl(previewUiState0.getPhoto().getCropSize-NH-jbRc());
            Matrix matrix1 = previewUiState0.getDisplayMatrix();
            s1.startReplaceGroup(-890400584);
            int v9 = (v5 <= 0x20 || !s1.changed(previewAnimator1)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            Object object4 = s1.rememberedValue();
            if((v9 | ((v4 & 14) == 4 ? 1 : 0) | ((v4 & 0x70000) == 0x20000 ? 1 : 0)) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new p(previewAnimator1, previewUiState0, previewGestureController2, null) {
                    final PreviewGestureController $gestureController;
                    final PreviewAnimator $previewAnimator;
                    final PreviewUiState $previewUiState;
                    int label;

                    {
                        this.$previewAnimator = previewAnimator0;
                        this.$previewUiState = previewUiState0;
                        this.$gestureController = previewGestureController0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.4.1(this.$previewAnimator, this.$previewUiState, this.$gestureController, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        long v = this.$previewUiState.getPhoto().getCropSize-NH-jbRc();
                        Matrix matrix0 = this.$previewUiState.getDisplayMatrix();
                        this.$previewAnimator.updateRelativeMatrix-TmRCtEA(v, matrix0);
                        l l0 = this.$previewUiState.getDisplayCropRect();
                        this.$gestureController.updateDisplayInfo(l0);
                        return L.INSTANCE;
                    }
                };
                s1.updateRememberedValue(object4);
            }
            s1.endReplaceGroup();
            EffectsKt.LaunchedEffect(previewGestureController2, r0, matrix1, ((p)object4), s1, v4 >> 15 & 14 | 0x1200);
            int v10 = v4 >> 3 & 14;
            w w0 = previewAnimator1.gestureModifier(s1, v10);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v11 = k.getCurrentCompositeKeyHash(s1, 0);
            F f0 = s1.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s1, w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            androidx.compose.ui.d d0 = g.Companion;
            a a0 = f1.getConstructor();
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
            p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting()) {
                previewGestureController3 = previewGestureController2;
                z.w(v11, s1, v11, p0);
            }
            else {
                previewGestureController3 = previewGestureController2;
                if(!A.areEqual(s1.rememberedValue(), v11)) {
                    z.w(v11, s1, v11, p0);
                }
            }
            Updater.set-impl(s1, w1, f1.getSetModifier());
            Pair pair0 = previewAnimator1.absoluteMatrixAndModifier(s1, v10);
            e e0 = ((MatrixValues)pair0.component1()).unbox-impl();
            w w2 = (w)pair0.component2();
            a2 a20 = previewAnimator1.animatedRelativeRect(s1, v10);
            t t1 = w.Companion;
            w w3 = dimState1 == DimState.None ? t1 : ImagePreviewKt.clipToRect(t1, ImagePreviewKt.ImagePreview$lambda$12$lambda$6(a20));
            w w4 = z2 ? GestureInteractionKt.gesture(t1, ImagePreviewKt.ImagePreview$lambda$2(((a2)object1))) : t1;
            w w5 = androidx.compose.ui.draw.f.clipToBounds(SizeKt.fillMaxSize$default(w3.then(w4), 0.0f, 1, null));
            s1.startReplaceGroup(0xF6A69B56);
            Object object5 = s1.rememberedValue();
            if((((v4 & 0x70000) == 0x20000 ? 1 : 0) | ((v4 & 0xE000000) == 0x4000000 ? 1 : 0)) != 0 || object5 == o.Companion.getEmpty()) {
                previewGestureController4 = previewGestureController3;
                object5 = new p(previewGestureController4, l0, null) {
                    final PreviewGestureController $gestureController;
                    final U7.l $onClickEmptyArea;
                    private Object L$0;
                    int label;

                    {
                        this.$gestureController = previewGestureController0;
                        this.$onClickEmptyArea = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.5.1.1(this.$gestureController, this.$onClickEmptyArea, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.5.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.5.1.1.1 imagePreviewKt$ImagePreview$5$1$1$10 = new U7.l() {
                                    final PreviewGestureController $gestureController;

                                    {
                                        this.$gestureController = previewGestureController0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        this.$gestureController.resetGesture();
                                    }
                                };
                                com.kakao.kandinsky.preview.ImagePreviewKt.ImagePreview.5.1.1.2 imagePreviewKt$ImagePreview$5$1$1$20 = new U7.l() {
                                    final U7.l $onClickEmptyArea;

                                    {
                                        this.$onClickEmptyArea = l0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        i i0 = i.box-impl(v);
                                        this.$onClickEmptyArea.invoke(i0);
                                    }
                                };
                                this.label = 1;
                                return TapGestureDetectorKt.detectTapGestures$default(h0, imagePreviewKt$ImagePreview$5$1$1$10, null, null, imagePreviewKt$ImagePreview$5$1$1$20, this, 6, null) == object1 ? object1 : L.INSTANCE;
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
                s1.updateRememberedValue(object5);
            }
            else {
                previewGestureController4 = previewGestureController3;
            }
            s1.endReplaceGroup();
            w w6 = Q.pointerInput(w5, previewGestureController4, ((p)object5)).then(w2);
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v12 = k.getCurrentCompositeKeyHash(s1, 0);
            F f2 = s1.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s1, w6);
            a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p1 = z.e(f1, s1, n01, s1, f2);
            if(s1.getInserting()) {
                v13 = v4;
                z.w(v12, s1, v12, p1);
            }
            else {
                v13 = v4;
                if(!A.areEqual(s1.rememberedValue(), v12)) {
                    z.w(v12, s1, v12, p1);
                }
            }
            Updater.set-impl(s1, w7, f1.getSetModifier());
            PreviewTextureViewKt.PreviewTextureView(t1, previewTextureLoader0, previewUiState0.getPhoto(), s1, v4 >> 3 & 0x70 | 6, 0);
            s1.endNode();
            s1.startReplaceGroup(0xF6A69D7C);
            for(Object object6: s0.sortedWith(previewUiState0.getPhoto().getDecorationList(), new Comparator() {
                {
                    super();
                }

                @Override
                public final int compare(Object object0, Object object1) {
                    boolean z = false;
                    Boolean boolean0 = Boolean.valueOf(!(((Absolute)object0) instanceof Blur) && !(((Absolute)object0) instanceof Mosaic));
                    if(!(((Absolute)object1) instanceof Blur) && !(((Absolute)object1) instanceof Mosaic)) {
                        z = true;
                    }
                    return M7.e.compareValues(boolean0, Boolean.valueOf(z));
                }
            })) {
                s1.startMovableGroup(0xEA743BC5, ((Absolute)object6).getNo());
                DecorationStatus decorationStatus0 = previewUiState0.getDecorationStatus(((Absolute)object6));
                ImagePreviewKt.ClippedBox(dimState1, decorationStatus0, ImagePreviewKt.ImagePreview$lambda$12$lambda$6(a20), b.rememberComposableLambda(-1939580827, true, new p(t0, decorationStatus0, e0, ((Absolute)object6), a20) {
                    final Absolute $decoration;
                    final U7.t $decorationContent;
                    final e $previewMatrixValues;
                    final a2 $relativeRect$delegate;
                    final DecorationStatus $status;

                    {
                        this.$decorationContent = t0;
                        this.$status = decorationStatus0;
                        this.$previewMatrixValues = e0;
                        this.$decoration = decoration$Absolute0;
                        this.$relativeRect$delegate = a20;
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
                        MatrixValues matrixValues0 = MatrixValues.box-impl(this.$previewMatrixValues);
                        l l0 = ImagePreviewKt.access$ImagePreview$lambda$12$lambda$6(this.$relativeRect$delegate);
                        this.$decorationContent.invoke(this.$status, matrixValues0, this.$decoration, l0, o0, 0);
                    }
                }, s1, 54), s1, v13 >> 9 & 14 | 0xC00);
                s1.endMovableGroup();
            }
            s1.endReplaceGroup();
            s1.startReplaceGroup(-890398828);
            for(Object object7: h0.listOfNotNull(new Relative[]{previewUiState0.getPhoto().getBorder(), previewUiState0.getPhoto().getSignature()})) {
                DecorationStatus decorationStatus1 = previewUiState0.getDecorationStatus(((Relative)object7));
                ImagePreviewKt.ClippedBox(dimState1, decorationStatus1, ImagePreviewKt.ImagePreview$lambda$12$lambda$6(a20), b.rememberComposableLambda(1091067486, true, new p(s0, decorationStatus1, ((Relative)object7), a20) {
                    final Relative $it;
                    final U7.s $relativeDecorationContent;
                    final a2 $relativeRect$delegate;
                    final DecorationStatus $status;

                    {
                        this.$relativeDecorationContent = s0;
                        this.$status = decorationStatus0;
                        this.$it = decoration$Relative0;
                        this.$relativeRect$delegate = a20;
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
                        l l0 = ImagePreviewKt.access$ImagePreview$lambda$12$lambda$6(this.$relativeRect$delegate);
                        this.$relativeDecorationContent.invoke(this.$status, this.$it, l0, o0, 0);
                    }
                }, s1, 54), s1, v13 >> 9 & 14 | 0xC00);
            }
            boolean z3 = !z.B(s1);
            dimState2 = dimState1;
            previewGestureController1 = previewGestureController4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            previewGestureController1 = previewGestureController0;
            z2 = z1;
            dimState2 = dimState1;
        }
        previewAnimator2 = previewAnimator1;
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(previewUiState0, previewAnimator2, previewTextureLoader0, dimState2, z2, previewGestureController1, t0, s0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final U7.t $decorationContent;
                final DimState $dimState;
                final PreviewGestureController $gestureController;
                final boolean $gestureEnabled;
                final U7.l $onClickEmptyArea;
                final PreviewAnimator $previewAnimator;
                final PreviewTextureLoader $previewTextureLoader;
                final PreviewUiState $previewUiState;
                final U7.s $relativeDecorationContent;

                {
                    this.$previewUiState = previewUiState0;
                    this.$previewAnimator = previewAnimator0;
                    this.$previewTextureLoader = previewTextureLoader0;
                    this.$dimState = dimState0;
                    this.$gestureEnabled = z;
                    this.$gestureController = previewGestureController0;
                    this.$decorationContent = t0;
                    this.$relativeDecorationContent = s0;
                    this.$onClickEmptyArea = l0;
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
                    ImagePreviewKt.ImagePreview(this.$previewUiState, this.$previewAnimator, this.$previewTextureLoader, this.$dimState, this.$gestureEnabled, this.$gestureController, this.$decorationContent, this.$relativeDecorationContent, this.$onClickEmptyArea, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final l ImagePreview$lambda$12$lambda$6(a2 a20) {
        return (l)a20.getValue();
    }

    private static final ImagePreviewGestureInteraction ImagePreview$lambda$2(a2 a20) {
        return (ImagePreviewGestureInteraction)a20.getValue();
    }

    public static final void access$ClippedBox(DimState dimState0, DecorationStatus decorationStatus0, l l0, p p0, o o0, int v) {
        ImagePreviewKt.ClippedBox(dimState0, decorationStatus0, l0, p0, o0, v);
    }

    public static final l access$ImagePreview$lambda$12$lambda$6(a2 a20) {
        return ImagePreviewKt.ImagePreview$lambda$12$lambda$6(a20);
    }

    private static final w clipToRect(w w0, l l0) {
        return androidx.compose.ui.draw.i.drawWithContent(SizeKt.fillMaxSize$default(w0, 0.0f, 1, null), new U7.l(l0) {
            final l $rect;

            {
                this.$rect = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                A.checkNotNullParameter(f0, "$this$drawWithContent");
                T t0 = ((androidx.compose.ui.graphics.drawscope.b)f0.getDrawContext()).getCanvas();
                int v = Z.Companion.getIntersect-rtfAjoo();
                t0.clipRect-mtrdD-E(this.$rect, v);
                ((Y)f0).drawContent();
            }
        });
    }
}

