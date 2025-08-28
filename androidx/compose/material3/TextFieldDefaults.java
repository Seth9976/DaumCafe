package androidx.compose.material3;

import G.v;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.text.input.k0;
import androidx.compose.ui.w;
import g0.j;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.PropertyReference0Impl;

public final class TextFieldDefaults {
    public static final int $stable;
    public static final TextFieldDefaults INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;

    static {
        TextFieldDefaults.INSTANCE = new TextFieldDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        TextFieldDefaults.a = 56.0f;
        TextFieldDefaults.b = 280.0f;
        TextFieldDefaults.c = 1.0f;
        TextFieldDefaults.d = 2.0f;
        TextFieldDefaults.e = 1.0f;
        TextFieldDefaults.f = 2.0f;
    }

    public final void Container-4EFweAY(boolean z, boolean z1, m m0, w w0, TextFieldColors textFieldColors0, w1 w10, float f, float f1, o o0, int v, int v1) {
        w w1;
        TextFieldColors textFieldColors2;
        w1 w12;
        float f4;
        float f3;
        w w2;
        float f5;
        int v5;
        float f2;
        int v4;
        w1 w11;
        int v3;
        TextFieldColors textFieldColors1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xCF343886);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(m0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                textFieldColors1 = textFieldColors0;
                v3 = ((s)o1).changed(textFieldColors1) ? 0x4000 : 0x2000;
            }
            else {
                textFieldColors1 = textFieldColors0;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            textFieldColors1 = textFieldColors0;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                w11 = w10;
                v4 = ((s)o1).changed(w11) ? 0x20000 : 0x10000;
            }
            else {
                w11 = w10;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            w11 = w10;
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                f2 = f;
                v5 = ((s)o1).changed(f2) ? 0x100000 : 0x80000;
            }
            else {
                f2 = f;
                v5 = 0x80000;
            }
            v2 |= v5;
        }
        else {
            f2 = f;
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changed(f1) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 8) == 0 ? w0 : w.Companion;
                if((v1 & 16) != 0) {
                    TextFieldColors textFieldColors3 = this.colors(((s)o1), v2 >> 24 & 14);
                    v2 &= 0xFFFF1FFF;
                    textFieldColors1 = textFieldColors3;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    w11 = TextFieldDefaults.INSTANCE.getShape(((s)o1), 6);
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                    f2 = TextFieldDefaults.d;
                }
                if((v1 & 0x80) == 0) {
                    f5 = f2;
                    f4 = f1;
                }
                else {
                    v2 &= 0xFE3FFFFF;
                    f4 = TextFieldDefaults.c;
                    f5 = f2;
                }
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                f5 = f2;
                f4 = f1;
                w2 = w0;
            }
            ((s)o1).endDefaults();
            BoxKt.Box(this.indicatorLine-gv0btCI(TextFieldImplKt.textFieldBackground(w2, new C2(new PropertyReference0Impl() {
                {
                    super(object0, a2.class, "value", "getValue()Ljava/lang/Object;", 0);
                }

                @Override  // kotlin.jvm.internal.PropertyReference0Impl
                public Object get() {
                    return ((a2)this.receiver).getValue();
                }
            }), w11), z, z1, m0, textFieldColors1, f5, f4), ((s)o1), 0);
            w12 = w11;
            textFieldColors2 = textFieldColors1;
            w1 = w2;
            f3 = f5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f3 = f2;
            f4 = f1;
            w12 = w11;
            textFieldColors2 = textFieldColors1;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, z1, m0, w1, textFieldColors2, w12, f3, f4, v, v1) {
                final int $$changed;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final float $focusedIndicatorLineThickness;
                final m $interactionSource;
                final boolean $isError;
                final w $modifier;
                final w1 $shape;
                final TextFieldDefaults $tmp0_rcvr;
                final float $unfocusedIndicatorLineThickness;

                {
                    this.$tmp0_rcvr = textFieldDefaults0;
                    this.$enabled = z;
                    this.$isError = z1;
                    this.$interactionSource = m0;
                    this.$modifier = w0;
                    this.$colors = textFieldColors0;
                    this.$shape = w10;
                    this.$focusedIndicatorLineThickness = f;
                    this.$unfocusedIndicatorLineThickness = f1;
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
                    this.$tmp0_rcvr.Container-4EFweAY(this.$enabled, this.$isError, this.$interactionSource, this.$modifier, this.$colors, this.$shape, this.$focusedIndicatorLineThickness, this.$unfocusedIndicatorLineThickness, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public final void ContainerBox(boolean z, boolean z1, m m0, TextFieldColors textFieldColors0, w1 w10, o o0, int v, int v1) {
        int v3;
        w1 w11;
        int v2;
        o o1 = ((s)o0).startRestartGroup(918564008);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(m0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(textFieldColors0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                w11 = w10;
                v3 = ((s)o1).changed(w11) ? 0x4000 : 0x2000;
            }
            else {
                w11 = w10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
            }
            else if((v1 & 16) != 0) {
                w11 = TextFieldDefaults.INSTANCE.getShape(((s)o1), 6);
                v2 &= 0xFFFF1FFF;
            }
            ((s)o1).endDefaults();
            this.Container-4EFweAY(z, z1, m0, w.Companion, textFieldColors0, w11, TextFieldDefaults.d, TextFieldDefaults.c, ((s)o1), v2 & 14 | 0xC00 | v2 & 0x70 | v2 & 0x380 | 0xE000 & v2 << 3 | v2 << 3 & 0x70000 | v2 << 9 & 0xE000000, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, z1, m0, textFieldColors0, w11, v, v1) {
                final int $$changed;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final m $interactionSource;
                final boolean $isError;
                final w1 $shape;
                final TextFieldDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = textFieldDefaults0;
                    this.$enabled = z;
                    this.$isError = z1;
                    this.$interactionSource = m0;
                    this.$colors = textFieldColors0;
                    this.$shape = w10;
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
                    this.$tmp0_rcvr.ContainerBox(this.$enabled, this.$isError, this.$interactionSource, this.$colors, this.$shape, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void DecorationBox(String s, p p0, boolean z, boolean z1, k0 k00, m m0, boolean z2, p p1, p p2, p p3, p p4, p p5, p p6, p p7, w1 w10, TextFieldColors textFieldColors0, O0 o00, p p8, o o0, int v, int v1, int v2) {
        p p16;
        O0 o01;
        TextFieldColors textFieldColors1;
        w1 w11;
        p p15;
        p p14;
        p p13;
        p p12;
        p p11;
        p p10;
        p p9;
        boolean z3;
        TextFieldColors textFieldColors2;
        int v10;
        p p23;
        O0 o02;
        w1 w12;
        p p22;
        p p21;
        p p20;
        p p19;
        p p18;
        p p17;
        boolean z4;
        boolean z6;
        TextFieldColors textFieldColors4;
        O0 o03;
        TextFieldColors textFieldColors3;
        p p27;
        int v9;
        int v8;
        int v6;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x11438FFC);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        int v4 = 0x400;
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        int v5 = 0x2000;
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changed(k00) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changed(m0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o1).changed(z2) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changedInstance(p3) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v6 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(p4) ? 4 : 2) : v1;
        }
        else {
            v6 = v1 | 6;
        }
        if((v2 & 0x800) != 0) {
            v6 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v6 |= (((s)o1).changedInstance(p5) ? 0x20 : 16);
        }
        int v7 = v6;
        if((v2 & 0x1000) != 0) {
            v7 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v7 |= (((s)o1).changedInstance(p6) ? 0x100 : 0x80);
        }
        if((v2 & 0x2000) != 0) {
            v7 |= 0xC00;
            v8 = v2 & 0x2000;
        }
        else if((v1 & 0xC00) == 0) {
            v8 = v2 & 0x2000;
            if(((s)o1).changedInstance(p7)) {
                v4 = 0x800;
            }
            v7 |= v4;
        }
        else {
            v8 = v2 & 0x2000;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 0x4000) == 0 && ((s)o1).changed(w10)) {
                v5 = 0x4000;
            }
            v7 |= v5;
        }
        if((v1 & 0x30000) == 0) {
            v7 |= ((0x8000 & v2) != 0 || !((s)o1).changed(textFieldColors0) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v1) == 0) {
            v7 |= ((v2 & 0x10000) != 0 || !((s)o1).changed(o00) ? 0x80000 : 0x100000);
        }
        if((0x20000 & v2) != 0) {
            v7 |= 0xC00000;
            v9 = 0x20000 & v2;
        }
        else if((v1 & 0xC00000) == 0) {
            v9 = 0x20000 & v2;
            v7 |= (((s)o1).changedInstance(p8) ? 0x800000 : 0x400000);
        }
        else {
            v9 = 0x20000 & v2;
        }
        if((0x40000 & v2) != 0) {
            v7 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v7 |= (((s)o1).changed(this) ? 0x4000000 : 0x2000000);
        }
        if((306783379 & v3) != 306783378 || (0x2492493 & v7) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                boolean z5 = (v2 & 0x40) == 0 ? z2 : false;
                p22 = null;
                p p24 = (v2 & 0x80) == 0 ? p1 : null;
                p10 = (v2 & 0x100) == 0 ? p2 : null;
                p p25 = (v2 & 0x200) == 0 ? p3 : null;
                p p26 = (v2 & 0x400) == 0 ? p4 : null;
                p20 = (v2 & 0x800) == 0 ? p5 : null;
                p21 = (v2 & 0x1000) == 0 ? p6 : null;
                if(v8 == 0) {
                    p22 = p7;
                }
                if((v2 & 0x4000) == 0) {
                    p27 = p25;
                    w12 = w10;
                }
                else {
                    p27 = p25;
                    w12 = TextFieldDefaults.INSTANCE.getShape(((s)o1), 6);
                    v7 &= 0xFFFF1FFF;
                }
                if((0x8000 & v2) == 0) {
                    textFieldColors3 = textFieldColors0;
                }
                else {
                    textFieldColors3 = this.colors(((s)o1), v7 >> 24 & 14);
                    v7 &= 0xFFF8FFFF;
                }
                if((v2 & 0x10000) == 0) {
                    o03 = o00;
                }
                else {
                    o03 = p24 == null ? TextFieldDefaults.contentPaddingWithoutLabel-a9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : TextFieldDefaults.contentPaddingWithLabel-a9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    v7 &= 0xFFC7FFFF;
                }
                if(v9 == 0) {
                    textFieldColors4 = textFieldColors3;
                    z6 = z5;
                    p19 = p26;
                    p23 = p8;
                    p17 = p24;
                }
                else {
                    textFieldColors4 = textFieldColors3;
                    z6 = z5;
                    p19 = p26;
                    p17 = p24;
                    p23 = b.rememberComposableLambda(0xE60A6F31, true, new p(z5, m0, textFieldColors3, w12) {
                        final TextFieldColors $colors;
                        final boolean $enabled;
                        final m $interactionSource;
                        final boolean $isError;
                        final w1 $shape;

                        {
                            this.$enabled = z;
                            this.$isError = z1;
                            this.$interactionSource = m0;
                            this.$colors = textFieldColors0;
                            this.$shape = w10;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            TextFieldDefaults.INSTANCE.Container-4EFweAY(this.$enabled, this.$isError, this.$interactionSource, w.Companion, this.$colors, this.$shape, TextFieldDefaults.INSTANCE.getFocusedIndicatorThickness-D9Ej5fM(), TextFieldDefaults.INSTANCE.getUnfocusedIndicatorThickness-D9Ej5fM(), o0, 0x6D80C00, 0);
                        }
                    }, ((s)o1), 54);
                }
                v10 = v7;
                p18 = p27;
                o02 = o03;
                z4 = z6;
                textFieldColors2 = textFieldColors4;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x4000) != 0) {
                    v7 &= 0xFFFF1FFF;
                }
                if((0x8000 & v2) != 0) {
                    v7 &= 0xFFF8FFFF;
                }
                if((v2 & 0x10000) != 0) {
                    v7 &= 0xFFC7FFFF;
                }
                z4 = z2;
                p17 = p1;
                p10 = p2;
                p18 = p3;
                p19 = p4;
                p20 = p5;
                p21 = p6;
                p22 = p7;
                w12 = w10;
                o02 = o00;
                p23 = p8;
                v10 = v7;
                textFieldColors2 = textFieldColors0;
            }
            ((s)o1).endDefaults();
            TextFieldImplKt.CommonDecorationBox(TextFieldType.Filled, s, p0, k00, p17, p10, p18, p19, p20, p21, p22, z1, z, z4, m0, o02, textFieldColors2, p23, ((s)o1), v3 << 3 & 0x380 | (v3 << 3 & 0x70 | 6) | v3 >> 3 & 0x1C00 | v3 >> 9 & 0xE000 | v3 >> 9 & 0x70000 | v3 >> 9 & 0x380000 | v10 << 21 & 0x1C00000 | v10 << 21 & 0xE000000 | v10 << 21 & 0x70000000, v3 & 0x380 | (v10 >> 9 & 14 | v3 >> 6 & 0x70) | v3 >> 9 & 0x1C00 | 0xE000 & v3 >> 3 | v10 >> 3 & 0x70000 | 0x380000 & v10 << 3 | v10 & 0x1C00000, 0);
            w11 = w12;
            p9 = p17;
            p12 = p19;
            p13 = p20;
            textFieldColors1 = textFieldColors2;
            p14 = p21;
            p15 = p22;
            o01 = o02;
            p16 = p23;
            z3 = z4;
            p11 = p18;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z3 = z2;
            p9 = p1;
            p10 = p2;
            p11 = p3;
            p12 = p4;
            p13 = p5;
            p14 = p6;
            p15 = p7;
            w11 = w10;
            textFieldColors1 = textFieldColors0;
            o01 = o00;
            p16 = p8;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, p0, z, z1, k00, m0, z3, p9, p10, p11, p12, p13, p14, p15, w11, textFieldColors1, o01, p16, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final TextFieldColors $colors;
                final p $container;
                final O0 $contentPadding;
                final boolean $enabled;
                final p $innerTextField;
                final m $interactionSource;
                final boolean $isError;
                final p $label;
                final p $leadingIcon;
                final p $placeholder;
                final p $prefix;
                final w1 $shape;
                final boolean $singleLine;
                final p $suffix;
                final p $supportingText;
                final TextFieldDefaults $tmp0_rcvr;
                final p $trailingIcon;
                final String $value;
                final k0 $visualTransformation;

                {
                    this.$tmp0_rcvr = textFieldDefaults0;
                    this.$value = s;
                    this.$innerTextField = p0;
                    this.$enabled = z;
                    this.$singleLine = z1;
                    this.$visualTransformation = k00;
                    this.$interactionSource = m0;
                    this.$isError = z2;
                    this.$label = p1;
                    this.$placeholder = p2;
                    this.$leadingIcon = p3;
                    this.$trailingIcon = p4;
                    this.$prefix = p5;
                    this.$suffix = p6;
                    this.$supportingText = p7;
                    this.$shape = w10;
                    this.$colors = textFieldColors0;
                    this.$contentPadding = o00;
                    this.$container = p8;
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
                    this.$tmp0_rcvr.DecorationBox(this.$value, this.$innerTextField, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$shape, this.$colors, this.$contentPadding, this.$container, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public final TextFieldColors colors(o o0, int v) {
        return this.getDefaultTextFieldColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v << 3 & 0x70);
    }

    public final TextFieldColors colors-0hiis_0(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, W w0, long v10, long v11, long v12, long v13, long v14, long v15, long v16, long v17, long v18, long v19, long v20, long v21, long v22, long v23, long v24, long v25, long v26, long v27, long v28, long v29, long v30, long v31, long v32, long v33, long v34, long v35, long v36, long v37, long v38, long v39, long v40, long v41, o o0, int v42, int v43, int v44, int v45, int v46, int v47, int v48) {
        long v49 = (v47 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v50 = (v47 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v51 = (v47 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v52 = (v47 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v53 = (v47 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        long v54 = (v47 & 0x20) == 0 ? v5 : b0.Companion.getUnspecified-0d7_KjU();
        long v55 = (v47 & 0x40) == 0 ? v6 : b0.Companion.getUnspecified-0d7_KjU();
        long v56 = (v47 & 0x80) == 0 ? v7 : b0.Companion.getUnspecified-0d7_KjU();
        long v57 = (v47 & 0x100) == 0 ? v8 : b0.Companion.getUnspecified-0d7_KjU();
        long v58 = (v47 & 0x200) == 0 ? v9 : b0.Companion.getUnspecified-0d7_KjU();
        W w1 = (v47 & 0x400) == 0 ? w0 : null;
        long v59 = (v47 & 0x800) == 0 ? v10 : b0.Companion.getUnspecified-0d7_KjU();
        long v60 = (v47 & 0x1000) == 0 ? v11 : b0.Companion.getUnspecified-0d7_KjU();
        long v61 = (v47 & 0x2000) == 0 ? v12 : b0.Companion.getUnspecified-0d7_KjU();
        long v62 = (v47 & 0x4000) == 0 ? v13 : b0.Companion.getUnspecified-0d7_KjU();
        long v63 = (0x8000 & v47) == 0 ? v14 : b0.Companion.getUnspecified-0d7_KjU();
        long v64 = (0x10000 & v47) == 0 ? v15 : b0.Companion.getUnspecified-0d7_KjU();
        long v65 = (0x20000 & v47) == 0 ? v16 : b0.Companion.getUnspecified-0d7_KjU();
        long v66 = (0x40000 & v47) == 0 ? v17 : b0.Companion.getUnspecified-0d7_KjU();
        long v67 = (0x80000 & v47) == 0 ? v18 : b0.Companion.getUnspecified-0d7_KjU();
        long v68 = (0x100000 & v47) == 0 ? v19 : b0.Companion.getUnspecified-0d7_KjU();
        long v69 = (0x200000 & v47) == 0 ? v20 : b0.Companion.getUnspecified-0d7_KjU();
        long v70 = (0x400000 & v47) == 0 ? v21 : b0.Companion.getUnspecified-0d7_KjU();
        long v71 = (0x800000 & v47) == 0 ? v22 : b0.Companion.getUnspecified-0d7_KjU();
        long v72 = (0x1000000 & v47) == 0 ? v23 : b0.Companion.getUnspecified-0d7_KjU();
        long v73 = (0x2000000 & v47) == 0 ? v24 : b0.Companion.getUnspecified-0d7_KjU();
        long v74 = (0x4000000 & v47) == 0 ? v25 : b0.Companion.getUnspecified-0d7_KjU();
        long v75 = (0x8000000 & v47) == 0 ? v26 : b0.Companion.getUnspecified-0d7_KjU();
        long v76 = (0x10000000 & v47) == 0 ? v27 : b0.Companion.getUnspecified-0d7_KjU();
        long v77 = (0x20000000 & v47) == 0 ? v28 : b0.Companion.getUnspecified-0d7_KjU();
        long v78 = (v47 & 0x40000000) == 0 ? v29 : b0.Companion.getUnspecified-0d7_KjU();
        long v79 = (v48 & 1) == 0 ? v30 : b0.Companion.getUnspecified-0d7_KjU();
        long v80 = (v48 & 2) == 0 ? v31 : b0.Companion.getUnspecified-0d7_KjU();
        long v81 = (v48 & 4) == 0 ? v32 : b0.Companion.getUnspecified-0d7_KjU();
        long v82 = (v48 & 8) == 0 ? v33 : b0.Companion.getUnspecified-0d7_KjU();
        long v83 = (v48 & 16) == 0 ? v34 : b0.Companion.getUnspecified-0d7_KjU();
        long v84 = (v48 & 0x20) == 0 ? v35 : b0.Companion.getUnspecified-0d7_KjU();
        long v85 = (v48 & 0x40) == 0 ? v36 : b0.Companion.getUnspecified-0d7_KjU();
        long v86 = (v48 & 0x80) == 0 ? v37 : b0.Companion.getUnspecified-0d7_KjU();
        long v87 = (v48 & 0x100) == 0 ? v38 : b0.Companion.getUnspecified-0d7_KjU();
        long v88 = (v48 & 0x200) == 0 ? v39 : b0.Companion.getUnspecified-0d7_KjU();
        long v89 = (v48 & 0x400) == 0 ? v40 : b0.Companion.getUnspecified-0d7_KjU();
        if((v48 & 0x800) != 0) {
            long v90 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultTextFieldColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v46 >> 6 & 0x70).copy-ejIjP34(v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, w1, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v83, v84, v85, v86, v87, v88, v89, v90);
        }
        return this.getDefaultTextFieldColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v46 >> 6 & 0x70).copy-ejIjP34(v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, w1, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v83, v84, v85, v86, v87, v88, v89, v41);
    }

    public final O0 contentPaddingWithLabel-a9UjIt4(float f, float f1, float f2, float f3) {
        return PaddingKt.PaddingValues-a9UjIt4(f, f2, f1, f3);
    }

    public static O0 contentPaddingWithLabel-a9UjIt4$default(TextFieldDefaults textFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 2) != 0) {
            f1 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 4) != 0) {
            f2 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        if((v & 8) != 0) {
            f3 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        return textFieldDefaults0.contentPaddingWithLabel-a9UjIt4(f, f1, f2, f3);
    }

    public final O0 contentPaddingWithoutLabel-a9UjIt4(float f, float f1, float f2, float f3) {
        return PaddingKt.PaddingValues-a9UjIt4(f, f1, f2, f3);
    }

    public static O0 contentPaddingWithoutLabel-a9UjIt4$default(TextFieldDefaults textFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 2) != 0) {
            f1 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 4) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 8) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults0.contentPaddingWithoutLabel-a9UjIt4(f, f1, f2, f3);
    }

    public final TextFieldColors getDefaultTextFieldColors(G g0, o o0, int v) {
        TextFieldColors textFieldColors0 = g0.getDefaultTextFieldColorsCached$material3_release();
        ((s)o0).startReplaceGroup(27085453);
        if(textFieldColors0 == null) {
            textFieldColors0 = new TextFieldColors(I.fromToken(g0, v.INSTANCE.getFocusInputColor()), I.fromToken(g0, v.INSTANCE.getInputColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledInputColor()), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getErrorInputColor()), I.fromToken(g0, v.INSTANCE.getContainerColor()), I.fromToken(g0, v.INSTANCE.getContainerColor()), I.fromToken(g0, v.INSTANCE.getContainerColor()), I.fromToken(g0, v.INSTANCE.getContainerColor()), I.fromToken(g0, v.INSTANCE.getCaretColor()), I.fromToken(g0, v.INSTANCE.getErrorFocusCaretColor()), ((W)((s)o0).consume(X.getLocalTextSelectionColors())), I.fromToken(g0, v.INSTANCE.getFocusActiveIndicatorColor()), I.fromToken(g0, v.INSTANCE.getActiveIndicatorColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledActiveIndicatorColor()), v.INSTANCE.getDisabledActiveIndicatorOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getErrorActiveIndicatorColor()), I.fromToken(g0, v.INSTANCE.getFocusLeadingIconColor()), I.fromToken(g0, v.INSTANCE.getLeadingIconColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledLeadingIconColor()), v.INSTANCE.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getErrorLeadingIconColor()), I.fromToken(g0, v.INSTANCE.getFocusTrailingIconColor()), I.fromToken(g0, v.INSTANCE.getTrailingIconColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledTrailingIconColor()), v.INSTANCE.getDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getErrorTrailingIconColor()), I.fromToken(g0, v.INSTANCE.getFocusLabelColor()), I.fromToken(g0, v.INSTANCE.getLabelColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledLabelColor()), v.INSTANCE.getDisabledLabelOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getErrorLabelColor()), I.fromToken(g0, v.INSTANCE.getInputPlaceholderColor()), I.fromToken(g0, v.INSTANCE.getInputPlaceholderColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledInputColor()), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getInputPlaceholderColor()), I.fromToken(g0, v.INSTANCE.getFocusSupportingColor()), I.fromToken(g0, v.INSTANCE.getSupportingColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getDisabledSupportingColor()), v.INSTANCE.getDisabledSupportingOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getErrorSupportingColor()), I.fromToken(g0, v.INSTANCE.getInputPrefixColor()), I.fromToken(g0, v.INSTANCE.getInputPrefixColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getInputPrefixColor()), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getInputPrefixColor()), I.fromToken(g0, v.INSTANCE.getInputSuffixColor()), I.fromToken(g0, v.INSTANCE.getInputSuffixColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, v.INSTANCE.getInputSuffixColor()), v.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, v.INSTANCE.getInputSuffixColor()), null);
            g0.setDefaultTextFieldColorsCached$material3_release(textFieldColors0);
        }
        ((s)o0).endReplaceGroup();
        return textFieldColors0;
    }

    public final w1 getFilledShape(o o0, int v) {
        return this.getShape(o0, v & 14);
    }

    @f
    public static void getFilledShape$annotations() {
    }

    public final float getFocusedBorderThickness-D9Ej5fM() {
        return TextFieldDefaults.f;
    }

    @f
    public static void getFocusedBorderThickness-D9Ej5fM$annotations() {
    }

    public final float getFocusedIndicatorThickness-D9Ej5fM() {
        return TextFieldDefaults.d;
    }

    public final float getMinHeight-D9Ej5fM() {
        return TextFieldDefaults.a;
    }

    public final float getMinWidth-D9Ej5fM() {
        return TextFieldDefaults.b;
    }

    public final w1 getOutlinedShape(o o0, int v) {
        return OutlinedTextFieldDefaults.INSTANCE.getShape(o0, 6);
    }

    @f
    public static void getOutlinedShape$annotations() {
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(v.INSTANCE.getContainerShape(), o0, 6);
    }

    public final float getUnfocusedBorderThickness-D9Ej5fM() {
        return TextFieldDefaults.e;
    }

    @f
    public static void getUnfocusedBorderThickness-D9Ej5fM$annotations() {
    }

    public final float getUnfocusedIndicatorThickness-D9Ej5fM() {
        return TextFieldDefaults.c;
    }

    // 去混淆评级： 低(20)
    public final w indicatorLine-gv0btCI(w w0, boolean z, boolean z1, m m0, TextFieldColors textFieldColors0, float f, float f1) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l(z1, m0, textFieldColors0, f, f1) {
            final TextFieldColors $colors$inlined;
            final boolean $enabled$inlined;
            final float $focusedIndicatorLineThickness$inlined;
            final m $interactionSource$inlined;
            final boolean $isError$inlined;
            final float $unfocusedIndicatorLineThickness$inlined;

            {
                this.$enabled$inlined = z;
                this.$isError$inlined = z1;
                this.$interactionSource$inlined = m0;
                this.$colors$inlined = textFieldColors0;
                this.$focusedIndicatorLineThickness$inlined = f;
                this.$unfocusedIndicatorLineThickness$inlined = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("indicatorLine");
                androidx.compose.ui.platform.w1 w10 = j0.k(this.$enabled$inlined, n00.getProperties(), "enabled", n00);
                j0.k(this.$isError$inlined, w10, "isError", n00).set("interactionSource", this.$interactionSource$inlined);
                n00.getProperties().set("colors", this.$colors$inlined);
                j0.j(this.$focusedIndicatorLineThickness$inlined, n00.getProperties(), "focusedIndicatorLineThickness", n00).set("unfocusedIndicatorLineThickness", j.box-impl(this.$unfocusedIndicatorLineThickness$inlined));
            }
        }, new q(z, z1, textFieldColors0, f, f1) {
            final TextFieldColors $colors;
            final boolean $enabled;
            final float $focusedIndicatorLineThickness;
            final m $interactionSource;
            final boolean $isError;
            final float $unfocusedIndicatorLineThickness;

            {
                this.$interactionSource = m0;
                this.$enabled = z;
                this.$isError = z1;
                this.$colors = textFieldColors0;
                this.$focusedIndicatorLineThickness = f;
                this.$unfocusedIndicatorLineThickness = f1;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(-891038934);
                boolean z = ((Boolean)FocusInteractionKt.collectIsFocusedAsState(this.$interactionSource, ((s)o0), 0).getValue()).booleanValue();
                a2 a20 = TextFieldImplKt.animateBorderStrokeAsState-NuRrP5Q(this.$enabled, this.$isError, z, this.$colors, this.$focusedIndicatorLineThickness, this.$unfocusedIndicatorLineThickness, ((s)o0), 0);
                w w1 = TextFieldKt.drawIndicatorLine(w.Companion, a20);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(z, z1, textFieldColors0, f, f1) {
            final TextFieldColors $colors;
            final boolean $enabled;
            final float $focusedIndicatorLineThickness;
            final m $interactionSource;
            final boolean $isError;
            final float $unfocusedIndicatorLineThickness;

            {
                this.$interactionSource = m0;
                this.$enabled = z;
                this.$isError = z1;
                this.$colors = textFieldColors0;
                this.$focusedIndicatorLineThickness = f;
                this.$unfocusedIndicatorLineThickness = f1;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(-891038934);
                boolean z = ((Boolean)FocusInteractionKt.collectIsFocusedAsState(this.$interactionSource, ((s)o0), 0).getValue()).booleanValue();
                a2 a20 = TextFieldImplKt.animateBorderStrokeAsState-NuRrP5Q(this.$enabled, this.$isError, z, this.$colors, this.$focusedIndicatorLineThickness, this.$unfocusedIndicatorLineThickness, ((s)o0), 0);
                w w1 = TextFieldKt.drawIndicatorLine(w.Companion, a20);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static w indicatorLine-gv0btCI$default(TextFieldDefaults textFieldDefaults0, w w0, boolean z, boolean z1, m m0, TextFieldColors textFieldColors0, float f, float f1, int v, Object object0) {
        float f2 = (v & 16) == 0 ? f : TextFieldDefaults.d;
        return (v & 0x20) == 0 ? textFieldDefaults0.indicatorLine-gv0btCI(w0, z, z1, m0, textFieldColors0, f2, f1) : textFieldDefaults0.indicatorLine-gv0btCI(w0, z, z1, m0, textFieldColors0, f2, TextFieldDefaults.c);
    }

    @f
    public final O0 outlinedTextFieldPadding-a9UjIt4(float f, float f1, float f2, float f3) {
        return OutlinedTextFieldDefaults.INSTANCE.contentPadding-a9UjIt4(f, f1, f2, f3);
    }

    public static O0 outlinedTextFieldPadding-a9UjIt4$default(TextFieldDefaults textFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 2) != 0) {
            f1 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 4) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 8) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults0.outlinedTextFieldPadding-a9UjIt4(f, f1, f2, f3);
    }

    public final O0 supportingTextPadding-a9UjIt4$material3_release(float f, float f1, float f2, float f3) {
        return PaddingKt.PaddingValues-a9UjIt4(f, f1, f2, f3);
    }

    public static O0 supportingTextPadding-a9UjIt4$material3_release$default(TextFieldDefaults textFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 2) != 0) {
            f1 = TextFieldImplKt.getSupportingTopPadding();
        }
        if((v & 4) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return textFieldDefaults0.supportingTextPadding-a9UjIt4$material3_release(f, f1, f2, f3);
    }

    @f
    public final O0 textFieldWithLabelPadding-a9UjIt4(float f, float f1, float f2, float f3) {
        return this.contentPaddingWithLabel-a9UjIt4(f, f1, f2, f3);
    }

    public static O0 textFieldWithLabelPadding-a9UjIt4$default(TextFieldDefaults textFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 2) != 0) {
            f1 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 4) != 0) {
            f2 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        if((v & 8) != 0) {
            f3 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        return textFieldDefaults0.textFieldWithLabelPadding-a9UjIt4(f, f1, f2, f3);
    }

    @f
    public final O0 textFieldWithoutLabelPadding-a9UjIt4(float f, float f1, float f2, float f3) {
        return this.contentPaddingWithoutLabel-a9UjIt4(f, f1, f2, f3);
    }

    public static O0 textFieldWithoutLabelPadding-a9UjIt4$default(TextFieldDefaults textFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 2) != 0) {
            f1 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 4) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if((v & 8) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults0.textFieldWithoutLabelPadding-a9UjIt4(f, f1, f2, f3);
    }
}

