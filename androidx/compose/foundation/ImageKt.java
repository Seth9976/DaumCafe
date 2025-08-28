package androidx.compose.foundation;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.m;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.painter.b;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class ImageKt {
    @f
    public static final void Image(A0 a00, String s, w w0, g g0, B b0, float f, d0 d00, o o0, int v, int v1) {
        w w1 = (v1 & 4) == 0 ? w0 : w.Companion;
        ImageKt.Image-5h-nEew(a00, s, w1, ((v1 & 8) == 0 ? g0 : g.Companion.getCenter()), ((v1 & 16) == 0 ? b0 : B.Companion.getFit()), ((v1 & 0x20) == 0 ? f : 1.0f), ((v1 & 0x40) == 0 ? d00 : null), q0.Companion.getLow-f-v9h1I(), o0, v & 0x3FFFFE, 0);
    }

    public static final void Image(Painter painter0, String s, w w0, g g0, B b0, float f, d0 d00, o o0, int v, int v1) {
        float f1;
        B b1;
        w w1;
        d0 d01;
        w w3;
        g g1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x441D0E20);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(painter0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            g1 = g0;
        }
        else if((v & 0xC00) == 0) {
            g1 = g0;
            v2 |= (((s)o1).changed(g1) ? 0x800 : 0x400);
        }
        else {
            g1 = g0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(b0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(d00) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 4) == 0 ? w0 : w.Companion;
            g g2 = (v1 & 8) == 0 ? g1 : g.Companion.getCenter();
            B b2 = (v1 & 16) == 0 ? b0 : B.Companion.getFit();
            float f2 = (v1 & 0x20) == 0 ? f : 1.0f;
            d0 d02 = (v1 & 0x40) == 0 ? d00 : null;
            if(s == null) {
                ((s)o1).startReplaceGroup(1040398089);
                ((s)o1).endReplaceGroup();
                w3 = w.Companion;
            }
            else {
                ((s)o1).startReplaceGroup(1040258775);
                t t0 = w.Companion;
                Object object0 = ((s)o1).rememberedValue();
                if((v2 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                    object0 = new l(s) {
                        final String $contentDescription;

                        {
                            this.$contentDescription = s;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                            SemanticsPropertiesKt.setContentDescription(w0, this.$contentDescription);
                            SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getImage-o7Vup1c());
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                w3 = q.semantics$default(t0, false, ((l)object0), 1, null);
                ((s)o1).endReplaceGroup();
            }
            w w4 = m.paint$default(androidx.compose.ui.draw.f.clipToBounds(w2.then(w3)), painter0, false, g2, b2, f2, d02, 2, null);
            ImageKt.Image.1 imageKt$Image$10 = ImageKt.Image.1.INSTANCE;
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            w w5 = n.materializeModifier(o1, w4);
            F f3 = ((s)o1).getCurrentCompositionLocalMap();
            androidx.compose.ui.node.f f4 = androidx.compose.ui.node.g.Companion;
            a a0 = f4.getConstructor();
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
            Updater.set-impl(o2, imageKt$Image$10, f4.getSetMeasurePolicy());
            Updater.set-impl(o2, f3, f4.getSetResolvedCompositionLocals());
            Updater.set-impl(o2, w5, f4.getSetModifier());
            p p0 = f4.getSetCompositeKeyHash();
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            ((s)o1).endNode();
            w1 = w2;
            g1 = g2;
            b1 = b2;
            f1 = f2;
            d01 = d02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            d01 = d00;
            w1 = w0;
            b1 = b0;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(painter0, s, w1, g1, b1, f1, d01, v, v1) {
                final int $$changed;
                final int $$default;
                final g $alignment;
                final float $alpha;
                final d0 $colorFilter;
                final String $contentDescription;
                final B $contentScale;
                final w $modifier;
                final Painter $painter;

                {
                    this.$painter = painter0;
                    this.$contentDescription = s;
                    this.$modifier = w0;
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
                    ImageKt.Image(this.$painter, this.$contentDescription, this.$modifier, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Image(androidx.compose.ui.graphics.vector.f f0, String s, w w0, g g0, B b0, float f1, d0 d00, o o0, int v, int v1) {
        w w1 = (v1 & 4) == 0 ? w0 : w.Companion;
        ImageKt.Image(VectorPainterKt.rememberVectorPainter(f0, o0, v & 14), s, w1, ((v1 & 8) == 0 ? g0 : g.Companion.getCenter()), ((v1 & 16) == 0 ? b0 : B.Companion.getFit()), ((v1 & 0x20) == 0 ? f1 : 1.0f), ((v1 & 0x40) == 0 ? d00 : null), o0, VectorPainter.$stable | v & 0x70 | v & 0x380 | v & 0x1C00 | 0xE000 & v | 0x70000 & v | v & 0x380000, 0);
    }

    public static final void Image-5h-nEew(A0 a00, String s, w w0, g g0, B b0, float f, d0 d00, int v, o o0, int v1, int v2) {
        w w1 = (v2 & 4) == 0 ? w0 : w.Companion;
        g g1 = (v2 & 8) == 0 ? g0 : g.Companion.getCenter();
        B b1 = (v2 & 16) == 0 ? b0 : B.Companion.getFit();
        int v3 = (v2 & 0x80) == 0 ? v : DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        boolean z = ((s)o0).changed(a00);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = b.BitmapPainter-QZhYCtY$default(a00, 0L, 0L, v3, 6, null);
            ((s)o0).updateRememberedValue(object0);
        }
        ImageKt.Image(((androidx.compose.ui.graphics.painter.a)object0), s, w1, g1, b1, ((v2 & 0x20) == 0 ? f : 1.0f), ((v2 & 0x40) == 0 ? d00 : null), ((s)o0), v1 & 0x3FFFF0, 0);
    }
}

