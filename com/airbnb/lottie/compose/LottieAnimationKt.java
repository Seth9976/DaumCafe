package com.airbnb.lottie.compose;

import U7.a;
import U7.l;
import U7.p;
import W7.d;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.U0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.C;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.j;
import g0.u;
import java.util.Map;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class LottieAnimationKt {
    @f
    public static final void LottieAnimation(j j0, float f, w w0, boolean z, boolean z1, boolean z2, RenderMode renderMode0, boolean z3, r r0, g g0, B b0, boolean z4, boolean z5, AsyncUpdates asyncUpdates0, o o0, int v, int v1, int v2) {
        o o1 = ((s)o0).startRestartGroup(847508402);
        w w1 = (v2 & 4) == 0 ? w0 : w.Companion;
        boolean z6 = (v2 & 8) == 0 ? z : false;
        boolean z7 = (v2 & 16) == 0 ? z1 : false;
        boolean z8 = (v2 & 0x20) == 0 ? z2 : false;
        RenderMode renderMode1 = (v2 & 0x40) == 0 ? renderMode0 : RenderMode.AUTOMATIC;
        boolean z9 = (v2 & 0x80) == 0 ? z3 : false;
        r r1 = (v2 & 0x100) == 0 ? r0 : null;
        g g1 = (v2 & 0x200) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v2 & 0x400) == 0 ? b0 : B.Companion.getFit();
        boolean z10 = (v2 & 0x800) == 0 ? z4 : true;
        boolean z11 = (v2 & 0x1000) == 0 ? z5 : false;
        AsyncUpdates asyncUpdates1 = (v2 & 0x2000) == 0 ? asyncUpdates0 : AsyncUpdates.AUTOMATIC;
        ((s)o1).startReplaceableGroup(0xB093E66);
        boolean z12 = (v & 0x70 ^ 0x30) > 0x20 && ((s)o1).changed(f) || (v & 0x30) == 0x20;
        Object object0 = ((s)o1).rememberedValue();
        if(z12 || object0 == o.Companion.getEmpty()) {
            object0 = new a(f) {
                final float $progress;

                {
                    this.$progress = f;
                    super(0);
                }

                public final Float invoke() {
                    return this.$progress;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceableGroup();
        LottieAnimationKt.LottieAnimation(j0, ((a)object0), w1, z6, z7, z8, renderMode1, z9, r1, g1, b1, z10, false, null, asyncUpdates1, z11, ((s)o1), v & 0x380 | 0x8000008 | v & 0x1C00 | v & 0xE000 | v & 0x70000 | v & 0x380000 | v & 0x1C00000 | v & 0x70000000, v1 & 0x7E | v1 << 3 & 0xE000 | v1 << 9 & 0x70000, 0x3000);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(j0, f, w1, z6, z7, z8, renderMode1, z9, r1, g1, b1, z10, z11, asyncUpdates1, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final g $alignment;
                final boolean $applyOpacityToLayers;
                final AsyncUpdates $asyncUpdates;
                final boolean $clipToCompositionBounds;
                final j $composition;
                final B $contentScale;
                final r $dynamicProperties;
                final boolean $enableMergePaths;
                final boolean $maintainOriginalImageBounds;
                final w $modifier;
                final boolean $outlineMasksAndMattes;
                final float $progress;
                final RenderMode $renderMode;
                final boolean $safeMode;

                {
                    this.$composition = j0;
                    this.$progress = f;
                    this.$modifier = w0;
                    this.$outlineMasksAndMattes = z;
                    this.$applyOpacityToLayers = z1;
                    this.$enableMergePaths = z2;
                    this.$renderMode = renderMode0;
                    this.$maintainOriginalImageBounds = z3;
                    this.$dynamicProperties = r0;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$clipToCompositionBounds = z4;
                    this.$safeMode = z5;
                    this.$asyncUpdates = asyncUpdates0;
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
                    LottieAnimationKt.LottieAnimation(this.$composition, this.$progress, this.$modifier, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$maintainOriginalImageBounds, this.$dynamicProperties, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$safeMode, this.$asyncUpdates, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void LottieAnimation(j j0, a a0, w w0, boolean z, boolean z1, boolean z2, RenderMode renderMode0, boolean z3, r r0, g g0, B b0, boolean z4, boolean z5, Map map0, AsyncUpdates asyncUpdates0, boolean z6, o o0, int v, int v1, int v2) {
        A.checkNotNullParameter(a0, "progress");
        o o1 = ((s)o0).startRestartGroup(0xD7CF696A);
        w w1 = (v2 & 4) == 0 ? w0 : w.Companion;
        boolean z7 = (v2 & 8) == 0 ? z : false;
        boolean z8 = (v2 & 16) == 0 ? z1 : false;
        boolean z9 = (v2 & 0x20) == 0 ? z2 : false;
        RenderMode renderMode1 = (v2 & 0x40) == 0 ? renderMode0 : RenderMode.AUTOMATIC;
        boolean z10 = (v2 & 0x80) == 0 ? z3 : false;
        r r1 = (v2 & 0x100) == 0 ? r0 : null;
        g g1 = (v2 & 0x200) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v2 & 0x400) == 0 ? b0 : B.Companion.getFit();
        boolean z11 = (v2 & 0x800) == 0 ? z4 : true;
        boolean z12 = (v2 & 0x1000) == 0 ? z5 : false;
        Map map1 = (v2 & 0x2000) == 0 ? map0 : null;
        AsyncUpdates asyncUpdates1 = (v2 & 0x4000) == 0 ? asyncUpdates0 : AsyncUpdates.AUTOMATIC;
        boolean z13 = (0x8000 & v2) == 0 ? z6 : false;
        ((s)o1).startReplaceableGroup(0xB09325F);
        Object object0 = ((s)o1).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = new C();
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceableGroup();
        ((s)o1).startReplaceableGroup(0xB09328E);
        Object object1 = ((s)o1).rememberedValue();
        if(object1 == n0.getEmpty()) {
            object1 = new Matrix();
            ((s)o1).updateRememberedValue(object1);
        }
        ((s)o1).endReplaceableGroup();
        ((s)o1).startReplaceableGroup(0xB0932DE);
        boolean z14 = ((s)o1).changed(j0);
        Object object2 = ((s)o1).rememberedValue();
        if(z14 || object2 == n0.getEmpty()) {
            object2 = S1.mutableStateOf$default(null, null, 2, null);
            ((s)o1).updateRememberedValue(object2);
        }
        ((s)o1).endReplaceableGroup();
        ((s)o1).startReplaceableGroup(0xB093312);
        if(j0 != null && j0.getDuration() != 0.0f) {
            ((s)o1).endReplaceableGroup();
            Rect rect0 = j0.getBounds();
            CanvasKt.Canvas(com.airbnb.lottie.compose.f.lottieSize(w1, rect0.width(), rect0.height()), new l(rect0, b1, g1, ((Matrix)object1), ((C)object0), z9, z13, renderMode1, asyncUpdates1, j0, map1, r1, z7, z8, z10, z11, z12, a0, ((D0)object2)) {
                final g $alignment;
                final boolean $applyOpacityToLayers;
                final AsyncUpdates $asyncUpdates;
                final Rect $bounds;
                final boolean $clipTextToBoundingBox;
                final boolean $clipToCompositionBounds;
                final j $composition;
                final B $contentScale;
                final C $drawable;
                final r $dynamicProperties;
                final boolean $enableMergePaths;
                final Map $fontMap;
                final boolean $maintainOriginalImageBounds;
                final Matrix $matrix;
                final boolean $outlineMasksAndMattes;
                final a $progress;
                final RenderMode $renderMode;
                final boolean $safeMode;
                final D0 $setDynamicProperties$delegate;

                {
                    this.$bounds = rect0;
                    this.$contentScale = b0;
                    this.$alignment = g0;
                    this.$matrix = matrix0;
                    this.$drawable = c0;
                    this.$enableMergePaths = z;
                    this.$safeMode = z1;
                    this.$renderMode = renderMode0;
                    this.$asyncUpdates = asyncUpdates0;
                    this.$composition = j0;
                    this.$fontMap = map0;
                    this.$dynamicProperties = r0;
                    this.$outlineMasksAndMattes = z2;
                    this.$applyOpacityToLayers = z3;
                    this.$maintainOriginalImageBounds = z4;
                    this.$clipToCompositionBounds = z5;
                    this.$clipTextToBoundingBox = z6;
                    this.$progress = a0;
                    this.$setDynamicProperties$delegate = d00;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((DrawScope)object0));
                    return L.INSTANCE;
                }

                public final void invoke(DrawScope drawScope0) {
                    A.checkNotNullParameter(drawScope0, "$this$Canvas");
                    Matrix matrix0 = this.$matrix;
                    C c0 = this.$drawable;
                    boolean z = this.$maintainOriginalImageBounds;
                    boolean z1 = this.$clipToCompositionBounds;
                    boolean z2 = this.$clipTextToBoundingBox;
                    a a0 = this.$progress;
                    D0 d00 = this.$setDynamicProperties$delegate;
                    T t0 = ((b)drawScope0.getDrawContext()).getCanvas();
                    float f = (float)this.$bounds.width();
                    float f1 = (float)this.$bounds.height();
                    boolean z3 = this.$applyOpacityToLayers;
                    long v = O.s.Size(f, f1);
                    long v1 = g0.B.IntSize(d.roundToInt(O.r.getWidth-impl(drawScope0.getSize-NH-jbRc())), d.roundToInt(O.r.getHeight-impl(drawScope0.getSize-NH-jbRc())));
                    long v2 = drawScope0.getSize-NH-jbRc();
                    long v3 = this.$contentScale.computeScaleFactor-H7hwNQA(v, v2);
                    long v4 = LottieAnimationKt.access$times-UQTWf7w(v, v3);
                    LayoutDirection layoutDirection0 = drawScope0.getLayoutDirection();
                    Rect rect0 = this.$bounds;
                    boolean z4 = this.$outlineMasksAndMattes;
                    long v5 = this.$alignment.align-KFBX0sM(v4, v1, layoutDirection0);
                    matrix0.reset();
                    matrix0.preTranslate(((float)u.getX-impl(v5)), ((float)u.getY-impl(v5)));
                    matrix0.preScale(U0.getScaleX-impl(v3), U0.getScaleY-impl(v3));
                    c0.enableFeatureFlag(LottieFeatureFlag.MergePathsApi19, this.$enableMergePaths);
                    c0.setSafeMode(this.$safeMode);
                    c0.setRenderMode(this.$renderMode);
                    c0.setAsyncUpdates(this.$asyncUpdates);
                    c0.setComposition(this.$composition);
                    c0.setFontMap(this.$fontMap);
                    r r0 = LottieAnimationKt.access$LottieAnimation$lambda$3(d00);
                    r r1 = this.$dynamicProperties;
                    if(r1 != r0) {
                        r r2 = LottieAnimationKt.access$LottieAnimation$lambda$3(d00);
                        if(r2 != null) {
                            r2.removeFrom$lottie_compose_release(c0);
                        }
                        if(r1 != null) {
                            r1.addTo$lottie_compose_release(c0);
                        }
                        LottieAnimationKt.access$LottieAnimation$lambda$4(d00, r1);
                    }
                    c0.setOutlineMasksAndMattes(z4);
                    c0.setApplyingOpacityToLayersEnabled(z3);
                    c0.setMaintainOriginalImageBounds(z);
                    c0.setClipToCompositionBounds(z1);
                    c0.setClipTextToBoundingBox(z2);
                    c0.setProgress(((Number)a0.invoke()).floatValue());
                    c0.setBounds(0, 0, rect0.width(), rect0.height());
                    c0.draw(e.getNativeCanvas(t0), matrix0);
                }
            }, ((s)o1), 0);
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new p(j0, a0, w1, z7, z8, z9, renderMode1, z10, r1, g1, b1, z11, z12, map1, asyncUpdates1, z13, v, v1, v2) {
                    final int $$changed;
                    final int $$changed1;
                    final int $$default;
                    final g $alignment;
                    final boolean $applyOpacityToLayers;
                    final AsyncUpdates $asyncUpdates;
                    final boolean $clipTextToBoundingBox;
                    final boolean $clipToCompositionBounds;
                    final j $composition;
                    final B $contentScale;
                    final r $dynamicProperties;
                    final boolean $enableMergePaths;
                    final Map $fontMap;
                    final boolean $maintainOriginalImageBounds;
                    final w $modifier;
                    final boolean $outlineMasksAndMattes;
                    final a $progress;
                    final RenderMode $renderMode;
                    final boolean $safeMode;

                    {
                        this.$composition = j0;
                        this.$progress = a0;
                        this.$modifier = w0;
                        this.$outlineMasksAndMattes = z;
                        this.$applyOpacityToLayers = z1;
                        this.$enableMergePaths = z2;
                        this.$renderMode = renderMode0;
                        this.$maintainOriginalImageBounds = z3;
                        this.$dynamicProperties = r0;
                        this.$alignment = g0;
                        this.$contentScale = b0;
                        this.$clipToCompositionBounds = z4;
                        this.$clipTextToBoundingBox = z5;
                        this.$fontMap = map0;
                        this.$asyncUpdates = asyncUpdates0;
                        this.$safeMode = z6;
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
                        LottieAnimationKt.LottieAnimation(this.$composition, this.$progress, this.$modifier, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$maintainOriginalImageBounds, this.$dynamicProperties, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$clipTextToBoundingBox, this.$fontMap, this.$asyncUpdates, this.$safeMode, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                    }
                });
            }
            return;
        }
        BoxKt.Box(w1, ((s)o1), v >> 6 & 14);
        ((s)o1).endReplaceableGroup();
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(j0, a0, w1, z7, z8, z9, renderMode1, z10, r1, g1, b1, z11, z12, map1, asyncUpdates1, z13, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final g $alignment;
                final boolean $applyOpacityToLayers;
                final AsyncUpdates $asyncUpdates;
                final boolean $clipTextToBoundingBox;
                final boolean $clipToCompositionBounds;
                final j $composition;
                final B $contentScale;
                final r $dynamicProperties;
                final boolean $enableMergePaths;
                final Map $fontMap;
                final boolean $maintainOriginalImageBounds;
                final w $modifier;
                final boolean $outlineMasksAndMattes;
                final a $progress;
                final RenderMode $renderMode;
                final boolean $safeMode;

                {
                    this.$composition = j0;
                    this.$progress = a0;
                    this.$modifier = w0;
                    this.$outlineMasksAndMattes = z;
                    this.$applyOpacityToLayers = z1;
                    this.$enableMergePaths = z2;
                    this.$renderMode = renderMode0;
                    this.$maintainOriginalImageBounds = z3;
                    this.$dynamicProperties = r0;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$clipToCompositionBounds = z4;
                    this.$clipTextToBoundingBox = z5;
                    this.$fontMap = map0;
                    this.$asyncUpdates = asyncUpdates0;
                    this.$safeMode = z6;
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
                    LottieAnimationKt.LottieAnimation(this.$composition, this.$progress, this.$modifier, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$maintainOriginalImageBounds, this.$dynamicProperties, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$clipTextToBoundingBox, this.$fontMap, this.$asyncUpdates, this.$safeMode, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void LottieAnimation(j j0, w w0, boolean z, boolean z1, i i0, float f, int v, boolean z2, boolean z3, boolean z4, RenderMode renderMode0, boolean z5, boolean z6, r r0, g g0, B b0, boolean z7, boolean z8, Map map0, boolean z9, AsyncUpdates asyncUpdates0, o o0, int v1, int v2, int v3, int v4) {
        o o1 = ((s)o0).startRestartGroup(0xBB57DC91);
        w w1 = (v4 & 2) == 0 ? w0 : w.Companion;
        boolean z10 = (v4 & 4) == 0 ? z : true;
        boolean z11 = (v4 & 8) == 0 ? z1 : true;
        i i1 = (v4 & 16) == 0 ? i0 : null;
        float f1 = (v4 & 0x20) == 0 ? f : 1.0f;
        int v5 = (v4 & 0x40) == 0 ? v : 1;
        boolean z12 = (v4 & 0x80) == 0 ? z2 : false;
        boolean z13 = (v4 & 0x100) == 0 ? z3 : false;
        boolean z14 = (v4 & 0x200) == 0 ? z4 : false;
        RenderMode renderMode1 = (v4 & 0x400) == 0 ? renderMode0 : RenderMode.AUTOMATIC;
        boolean z15 = (v4 & 0x800) == 0 ? z5 : false;
        boolean z16 = (v4 & 0x1000) == 0 ? z6 : false;
        r r1 = (v4 & 0x2000) == 0 ? r0 : null;
        g g1 = (v4 & 0x4000) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (0x8000 & v4) == 0 ? b0 : B.Companion.getFit();
        boolean z17 = (0x10000 & v4) == 0 ? z7 : true;
        boolean z18 = (0x20000 & v4) == 0 ? z8 : false;
        Map map1 = (0x40000 & v4) == 0 ? map0 : null;
        boolean z19 = (0x80000 & v4) == 0 ? z9 : false;
        AsyncUpdates asyncUpdates1 = (0x100000 & v4) == 0 ? asyncUpdates0 : AsyncUpdates.AUTOMATIC;
        h h0 = AnimateLottieCompositionAsStateKt.animateLottieCompositionAsState(j0, z10, z11, z15, i1, f1, v5, null, false, false, o1, v1 >> 3 & 0x380 | (v1 >> 3 & 0x70 | 8) | v2 << 6 & 0x1C00 | v1 & 0xE000 | v1 & 0x70000 | v1 & 0x380000, 0x380);
        ((s)o1).startReplaceableGroup(0xB094614);
        boolean z20 = ((s)o1).changed(h0);
        Object object0 = ((s)o1).rememberedValue();
        if(z20 || object0 == o.Companion.getEmpty()) {
            object0 = new a(h0) {
                final h $progress$delegate;

                {
                    this.$progress$delegate = h0;
                    super(0);
                }

                public final Float invoke() {
                    return LottieAnimationKt.access$LottieAnimation$lambda$6(this.$progress$delegate);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceableGroup();
        LottieAnimationKt.LottieAnimation(j0, ((a)object0), w1, z12, z13, z14, renderMode1, z16, r1, g1, b1, z17, z18, map1, asyncUpdates1, z19, ((s)o1), v1 << 3 & 0x380 | 0x8000008 | v1 >> 12 & 0x1C00 | v1 >> 12 & 0xE000 | v1 >> 12 & 0x70000 | v2 << 18 & 0x380000 | 0x1C00000 & v2 << 15 | v2 << 15 & 0x70000000, v2 >> 15 & 0x380 | (v2 >> 15 & 14 | 0x1000 | v2 >> 15 & 0x70) | 0xE000 & v3 << 12 | v2 >> 12 & 0x70000, 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(j0, w1, z10, z11, i1, f1, v5, z12, z13, z14, renderMode1, z15, z16, r1, g1, b1, z17, z18, map1, z19, asyncUpdates1, v1, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$changed2;
                final int $$default;
                final g $alignment;
                final boolean $applyOpacityToLayers;
                final AsyncUpdates $asyncUpdates;
                final i $clipSpec;
                final boolean $clipTextToBoundingBox;
                final boolean $clipToCompositionBounds;
                final j $composition;
                final B $contentScale;
                final r $dynamicProperties;
                final boolean $enableMergePaths;
                final Map $fontMap;
                final boolean $isPlaying;
                final int $iterations;
                final boolean $maintainOriginalImageBounds;
                final w $modifier;
                final boolean $outlineMasksAndMattes;
                final RenderMode $renderMode;
                final boolean $restartOnPlay;
                final boolean $reverseOnRepeat;
                final boolean $safeMode;
                final float $speed;

                {
                    this.$composition = j0;
                    this.$modifier = w0;
                    this.$isPlaying = z;
                    this.$restartOnPlay = z1;
                    this.$clipSpec = i0;
                    this.$speed = f;
                    this.$iterations = v;
                    this.$outlineMasksAndMattes = z2;
                    this.$applyOpacityToLayers = z3;
                    this.$enableMergePaths = z4;
                    this.$renderMode = renderMode0;
                    this.$reverseOnRepeat = z5;
                    this.$maintainOriginalImageBounds = z6;
                    this.$dynamicProperties = r0;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$clipToCompositionBounds = z7;
                    this.$clipTextToBoundingBox = z8;
                    this.$fontMap = map0;
                    this.$safeMode = z9;
                    this.$asyncUpdates = asyncUpdates0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$changed2 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LottieAnimationKt.LottieAnimation(this.$composition, this.$modifier, this.$isPlaying, this.$restartOnPlay, this.$clipSpec, this.$speed, this.$iterations, this.$outlineMasksAndMattes, this.$applyOpacityToLayers, this.$enableMergePaths, this.$renderMode, this.$reverseOnRepeat, this.$maintainOriginalImageBounds, this.$dynamicProperties, this.$alignment, this.$contentScale, this.$clipToCompositionBounds, this.$clipTextToBoundingBox, this.$fontMap, this.$safeMode, this.$asyncUpdates, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$changed2 & -920350135 | ((0x24924924 & this.$$changed2) >> 1 | 306783378 & this.$$changed2) | (306783378 & this.$$changed2) << 1 & (0x24924924 & this.$$changed2), this.$$default);
                }
            });
        }
    }

    public static final r access$LottieAnimation$lambda$3(D0 d00) {
        return (r)d00.getValue();
    }

    public static final void access$LottieAnimation$lambda$4(D0 d00, r r0) {
        d00.setValue(r0);
    }

    public static final float access$LottieAnimation$lambda$6(h h0) {
        return ((Number)((LottieAnimatableImpl)h0).getValue()).floatValue();
    }

    public static final long access$times-UQTWf7w(long v, long v1) {
        float f = O.r.getWidth-impl(v);
        float f1 = U0.getScaleX-impl(v1);
        float f2 = O.r.getHeight-impl(v);
        return g0.B.IntSize(((int)(f1 * f)), ((int)(U0.getScaleY-impl(v1) * f2)));
    }
}

