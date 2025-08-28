package androidx.compose.material3;

import U7.l;
import U7.p;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.text.style.z;
import androidx.compose.ui.w;
import g0.E;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.f;
import kotlin.jvm.internal.Lambda;

public abstract class TextKt {
    public static final Z0 a;

    static {
        TextKt.a = CompositionLocalKt.compositionLocalOf(N1.structuralEqualityPolicy(), TextKt.LocalTextStyle.1.INSTANCE);
    }

    public static final void ProvideTextStyle(k0 k00, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xE49060A1);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(k00) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            k0 k01 = ((k0)((s)o1).consume(TextKt.a)).merge(k00);
            CompositionLocalKt.CompositionLocalProvider(TextKt.a.provides(k01), p0, ((s)o1), v1 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(k00, p0, v) {
                final int $$changed;
                final p $content;
                final k0 $value;

                {
                    this.$value = k00;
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
                    TextKt.ProvideTextStyle(this.$value, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    @f
    public static final void Text--4IGK_g(i i0, w w0, long v, long v1, H h0, T t0, t t1, long v2, z z0, x x0, long v3, int v4, boolean z1, int v5, Map map0, l l0, k0 k00, o o0, int v6, int v7, int v8) {
        k0 k01;
        l l1;
        Map map1;
        int v27;
        boolean z3;
        int v26;
        long v25;
        x x1;
        z z2;
        long v24;
        t t3;
        T t2;
        H h1;
        long v23;
        long v22;
        w w1;
        long v33;
        int v32;
        k0 k02;
        l l2;
        Map map2;
        int v31;
        boolean z5;
        int v30;
        long v29;
        x x2;
        z z4;
        T t4;
        H h2;
        long v28;
        w w2;
        int v21;
        int v20;
        int v19;
        int v18;
        int v17;
        int v15;
        int v14;
        int v13;
        int v9;
        o o1 = ((s)o0).startRestartGroup(0xD620D0F);
        if((v8 & 1) == 0) {
            v9 = (v6 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v6 : v6;
        }
        else {
            v9 = v6 | 6;
        }
        if((v8 & 2) != 0) {
            v9 |= 0x30;
        }
        else if((v6 & 0x30) == 0) {
            v9 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v8 & 4) != 0) {
            v9 |= 0x180;
        }
        else if((v6 & 0x180) == 0) {
            v9 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        int v10 = 0x400;
        if((v8 & 8) != 0) {
            v9 |= 0xC00;
        }
        else if((v6 & 0xC00) == 0) {
            v9 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        int v11 = 0x2000;
        if((v8 & 16) != 0) {
            v9 |= 0x6000;
        }
        else if((v6 & 0x6000) == 0) {
            v9 |= (((s)o1).changed(h0) ? 0x4000 : 0x2000);
        }
        int v12 = 0x20000;
        if((v8 & 0x20) != 0) {
            v9 |= 0x30000;
        }
        else if((v6 & 0x30000) == 0) {
            v9 |= (((s)o1).changed(t0) ? 0x20000 : 0x10000);
        }
        if((v8 & 0x40) != 0) {
            v9 |= 0x180000;
        }
        else if((v6 & 0x180000) == 0) {
            v9 |= (((s)o1).changed(t1) ? 0x100000 : 0x80000);
        }
        if((v8 & 0x80) != 0) {
            v9 |= 0xC00000;
        }
        else if((v6 & 0xC00000) == 0) {
            v9 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v8 & 0x100) != 0) {
            v9 |= 0x6000000;
        }
        else if((0x6000000 & v6) == 0) {
            v9 |= (((s)o1).changed(z0) ? 0x4000000 : 0x2000000);
        }
        if((v8 & 0x200) != 0) {
            v9 |= 0x30000000;
        }
        else if((0x30000000 & v6) == 0) {
            v9 |= (((s)o1).changed(x0) ? 0x20000000 : 0x10000000);
        }
        if((v8 & 0x400) != 0) {
            v13 = v7 | 6;
            v14 = v8 & 0x200;
            v15 = v8 & 0x400;
        }
        else if((v7 & 6) == 0) {
            v14 = v8 & 0x200;
            v15 = v8 & 0x400;
            v13 = v7 | (((s)o1).changed(v3) ? 4 : 2);
        }
        else {
            v14 = v8 & 0x200;
            v15 = v8 & 0x400;
            v13 = v7;
        }
        if((v8 & 0x800) != 0) {
            v13 |= 0x30;
        }
        else if((v7 & 0x30) == 0) {
            v13 |= (((s)o1).changed(v4) ? 0x20 : 16);
        }
        int v16 = v13;
        if((v8 & 0x1000) == 0) {
            v18 = v8 & 0x1000;
            if((v7 & 0x180) == 0) {
                v17 = v8 & 0x800;
                v16 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
            }
            else {
                v17 = v8 & 0x800;
            }
        }
        else {
            v16 |= 0x180;
            v17 = v8 & 0x800;
            v18 = v8 & 0x1000;
        }
        if((v8 & 0x2000) != 0) {
            v16 |= 0xC00;
            v19 = v8 & 0x2000;
        }
        else if((v7 & 0xC00) == 0) {
            v19 = v8 & 0x2000;
            if(((s)o1).changed(v5)) {
                v10 = 0x800;
            }
            v16 |= v10;
        }
        else {
            v19 = v8 & 0x2000;
        }
        if((v8 & 0x4000) != 0) {
            v16 |= 0x6000;
            v20 = v8 & 0x4000;
        }
        else if((v7 & 0x6000) == 0) {
            v20 = v8 & 0x4000;
            if(((s)o1).changedInstance(map0)) {
                v11 = 0x4000;
            }
            v16 |= v11;
        }
        else {
            v20 = v8 & 0x4000;
        }
        if((0x8000 & v8) != 0) {
            v16 |= 0x30000;
            v21 = 0x8000 & v8;
        }
        else if((v7 & 0x30000) == 0) {
            v21 = 0x8000 & v8;
            if(!((s)o1).changedInstance(l0)) {
                v12 = 0x10000;
            }
            v16 |= v12;
        }
        else {
            v21 = 0x8000 & v8;
        }
        if((0x180000 & v7) == 0) {
            v16 |= ((v8 & 0x10000) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((306783379 & v9) != 306783378 || (0x92493 & v16) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v6 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v8 & 2) == 0 ? w0 : w.Companion;
                long v34 = (v8 & 4) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
                long v35 = (v8 & 8) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
                x x3 = null;
                long v36 = (v8 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
                if(v14 == 0) {
                    x3 = x0;
                }
                long v37 = v15 == 0 ? v3 : E.Companion.getUnspecified-XSAIIZE();
                int v38 = v17 == 0 ? v4 : Q.Companion.getClip-gIe3tQ8();
                Map map3 = v20 == 0 ? map0 : G0.emptyMap();
                l l3 = v21 == 0 ? l0 : androidx.compose.material3.TextKt.Text.6.INSTANCE;
                if((v8 & 0x10000) == 0) {
                    k02 = k00;
                }
                else {
                    v16 &= 0xFFC7FFFF;
                    k02 = (k0)((s)o1).consume(TextKt.a);
                }
                x2 = x3;
                z4 = (v8 & 0x100) == 0 ? z0 : null;
                v30 = v38;
                h2 = (v8 & 16) == 0 ? h0 : null;
                t4 = (v8 & 0x20) == 0 ? t0 : null;
                z5 = v18 == 0 ? z1 : true;
                v32 = v16;
                v31 = v19 == 0 ? v5 : 0x7FFFFFFF;
                map2 = map3;
                l2 = l3;
                v22 = v34;
                v28 = v35;
                v33 = v36;
                v29 = v37;
                t3 = (v8 & 0x40) == 0 ? t1 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v8 & 0x10000) != 0) {
                    v16 &= 0xFFC7FFFF;
                }
                w2 = w0;
                v22 = v;
                v28 = v1;
                h2 = h0;
                t4 = t0;
                t3 = t1;
                z4 = z0;
                x2 = x0;
                v29 = v3;
                v30 = v4;
                z5 = z1;
                v31 = v5;
                map2 = map0;
                l2 = l0;
                k02 = k00;
                v32 = v16;
                v33 = v2;
            }
            ((s)o1).endDefaults();
            TextKt.Text-IbK3jfQ(i0, w2, v22, v28, h2, t4, t3, v33, z4, x2, v29, v30, z5, v31, 1, map2, l2, k02, ((s)o1), v9 & 0x7FFFFFFE, v32 & 14 | 0x6000 | v32 & 0x70 | v32 & 0x380 | v32 & 0x1C00 | 0x70000 & v32 << 3 | 0x380000 & v32 << 3 | v32 << 3 & 0x1C00000, 0);
            w1 = w2;
            v24 = v33;
            z2 = z4;
            x1 = x2;
            v25 = v29;
            v26 = v30;
            z3 = z5;
            v27 = v31;
            map1 = map2;
            l1 = l2;
            k01 = k02;
            h1 = h2;
            t2 = t4;
            v23 = v28;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v22 = v;
            v23 = v1;
            h1 = h0;
            t2 = t0;
            t3 = t1;
            v24 = v2;
            z2 = z0;
            x1 = x0;
            v25 = v3;
            v26 = v4;
            z3 = z1;
            v27 = v5;
            map1 = map0;
            l1 = l0;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, w1, v22, v23, h1, t2, t3, v24, z2, x1, v25, v26, z3, v27, map1, l1, k01, v6, v7, v8) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $color;
                final t $fontFamily;
                final long $fontSize;
                final H $fontStyle;
                final T $fontWeight;
                final Map $inlineContent;
                final long $letterSpacing;
                final long $lineHeight;
                final int $maxLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;
                final x $textAlign;
                final z $textDecoration;

                {
                    this.$text = i0;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$fontSize = v1;
                    this.$fontStyle = h0;
                    this.$fontWeight = t0;
                    this.$fontFamily = t1;
                    this.$letterSpacing = v2;
                    this.$textDecoration = z0;
                    this.$textAlign = x0;
                    this.$lineHeight = v3;
                    this.$overflow = v4;
                    this.$softWrap = z1;
                    this.$maxLines = v5;
                    this.$inlineContent = map0;
                    this.$onTextLayout = l0;
                    this.$style = k00;
                    this.$$changed = v6;
                    this.$$changed1 = v7;
                    this.$$default = v8;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextKt.Text--4IGK_g(this.$text, this.$modifier, this.$color, this.$fontSize, this.$fontStyle, this.$fontWeight, this.$fontFamily, this.$letterSpacing, this.$textDecoration, this.$textAlign, this.$lineHeight, this.$overflow, this.$softWrap, this.$maxLines, this.$inlineContent, this.$onTextLayout, this.$style, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.TextKt.Text.6 extends Lambda implements l {
            public static final androidx.compose.material3.TextKt.Text.6 INSTANCE;

            static {
                androidx.compose.material3.TextKt.Text.6.INSTANCE = new androidx.compose.material3.TextKt.Text.6();
            }

            public androidx.compose.material3.TextKt.Text.6() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(a0 a00) {
            }
        }

    }

    public static final void Text--4IGK_g(String s, w w0, long v, long v1, H h0, T t0, t t1, long v2, z z0, x x0, long v3, int v4, boolean z1, int v5, int v6, l l0, k0 k00, o o0, int v7, int v8, int v9) {
        k0 k01;
        l l1;
        int v29;
        int v28;
        boolean z3;
        int v27;
        long v26;
        x x1;
        z z2;
        long v25;
        t t3;
        T t2;
        H h1;
        long v24;
        long v23;
        w w1;
        long v39;
        long v34;
        int v33;
        k0 k02;
        x x2;
        z z4;
        long v32;
        t t4;
        long v31;
        long v30;
        w w2;
        int v22;
        int v21;
        int v20;
        int v19;
        int v18;
        int v16;
        int v15;
        int v14;
        int v10;
        o o1 = ((s)o0).startRestartGroup(-2055108902);
        if((v9 & 1) == 0) {
            v10 = (v7 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v7 : v7;
        }
        else {
            v10 = v7 | 6;
        }
        if((v9 & 2) != 0) {
            v10 |= 0x30;
        }
        else if((v7 & 0x30) == 0) {
            v10 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v9 & 4) != 0) {
            v10 |= 0x180;
        }
        else if((v7 & 0x180) == 0) {
            v10 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        int v11 = 0x400;
        if((v9 & 8) != 0) {
            v10 |= 0xC00;
        }
        else if((v7 & 0xC00) == 0) {
            v10 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        int v12 = 0x2000;
        if((v9 & 16) != 0) {
            v10 |= 0x6000;
        }
        else if((v7 & 0x6000) == 0) {
            v10 |= (((s)o1).changed(h0) ? 0x4000 : 0x2000);
        }
        int v13 = 0x20000;
        if((v9 & 0x20) != 0) {
            v10 |= 0x30000;
        }
        else if((v7 & 0x30000) == 0) {
            v10 |= (((s)o1).changed(t0) ? 0x20000 : 0x10000);
        }
        if((v9 & 0x40) != 0) {
            v10 |= 0x180000;
        }
        else if((v7 & 0x180000) == 0) {
            v10 |= (((s)o1).changed(t1) ? 0x100000 : 0x80000);
        }
        if((v9 & 0x80) != 0) {
            v10 |= 0xC00000;
        }
        else if((v7 & 0xC00000) == 0) {
            v10 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v9 & 0x100) != 0) {
            v10 |= 0x6000000;
        }
        else if((0x6000000 & v7) == 0) {
            v10 |= (((s)o1).changed(z0) ? 0x4000000 : 0x2000000);
        }
        if((v9 & 0x200) != 0) {
            v10 |= 0x30000000;
        }
        else if((0x30000000 & v7) == 0) {
            v10 |= (((s)o1).changed(x0) ? 0x20000000 : 0x10000000);
        }
        if((v9 & 0x400) != 0) {
            v14 = v8 | 6;
            v15 = v9 & 0x200;
            v16 = v9 & 0x400;
        }
        else if((v8 & 6) == 0) {
            v15 = v9 & 0x200;
            v16 = v9 & 0x400;
            v14 = v8 | (((s)o1).changed(v3) ? 4 : 2);
        }
        else {
            v15 = v9 & 0x200;
            v16 = v9 & 0x400;
            v14 = v8;
        }
        if((v9 & 0x800) != 0) {
            v14 |= 0x30;
        }
        else if((v8 & 0x30) == 0) {
            v14 |= (((s)o1).changed(v4) ? 0x20 : 16);
        }
        int v17 = v14;
        if((v9 & 0x1000) == 0) {
            v19 = v9 & 0x1000;
            if((v8 & 0x180) == 0) {
                v18 = v9 & 0x800;
                v17 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
            }
            else {
                v18 = v9 & 0x800;
            }
        }
        else {
            v17 |= 0x180;
            v18 = v9 & 0x800;
            v19 = v9 & 0x1000;
        }
        if((v9 & 0x2000) != 0) {
            v17 |= 0xC00;
            v20 = v9 & 0x2000;
        }
        else if((v8 & 0xC00) == 0) {
            v20 = v9 & 0x2000;
            if(((s)o1).changed(v5)) {
                v11 = 0x800;
            }
            v17 |= v11;
        }
        else {
            v20 = v9 & 0x2000;
        }
        if((v9 & 0x4000) != 0) {
            v17 |= 0x6000;
            v21 = v9 & 0x4000;
        }
        else if((v8 & 0x6000) == 0) {
            v21 = v9 & 0x4000;
            if(((s)o1).changed(v6)) {
                v12 = 0x4000;
            }
            v17 |= v12;
        }
        else {
            v21 = v9 & 0x4000;
        }
        if((0x8000 & v9) != 0) {
            v17 |= 0x30000;
            v22 = 0x8000 & v9;
        }
        else if((v8 & 0x30000) == 0) {
            v22 = 0x8000 & v9;
            if(!((s)o1).changedInstance(l0)) {
                v13 = 0x10000;
            }
            v17 |= v13;
        }
        else {
            v22 = 0x8000 & v9;
        }
        if((0x180000 & v8) == 0) {
            v17 |= ((v9 & 0x10000) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((306783379 & v10) != 306783378 || (0x92493 & v17) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v7 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v9 & 2) == 0 ? w0 : w.Companion;
                v30 = (v9 & 4) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
                v31 = (v9 & 8) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
                l l2 = null;
                h1 = (v9 & 16) == 0 ? h0 : null;
                t2 = (v9 & 0x20) == 0 ? t0 : null;
                t4 = (v9 & 0x40) == 0 ? t1 : null;
                long v35 = (v9 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
                long v36 = v16 == 0 ? v3 : E.Companion.getUnspecified-XSAIIZE();
                int v37 = v18 == 0 ? v4 : Q.Companion.getClip-gIe3tQ8();
                int v38 = 1;
                boolean z5 = v19 == 0 ? z1 : true;
                v28 = v20 == 0 ? v5 : 0x7FFFFFFF;
                if(v21 == 0) {
                    v38 = v6;
                }
                if(v22 == 0) {
                    l2 = l0;
                }
                if((v9 & 0x10000) == 0) {
                    k02 = k00;
                    l1 = l2;
                    v33 = v17;
                }
                else {
                    k02 = (k0)((s)o1).consume(TextKt.a);
                    l1 = l2;
                    v33 = v17 & 0xFFC7FFFF;
                }
                v29 = v38;
                z3 = z5;
                v34 = v36;
                v27 = v37;
                x2 = v15 == 0 ? x0 : null;
                z4 = (v9 & 0x100) == 0 ? z0 : null;
                v32 = v35;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v9 & 0x10000) != 0) {
                    v17 &= 0xFFC7FFFF;
                }
                w2 = w0;
                v30 = v;
                v31 = v1;
                h1 = h0;
                t2 = t0;
                t4 = t1;
                v32 = v2;
                z4 = z0;
                x2 = x0;
                v27 = v4;
                z3 = z1;
                v28 = v5;
                v29 = v6;
                l1 = l0;
                k02 = k00;
                v33 = v17;
                v34 = v3;
            }
            ((s)o1).endDefaults();
            ((s)o1).startReplaceGroup(0x930C9133);
            if(v30 == 16L) {
                ((s)o1).startReplaceGroup(0x930C9438);
                long v40 = k02.getColor-0d7_KjU();
                if(v40 == 16L) {
                    v40 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                }
                ((s)o1).endReplaceGroup();
                v39 = v40;
            }
            else {
                v39 = v30;
            }
            ((s)o1).endReplaceGroup();
            BasicTextKt.BasicText-VhcvRP8(s, w2, k0.merge-dA7vx0o$default(k02, v39, v31, t2, h1, null, t4, null, v32, null, null, null, 0L, z4, null, null, (x2 == null ? x.Companion.getUnspecified-e0LSkKk() : x2.unbox-impl()), 0, v34, null, null, 0, 0, null, null, 0xFD6F50, null), l1, v27, z3, v28, v29, null, ((s)o1), v10 & 0x7E | v33 >> 6 & 0x1C00 | 0xE000 & v33 << 9 | 0x70000 & v33 << 9 | 0x380000 & v33 << 9 | v33 << 9 & 0x1C00000, 0x100);
            w1 = w2;
            x1 = x2;
            v26 = v34;
            t3 = t4;
            v25 = v32;
            z2 = z4;
            v23 = v30;
            v24 = v31;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v23 = v;
            v24 = v1;
            h1 = h0;
            t2 = t0;
            t3 = t1;
            v25 = v2;
            z2 = z0;
            x1 = x0;
            v26 = v3;
            v27 = v4;
            z3 = z1;
            v28 = v5;
            v29 = v6;
            l1 = l0;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, w1, v23, v24, h1, t2, t3, v25, z2, x1, v26, v27, z3, v28, v29, l1, k01, v7, v8, v9) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $color;
                final t $fontFamily;
                final long $fontSize;
                final H $fontStyle;
                final T $fontWeight;
                final long $letterSpacing;
                final long $lineHeight;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final String $text;
                final x $textAlign;
                final z $textDecoration;

                {
                    this.$text = s;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$fontSize = v1;
                    this.$fontStyle = h0;
                    this.$fontWeight = t0;
                    this.$fontFamily = t1;
                    this.$letterSpacing = v2;
                    this.$textDecoration = z0;
                    this.$textAlign = x0;
                    this.$lineHeight = v3;
                    this.$overflow = v4;
                    this.$softWrap = z1;
                    this.$maxLines = v5;
                    this.$minLines = v6;
                    this.$onTextLayout = l0;
                    this.$style = k00;
                    this.$$changed = v7;
                    this.$$changed1 = v8;
                    this.$$default = v9;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextKt.Text--4IGK_g(this.$text, this.$modifier, this.$color, this.$fontSize, this.$fontStyle, this.$fontWeight, this.$fontFamily, this.$letterSpacing, this.$textDecoration, this.$textAlign, this.$lineHeight, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$onTextLayout, this.$style, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void Text-IbK3jfQ(i i0, w w0, long v, long v1, H h0, T t0, t t1, long v2, z z0, x x0, long v3, int v4, boolean z1, int v5, int v6, Map map0, l l0, k0 k00, o o0, int v7, int v8, int v9) {
        k0 k01;
        l l1;
        Map map1;
        int v29;
        int v28;
        boolean z3;
        int v27;
        long v26;
        x x1;
        z z2;
        long v25;
        t t3;
        T t2;
        H h1;
        long v24;
        long v23;
        w w1;
        long v41;
        boolean z5;
        int v37;
        k0 k02;
        l l2;
        Map map2;
        int v36;
        int v35;
        int v34;
        long v33;
        x x2;
        z z4;
        long v32;
        t t5;
        T t4;
        H h2;
        long v31;
        long v30;
        w w2;
        int v22;
        int v21;
        int v20;
        int v19;
        int v18;
        int v17;
        int v15;
        int v14;
        int v13;
        int v10;
        o o1 = ((s)o0).startRestartGroup(2027001676);
        if((v9 & 1) == 0) {
            v10 = (v7 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v7 : v7;
        }
        else {
            v10 = v7 | 6;
        }
        if((v9 & 2) != 0) {
            v10 |= 0x30;
        }
        else if((v7 & 0x30) == 0) {
            v10 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v9 & 4) != 0) {
            v10 |= 0x180;
        }
        else if((v7 & 0x180) == 0) {
            v10 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        int v11 = 0x400;
        if((v9 & 8) != 0) {
            v10 |= 0xC00;
        }
        else if((v7 & 0xC00) == 0) {
            v10 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        int v12 = 0x2000;
        if((v9 & 16) != 0) {
            v10 |= 0x6000;
        }
        else if((v7 & 0x6000) == 0) {
            v10 |= (((s)o1).changed(h0) ? 0x4000 : 0x2000);
        }
        if((v9 & 0x20) != 0) {
            v10 |= 0x30000;
        }
        else if((v7 & 0x30000) == 0) {
            v10 |= (((s)o1).changed(t0) ? 0x20000 : 0x10000);
        }
        if((v9 & 0x40) != 0) {
            v10 |= 0x180000;
        }
        else if((v7 & 0x180000) == 0) {
            v10 |= (((s)o1).changed(t1) ? 0x100000 : 0x80000);
        }
        if((v9 & 0x80) != 0) {
            v10 |= 0xC00000;
        }
        else if((v7 & 0xC00000) == 0) {
            v10 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v9 & 0x100) != 0) {
            v10 |= 0x6000000;
        }
        else if((0x6000000 & v7) == 0) {
            v10 |= (((s)o1).changed(z0) ? 0x4000000 : 0x2000000);
        }
        if((v9 & 0x200) != 0) {
            v10 |= 0x30000000;
        }
        else if((0x30000000 & v7) == 0) {
            v10 |= (((s)o1).changed(x0) ? 0x20000000 : 0x10000000);
        }
        if((v9 & 0x400) != 0) {
            v13 = v8 | 6;
            v14 = v9 & 0x200;
            v15 = v9 & 0x400;
        }
        else if((v8 & 6) == 0) {
            v14 = v9 & 0x200;
            v15 = v9 & 0x400;
            v13 = v8 | (((s)o1).changed(v3) ? 4 : 2);
        }
        else {
            v14 = v9 & 0x200;
            v15 = v9 & 0x400;
            v13 = v8;
        }
        if((v9 & 0x800) != 0) {
            v13 |= 0x30;
        }
        else if((v8 & 0x30) == 0) {
            v13 |= (((s)o1).changed(v4) ? 0x20 : 16);
        }
        int v16 = v13;
        if((v9 & 0x1000) == 0) {
            v18 = v9 & 0x1000;
            if((v8 & 0x180) == 0) {
                v17 = v9 & 0x800;
                v16 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
            }
            else {
                v17 = v9 & 0x800;
            }
        }
        else {
            v16 |= 0x180;
            v17 = v9 & 0x800;
            v18 = v9 & 0x1000;
        }
        if((v9 & 0x2000) != 0) {
            v16 |= 0xC00;
            v19 = v9 & 0x2000;
        }
        else if((v8 & 0xC00) == 0) {
            v19 = v9 & 0x2000;
            if(((s)o1).changed(v5)) {
                v11 = 0x800;
            }
            v16 |= v11;
        }
        else {
            v19 = v9 & 0x2000;
        }
        if((v9 & 0x4000) != 0) {
            v16 |= 0x6000;
            v20 = v9 & 0x4000;
        }
        else if((v8 & 0x6000) == 0) {
            v20 = v9 & 0x4000;
            if(((s)o1).changed(v6)) {
                v12 = 0x4000;
            }
            v16 |= v12;
        }
        else {
            v20 = v9 & 0x4000;
        }
        if((0x8000 & v9) != 0) {
            v16 |= 0x30000;
            v21 = 0x8000 & v9;
        }
        else if((v8 & 0x30000) == 0) {
            v21 = 0x8000 & v9;
            v16 |= (((s)o1).changedInstance(map0) ? 0x20000 : 0x10000);
        }
        else {
            v21 = 0x8000 & v9;
        }
        if((0x10000 & v9) != 0) {
            v16 |= 0x180000;
            v22 = 0x10000 & v9;
        }
        else if((v8 & 0x180000) == 0) {
            v22 = 0x10000 & v9;
            v16 |= (((s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        else {
            v22 = 0x10000 & v9;
        }
        if((v8 & 0xC00000) == 0) {
            v16 |= ((v9 & 0x20000) != 0 || !((s)o1).changed(k00) ? 0x400000 : 0x800000);
        }
        if((306783379 & v10) != 306783378 || (0x492493 & v16) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v7 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v9 & 2) == 0 ? w0 : w.Companion;
                v30 = (v9 & 4) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
                v31 = (v9 & 8) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
                x2 = null;
                h2 = (v9 & 16) == 0 ? h0 : null;
                t4 = (v9 & 0x20) == 0 ? t0 : null;
                t5 = (v9 & 0x40) == 0 ? t1 : null;
                long v38 = (v9 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
                z4 = (v9 & 0x100) == 0 ? z0 : null;
                if(v14 == 0) {
                    x2 = x0;
                }
                long v39 = v15 == 0 ? v3 : E.Companion.getUnspecified-XSAIIZE();
                v34 = v17 == 0 ? v4 : Q.Companion.getClip-gIe3tQ8();
                int v40 = 1;
                boolean z6 = v18 == 0 ? z1 : true;
                v35 = v19 == 0 ? v5 : 0x7FFFFFFF;
                if(v20 == 0) {
                    v40 = v6;
                }
                Map map3 = v21 == 0 ? map0 : G0.emptyMap();
                l l3 = v22 == 0 ? l0 : androidx.compose.material3.TextKt.Text.4.INSTANCE;
                if((v9 & 0x20000) == 0) {
                    k02 = k00;
                    v37 = v16;
                }
                else {
                    k02 = (k0)((s)o1).consume(TextKt.a);
                    v37 = v16 & 0xFE3FFFFF;
                }
                z5 = z6;
                map2 = map3;
                l2 = l3;
                v36 = v40;
                v32 = v38;
                v33 = v39;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v9 & 0x20000) != 0) {
                    v16 &= 0xFE3FFFFF;
                }
                w2 = w0;
                v30 = v;
                v31 = v1;
                h2 = h0;
                t4 = t0;
                t5 = t1;
                v32 = v2;
                z4 = z0;
                x2 = x0;
                v33 = v3;
                v34 = v4;
                v35 = v5;
                v36 = v6;
                map2 = map0;
                l2 = l0;
                k02 = k00;
                v37 = v16;
                z5 = z1;
            }
            ((s)o1).endDefaults();
            ((s)o1).startReplaceGroup(0x930F8C53);
            if(v30 == 16L) {
                ((s)o1).startReplaceGroup(0x930F8F58);
                long v42 = k02.getColor-0d7_KjU();
                if(v42 == 16L) {
                    v42 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                }
                ((s)o1).endReplaceGroup();
                v41 = v42;
            }
            else {
                v41 = v30;
            }
            ((s)o1).endReplaceGroup();
            BasicTextKt.BasicText-RWo7tUw(i0, w2, k0.merge-dA7vx0o$default(k02, v41, v31, t4, h2, null, t5, null, v32, null, null, null, 0L, z4, null, null, (x2 == null ? x.Companion.getUnspecified-e0LSkKk() : x2.unbox-impl()), 0, v33, null, null, 0, 0, null, null, 0xFD6F50, null), l2, v34, z5, v35, v36, map2, null, ((s)o1), v10 & 0x7E | v37 >> 9 & 0x1C00 | 0xE000 & v37 << 9 | 0x70000 & v37 << 9 | 0x380000 & v37 << 9 | 0x1C00000 & v37 << 9 | v37 << 9 & 0xE000000, 0x200);
            t3 = t5;
            x1 = x2;
            v26 = v33;
            v28 = v35;
            v29 = v36;
            map1 = map2;
            t2 = t4;
            h1 = h2;
            z2 = z4;
            w1 = w2;
            v24 = v31;
            v27 = v34;
            z3 = z5;
            v25 = v32;
            v23 = v30;
            l1 = l2;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v23 = v;
            v24 = v1;
            h1 = h0;
            t2 = t0;
            t3 = t1;
            v25 = v2;
            z2 = z0;
            x1 = x0;
            v26 = v3;
            v27 = v4;
            z3 = z1;
            v28 = v5;
            v29 = v6;
            map1 = map0;
            l1 = l0;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, w1, v23, v24, h1, t2, t3, v25, z2, x1, v26, v27, z3, v28, v29, map1, l1, k01, v7, v8, v9) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $color;
                final t $fontFamily;
                final long $fontSize;
                final H $fontStyle;
                final T $fontWeight;
                final Map $inlineContent;
                final long $letterSpacing;
                final long $lineHeight;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;
                final x $textAlign;
                final z $textDecoration;

                {
                    this.$text = i0;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$fontSize = v1;
                    this.$fontStyle = h0;
                    this.$fontWeight = t0;
                    this.$fontFamily = t1;
                    this.$letterSpacing = v2;
                    this.$textDecoration = z0;
                    this.$textAlign = x0;
                    this.$lineHeight = v3;
                    this.$overflow = v4;
                    this.$softWrap = z1;
                    this.$maxLines = v5;
                    this.$minLines = v6;
                    this.$inlineContent = map0;
                    this.$onTextLayout = l0;
                    this.$style = k00;
                    this.$$changed = v7;
                    this.$$changed1 = v8;
                    this.$$default = v9;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextKt.Text-IbK3jfQ(this.$text, this.$modifier, this.$color, this.$fontSize, this.$fontStyle, this.$fontWeight, this.$fontFamily, this.$letterSpacing, this.$textDecoration, this.$textAlign, this.$lineHeight, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$inlineContent, this.$onTextLayout, this.$style, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.TextKt.Text.4 extends Lambda implements l {
            public static final androidx.compose.material3.TextKt.Text.4 INSTANCE;

            static {
                androidx.compose.material3.TextKt.Text.4.INSTANCE = new androidx.compose.material3.TextKt.Text.4();
            }

            public androidx.compose.material3.TextKt.Text.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(a0 a00) {
            }
        }

    }

    @f
    public static final void Text-fLXpl1I(String s, w w0, long v, long v1, H h0, T t0, t t1, long v2, z z0, x x0, long v3, int v4, boolean z1, int v5, l l0, k0 k00, o o0, int v6, int v7, int v8) {
        k0 k01;
        l l1;
        int v26;
        boolean z3;
        int v25;
        long v24;
        x x1;
        z z2;
        long v23;
        t t3;
        T t2;
        H h1;
        long v22;
        long v21;
        w w1;
        long v32;
        int v31;
        k0 k02;
        l l2;
        int v30;
        boolean z5;
        int v29;
        long v28;
        x x2;
        z z4;
        T t4;
        H h2;
        long v27;
        w w2;
        int v20;
        int v19;
        int v18;
        int v17;
        int v15;
        int v14;
        int v13;
        int v9;
        o o1 = ((s)o0).startRestartGroup(0x7559451D);
        if((v8 & 1) == 0) {
            v9 = (v6 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v6 : v6;
        }
        else {
            v9 = v6 | 6;
        }
        if((v8 & 2) != 0) {
            v9 |= 0x30;
        }
        else if((v6 & 0x30) == 0) {
            v9 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v8 & 4) != 0) {
            v9 |= 0x180;
        }
        else if((v6 & 0x180) == 0) {
            v9 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        int v10 = 0x400;
        if((v8 & 8) != 0) {
            v9 |= 0xC00;
        }
        else if((v6 & 0xC00) == 0) {
            v9 |= (((s)o1).changed(v1) ? 0x800 : 0x400);
        }
        int v11 = 0x2000;
        if((v8 & 16) != 0) {
            v9 |= 0x6000;
        }
        else if((v6 & 0x6000) == 0) {
            v9 |= (((s)o1).changed(h0) ? 0x4000 : 0x2000);
        }
        int v12 = 0x10000;
        if((v8 & 0x20) != 0) {
            v9 |= 0x30000;
        }
        else if((v6 & 0x30000) == 0) {
            v9 |= (((s)o1).changed(t0) ? 0x20000 : 0x10000);
        }
        if((v8 & 0x40) != 0) {
            v9 |= 0x180000;
        }
        else if((0x180000 & v6) == 0) {
            v9 |= (((s)o1).changed(t1) ? 0x100000 : 0x80000);
        }
        if((v8 & 0x80) != 0) {
            v9 |= 0xC00000;
        }
        else if((v6 & 0xC00000) == 0) {
            v9 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v8 & 0x100) != 0) {
            v9 |= 0x6000000;
        }
        else if((0x6000000 & v6) == 0) {
            v9 |= (((s)o1).changed(z0) ? 0x4000000 : 0x2000000);
        }
        if((v8 & 0x200) != 0) {
            v9 |= 0x30000000;
        }
        else if((0x30000000 & v6) == 0) {
            v9 |= (((s)o1).changed(x0) ? 0x20000000 : 0x10000000);
        }
        if((v8 & 0x400) != 0) {
            v13 = v7 | 6;
            v14 = v8 & 0x200;
            v15 = v8 & 0x400;
        }
        else if((v7 & 6) == 0) {
            v14 = v8 & 0x200;
            v15 = v8 & 0x400;
            v13 = v7 | (((s)o1).changed(v3) ? 4 : 2);
        }
        else {
            v14 = v8 & 0x200;
            v15 = v8 & 0x400;
            v13 = v7;
        }
        if((v8 & 0x800) != 0) {
            v13 |= 0x30;
        }
        else if((v7 & 0x30) == 0) {
            v13 |= (((s)o1).changed(v4) ? 0x20 : 16);
        }
        int v16 = v13;
        if((v8 & 0x1000) == 0) {
            v18 = v8 & 0x1000;
            if((v7 & 0x180) == 0) {
                v17 = v8 & 0x800;
                v16 |= (((s)o1).changed(z1) ? 0x100 : 0x80);
            }
            else {
                v17 = v8 & 0x800;
            }
        }
        else {
            v16 |= 0x180;
            v17 = v8 & 0x800;
            v18 = v8 & 0x1000;
        }
        if((v8 & 0x2000) != 0) {
            v16 |= 0xC00;
            v19 = v8 & 0x2000;
        }
        else if((v7 & 0xC00) == 0) {
            v19 = v8 & 0x2000;
            if(((s)o1).changed(v5)) {
                v10 = 0x800;
            }
            v16 |= v10;
        }
        else {
            v19 = v8 & 0x2000;
        }
        if((v8 & 0x4000) != 0) {
            v16 |= 0x6000;
            v20 = v8 & 0x4000;
        }
        else if((v7 & 0x6000) == 0) {
            v20 = v8 & 0x4000;
            if(((s)o1).changedInstance(l0)) {
                v11 = 0x4000;
            }
            v16 |= v11;
        }
        else {
            v20 = v8 & 0x4000;
        }
        if((v7 & 0x30000) == 0) {
            if((v8 & 0x8000) == 0 && ((s)o1).changed(k00)) {
                v12 = 0x20000;
            }
            v16 |= v12;
        }
        if((306783379 & v9) != 306783378 || (74899 & v16) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v6 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v8 & 2) == 0 ? w0 : w.Companion;
                long v33 = (v8 & 4) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
                long v34 = (v8 & 8) == 0 ? v1 : E.Companion.getUnspecified-XSAIIZE();
                x x3 = null;
                long v35 = (v8 & 0x80) == 0 ? v2 : E.Companion.getUnspecified-XSAIIZE();
                if(v14 == 0) {
                    x3 = x0;
                }
                long v36 = v15 == 0 ? v3 : E.Companion.getUnspecified-XSAIIZE();
                int v37 = v17 == 0 ? v4 : Q.Companion.getClip-gIe3tQ8();
                l l3 = v20 == 0 ? l0 : androidx.compose.material3.TextKt.Text.2.INSTANCE;
                if((v8 & 0x8000) == 0) {
                    k02 = k00;
                }
                else {
                    v16 &= 0xFFF8FFFF;
                    k02 = (k0)((s)o1).consume(TextKt.a);
                }
                x2 = x3;
                z4 = (v8 & 0x100) == 0 ? z0 : null;
                v29 = v37;
                h2 = (v8 & 16) == 0 ? h0 : null;
                t4 = (v8 & 0x20) == 0 ? t0 : null;
                z5 = v18 == 0 ? z1 : true;
                v31 = v16;
                v30 = v19 == 0 ? v5 : 0x7FFFFFFF;
                l2 = l3;
                v21 = v33;
                v27 = v34;
                v32 = v35;
                v28 = v36;
                t3 = (v8 & 0x40) == 0 ? t1 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v8 & 0x8000) != 0) {
                    v16 &= 0xFFF8FFFF;
                }
                w2 = w0;
                v21 = v;
                v27 = v1;
                h2 = h0;
                t4 = t0;
                t3 = t1;
                z4 = z0;
                x2 = x0;
                v28 = v3;
                v29 = v4;
                z5 = z1;
                v30 = v5;
                l2 = l0;
                k02 = k00;
                v31 = v16;
                v32 = v2;
            }
            ((s)o1).endDefaults();
            TextKt.Text--4IGK_g(s, w2, v21, v27, h2, t4, t3, v32, z4, x2, v28, v29, z5, v30, 1, l2, k02, ((s)o1), v9 & 0x7FFFFFFE, v31 & 14 | 0x6000 | v31 & 0x70 | v31 & 0x380 | v31 & 0x1C00 | 0x70000 & v31 << 3 | v31 << 3 & 0x380000, 0);
            w1 = w2;
            v23 = v32;
            z2 = z4;
            x1 = x2;
            v24 = v28;
            v25 = v29;
            z3 = z5;
            v26 = v30;
            l1 = l2;
            k01 = k02;
            h1 = h2;
            t2 = t4;
            v22 = v27;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v21 = v;
            v22 = v1;
            h1 = h0;
            t2 = t0;
            t3 = t1;
            v23 = v2;
            z2 = z0;
            x1 = x0;
            v24 = v3;
            v25 = v4;
            z3 = z1;
            v26 = v5;
            l1 = l0;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, w1, v21, v22, h1, t2, t3, v23, z2, x1, v24, v25, z3, v26, l1, k01, v6, v7, v8) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $color;
                final t $fontFamily;
                final long $fontSize;
                final H $fontStyle;
                final T $fontWeight;
                final long $letterSpacing;
                final long $lineHeight;
                final int $maxLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final String $text;
                final x $textAlign;
                final z $textDecoration;

                {
                    this.$text = s;
                    this.$modifier = w0;
                    this.$color = v;
                    this.$fontSize = v1;
                    this.$fontStyle = h0;
                    this.$fontWeight = t0;
                    this.$fontFamily = t1;
                    this.$letterSpacing = v2;
                    this.$textDecoration = z0;
                    this.$textAlign = x0;
                    this.$lineHeight = v3;
                    this.$overflow = v4;
                    this.$softWrap = z1;
                    this.$maxLines = v5;
                    this.$onTextLayout = l0;
                    this.$style = k00;
                    this.$$changed = v6;
                    this.$$changed1 = v7;
                    this.$$default = v8;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextKt.Text-fLXpl1I(this.$text, this.$modifier, this.$color, this.$fontSize, this.$fontStyle, this.$fontWeight, this.$fontFamily, this.$letterSpacing, this.$textDecoration, this.$textAlign, this.$lineHeight, this.$overflow, this.$softWrap, this.$maxLines, this.$onTextLayout, this.$style, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.TextKt.Text.2 extends Lambda implements l {
            public static final androidx.compose.material3.TextKt.Text.2 INSTANCE;

            static {
                androidx.compose.material3.TextKt.Text.2.INSTANCE = new androidx.compose.material3.TextKt.Text.2();
            }

            public androidx.compose.material3.TextKt.Text.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(a0 a00) {
            }
        }

    }

    public static final Z0 getLocalTextStyle() {
        return TextKt.a;
    }
}

