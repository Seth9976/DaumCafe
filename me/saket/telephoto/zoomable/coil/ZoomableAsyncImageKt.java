package me.saket.telephoto.zoomable.coil;

import U7.l;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import coil.a;
import coil.i;
import kotlin.L;
import kotlin.jvm.internal.A;
import me.saket.telephoto.zoomable.ZoomableImageKt;
import me.saket.telephoto.zoomable.ZoomableStateKt;
import me.saket.telephoto.zoomable.r;
import me.saket.telephoto.zoomable.x;
import me.saket.telephoto.zoomable.y;

public abstract class ZoomableAsyncImageKt {
    public static final void ZoomableAsyncImage(Object object0, String s, w w0, x x0, i i0, float f, d0 d00, g g0, B b0, boolean z, l l0, l l1, boolean z1, o o0, int v, int v1, int v2) {
        i i1;
        int v3;
        x x1;
        o o1 = ((s)o0).startRestartGroup(0x33101C08);
        w w1 = (v2 & 4) == 0 ? w0 : w.Companion;
        if((v2 & 8) == 0) {
            x1 = x0;
            v3 = v;
        }
        else {
            x1 = y.rememberZoomableImageState(ZoomableStateKt.rememberZoomableState(null, false, o1, 0, 3), o1, 0, 0);
            v3 = v & 0xFFFFE3FF;
        }
        if((v2 & 16) == 0) {
            i1 = i0;
        }
        else {
            i1 = a.imageLoader(((Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext())));
            v3 &= 0xFFFF1FFF;
        }
        float f1 = (v2 & 0x20) == 0 ? f : 1.0f;
        d0 d01 = (v2 & 0x40) == 0 ? d00 : null;
        g g1 = (v2 & 0x80) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v2 & 0x100) == 0 ? b0 : B.Companion.getFit();
        boolean z2 = (v2 & 0x200) == 0 ? z : true;
        l l2 = (v2 & 0x400) == 0 ? l0 : null;
        l l3 = (v2 & 0x800) == 0 ? l1 : null;
        boolean z3 = (v2 & 0x1000) == 0 ? z1 : true;
        ZoomableImageKt.ZoomableImage(ZoomableAsyncImageKt.coil(me.saket.telephoto.zoomable.w.Companion, object0, i1, o1, 584, 0), s, w1, x1, f1, d01, g1, b1, z2, l2, l3, z3, o1, v3 & 0x1FF0 | 0xE000 & v3 >> 3 | 0x70000 & v3 >> 3 | 0x380000 & v3 >> 3 | 0x1C00000 & v3 >> 3 | v3 >> 3 & 0xE000000 | v1 << 27 & 0x70000000, v1 >> 3 & 0x7E, 0);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, s, w1, x1, i1, f1, d01, g1, b1, z2, l2, l3, z3, v, v1, v2) {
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
                final i $imageLoader;
                final Object $model;
                final w $modifier;
                final l $onClick;
                final l $onLongClick;
                final x $state;

                {
                    this.$model = object0;
                    this.$contentDescription = s;
                    this.$modifier = w0;
                    this.$state = x0;
                    this.$imageLoader = i0;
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
                    ZoomableAsyncImageKt.ZoomableAsyncImage(this.$model, this.$contentDescription, this.$modifier, this.$state, this.$imageLoader, this.$alpha, this.$colorFilter, this.$alignment, this.$contentScale, this.$gesturesEnabled, this.$onClick, this.$onLongClick, this.$clipToBounds, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final me.saket.telephoto.zoomable.w coil(r r0, Object object0, i i0, o o0, int v, int v1) {
        A.checkNotNullParameter(r0, "<this>");
        ((s)o0).startReplaceableGroup(0x247FFA2C);
        if((v1 & 2) != 0) {
            i0 = a.imageLoader(((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())));
        }
        ((s)o0).startReplaceableGroup(0x1E7B2B64);
        boolean z = ((s)o0).changed(object0);
        boolean z1 = ((s)o0).changed(i0);
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new me.saket.telephoto.zoomable.coil.a(object0, i0);
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return (me.saket.telephoto.zoomable.coil.a)object1;
    }
}

