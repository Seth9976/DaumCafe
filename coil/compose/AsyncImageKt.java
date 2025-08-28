package coil.compose;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import coil.i;
import coil.size.d;
import coil.size.j;
import coil.size.k;
import com.google.common.base.z;
import g0.c;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class AsyncImageKt {
    public static final void AsyncImage-MvsnxeU(Object object0, String s, i i0, w w0, l l0, l l1, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2, int v3) {
        int v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(-2030202961);
        w w1 = (v3 & 8) == 0 ? w0 : w.Companion;
        l l2 = (v3 & 16) == 0 ? l0 : AsyncImagePainter.Companion.getDefaultTransform();
        l l3 = (v3 & 0x20) == 0 ? l1 : null;
        g g1 = (v3 & 0x40) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v3 & 0x80) == 0 ? b0 : B.Companion.getFit();
        float f1 = (v3 & 0x100) == 0 ? f : 1.0f;
        d0 d01 = (v3 & 0x200) == 0 ? d00 : null;
        if((v3 & 0x400) == 0) {
            v5 = v;
            v4 = v2;
        }
        else {
            v4 = v2 & -15;
            v5 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        }
        coil.request.l l4 = AsyncImageKt.updateRequest(UtilsKt.requestOf(object0, o1, 8), b1, o1, 8 | v1 >> 18 & 0x70);
        int v6 = v1 >> 9 & 0xE000;
        AsyncImagePainter asyncImagePainter0 = coil.compose.l.rememberAsyncImagePainter-5jETZwI(l4, i0, l2, l3, b1, v5, o1, v4 << 15 & 0x70000 | (v1 >> 6 & 0x1C00 | (v1 >> 6 & 0x380 | 72) | v6), 0);
        k k0 = l4.getSizeResolver();
        AsyncImageKt.Content((k0 instanceof ConstraintsSizeResolver ? w1.then(((w)k0)) : w1), asyncImagePainter0, s, g1, b1, f1, d01, o1, v1 >> 9 & 0x1C00 | v1 << 3 & 0x380 | v6 | v1 >> 9 & 0x70000 | 0x380000 & v1 >> 9);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, s, i0, w1, l2, l3, g1, b1, f1, d01, v5, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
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
                    AsyncImageKt.AsyncImage-MvsnxeU(this.$model, this.$contentDescription, this.$imageLoader, this.$modifier, this.$transform, this.$onState, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, this.$filterQuality, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void AsyncImage-Q4Kwu38(Object object0, String s, i i0, w w0, Painter painter0, Painter painter1, Painter painter2, l l0, l l1, l l2, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2, int v3) {
        ((s)o0).startReplaceableGroup(0xF156DFF9);
        w w1 = (v3 & 8) == 0 ? w0 : w.Companion;
        Painter painter3 = (v3 & 0x20) == 0 ? painter1 : null;
        AsyncImageKt.AsyncImage-MvsnxeU(object0, s, i0, w1, UtilsKt.transformOf(((v3 & 16) == 0 ? painter0 : null), painter3, ((v3 & 0x40) == 0 ? painter2 : painter3)), UtilsKt.onStateOf(((v3 & 0x80) == 0 ? l0 : null), ((v3 & 0x100) == 0 ? l1 : null), ((v3 & 0x200) == 0 ? l2 : null)), ((v3 & 0x400) == 0 ? g0 : g.Companion.getCenter()), ((v3 & 0x800) == 0 ? b0 : B.Companion.getFit()), ((v3 & 0x1000) == 0 ? f : 1.0f), ((v3 & 0x2000) == 0 ? d00 : null), ((v3 & 0x4000) == 0 ? v : DrawScope.Companion.getDefaultFilterQuality-f-v9h1I()), ((s)o0), v1 & 0x1C00 | (v1 & 0x70 | 520) | 0x380000 & v2 << 18 | 0x1C00000 & v2 << 18 | 0xE000000 & v2 << 18 | v2 << 18 & 0x70000000, v2 >> 12 & 14, 0);
        ((s)o0).endReplaceableGroup();
    }

    public static final void Content(w w0, Painter painter0, String s, g g0, B b0, float f, d0 d00, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(10290533);
        w w1 = f.clipToBounds((s == null ? w0 : q.semantics$default(w0, false, new AsyncImageKt.contentDescription.1(s), 1, null))).then(new ContentPainterModifier(painter0, g0, b0, f, d00));
        AsyncImageKt.Content.1 asyncImageKt$Content$10 = AsyncImageKt.Content.1.INSTANCE;
        ((s)o1).startReplaceableGroup(0x207BAF9A);
        int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
        w w2 = n.materializeModifier(((s)o1), w1);
        F f1 = ((s)o1).getCurrentCompositionLocalMap();
        androidx.compose.ui.node.f f2 = androidx.compose.ui.node.g.Companion;
        a a0 = f2.getConstructor();
        ((s)o1).startReplaceableGroup(1405779621);
        if(((s)o1).getApplier() == null) {
            androidx.compose.runtime.k.invalidApplier();
        }
        ((s)o1).startReusableNode();
        if(((s)o1).getInserting()) {
            ((s)o1).createNode(new a(a0) {
                final a $factory;

                {
                    this.$factory = a0;
                    super(0);
                }

                @Override  // U7.a
                public final Object invoke() {
                    return this.$factory.invoke();
                }
            });
        }
        else {
            ((s)o1).useNode();
        }
        o o2 = Updater.constructor-impl(((s)o1));
        Updater.set-impl(o2, asyncImageKt$Content$10, f2.getSetMeasurePolicy());
        Updater.set-impl(o2, f1, f2.getSetResolvedCompositionLocals());
        Updater.set-impl(o2, w2, f2.getSetModifier());
        p p0 = f2.getSetCompositeKeyHash();
        if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
            z.w(v1, ((s)o2), v1, p0);
        }
        ((s)o1).endNode();
        ((s)o1).endReplaceableGroup();
        ((s)o1).endReplaceableGroup();
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, painter0, s, g0, b0, f, d00, v) {
                final int $$changed;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
                final String $contentDescription;
                final B $contentScale;
                final w $modifier;
                final Painter $painter;

                {
                    this.$modifier = w0;
                    this.$painter = painter0;
                    this.$contentDescription = s;
                    this.$alignment = g0;
                    this.$contentScale = b0;
                    this.$alpha = f;
                    this.$colorFilter = d00;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AsyncImageKt.Content(this.$modifier, this.$painter, this.$contentDescription, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final j access$toSizeOrNull-BRTryo0(long v) {
        if(c.isZero-impl(v)) {
            return null;
        }
        if(c.getHasBoundedWidth-impl(v)) {
            coil.size.c c0 = coil.size.a.Dimension(c.getMaxWidth-impl(v));
            return c.getHasBoundedHeight-impl(v) ? new j(c0, coil.size.a.Dimension(c.getMaxHeight-impl(v))) : new j(c0, d.INSTANCE);
        }
        return c.getHasBoundedHeight-impl(v) ? new j(d.INSTANCE, coil.size.a.Dimension(c.getMaxHeight-impl(v))) : new j(d.INSTANCE, d.INSTANCE);
    }

    public static final coil.request.l updateRequest(coil.request.l l0, B b0, o o0, int v) {
        k k0;
        ((s)o0).startReplaceableGroup(0x17FBA9D7);
        if(l0.getDefined().getSizeResolver() == null) {
            if(A.areEqual(b0, B.Companion.getNone())) {
                k0 = coil.size.l.create(j.ORIGINAL);
            }
            else {
                ((s)o0).startReplaceableGroup(0xE2A708A4);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new ConstraintsSizeResolver();
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceableGroup();
                k0 = (k)object0;
            }
            l0 = coil.request.l.newBuilder$default(l0, null, 1, null).size(k0).build();
        }
        ((s)o0).endReplaceableGroup();
        return l0;
    }
}

