package androidx.compose.material3;

import G.M;
import androidx.compose.animation.core.f;
import androidx.compose.animation.e0;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.p;
import androidx.compose.foundation.r;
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
import androidx.compose.ui.text.input.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.PropertyReference0Impl;

public final class OutlinedTextFieldDefaults {
    public static final int $stable;
    public static final OutlinedTextFieldDefaults INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        OutlinedTextFieldDefaults.INSTANCE = new OutlinedTextFieldDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        OutlinedTextFieldDefaults.a = 56.0f;
        OutlinedTextFieldDefaults.b = 280.0f;
        OutlinedTextFieldDefaults.c = 1.0f;
        OutlinedTextFieldDefaults.d = 2.0f;
    }

    public final void Container-4EFweAY(boolean z, boolean z1, m m0, w w0, TextFieldColors textFieldColors0, w1 w10, float f, float f1, o o0, int v, int v1) {
        w w2;
        TextFieldColors textFieldColors2;
        w1 w12;
        float f4;
        float f3;
        w w3;
        int v5;
        float f2;
        int v4;
        w1 w11;
        int v3;
        TextFieldColors textFieldColors1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1035477640);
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
            w1 = w0;
        }
        else if((v & 0xC00) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x800 : 0x400);
        }
        else {
            w1 = w0;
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
                if((v1 & 8) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 16) != 0) {
                    TextFieldColors textFieldColors3 = this.colors(((s)o1), v2 >> 24 & 14);
                    v2 &= 0xFFFF1FFF;
                    textFieldColors1 = textFieldColors3;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    w11 = OutlinedTextFieldDefaults.INSTANCE.getShape(((s)o1), 6);
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                    f2 = OutlinedTextFieldDefaults.d;
                }
                if((v1 & 0x80) == 0) {
                label_108:
                    f3 = f2;
                    f4 = f1;
                    w3 = w1;
                }
                else {
                    v2 &= 0xFE3FFFFF;
                    f4 = OutlinedTextFieldDefaults.c;
                    w3 = w1;
                    f3 = f2;
                }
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
                goto label_108;
            }
            ((s)o1).endDefaults();
            boolean z2 = ((Boolean)FocusInteractionKt.collectIsFocusedAsState(m0, ((s)o1), v2 >> 6 & 14).getValue()).booleanValue();
            a2 a20 = TextFieldImplKt.animateBorderStrokeAsState-NuRrP5Q(z, z1, z2, textFieldColors1, f3, f4, ((s)o1), v2 >> 3 & 0x1C00 | v2 & 0x7E | 0xE000 & v2 >> 6 | v2 >> 6 & 0x70000);
            a2 a21 = e0.animateColorAsState-euL9pac(textFieldColors1.containerColor-XeAY9LY$material3_release(z, z1, z2), f.tween$default(150, 0, null, 6, null), null, null, ((s)o1), 0x30, 12);
            BoxKt.Box(TextFieldImplKt.textFieldBackground(p.border(w3, ((r)a20.getValue()), w11), new C2(new PropertyReference0Impl() {
                {
                    super(object0, a2.class, "value", "getValue()Ljava/lang/Object;", 0);
                }

                @Override  // kotlin.jvm.internal.PropertyReference0Impl
                public Object get() {
                    return ((a2)this.receiver).getValue();
                }
            }), w11), ((s)o1), 0);
            w2 = w3;
            w12 = w11;
            textFieldColors2 = textFieldColors1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f3 = f2;
            f4 = f1;
            w12 = w11;
            textFieldColors2 = textFieldColors1;
            w2 = w1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(z, z1, m0, w2, textFieldColors2, w12, f3, f4, v, v1) {
                final int $$changed;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final float $focusedBorderThickness;
                final m $interactionSource;
                final boolean $isError;
                final w $modifier;
                final w1 $shape;
                final OutlinedTextFieldDefaults $tmp0_rcvr;
                final float $unfocusedBorderThickness;

                {
                    this.$tmp0_rcvr = outlinedTextFieldDefaults0;
                    this.$enabled = z;
                    this.$isError = z1;
                    this.$interactionSource = m0;
                    this.$modifier = w0;
                    this.$colors = textFieldColors0;
                    this.$shape = w10;
                    this.$focusedBorderThickness = f;
                    this.$unfocusedBorderThickness = f1;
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
                    this.$tmp0_rcvr.Container-4EFweAY(this.$enabled, this.$isError, this.$interactionSource, this.$modifier, this.$colors, this.$shape, this.$focusedBorderThickness, this.$unfocusedBorderThickness, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @kotlin.f
    public final void ContainerBox-nbWgWpA(boolean z, boolean z1, m m0, TextFieldColors textFieldColors0, w1 w10, float f, float f1, o o0, int v, int v1) {
        w1 w11;
        TextFieldColors textFieldColors1;
        float f4;
        float f3;
        float f6;
        float f5;
        w1 w12;
        TextFieldColors textFieldColors2;
        w1 w13;
        TextFieldColors textFieldColors3;
        int v3;
        float f2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x5720B56A);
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
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(textFieldColors0) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(w10) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                f2 = f;
                v3 = ((s)o1).changed(f2) ? 0x20000 : 0x10000;
            }
            else {
                f2 = f;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            f2 = f;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(f1) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(this) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 8) == 0) {
                    textFieldColors3 = textFieldColors0;
                }
                else {
                    textFieldColors3 = this.colors(((s)o1), v2 >> 21 & 14);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    w13 = w10;
                }
                else {
                    w13 = OutlinedTextFieldDefaults.INSTANCE.getShape(((s)o1), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    f2 = OutlinedTextFieldDefaults.d;
                }
                if((v1 & 0x40) == 0) {
                    textFieldColors2 = textFieldColors3;
                    w12 = w13;
                    f5 = f2;
                    f6 = f1;
                }
                else {
                    v2 &= 0xFFC7FFFF;
                    textFieldColors2 = textFieldColors3;
                    w12 = w13;
                    f6 = OutlinedTextFieldDefaults.c;
                    f5 = f2;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                textFieldColors2 = textFieldColors0;
                w12 = w10;
                f5 = f2;
                f6 = f1;
            }
            ((s)o1).endDefaults();
            this.Container-4EFweAY(z, z1, m0, w.Companion, textFieldColors2, w12, f5, f6, ((s)o1), v2 & 14 | 0xC00 | v2 & 0x70 | v2 & 0x380 | 0xE000 & v2 << 3 | 0x70000 & v2 << 3 | 0x380000 & v2 << 3 | 0x1C00000 & v2 << 3 | v2 << 3 & 0xE000000, 0);
            textFieldColors1 = textFieldColors2;
            w11 = w12;
            f3 = f5;
            f4 = f6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            f3 = f2;
            f4 = f1;
            textFieldColors1 = textFieldColors0;
            w11 = w10;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(z, z1, m0, textFieldColors1, w11, f3, f4, v, v1) {
                final int $$changed;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final float $focusedBorderThickness;
                final m $interactionSource;
                final boolean $isError;
                final w1 $shape;
                final OutlinedTextFieldDefaults $tmp0_rcvr;
                final float $unfocusedBorderThickness;

                {
                    this.$tmp0_rcvr = outlinedTextFieldDefaults0;
                    this.$enabled = z;
                    this.$isError = z1;
                    this.$interactionSource = m0;
                    this.$colors = textFieldColors0;
                    this.$shape = w10;
                    this.$focusedBorderThickness = f;
                    this.$unfocusedBorderThickness = f1;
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
                    this.$tmp0_rcvr.ContainerBox-nbWgWpA(this.$enabled, this.$isError, this.$interactionSource, this.$colors, this.$shape, this.$focusedBorderThickness, this.$unfocusedBorderThickness, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void DecorationBox(String s, U7.p p0, boolean z, boolean z1, k0 k00, m m0, boolean z2, U7.p p1, U7.p p2, U7.p p3, U7.p p4, U7.p p5, U7.p p6, U7.p p7, TextFieldColors textFieldColors0, O0 o00, U7.p p8, o o0, int v, int v1, int v2) {
        U7.p p16;
        O0 o01;
        TextFieldColors textFieldColors1;
        U7.p p15;
        U7.p p14;
        U7.p p13;
        U7.p p12;
        U7.p p11;
        U7.p p10;
        U7.p p9;
        boolean z3;
        U7.p p24;
        int v10;
        U7.p p23;
        O0 o02;
        U7.p p22;
        U7.p p21;
        U7.p p20;
        U7.p p19;
        U7.p p18;
        U7.p p17;
        boolean z4;
        boolean z6;
        TextFieldColors textFieldColors3;
        U7.p p28;
        O0 o03;
        TextFieldColors textFieldColors2;
        int v9;
        int v8;
        int v6;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-350442135);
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
            if((v2 & 0x4000) == 0 && ((s)o1).changed(textFieldColors0)) {
                v5 = 0x4000;
            }
            v7 |= v5;
        }
        if((v1 & 0x30000) == 0) {
            v7 |= ((0x8000 & v2) != 0 || !((s)o1).changed(o00) ? 0x10000 : 0x20000);
        }
        if((v2 & 0x10000) != 0) {
            v7 |= 0x180000;
            v9 = v2 & 0x10000;
        }
        else if((v1 & 0x180000) == 0) {
            v9 = v2 & 0x10000;
            v7 |= (((s)o1).changedInstance(p8) ? 0x100000 : 0x80000);
        }
        else {
            v9 = v2 & 0x10000;
        }
        if((v2 & 0x20000) != 0) {
            v7 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v7 |= (((s)o1).changed(this) ? 0x800000 : 0x400000);
        }
        if((306783379 & v3) != 306783378 || (0x492493 & v7) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                boolean z5 = (v2 & 0x40) == 0 ? z2 : false;
                U7.p p25 = null;
                p18 = (v2 & 0x100) == 0 ? p2 : null;
                U7.p p26 = (v2 & 0x200) == 0 ? p3 : null;
                U7.p p27 = (v2 & 0x400) == 0 ? p4 : null;
                p21 = (v2 & 0x800) == 0 ? p5 : null;
                p22 = (v2 & 0x1000) == 0 ? p6 : null;
                if(v8 == 0) {
                    p25 = p7;
                }
                if((v2 & 0x4000) == 0) {
                    textFieldColors2 = textFieldColors0;
                }
                else {
                    textFieldColors2 = this.colors(((s)o1), v7 >> 21 & 14);
                    v7 &= 0xFFFF1FFF;
                }
                if((v2 & 0x8000) == 0) {
                    o03 = o00;
                }
                else {
                    o03 = OutlinedTextFieldDefaults.contentPadding-a9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    v7 &= 0xFFF8FFFF;
                }
                if(v9 == 0) {
                    textFieldColors3 = textFieldColors2;
                    z6 = z5;
                    p28 = p25;
                    p19 = p26;
                    p20 = p27;
                    p23 = p8;
                }
                else {
                    p28 = p25;
                    textFieldColors3 = textFieldColors2;
                    z6 = z5;
                    p19 = p26;
                    p20 = p27;
                    p23 = b.rememberComposableLambda(-1448570018, true, new U7.p(z5, m0, textFieldColors2) {
                        final TextFieldColors $colors;
                        final boolean $enabled;
                        final m $interactionSource;
                        final boolean $isError;

                        {
                            this.$enabled = z;
                            this.$isError = z1;
                            this.$interactionSource = m0;
                            this.$colors = textFieldColors0;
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
                            w1 w10 = OutlinedTextFieldDefaults.INSTANCE.getShape(o0, 6);
                            OutlinedTextFieldDefaults.INSTANCE.Container-4EFweAY(this.$enabled, this.$isError, this.$interactionSource, w.Companion, this.$colors, w10, OutlinedTextFieldDefaults.INSTANCE.getFocusedBorderThickness-D9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.getUnfocusedBorderThickness-D9Ej5fM(), o0, 0x6D80C00, 0);
                        }
                    }, ((s)o1), 54);
                }
                v10 = v7;
                p17 = (v2 & 0x80) == 0 ? p1 : null;
                o02 = o03;
                textFieldColors1 = textFieldColors3;
                z4 = z6;
                p24 = p28;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x4000) != 0) {
                    v7 &= 0xFFFF1FFF;
                }
                if((0x8000 & v2) != 0) {
                    v7 &= 0xFFF8FFFF;
                }
                z4 = z2;
                p17 = p1;
                p18 = p2;
                p19 = p3;
                p20 = p4;
                p21 = p5;
                p22 = p6;
                textFieldColors1 = textFieldColors0;
                o02 = o00;
                p23 = p8;
                v10 = v7;
                p24 = p7;
            }
            ((s)o1).endDefaults();
            TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, s, p0, k00, p17, p18, p19, p20, p21, p22, p24, z1, z, z4, m0, o02, textFieldColors1, p23, ((s)o1), v3 << 3 & 0x380 | (v3 << 3 & 0x70 | 6) | v3 >> 3 & 0x1C00 | v3 >> 9 & 0xE000 | v3 >> 9 & 0x70000 | v3 >> 9 & 0x380000 | v10 << 21 & 0x1C00000 | v10 << 21 & 0xE000000 | v10 << 21 & 0x70000000, v3 & 0x380 | (v10 >> 9 & 14 | v3 >> 6 & 0x70) | v3 >> 9 & 0x1C00 | 0xE000 & v3 >> 3 | 0x70000 & v10 | v10 << 6 & 0x380000 | v10 << 3 & 0x1C00000, 0);
            p12 = p20;
            p13 = p21;
            p15 = p24;
            p14 = p22;
            p10 = p18;
            o01 = o02;
            p16 = p23;
            z3 = z4;
            p9 = p17;
            p11 = p19;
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
            textFieldColors1 = textFieldColors0;
            o01 = o00;
            p16 = p8;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(s, p0, z, z1, k00, m0, z3, p9, p10, p11, p12, p13, p14, p15, textFieldColors1, o01, p16, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final TextFieldColors $colors;
                final U7.p $container;
                final O0 $contentPadding;
                final boolean $enabled;
                final U7.p $innerTextField;
                final m $interactionSource;
                final boolean $isError;
                final U7.p $label;
                final U7.p $leadingIcon;
                final U7.p $placeholder;
                final U7.p $prefix;
                final boolean $singleLine;
                final U7.p $suffix;
                final U7.p $supportingText;
                final OutlinedTextFieldDefaults $tmp0_rcvr;
                final U7.p $trailingIcon;
                final String $value;
                final k0 $visualTransformation;

                {
                    this.$tmp0_rcvr = outlinedTextFieldDefaults0;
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
                    this.$tmp0_rcvr.DecorationBox(this.$value, this.$innerTextField, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$colors, this.$contentPadding, this.$container, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public final TextFieldColors colors(o o0, int v) {
        return this.getDefaultOutlinedTextFieldColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v << 3 & 0x70);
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
            return this.getDefaultOutlinedTextFieldColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v46 >> 6 & 0x70).copy-ejIjP34(v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, w1, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v83, v84, v85, v86, v87, v88, v89, v90);
        }
        return this.getDefaultOutlinedTextFieldColors(W0.INSTANCE.getColorScheme(o0, 6), o0, v46 >> 6 & 0x70).copy-ejIjP34(v49, v50, v51, v52, v53, v54, v55, v56, v57, v58, w1, v59, v60, v61, v62, v63, v64, v65, v66, v67, v68, v69, v70, v71, v72, v73, v74, v75, v76, v77, v78, v79, v80, v81, v82, v83, v84, v85, v86, v87, v88, v89, v41);
    }

    public final O0 contentPadding-a9UjIt4(float f, float f1, float f2, float f3) {
        return PaddingKt.PaddingValues-a9UjIt4(f, f1, f2, f3);
    }

    public static O0 contentPadding-a9UjIt4$default(OutlinedTextFieldDefaults outlinedTextFieldDefaults0, float f, float f1, float f2, float f3, int v, Object object0) {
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
        return outlinedTextFieldDefaults0.contentPadding-a9UjIt4(f, f1, f2, f3);
    }

    public final TextFieldColors getDefaultOutlinedTextFieldColors(G g0, o o0, int v) {
        TextFieldColors textFieldColors0 = g0.getDefaultOutlinedTextFieldColorsCached$material3_release();
        ((s)o0).startReplaceGroup(1540400102);
        if(textFieldColors0 == null) {
            textFieldColors0 = new TextFieldColors(I.fromToken(g0, M.INSTANCE.getFocusInputColor()), I.fromToken(g0, M.INSTANCE.getInputColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledInputColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getErrorInputColor()), b0.Companion.getTransparent-0d7_KjU(), b0.Companion.getTransparent-0d7_KjU(), b0.Companion.getTransparent-0d7_KjU(), b0.Companion.getTransparent-0d7_KjU(), I.fromToken(g0, M.INSTANCE.getCaretColor()), I.fromToken(g0, M.INSTANCE.getErrorFocusCaretColor()), ((W)((s)o0).consume(X.getLocalTextSelectionColors())), I.fromToken(g0, M.INSTANCE.getFocusOutlineColor()), I.fromToken(g0, M.INSTANCE.getOutlineColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledOutlineColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getErrorOutlineColor()), I.fromToken(g0, M.INSTANCE.getFocusLeadingIconColor()), I.fromToken(g0, M.INSTANCE.getLeadingIconColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledLeadingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getErrorLeadingIconColor()), I.fromToken(g0, M.INSTANCE.getFocusTrailingIconColor()), I.fromToken(g0, M.INSTANCE.getTrailingIconColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledTrailingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getErrorTrailingIconColor()), I.fromToken(g0, M.INSTANCE.getFocusLabelColor()), I.fromToken(g0, M.INSTANCE.getLabelColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledLabelColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getErrorLabelColor()), I.fromToken(g0, M.INSTANCE.getInputPlaceholderColor()), I.fromToken(g0, M.INSTANCE.getInputPlaceholderColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledInputColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getInputPlaceholderColor()), I.fromToken(g0, M.INSTANCE.getFocusSupportingColor()), I.fromToken(g0, M.INSTANCE.getSupportingColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getDisabledSupportingColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getErrorSupportingColor()), I.fromToken(g0, M.INSTANCE.getInputPrefixColor()), I.fromToken(g0, M.INSTANCE.getInputPrefixColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getInputPrefixColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getInputPrefixColor()), I.fromToken(g0, M.INSTANCE.getInputSuffixColor()), I.fromToken(g0, M.INSTANCE.getInputSuffixColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, M.INSTANCE.getInputSuffixColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), I.fromToken(g0, M.INSTANCE.getInputSuffixColor()), null);
            g0.setDefaultOutlinedTextFieldColorsCached$material3_release(textFieldColors0);
        }
        ((s)o0).endReplaceGroup();
        return textFieldColors0;
    }

    public final float getFocusedBorderThickness-D9Ej5fM() {
        return OutlinedTextFieldDefaults.d;
    }

    public final float getMinHeight-D9Ej5fM() {
        return OutlinedTextFieldDefaults.a;
    }

    public final float getMinWidth-D9Ej5fM() {
        return OutlinedTextFieldDefaults.b;
    }

    public final w1 getShape(o o0, int v) {
        return f2.getValue(M.INSTANCE.getContainerShape(), o0, 6);
    }

    public final float getUnfocusedBorderThickness-D9Ej5fM() {
        return OutlinedTextFieldDefaults.c;
    }
}

