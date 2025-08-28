package coil.compose;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import coil.i;
import coil.size.k;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class SubcomposeAsyncImageKt {
    public static final void SubcomposeAsyncImage-Q4Kwu38(Object object0, String s, i i0, w w0, r r0, r r1, r r2, l l0, l l1, l l2, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2, int v3) {
        int v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x37B82CA6);
        w w1 = (v3 & 8) == 0 ? w0 : w.Companion;
        r r3 = (v3 & 16) == 0 ? r0 : null;
        r r4 = (v3 & 0x20) == 0 ? r1 : null;
        r r5 = (v3 & 0x40) == 0 ? r2 : null;
        l l3 = (v3 & 0x80) == 0 ? l0 : null;
        l l4 = (v3 & 0x100) == 0 ? l1 : null;
        l l5 = (v3 & 0x200) == 0 ? l2 : null;
        g g1 = (v3 & 0x400) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v3 & 0x800) == 0 ? b0 : B.Companion.getFit();
        float f1 = (v3 & 0x1000) == 0 ? f : 1.0f;
        d0 d01 = (v3 & 0x2000) == 0 ? d00 : null;
        if((v3 & 0x4000) == 0) {
            v5 = v;
            v4 = v2;
        }
        else {
            v4 = v2 & 0xFFFF1FFF;
            v5 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        }
        l l6 = UtilsKt.onStateOf(l3, l4, l5);
        q q0 = r3 != null || r4 != null || r5 != null ? b.composableLambdaInstance(-1302781228, true, new SubcomposeAsyncImageKt.contentOf.1(r3, r4, r5)) : m.INSTANCE.getLambda-1$coil_compose_base_release();
        SubcomposeAsyncImageKt.SubcomposeAsyncImage-sKDTAoQ(object0, s, i0, w1, null, l6, g1, b1, f1, d01, v5, q0, o1, v1 & 0x70 | 520 | v1 & 0x1C00 | 0x380000 & v4 << 18 | 0x1C00000 & v4 << 18 | 0xE000000 & v4 << 18 | v4 << 18 & 0x70000000, v4 >> 12 & 14, 16);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, s, i0, w1, r3, r4, r5, l3, l4, l5, g1, b1, f1, d01, v5, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
                final String $contentDescription;
                final B $contentScale;
                final r $error;
                final int $filterQuality;
                final i $imageLoader;
                final r $loading;
                final Object $model;
                final w $modifier;
                final l $onError;
                final l $onLoading;
                final l $onSuccess;
                final r $success;

                {
                    this.$model = object0;
                    this.$contentDescription = s;
                    this.$imageLoader = i0;
                    this.$modifier = w0;
                    this.$loading = r0;
                    this.$success = r1;
                    this.$error = r2;
                    this.$onLoading = l0;
                    this.$onSuccess = l1;
                    this.$onError = l2;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$alpha = f;
                    this.$colorFilter = d00;
                    this.$filterQuality = v;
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
                    SubcomposeAsyncImageKt.SubcomposeAsyncImage-Q4Kwu38(this.$model, this.$contentDescription, this.$imageLoader, this.$modifier, this.$loading, this.$success, this.$error, this.$onLoading, this.$onSuccess, this.$onError, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void SubcomposeAsyncImage-sKDTAoQ(Object object0, String s, i i0, w w0, l l0, l l1, g g0, B b0, float f, d0 d00, int v, q q0, o o0, int v1, int v2, int v3) {
        int v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(10937794);
        w w1 = (v3 & 8) == 0 ? w0 : w.Companion;
        l l2 = (v3 & 16) == 0 ? l0 : AsyncImagePainter.Companion.getDefaultTransform();
        l l3 = (v3 & 0x20) == 0 ? l1 : null;
        g g1 = (v3 & 0x40) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v3 & 0x80) == 0 ? b0 : B.Companion.getFit();
        float f1 = (v3 & 0x100) == 0 ? f : 1.0f;
        d0 d01 = (v3 & 0x200) == 0 ? d00 : null;
        if((v3 & 0x400) == 0) {
            v4 = v;
            v5 = v2;
        }
        else {
            v4 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
            v5 = v2 & -15;
        }
        coil.request.l l4 = AsyncImageKt.updateRequest(UtilsKt.requestOf(object0, o1, 8), b1, o1, 8 | v1 >> 18 & 0x70);
        AsyncImagePainter asyncImagePainter0 = coil.compose.l.rememberAsyncImagePainter-5jETZwI(l4, i0, l2, l3, b1, v4, o1, v1 >> 6 & 0x1C00 | (v1 >> 6 & 0x380 | 72) | v1 >> 9 & 0xE000 | v5 << 15 & 0x70000, 0);
        k k0 = l4.getSizeResolver();
        if(k0 instanceof ConstraintsSizeResolver) {
            ((s)o1).startReplaceableGroup(0xF13825B9);
            BoxWithConstraintsKt.BoxWithConstraints(w1, g1, true, b.composableLambda(((s)o1), 0x8AEB6488, true, new q(k0, q0, asyncImagePainter0, s, g1, b1, f1, d01, v5) {
                final int $$dirty1;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
                final q $content;
                final String $contentDescription;
                final B $contentScale;
                final AsyncImagePainter $painter;
                final k $sizeResolver;

                {
                    this.$sizeResolver = k0;
                    this.$content = q0;
                    this.$painter = asyncImagePainter0;
                    this.$contentDescription = s;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$alpha = f;
                    this.$colorFilter = d00;
                    this.$$dirty1 = v;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((D)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(D d0, o o0, int v) {
                    if((v & 14) == 0) {
                        v |= (((s)o0).changed(d0) ? 4 : 2);
                    }
                    if((v & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    ((ConstraintsSizeResolver)this.$sizeResolver).setConstraints-BRTryo0(((E)d0).getConstraints-msEJaDk());
                    coil.compose.q q0 = new coil.compose.q(((E)d0), this.$painter, this.$contentDescription, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter);
                    this.$content.invoke(q0, o0, ((int)(this.$$dirty1 & 0x70)));
                }
            }), ((s)o1), v1 >> 9 & 14 | 0xD80 | v1 >> 15 & 0x70, 0);
            ((s)o1).endReplaceableGroup();
        }
        else {
            s s1 = (s)o1;
            s1.startReplaceableGroup(-247979203);
            s1.startReplaceableGroup(0x2BB5B5D7);
            n0 n00 = BoxKt.rememberBoxMeasurePolicy(g1, true, s1, (v1 >> 9 & 14 | 0x180 | v1 >> 15 & 0x70) >> 3 & 14 | 0x30);
            s1.startReplaceableGroup(-1323940314);
            int v6 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
            F f2 = s1.getCurrentCompositionLocalMap();
            f f3 = androidx.compose.ui.node.g.Companion;
            a a0 = f3.getConstructor();
            q q1 = LayoutKt.modifierMaterializerOf(w1);
            if(s1.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a0);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f3, s1, n00, s1, f2);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
                z.w(v6, s1, v6, p0);
            }
            q1.invoke(v1.box-impl(s1), s1, 0);
            s1.startReplaceableGroup(2058660585);
            q0.invoke(new coil.compose.q(BoxScopeInstance.INSTANCE, asyncImagePainter0, s, g1, b1, f1, d01), s1, ((int)(v5 & 0x70)));
            s1.endReplaceableGroup();
            s1.endNode();
            s1.endReplaceableGroup();
            s1.endReplaceableGroup();
            s1.endReplaceableGroup();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, s, i0, w1, l2, l3, g1, b1, f1, d01, v4, q0, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
                final q $content;
                final String $contentDescription;
                final B $contentScale;
                final int $filterQuality;
                final i $imageLoader;
                final Object $model;
                final w $modifier;
                final l $onState;
                final l $transform;

                {
                    this.$model = object0;
                    this.$contentDescription = s;
                    this.$imageLoader = i0;
                    this.$modifier = w0;
                    this.$transform = l0;
                    this.$onState = l1;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$alpha = f;
                    this.$colorFilter = d00;
                    this.$filterQuality = v;
                    this.$content = q0;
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
                    SubcomposeAsyncImageKt.SubcomposeAsyncImage-sKDTAoQ(this.$model, this.$contentDescription, this.$imageLoader, this.$modifier, this.$transform, this.$onState, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void SubcomposeAsyncImageContent(coil.compose.s s0, w w0, Painter painter0, String s1, g g0, B b0, float f, d0 d00, o o0, int v, int v1) {
        B b1;
        float f1;
        g g1;
        d0 d02;
        String s2;
        w w2;
        Painter painter1;
        B b2;
        float f2;
        g g2;
        String s3;
        Painter painter2;
        int v3;
        d0 d01;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xF043F317);
        if((v1 & 0x80000000) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(s0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x70) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x80;
        }
        if((v & 0x1C00) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changed(s1) ? 0x400 : 0x800);
        }
        if((v & 0xE000) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(g0) ? 0x2000 : 0x4000);
        }
        if((v & 0x70000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(b0) ? 0x10000 : 0x20000);
        }
        if((v & 0x380000) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o1).changed(f) ? 0x80000 : 0x100000);
        }
        if((0x1C00000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                d01 = d00;
                v3 = ((s)o1).changed(d01) ? 0x800000 : 0x400000;
            }
            else {
                d01 = d00;
                v3 = 0x400000;
            }
            v2 |= v3;
        }
        else {
            d01 = d00;
        }
        if((v1 & 2) != 2 || (0x16DB6DB & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 2) == 0) {
                    painter2 = painter0;
                }
                else {
                    painter2 = ((coil.compose.q)s0).getPainter();
                    v2 &= -897;
                }
                if((v1 & 4) == 0) {
                    s3 = s1;
                }
                else {
                    s3 = ((coil.compose.q)s0).getContentDescription();
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 8) == 0) {
                    g2 = g0;
                }
                else {
                    g2 = ((coil.compose.q)s0).getAlignment();
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 16) == 0) {
                    b2 = b0;
                }
                else {
                    b2 = ((coil.compose.q)s0).getContentScale();
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x20) == 0) {
                    f2 = f;
                }
                else {
                    f2 = ((coil.compose.q)s0).getAlpha();
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x40) != 0) {
                    d01 = ((coil.compose.q)s0).getColorFilter();
                    v2 &= 0xFE3FFFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= -897;
                }
                if((v1 & 4) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                painter2 = painter0;
                s3 = s1;
                g2 = g0;
                f2 = f;
                b2 = b0;
            }
            ((s)o1).endDefaults();
            AsyncImageKt.Content(w1, painter2, s3, g2, b2, f2, d01, ((s)o1), v2 >> 3 & 14 | 0x40 | v2 >> 3 & 0x380 | v2 >> 3 & 0x1C00 | 0xE000 & v2 >> 3 | 0x70000 & v2 >> 3 | v2 >> 3 & 0x380000);
            painter1 = painter2;
            s2 = s3;
            g1 = g2;
            w2 = w1;
            b1 = b2;
            d02 = d01;
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            painter1 = painter0;
            w2 = w1;
            s2 = s1;
            d02 = d01;
            g1 = g0;
            f1 = f;
            b1 = b0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s0, w2, painter1, s2, g1, b1, f1, d02, v, v1) {
                final int $$changed;
                final int $$default;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
                final String $contentDescription;
                final B $contentScale;
                final w $modifier;
                final Painter $painter;
                final coil.compose.s $this_SubcomposeAsyncImageContent;

                {
                    this.$this_SubcomposeAsyncImageContent = s0;
                    this.$modifier = w0;
                    this.$painter = painter0;
                    this.$contentDescription = s1;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$alpha = f;
                    this.$colorFilter = d00;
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
                    SubcomposeAsyncImageKt.SubcomposeAsyncImageContent(this.$this_SubcomposeAsyncImageContent, this.$modifier, this.$painter, this.$contentDescription, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

