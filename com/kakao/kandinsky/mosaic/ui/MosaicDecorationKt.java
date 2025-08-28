package com.kakao.kandinsky.mosaic.ui;

import B.e;
import O.l;
import U7.a;
import U7.p;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Mosaic.Type;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.decoration.ControlKt;
import com.kakao.kandinsky.decoration.DecorationBoxKt;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.decoration.DecorationRect;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.Transform;
import com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001AH\u0010\u0010\u001A\u00020\r2\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000E\u0010\u000F\u001AB\u0010\u001B\u001A\u00020\r2\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001A\u001AB\u0010 \u001A\u00020\r2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u0017H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001E\u0010\u001F\u001AF\u0010(\u001A\u00020\r2\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\"\u001A\u00020!2\u0006\u0010\u0018\u001A\u00020\u00172\f\u0010$\u001A\b\u0012\u0004\u0012\u00020\r0#2\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\r0#H\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010\'\u001A1\u0010-\u001A\u00020\r2\u0006\u0010*\u001A\u00020)2\b\b\u0002\u0010,\u001A\u00020+2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0016\u001A\u00020\u0015H\u0003¢\u0006\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u00061²\u0006\f\u00100\u001A\u00020/8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/decoration/DecorationStatus;", "status", "Lcom/kakao/kandinsky/utils/MatrixValues;", "displayMatrixValues", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "decoration", "LO/l;", "displayRect", "Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;", "textureLoader", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decorationController", "Lkotlin/L;", "MosaicDecoration-w1lL6yk", "(Lcom/kakao/kandinsky/decoration/DecorationStatus;LD8/e;Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;LO/l;Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;Landroidx/compose/runtime/o;I)V", "MosaicDecoration", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "mosaic", "LO/r;", "size", "Landroid/graphics/Matrix;", "displayMatrix", "Lcom/kakao/kandinsky/decoration/DecorationRect;", "decorationRect", "MosaicContent-bHb6B40", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;JLO/l;Landroid/graphics/Matrix;Lcom/kakao/kandinsky/decoration/DecorationRect;Landroidx/compose/runtime/o;I)V", "MosaicContent", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "BlurDecoration-bHb6B40", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;JLO/l;Landroid/graphics/Matrix;Lcom/kakao/kandinsky/decoration/DecorationRect;Landroidx/compose/runtime/o;I)V", "BlurDecoration", "Lcom/kakao/kandinsky/mosaic/ui/ClipType;", "clipType", "Lkotlin/Function0;", "intersectClipContent", "differenceClipContent", "DecorationContainer-YLp_XPw", "(JLcom/kakao/kandinsky/mosaic/ui/ClipType;Lcom/kakao/kandinsky/decoration/DecorationRect;LU7/p;LU7/p;Landroidx/compose/runtime/o;I)V", "DecorationContainer", "Landroidx/compose/ui/graphics/A0;", "bitmap", "", "imageScale", "BitmapImage", "(Landroidx/compose/ui/graphics/A0;FLO/l;Landroid/graphics/Matrix;Landroidx/compose/runtime/o;II)V", "Landroidx/compose/ui/graphics/U0;", "path", "mosaic_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicDecorationKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;
        public static final int[] $EnumSwitchMapping$2;

        static {
            int[] arr_v = new int[Type.values().length];
            try {
                arr_v[Type.Circle.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[Type.Rectangle.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
            int[] arr_v1 = new int[com.kakao.kandinsky.core.kdphoto.Blur.Type.values().length];
            try {
                arr_v1[com.kakao.kandinsky.core.kdphoto.Blur.Type.Circle.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v1[com.kakao.kandinsky.core.kdphoto.Blur.Type.Rectangle.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$1 = arr_v1;
            int[] arr_v2 = new int[ClipType.values().length];
            try {
                arr_v2[ClipType.Circle.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v2[ClipType.Rectangle.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$2 = arr_v2;
        }
    }

    private static final void BitmapImage(A0 a00, float f, l l0, Matrix matrix0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x13DED829);
        float f1 = (v1 & 2) == 0 ? f : 1.0f;
        boolean z = false;
        w w0 = SizeKt.wrapContentSize$default(w.Companion, null, false, 3, null);
        ((s)o1).startReplaceGroup(0x91614B33);
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o1).changed(l0) || (v & 0x180) == 0x100) {
            z = true;
        }
        Object object0 = ((s)o1).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new U7.l(l0) {
                final l $displayRect;

                {
                    this.$displayRect = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((f)object0));
                    return L.INSTANCE;
                }

                public final void invoke(f f0) {
                    A.checkNotNullParameter(f0, "$this$drawWithContent");
                    T t0 = ((b)f0.getDrawContext()).getCanvas();
                    int v = Z.Companion.getIntersect-rtfAjoo();
                    t0.clipRect-mtrdD-E(this.$displayRect, v);
                    ((Y)f0).drawContent();
                }
            };
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceGroup();
        ImageKt.Image-5h-nEew(a00, null, w0.graphicsLayer(i.drawWithContent(w0, ((U7.l)object0)), new U7.l(matrix0, f1) {
            final Matrix $displayMatrix;
            final float $imageScale;

            {
                this.$displayMatrix = matrix0;
                this.$imageScale = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((x0)object0));
                return L.INSTANCE;
            }

            public final void invoke(x0 x00) {
                A.checkNotNullParameter(x00, "$this$graphicsLayer");
                Transform transform0 = MatrixTransformKt.getTransform(this.$displayMatrix);
                ((q1)x00).setTransformOrigin-__ExYCQ(K1.TransformOrigin(0.0f, 0.0f));
                ((q1)x00).setTranslationX(transform0.getTransitionX());
                ((q1)x00).setTranslationY(transform0.getTransitionY());
                ((q1)x00).setRotationZ(transform0.getRotateZ());
                ((q1)x00).setScaleX(transform0.getScaleX() * this.$imageScale);
                ((q1)x00).setScaleY(transform0.getScaleY() * this.$imageScale);
            }
        }), null, null, 0.0f, null, 0, ((s)o1), 56, 0xF8);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a00, f1, l0, matrix0, v, v1) {
                final int $$changed;
                final int $$default;
                final A0 $bitmap;
                final Matrix $displayMatrix;
                final l $displayRect;
                final float $imageScale;

                {
                    this.$bitmap = a00;
                    this.$imageScale = f;
                    this.$displayRect = l0;
                    this.$displayMatrix = matrix0;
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
                    MosaicDecorationKt.access$BitmapImage(this.$bitmap, this.$imageScale, this.$displayRect, this.$displayMatrix, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final void BlurDecoration-bHb6B40(Blur blur0, MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0, long v, l l0, Matrix matrix0, DecorationRect decorationRect0, o o0, int v1) {
        ClipType clipType0;
        o o1 = ((s)o0).startRestartGroup(0x90B1A9C6);
        switch(WhenMappings.$EnumSwitchMapping$1[blur0.getBlurType().ordinal()]) {
            case 1: {
                clipType0 = ClipType.Circle;
                break;
            }
            case 2: {
                clipType0 = ClipType.Rectangle;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        MosaicDecorationKt.DecorationContainer-YLp_XPw(v, clipType0, decorationRect0, androidx.compose.runtime.internal.b.rememberComposableLambda(0x973180E9, true, new p(mosaicAndBlurBitmapLoader0, l0, matrix0) {
            final Matrix $displayMatrix;
            final l $displayRect;
            final MosaicAndBlurBitmapLoader $textureLoader;

            {
                this.$textureLoader = mosaicAndBlurBitmapLoader0;
                this.$displayRect = l0;
                this.$displayMatrix = matrix0;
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
                Bitmap bitmap0 = this.$textureLoader.getBitmapExcludeSelected();
                if(bitmap0 == null) {
                    bitmap0 = this.$textureLoader.getFullBitmap();
                }
                if(bitmap0 != null) {
                    MosaicDecorationKt.access$BitmapImage(m.asImageBitmap(bitmap0), 2.0f, this.$displayRect, this.$displayMatrix, o0, 0x1038, 0);
                }
            }
        }, o1, 54), androidx.compose.runtime.internal.b.rememberComposableLambda(0x6E68FA48, true, new p(mosaicAndBlurBitmapLoader0, blur0, l0, matrix0) {
            final Blur $blur;
            final Matrix $displayMatrix;
            final l $displayRect;
            final MosaicAndBlurBitmapLoader $textureLoader;

            {
                this.$textureLoader = mosaicAndBlurBitmapLoader0;
                this.$blur = blur0;
                this.$displayRect = l0;
                this.$displayMatrix = matrix0;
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
                Bitmap bitmap0 = (Bitmap)this.$textureLoader.loadSelectedBitmap(null, this.$blur, o0, 0, 1).getValue();
                if(bitmap0 == null) {
                    bitmap0 = this.$textureLoader.getFullBitmap();
                }
                if(bitmap0 != null) {
                    MosaicDecorationKt.access$BitmapImage(m.asImageBitmap(bitmap0), 2.0f, this.$displayRect, this.$displayMatrix, o0, 0x1038, 0);
                }
            }
        }, o1, 54), o1, v1 >> 6 & 14 | 0x6C00 | v1 >> 9 & 0x380);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(blur0, mosaicAndBlurBitmapLoader0, v, l0, matrix0, decorationRect0, v1) {
                final int $$changed;
                final Blur $blur;
                final DecorationRect $decorationRect;
                final Matrix $displayMatrix;
                final l $displayRect;
                final long $size;
                final MosaicAndBlurBitmapLoader $textureLoader;

                {
                    this.$blur = blur0;
                    this.$textureLoader = mosaicAndBlurBitmapLoader0;
                    this.$size = v;
                    this.$displayRect = l0;
                    this.$displayMatrix = matrix0;
                    this.$decorationRect = decorationRect0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MosaicDecorationKt.access$BlurDecoration-bHb6B40(this.$blur, this.$textureLoader, this.$size, this.$displayRect, this.$displayMatrix, this.$decorationRect, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final void DecorationContainer-YLp_XPw(long v, ClipType clipType0, DecorationRect decorationRect0, p p0, p p1, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(1033291236);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changed(clipType0) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (((s)o1).changed(decorationRect0) ? 0x100 : 0x80);
        }
        if((v1 & 0x1C00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((0xE000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x4000 : 0x2000);
        }
        if((0xB6DB & v2) != 9362 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startReplaceGroup(-1007012575);
            Object object0 = s0.rememberedValue();
            if((((v2 & 14) == 4 ? 1 : 0) | ((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                U0 u00 = B.Path();
                l l0 = O.s.toRect-uvyYCjk(v).translate-k-4lQ0M(O.i.unaryMinus-F1C5BW0(O.s.getCenter-uvyYCjk(v)));
                switch(WhenMappings.$EnumSwitchMapping$2[clipType0.ordinal()]) {
                    case 1: {
                        U0.addOval$default(u00, l0, null, 2, null);
                        break;
                    }
                    case 2: {
                        U0.addRect$default(u00, l0, null, 2, null);
                    }
                }
                if(!(u00 instanceof r)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                ((r)u00).getInternalPath().transform(MatrixExtensionKt.buildMatrix$default(null, new U7.l(decorationRect0) {
                    final DecorationRect $decorationRect;

                    {
                        this.$decorationRect = decorationRect0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Matrix)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Matrix matrix0) {
                        A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                        matrix0.postScale(this.$decorationRect.getScale(), this.$decorationRect.getScale());
                        matrix0.postScale(O.i.getX-impl(this.$decorationRect.getFlip-F1C5BW0()), O.i.getY-impl(this.$decorationRect.getFlip-F1C5BW0()));
                        matrix0.postRotate(this.$decorationRect.getRotate());
                        matrix0.postTranslate(O.i.getX-impl(this.$decorationRect.getTransition-F1C5BW0()), O.i.getY-impl(this.$decorationRect.getTransition-F1C5BW0()));
                    }
                }, 1, null));
                object0 = S1.mutableStateOf$default(u00, null, 2, null);
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceGroup();
            t t0 = w.Companion;
            d d0 = g.Companion;
            w w0 = SizeKt.wrapContentSize(t0, d0.getTopStart(), true);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            e.B(f1, s0, w1, s0, -2061591989);
            boolean z = s0.changed(((D0)object0));
            Object object1 = s0.rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new U7.l(((D0)object0)) {
                    final D0 $path$delegate;

                    {
                        this.$path$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(f f0) {
                        A.checkNotNullParameter(f0, "$this$drawWithContent");
                        ((b)f0.getDrawContext()).getCanvas().clipPath-mtrdD-E(MosaicDecorationKt.access$DecorationContainer_YLp_XPw$lambda$2(this.$path$delegate), Z.Companion.getIntersect-rtfAjoo());
                        ((Y)f0).drawContent();
                    }
                };
                s0.updateRememberedValue(object1);
            }
            s0.endReplaceGroup();
            w w2 = i.drawWithContent(t0, ((U7.l)object1));
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p3);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            p0.invoke(s0, ((int)(v2 >> 9 & 14)));
            s0.endNode();
            s0.startReplaceGroup(-2061591757);
            boolean z1 = s0.changed(((D0)object0));
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new U7.l(((D0)object0)) {
                    final D0 $path$delegate;

                    {
                        this.$path$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((f)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(f f0) {
                        A.checkNotNullParameter(f0, "$this$drawWithContent");
                        ((b)f0.getDrawContext()).getCanvas().clipPath-mtrdD-E(MosaicDecorationKt.access$DecorationContainer_YLp_XPw$lambda$2(this.$path$delegate), Z.Companion.getDifference-rtfAjoo());
                        ((Y)f0).drawContent();
                    }
                };
                s0.updateRememberedValue(object2);
            }
            s0.endReplaceGroup();
            w w4 = i.drawWithContent(t0, ((U7.l)object2));
            n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p4 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p4);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            p1.invoke(s0, ((int)(v2 >> 12 & 14)));
            s0.endNode();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, clipType0, decorationRect0, p0, p1, v1) {
                final int $$changed;
                final ClipType $clipType;
                final DecorationRect $decorationRect;
                final p $differenceClipContent;
                final p $intersectClipContent;
                final long $size;

                {
                    this.$size = v;
                    this.$clipType = clipType0;
                    this.$decorationRect = decorationRect0;
                    this.$intersectClipContent = p0;
                    this.$differenceClipContent = p1;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MosaicDecorationKt.access$DecorationContainer-YLp_XPw(this.$size, this.$clipType, this.$decorationRect, this.$intersectClipContent, this.$differenceClipContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final U0 DecorationContainer_YLp_XPw$lambda$2(D0 d00) {
        return (U0)d00.getValue();
    }

    private static final void MosaicContent-bHb6B40(Mosaic mosaic0, MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0, long v, l l0, Matrix matrix0, DecorationRect decorationRect0, o o0, int v1) {
        ClipType clipType0;
        o o1 = ((s)o0).startRestartGroup(0x637D70ED);
        switch(WhenMappings.$EnumSwitchMapping$0[mosaic0.getMosaicType().ordinal()]) {
            case 1: {
                clipType0 = ClipType.Circle;
                break;
            }
            case 2: {
                clipType0 = ClipType.Rectangle;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        MosaicDecorationKt.DecorationContainer-YLp_XPw(v, clipType0, decorationRect0, androidx.compose.runtime.internal.b.rememberComposableLambda(0x2CF87E2A, true, new p(mosaicAndBlurBitmapLoader0, mosaic0, l0, matrix0) {
            final Matrix $displayMatrix;
            final l $displayRect;
            final Mosaic $mosaic;
            final MosaicAndBlurBitmapLoader $textureLoader;

            {
                this.$textureLoader = mosaicAndBlurBitmapLoader0;
                this.$mosaic = mosaic0;
                this.$displayRect = l0;
                this.$displayMatrix = matrix0;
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
                Bitmap bitmap0 = (Bitmap)this.$textureLoader.loadSelectedBitmap(this.$mosaic, null, o0, 0, 2).getValue();
                if(bitmap0 == null) {
                    bitmap0 = this.$textureLoader.getFullBitmap();
                }
                if(bitmap0 != null) {
                    MosaicDecorationKt.access$BitmapImage(m.asImageBitmap(bitmap0), 2.0f, this.$displayRect, this.$displayMatrix, o0, 0x1038, 0);
                }
            }
        }, o1, 54), androidx.compose.runtime.internal.b.rememberComposableLambda(0x3CB030AB, true, new p(mosaicAndBlurBitmapLoader0, l0, matrix0) {
            final Matrix $displayMatrix;
            final l $displayRect;
            final MosaicAndBlurBitmapLoader $textureLoader;

            {
                this.$textureLoader = mosaicAndBlurBitmapLoader0;
                this.$displayRect = l0;
                this.$displayMatrix = matrix0;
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
                Bitmap bitmap0 = this.$textureLoader.getBitmapExcludeSelected();
                if(bitmap0 == null) {
                    bitmap0 = this.$textureLoader.getFullBitmap();
                }
                if(bitmap0 != null) {
                    MosaicDecorationKt.access$BitmapImage(m.asImageBitmap(bitmap0), 2.0f, this.$displayRect, this.$displayMatrix, o0, 0x1038, 0);
                }
            }
        }, o1, 54), o1, v1 >> 6 & 14 | 0x6C00 | v1 >> 9 & 0x380);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(mosaic0, mosaicAndBlurBitmapLoader0, v, l0, matrix0, decorationRect0, v1) {
                final int $$changed;
                final DecorationRect $decorationRect;
                final Matrix $displayMatrix;
                final l $displayRect;
                final Mosaic $mosaic;
                final long $size;
                final MosaicAndBlurBitmapLoader $textureLoader;

                {
                    this.$mosaic = mosaic0;
                    this.$textureLoader = mosaicAndBlurBitmapLoader0;
                    this.$size = v;
                    this.$displayRect = l0;
                    this.$displayMatrix = matrix0;
                    this.$decorationRect = decorationRect0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MosaicDecorationKt.access$MosaicContent-bHb6B40(this.$mosaic, this.$textureLoader, this.$size, this.$displayRect, this.$displayMatrix, this.$decorationRect, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void MosaicDecoration-w1lL6yk(DecorationStatus decorationStatus0, D8.e e0, Absolute decoration$Absolute0, l l0, MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0, DecorationControllerInterface decorationControllerInterface0, o o0, int v) {
        A.checkNotNullParameter(decorationStatus0, "status");
        A.checkNotNullParameter(e0, "displayMatrixValues");
        A.checkNotNullParameter(decoration$Absolute0, "decoration");
        A.checkNotNullParameter(l0, "displayRect");
        A.checkNotNullParameter(mosaicAndBlurBitmapLoader0, "textureLoader");
        A.checkNotNullParameter(decorationControllerInterface0, "decorationController");
        o o1 = ((s)o0).startRestartGroup(0xB4E01EC1);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(decorationStatus0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(e0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changed(decoration$Absolute0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changed(l0) ? 0x800 : 0x400);
        }
        if((0xE000 & v) == 0) {
            v1 |= (((s)o1).changed(mosaicAndBlurBitmapLoader0) ? 0x4000 : 0x2000);
        }
        if((0x70000 & v) == 0) {
            v1 |= (((s)o1).changed(decorationControllerInterface0) ? 0x20000 : 0x10000);
        }
        if((0x5B6DB & v1) != 74898 || !((s)o1).getSkipping()) {
            Matrix matrix0 = MatrixValues.toMatrix-impl(e0);
            DecorationBoxKt.BasicDecorationBox-vzil-yM(decorationStatus0, decoration$Absolute0, decoration$Absolute0.getSize-NH-jbRc(), l0, MatrixExtensionKt.invert(matrix0), MatrixExtensionKt.buildMatrix(decoration$Absolute0.getMatrix(), new U7.l(matrix0) {
                final Matrix $displayMatrix;

                {
                    this.$displayMatrix = matrix0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postConcat(this.$displayMatrix);
                }
            }), decorationControllerInterface0, androidx.compose.runtime.internal.b.rememberComposableLambda(0xC84AB4EA, true, new U7.s(decorationStatus0, decoration$Absolute0, mosaicAndBlurBitmapLoader0, l0, matrix0) {
                final Absolute $decoration;
                final Matrix $displayMatrix;
                final l $displayRect;
                final DecorationStatus $status;
                final MosaicAndBlurBitmapLoader $textureLoader;

                {
                    this.$status = decorationStatus0;
                    this.$decoration = decoration$Absolute0;
                    this.$textureLoader = mosaicAndBlurBitmapLoader0;
                    this.$displayRect = l0;
                    this.$displayMatrix = matrix0;
                    super(5);
                }

                @Override  // U7.s
                public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                    this.invoke-eZhPAX0(((w)object0), ((O.r)object1).unbox-impl(), ((DecorationRect)object2), ((o)object3), ((Number)object4).intValue());
                    return L.INSTANCE;
                }

                public final void invoke-eZhPAX0(w w0, long v, DecorationRect decorationRect0, o o0, int v1) {
                    s s0;
                    DecorationStatus decorationStatus1;
                    A.checkNotNullParameter(w0, "modifier");
                    A.checkNotNullParameter(decorationRect0, "decorationRect");
                    int v2 = (v1 & 14) == 0 ? (((s)o0).changed(w0) ? 4 : 2) | v1 : v1;
                    if((v1 & 0x70) == 0) {
                        v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                    }
                    if((v1 & 0x380) == 0) {
                        v2 |= (((s)o0).changed(decorationRect0) ? 0x100 : 0x80);
                    }
                    if((v2 & 5851) == 1170 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    ((s)o0).startReplaceGroup(105356196);
                    DecorationStatus decorationStatus0 = DecorationStatus.Selected;
                    if(this.$status == decorationStatus0) {
                        Absolute decoration$Absolute0 = this.$decoration;
                        if(decoration$Absolute0 instanceof Mosaic) {
                            ((s)o0).startReplaceGroup(0x6479C07);
                            decorationStatus1 = decorationStatus0;
                            MosaicDecorationKt.access$MosaicContent-bHb6B40(((Mosaic)this.$decoration), this.$textureLoader, v, this.$displayRect, this.$displayMatrix, decorationRect0, ((s)o0), 0x8000 | v2 << 3 & 0x380 | 0x70000 & v2 << 9);
                            ((s)o0).endReplaceGroup();
                            s0 = (s)o0;
                        }
                        else {
                            decorationStatus1 = decorationStatus0;
                            if(decoration$Absolute0 instanceof Blur) {
                                ((s)o0).startReplaceGroup(105356664);
                                MosaicDecorationKt.access$BlurDecoration-bHb6B40(((Blur)this.$decoration), this.$textureLoader, v, this.$displayRect, this.$displayMatrix, decorationRect0, ((s)o0), 0x8000 | v2 << 3 & 0x380 | 0x70000 & v2 << 9);
                                ((s)o0).endReplaceGroup();
                                s0 = (s)o0;
                            }
                            else {
                                s0 = (s)o0;
                                s0.startReplaceGroup(105356984);
                                s0.endReplaceGroup();
                            }
                        }
                    }
                    else {
                        decorationStatus1 = decorationStatus0;
                        s0 = (s)o0;
                    }
                    s0.endReplaceGroup();
                    boolean z = false;
                    boolean z1 = this.$status == decorationStatus1;
                    s0.startReplaceGroup(105357170);
                    Object object0 = s0.rememberedValue();
                    if((v2 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                        object0 = new a() {
                            final DecorationRect $decorationRect;

                            {
                                this.$decorationRect = decorationRect0;
                                super(0);
                            }

                            public final Float invoke() {
                                return this.$decorationRect.getRotate();
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(0x6479FA9);
                    Object object1 = s0.rememberedValue();
                    if((v2 & 0x380) == 0x100 || object1 == o.Companion.getEmpty()) {
                        object1 = new a() {
                            final DecorationRect $decorationRect;

                            {
                                this.$decorationRect = decorationRect0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return O.i.box-impl(this.invoke-F1C5BW0());
                            }

                            public final long invoke-F1C5BW0() {
                                return O.i.times-tuRUvjQ(this.$decorationRect.getFlip-F1C5BW0(), this.$decorationRect.getScale());
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(0x6479FF6);
                    if((v2 & 0x380) == 0x100) {
                        z = true;
                    }
                    Object object2 = s0.rememberedValue();
                    if(z || object2 == o.Companion.getEmpty()) {
                        object2 = new a() {
                            final DecorationRect $decorationRect;

                            {
                                this.$decorationRect = decorationRect0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return O.i.box-impl(this.invoke-F1C5BW0());
                            }

                            public final long invoke-F1C5BW0() {
                                return this.$decorationRect.getTransition-F1C5BW0();
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    s0.endReplaceGroup();
                    ControlKt.ContentMoveControl-dBrA5TM(w0, z1, v, ((a)object0), ((a)object1), ((a)object2), ComposableSingletons.MosaicDecorationKt.INSTANCE.getLambda-1$mosaic_release(), s0, 0x180000 | v2 & 14 | v2 << 3 & 0x380, 0);
                }
            }, o1, 54), o1, 0xC48000 | v1 & 14 | v1 >> 3 & 0x70 | v1 & 0x1C00 | 0x380000 & v1 << 3, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(decorationStatus0, e0, decoration$Absolute0, l0, mosaicAndBlurBitmapLoader0, decorationControllerInterface0, v) {
                final int $$changed;
                final Absolute $decoration;
                final DecorationControllerInterface $decorationController;
                final D8.e $displayMatrixValues;
                final l $displayRect;
                final DecorationStatus $status;
                final MosaicAndBlurBitmapLoader $textureLoader;

                {
                    this.$status = decorationStatus0;
                    this.$displayMatrixValues = e0;
                    this.$decoration = decoration$Absolute0;
                    this.$displayRect = l0;
                    this.$textureLoader = mosaicAndBlurBitmapLoader0;
                    this.$decorationController = decorationControllerInterface0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MosaicDecorationKt.MosaicDecoration-w1lL6yk(this.$status, this.$displayMatrixValues, this.$decoration, this.$displayRect, this.$textureLoader, this.$decorationController, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$BitmapImage(A0 a00, float f, l l0, Matrix matrix0, o o0, int v, int v1) {
        MosaicDecorationKt.BitmapImage(a00, f, l0, matrix0, o0, v, v1);
    }

    public static final void access$BlurDecoration-bHb6B40(Blur blur0, MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0, long v, l l0, Matrix matrix0, DecorationRect decorationRect0, o o0, int v1) {
        MosaicDecorationKt.BlurDecoration-bHb6B40(blur0, mosaicAndBlurBitmapLoader0, v, l0, matrix0, decorationRect0, o0, v1);
    }

    public static final void access$DecorationContainer-YLp_XPw(long v, ClipType clipType0, DecorationRect decorationRect0, p p0, p p1, o o0, int v1) {
        MosaicDecorationKt.DecorationContainer-YLp_XPw(v, clipType0, decorationRect0, p0, p1, o0, v1);
    }

    public static final U0 access$DecorationContainer_YLp_XPw$lambda$2(D0 d00) {
        return MosaicDecorationKt.DecorationContainer_YLp_XPw$lambda$2(d00);
    }

    public static final void access$MosaicContent-bHb6B40(Mosaic mosaic0, MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0, long v, l l0, Matrix matrix0, DecorationRect decorationRect0, o o0, int v1) {
        MosaicDecorationKt.MosaicContent-bHb6B40(mosaic0, mosaicAndBlurBitmapLoader0, v, l0, matrix0, decorationRect0, o0, v1);
    }
}

