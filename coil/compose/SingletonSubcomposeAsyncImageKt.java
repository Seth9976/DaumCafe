package coil.compose;

import U7.l;
import U7.q;
import U7.r;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class SingletonSubcomposeAsyncImageKt {
    public static final void SubcomposeAsyncImage-10Xjiaw(Object object0, String s, w w0, l l0, l l1, g g0, B b0, float f, d0 d00, int v, q q0, o o0, int v1, int v2, int v3) {
        int v5;
        l l2;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x5DADABBD);
        w w1 = (v3 & 4) == 0 ? w0 : w.Companion;
        if((v3 & 8) == 0) {
            l2 = l0;
            v4 = v1;
        }
        else {
            v4 = v1 & 0xFFFFE3FF;
            l2 = AsyncImagePainter.Companion.getDefaultTransform();
        }
        l l3 = (v3 & 16) == 0 ? l1 : null;
        g g1 = (v3 & 0x20) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v3 & 0x40) == 0 ? b0 : B.Companion.getFit();
        float f1 = (v3 & 0x80) == 0 ? f : 1.0f;
        d0 d01 = (v3 & 0x100) == 0 ? d00 : null;
        if((v3 & 0x200) == 0) {
            v5 = v;
        }
        else {
            v4 &= 0x8FFFFFFF;
            v5 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        }
        SubcomposeAsyncImageKt.SubcomposeAsyncImage-sKDTAoQ(object0, s, ImageLoaderProvidableCompositionLocal.getCurrent(p.getLocalImageLoader(), o1, 6), w1, l2, l3, g1, b1, f1, d01, v5, q0, o1, v4 & 0x70 | 520 | v4 << 3 & 0x1C00 | 0xE000 & v4 << 3 | 0x70000 & v4 << 3 | 0x380000 & v4 << 3 | 0x1C00000 & v4 << 3 | 0xE000000 & v4 << 3 | v4 << 3 & 0x70000000, v4 >> 27 & 14 | v2 << 3 & 0x70, 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, s, w1, l2, l3, g1, b1, f1, d01, v5, q0, v1, v2, v3) {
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
                final Object $model;
                final w $modifier;
                final l $onState;
                final l $transform;

                {
                    this.$model = object0;
                    this.$contentDescription = s;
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
                    SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-10Xjiaw(this.$model, this.$contentDescription, this.$modifier, this.$transform, this.$onState, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void SubcomposeAsyncImage-ylYTKUw(Object object0, String s, w w0, r r0, r r1, r r2, l l0, l l1, l l2, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2, int v3) {
        int v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(1047090393);
        w w1 = (v3 & 4) == 0 ? w0 : w.Companion;
        r r3 = (v3 & 8) == 0 ? r0 : null;
        r r4 = (v3 & 16) == 0 ? r1 : null;
        r r5 = (v3 & 0x20) == 0 ? r2 : null;
        l l3 = (v3 & 0x40) == 0 ? l0 : null;
        l l4 = (v3 & 0x80) == 0 ? l1 : null;
        l l5 = (v3 & 0x100) == 0 ? l2 : null;
        g g1 = (v3 & 0x200) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v3 & 0x400) == 0 ? b0 : B.Companion.getFit();
        float f1 = (v3 & 0x800) == 0 ? f : 1.0f;
        d0 d01 = (v3 & 0x1000) == 0 ? d00 : null;
        if((v3 & 0x2000) == 0) {
            v5 = v;
            v4 = v2;
        }
        else {
            v4 = v2 & 0xFFFFE3FF;
            v5 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        }
        SubcomposeAsyncImageKt.SubcomposeAsyncImage-Q4Kwu38(object0, s, ImageLoaderProvidableCompositionLocal.getCurrent(p.getLocalImageLoader(), o1, 6), w1, r3, r4, r5, l3, l4, l5, g1, b1, f1, d01, v5, o1, v1 & 0x70 | 520 | v1 << 3 & 0x1C00 | v1 << 3 & 0xE000 | v1 << 3 & 0x70000 | v1 << 3 & 0x380000 | v1 << 3 & 0x1C00000 | v1 << 3 & 0xE000000 | v1 << 3 & 0x70000000, v1 >> 27 & 14 | v4 << 3 & 0x70 | v4 << 3 & 0x380 | v4 << 3 & 0x1C00 | v4 << 3 & 0xE000, 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, s, w1, r3, r4, r5, l3, l4, l5, g1, b1, f1, d01, v5, v1, v2, v3) {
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
                    SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-ylYTKUw(this.$model, this.$contentDescription, this.$modifier, this.$loading, this.$success, this.$error, this.$onLoading, this.$onSuccess, this.$onError, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }
}

