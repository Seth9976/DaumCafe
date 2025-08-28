package androidx.compose.material3;

import G.z;
import O.r;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.draw.m;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.painter.a;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import androidx.compose.ui.graphics.vector.f;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class IconKt {
    public static final w a;

    static {
        float f = z.INSTANCE.getIconSize-D9Ej5fM();
        IconKt.a = SizeKt.size-3ABfNKs(w.Companion, f);
    }

    public static final void Icon(Painter painter0, i0 i00, String s, w w0, o o0, int v, int v1) {
        w w3;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1755070997);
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
            v2 |= (((s)o1).changedInstance(i00) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 8) != 0) {
                w0 = w.Companion;
            }
            ((s)o1).startReplaceGroup(0x80287FE0);
            if(s == null) {
                w1 = w.Companion;
            }
            else {
                t t0 = w.Companion;
                Object object0 = ((s)o1).rememberedValue();
                if((v2 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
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
                w1 = q.semantics$default(t0, false, ((l)object0), 1, null);
            }
            ((s)o1).endReplaceGroup();
            w w2 = w0.toolingGraphicsLayer(w0);
            if(r.equals-impl0(painter0.getIntrinsicSize-NH-jbRc(), r.Companion.getUnspecified-NH-jbRc())) {
                w3 = IconKt.a;
            }
            else {
                long v3 = painter0.getIntrinsicSize-NH-jbRc();
                if(Float.isInfinite(r.getWidth-impl(v3)) && Float.isInfinite(r.getHeight-impl(v3))) {
                    w3 = IconKt.a;
                }
                else {
                    long v4 = painter0.getIntrinsicSize-NH-jbRc();
                    IconKt.defaultSizeForColorProducer.1 iconKt$defaultSizeForColorProducer$10 = new IconKt.defaultSizeForColorProducer.1(r.getWidth-impl(v4), r.getHeight-impl(v4));
                    w3 = W.layout(w.Companion, iconKt$defaultSizeForColorProducer$10);
                }
            }
            w w4 = w2.then(w3);
            boolean z = ((s)o1).changedInstance(painter0);
            boolean z1 = ((s)o1).changedInstance(i00);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new l(painter0, i00) {
                    final Painter $painter;
                    final i0 $tint;

                    {
                        this.$painter = painter0;
                        this.$tint = i00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        d0 d00;
                        Painter painter0 = this.$painter;
                        i0 i00 = this.$tint;
                        long v = drawScope0.getSize-NH-jbRc();
                        if(i00 == null) {
                            d00 = null;
                        }
                        else {
                            long v1 = i00.invoke-0d7_KjU();
                            d00 = c0.tint-xETnrds$default(d0.Companion, v1, 0, 2, null);
                        }
                        Painter.draw-x_KDEd0$default(painter0, drawScope0, v, 0.0f, d00, 2, null);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            BoxKt.Box(i.drawBehind(w4, ((l)object1)).then(w1), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(painter0, i00, s, w0, v, v1) {
                final int $$changed;
                final int $$default;
                final String $contentDescription;
                final w $modifier;
                final Painter $painter;
                final i0 $tint;

                {
                    this.$painter = painter0;
                    this.$tint = i00;
                    this.$contentDescription = s;
                    this.$modifier = w0;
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
                    IconKt.Icon(this.$painter, this.$tint, this.$contentDescription, this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Icon-ww6aTOc(A0 a00, String s, w w0, long v, o o0, int v1, int v2) {
        long v4;
        w w1;
        long v6;
        w w2;
        int v5;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1092052280);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changedInstance(a00) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= ((v2 & 8) != 0 || !((s)o1).changed(v) ? 0x400 : 0x800);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 4) == 0 ? w0 : w.Companion;
                if((v2 & 8) == 0) {
                    v5 = v3;
                    w2 = w3;
                    v6 = v;
                }
                else {
                    v5 = v3 & 0xFFFFE3FF;
                    w2 = w3;
                    v6 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                v5 = v3;
                w2 = w0;
                v6 = v;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(a00);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                a a0 = new a(a00, 0L, 0L, 6, null);
                ((s)o1).updateRememberedValue(a0);
                object0 = a0;
            }
            IconKt.Icon-ww6aTOc(((a)object0), s, w2, v6, ((s)o1), v5 & 0x1FF0, 0);
            w1 = w2;
            v4 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a00, s, w1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final A0 $bitmap;
                final String $contentDescription;
                final w $modifier;
                final long $tint;

                {
                    this.$bitmap = a00;
                    this.$contentDescription = s;
                    this.$modifier = w0;
                    this.$tint = v;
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
                    IconKt.Icon-ww6aTOc(this.$bitmap, this.$contentDescription, this.$modifier, this.$tint, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Icon-ww6aTOc(Painter painter0, String s, w w0, long v, o o0, int v1, int v2) {
        w w2;
        w w5;
        w w3;
        int v5;
        long v4;
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x80500507);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changedInstance(painter0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x800 : 0x400;
            }
            else {
                v4 = v;
                v5 = 0x400;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    v4 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                    v3 &= 0xFFFFE3FF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
            }
            w2 = w1;
            ((s)o1).endDefaults();
            boolean z = (v3 & 0x1C00 ^ 0xC00) > 0x800 && ((s)o1).changed(v4) || (v3 & 0xC00) == 0x800;
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = b0.equals-impl0(v4, b0.Companion.getUnspecified-0d7_KjU()) ? null : c0.tint-xETnrds$default(d0.Companion, v4, 0, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).startReplaceGroup(0x80278E00);
            if(s == null) {
                w3 = w.Companion;
            }
            else {
                t t0 = w.Companion;
                Object object1 = ((s)o1).rememberedValue();
                if((v3 & 0x70) == 0x20 || object1 == o.Companion.getEmpty()) {
                    object1 = new l(s) {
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
                    ((s)o1).updateRememberedValue(object1);
                }
                w3 = q.semantics$default(t0, false, ((l)object1), 1, null);
            }
            ((s)o1).endReplaceGroup();
            w w4 = w0.toolingGraphicsLayer(w2);
            if(r.equals-impl0(painter0.getIntrinsicSize-NH-jbRc(), r.Companion.getUnspecified-NH-jbRc())) {
                w5 = IconKt.a;
            }
            else {
                long v6 = painter0.getIntrinsicSize-NH-jbRc();
                w5 = Float.isInfinite(r.getWidth-impl(v6)) && Float.isInfinite(r.getHeight-impl(v6)) ? IconKt.a : w.Companion;
            }
            BoxKt.Box(m.paint$default(w4.then(w5), painter0, false, null, B.Companion.getFit(), 0.0f, ((d0)object0), 22, null).then(w3), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(painter0, s, w2, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final String $contentDescription;
                final w $modifier;
                final Painter $painter;
                final long $tint;

                {
                    this.$painter = painter0;
                    this.$contentDescription = s;
                    this.$modifier = w0;
                    this.$tint = v;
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
                    IconKt.Icon-ww6aTOc(this.$painter, this.$contentDescription, this.$modifier, this.$tint, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Icon-ww6aTOc(f f0, String s, w w0, long v, o o0, int v1, int v2) {
        w w2;
        int v5;
        long v4;
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xF86FCC34);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(f0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            w1 = w0;
        }
        else if((v1 & 0x180) == 0) {
            w1 = w0;
            v3 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x800 : 0x400;
            }
            else {
                v4 = v;
                v5 = 0x400;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 8) != 0) {
                    v4 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                    v3 &= 0xFFFFE3FF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
            }
            w2 = w1;
            ((s)o1).endDefaults();
            IconKt.Icon-ww6aTOc(VectorPainterKt.rememberVectorPainter(f0, ((s)o1), v3 & 14), s, w2, v4, ((s)o1), VectorPainter.$stable | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f0, s, w2, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final String $contentDescription;
                final f $imageVector;
                final w $modifier;
                final long $tint;

                {
                    this.$imageVector = f0;
                    this.$contentDescription = s;
                    this.$modifier = w0;
                    this.$tint = v;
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
                    IconKt.Icon-ww6aTOc(this.$imageVector, this.$contentDescription, this.$modifier, this.$tint, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

