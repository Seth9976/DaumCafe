package androidx.compose.material3;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.r;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.C;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import g0.j;
import g0.u;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class TextFieldKt {
    public static final float a;

    static {
        TextFieldKt.a = 8.0f;
    }

    public static final void TextField(Y y0, l l0, w w0, boolean z, boolean z1, k0 k00, p p0, p p1, p p2, p p3, p p4, p p5, p p6, boolean z2, androidx.compose.ui.text.input.k0 k01, D d0, B b0, boolean z3, int v, int v1, o o0, w1 w10, TextFieldColors textFieldColors0, androidx.compose.runtime.o o1, int v2, int v3, int v4, int v5) {
        TextFieldColors textFieldColors1;
        w1 w11;
        o o3;
        int v22;
        int v21;
        boolean z7;
        B b1;
        D d1;
        androidx.compose.ui.text.input.k0 k03;
        boolean z6;
        p p13;
        p p12;
        p p11;
        p p10;
        p p9;
        p p8;
        p p7;
        k0 k02;
        boolean z5;
        boolean z4;
        w w1;
        o o6;
        p p19;
        p p18;
        TextFieldColors textFieldColors2;
        w1 w12;
        o o4;
        int v24;
        int v23;
        boolean z10;
        B b2;
        D d2;
        androidx.compose.ui.text.input.k0 k05;
        p p17;
        p p16;
        p p15;
        p p14;
        k0 k04;
        boolean z9;
        boolean z8;
        w w2;
        int v25;
        int v20;
        int v19;
        int v18;
        int v17;
        int v16;
        int v15;
        int v14;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v6;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xB463CB90);
        if((v5 & 1) == 0) {
            v6 = (v2 & 6) == 0 ? (((s)o2).changed(y0) ? 4 : 2) | v2 : v2;
        }
        else {
            v6 = v2 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v6 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v5 & 4) != 0) {
            v6 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v6 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v6 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v8 = 0x2000;
        if((v5 & 16) != 0) {
            v6 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v6 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v6 |= ((v5 & 0x20) != 0 || !((s)o2).changed(k00) ? 0x10000 : 0x20000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v6 |= (((s)o2).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((v5 & 0x80) != 0) {
            v6 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v6 |= (((s)o2).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((v5 & 0x100) != 0) {
            v6 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v6 |= (((s)o2).changedInstance(p2) ? 0x4000000 : 0x2000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((v2 & 0x30000000) == 0) {
            v6 |= (((s)o2).changedInstance(p3) ? 0x20000000 : 0x10000000);
        }
        if((v5 & 0x400) == 0) {
            v9 = (v3 & 6) == 0 ? v3 | (((s)o2).changedInstance(p4) ? 4 : 2) : v3;
        }
        else {
            v9 = v3 | 6;
        }
        if((v5 & 0x800) == 0) {
            if((v3 & 0x30) == 0) {
                v10 = v5 & 0x800;
                v9 |= (((s)o2).changedInstance(p5) ? 0x20 : 16);
            }
            else {
                v10 = v5 & 0x800;
            }
            v11 = v9;
        }
        else {
            v10 = v5 & 0x800;
            v11 = v9 | 0x30;
        }
        if((v5 & 0x1000) == 0) {
            v13 = v5 & 0x1000;
            if((v3 & 0x180) == 0) {
                v12 = v5 & 0x400;
                v11 |= (((s)o2).changedInstance(p6) ? 0x100 : 0x80);
            }
            else {
                v12 = v5 & 0x400;
            }
        }
        else {
            v11 |= 0x180;
            v12 = v5 & 0x400;
            v13 = v5 & 0x1000;
        }
        if((v5 & 0x2000) != 0) {
            v11 |= 0xC00;
            v14 = v5 & 0x2000;
        }
        else if((v3 & 0xC00) == 0) {
            v14 = v5 & 0x2000;
            if(((s)o2).changed(z2)) {
                v7 = 0x800;
            }
            v11 |= v7;
        }
        else {
            v14 = v5 & 0x2000;
        }
        if((v5 & 0x4000) != 0) {
            v11 |= 0x6000;
            v15 = v5 & 0x4000;
        }
        else if((v3 & 0x6000) == 0) {
            v15 = v5 & 0x4000;
            if(((s)o2).changed(k01)) {
                v8 = 0x4000;
            }
            v11 |= v8;
        }
        else {
            v15 = v5 & 0x4000;
        }
        if((0x8000 & v5) != 0) {
            v11 |= 0x30000;
            v16 = 0x8000 & v5;
        }
        else if((v3 & 0x30000) == 0) {
            v16 = 0x8000 & v5;
            v11 |= (((s)o2).changed(d0) ? 0x20000 : 0x10000);
        }
        else {
            v16 = 0x8000 & v5;
        }
        if((0x10000 & v5) != 0) {
            v11 |= 0x180000;
            v17 = 0x10000 & v5;
        }
        else if((v3 & 0x180000) == 0) {
            v17 = 0x10000 & v5;
            v11 |= (((s)o2).changed(b0) ? 0x100000 : 0x80000);
        }
        else {
            v17 = 0x10000 & v5;
        }
        if((0x20000 & v5) != 0) {
            v11 |= 0xC00000;
            v18 = 0x20000 & v5;
        }
        else if((v3 & 0xC00000) == 0) {
            v18 = 0x20000 & v5;
            v11 |= (((s)o2).changed(z3) ? 0x800000 : 0x400000);
        }
        else {
            v18 = 0x20000 & v5;
        }
        if((0x6000000 & v3) == 0) {
            v11 |= ((0x40000 & v5) != 0 || !((s)o2).changed(v) ? 0x2000000 : 0x4000000);
        }
        if((0x80000 & v5) != 0) {
            v11 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v11 |= (((s)o2).changed(v1) ? 0x20000000 : 0x10000000);
        }
        if((0x100000 & v5) != 0) {
            v19 = v4 | 6;
            v20 = 0x100000 & v5;
        }
        else if((v4 & 6) == 0) {
            v20 = 0x100000 & v5;
            v19 = v4 | (((s)o2).changed(o0) ? 4 : 2);
        }
        else {
            v20 = 0x100000 & v5;
            v19 = v4;
        }
        if((v4 & 0x30) == 0) {
            v19 |= ((0x200000 & v5) != 0 || !((s)o2).changed(w10) ? 16 : 0x20);
        }
        if((v4 & 0x180) == 0) {
            v19 |= ((v5 & 0x400000) != 0 || !((s)o2).changed(textFieldColors0) ? 0x80 : 0x100);
        }
        if((v6 & 306783379) != 306783378 || (306783379 & v11) != 306783378 || (v19 & 0x93) != 0x92 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v5 & 4) == 0 ? w0 : w.Companion;
                z8 = (v5 & 8) == 0 ? z : true;
                z9 = (v5 & 16) == 0 ? z1 : false;
                k04 = (v5 & 0x20) == 0 ? k00 : ((k0)((s)o2).consume(TextKt.getLocalTextStyle()));
                o o5 = null;
                p7 = (v5 & 0x40) == 0 ? p0 : null;
                p14 = (v5 & 0x80) == 0 ? p1 : null;
                p15 = (v5 & 0x100) == 0 ? p2 : null;
                p16 = (v5 & 0x200) == 0 ? p3 : null;
                androidx.compose.ui.text.input.k0 k06 = v15 == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
                D d3 = v16 == 0 ? d0 : D.Companion.getDefault();
                B b3 = v17 == 0 ? b0 : B.Companion.getDefault();
                boolean z11 = v18 == 0 ? z3 : false;
                if((v5 & 0x40000) == 0) {
                    v25 = v;
                }
                else if(z11) {
                    v25 = 1;
                }
                else {
                    v25 = 0x7FFFFFFF;
                }
                if(v20 == 0) {
                    o5 = o0;
                }
                w1 w13 = (v5 & 0x200000) == 0 ? w10 : TextFieldDefaults.INSTANCE.getShape(((s)o2), 6);
                if((v5 & 0x400000) == 0) {
                    w12 = w13;
                    textFieldColors2 = textFieldColors0;
                }
                else {
                    w12 = w13;
                    textFieldColors2 = TextFieldDefaults.INSTANCE.colors(((s)o2), 6);
                }
                v24 = (0x80000 & v5) == 0 ? v1 : 1;
                k05 = k06;
                d2 = d3;
                o4 = o5;
                p18 = v12 == 0 ? p4 : null;
                b2 = b3;
                z10 = z11;
                p17 = v10 == 0 ? p5 : null;
                p19 = v13 == 0 ? p6 : null;
                z6 = v14 == 0 ? z2 : false;
                v23 = v25;
            }
            else {
                ((s)o2).skipToGroupEnd();
                w2 = w0;
                z8 = z;
                z9 = z1;
                k04 = k00;
                p7 = p0;
                p14 = p1;
                p15 = p2;
                p16 = p3;
                p17 = p5;
                z6 = z2;
                k05 = k01;
                d2 = d0;
                b2 = b0;
                z10 = z3;
                v23 = v;
                v24 = v1;
                o4 = o0;
                w12 = w10;
                textFieldColors2 = textFieldColors0;
                p18 = p4;
                p19 = p6;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(-508241210);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o6 = (o)object0;
            }
            else {
                o6 = o4;
            }
            ((s)o2).endReplaceGroup();
            ((s)o2).startReplaceGroup(-508235100);
            long v26 = k04.getColor-0d7_KjU();
            if(v26 == 16L) {
                v26 = textFieldColors2.textColor-XeAY9LY$material3_release(z8, z6, ((Boolean)FocusInteractionKt.collectIsFocusedAsState(o6, ((s)o2), 0).getValue()).booleanValue());
            }
            ((s)o2).endReplaceGroup();
            k0 k07 = k04.merge(new k0(v26, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null));
            CompositionLocalKt.CompositionLocalProvider(X.getLocalTextSelectionColors().provides(textFieldColors2.getTextSelectionColors()), b.rememberComposableLambda(0xBAA20050, true, new p(w2, z6, textFieldColors2, y0, l0, z8, z9, k07, d2, b2, z10, v23, v24, k05, o6, p7, p14, p15, p16, p18, p17, p19, w12) {
                final TextFieldColors $colors;
                final boolean $enabled;
                final o $interactionSource;
                final boolean $isError;
                final B $keyboardActions;
                final D $keyboardOptions;
                final p $label;
                final p $leadingIcon;
                final int $maxLines;
                final k0 $mergedTextStyle;
                final int $minLines;
                final w $modifier;
                final l $onValueChange;
                final p $placeholder;
                final p $prefix;
                final boolean $readOnly;
                final w1 $shape;
                final boolean $singleLine;
                final p $suffix;
                final p $supportingText;
                final p $trailingIcon;
                final Y $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$modifier = w0;
                    this.$isError = z;
                    this.$colors = textFieldColors0;
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$enabled = z1;
                    this.$readOnly = z2;
                    this.$mergedTextStyle = k00;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z3;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$visualTransformation = k01;
                    this.$interactionSource = o0;
                    this.$label = p0;
                    this.$placeholder = p1;
                    this.$leadingIcon = p2;
                    this.$trailingIcon = p3;
                    this.$prefix = p4;
                    this.$suffix = p5;
                    this.$supportingText = p6;
                    this.$shape = w10;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    String s = P.getString-2EP1pXo(C.default_error_message, o0, 0);
                    w w0 = SizeKt.defaultMinSize-VpY3zN4(TextFieldImplKt.defaultErrorSemantics(this.$modifier, this.$isError, s), TextFieldDefaults.INSTANCE.getMinWidth-D9Ej5fM(), TextFieldDefaults.INSTANCE.getMinHeight-D9Ej5fM());
                    x1 x10 = new x1(this.$colors.cursorColor-vNxB06k$material3_release(this.$isError), null);
                    a a0 = b.rememberComposableLambda(0x686CC1DA, true, new q(this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$shape, this.$colors) {
                        final TextFieldColors $colors;
                        final boolean $enabled;
                        final o $interactionSource;
                        final boolean $isError;
                        final p $label;
                        final p $leadingIcon;
                        final p $placeholder;
                        final p $prefix;
                        final w1 $shape;
                        final boolean $singleLine;
                        final p $suffix;
                        final p $supportingText;
                        final p $trailingIcon;
                        final Y $value;
                        final androidx.compose.ui.text.input.k0 $visualTransformation;

                        {
                            this.$value = y0;
                            this.$enabled = z;
                            this.$singleLine = z1;
                            this.$visualTransformation = k00;
                            this.$interactionSource = o0;
                            this.$isError = z2;
                            this.$label = p0;
                            this.$placeholder = p1;
                            this.$leadingIcon = p2;
                            this.$trailingIcon = p3;
                            this.$prefix = p4;
                            this.$suffix = p5;
                            this.$supportingText = p6;
                            this.$shape = w10;
                            this.$colors = textFieldColors0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((p)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(p p0, androidx.compose.runtime.o o0, int v) {
                            int v1 = (v & 6) == 0 ? v | (((s)o0).changedInstance(p0) ? 4 : 2) : v;
                            if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            String s = this.$value.getText();
                            TextFieldDefaults.INSTANCE.DecorationBox(s, p0, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$shape, this.$colors, null, null, o0, v1 << 3 & 0x70, 0x6000000, 0x30000);
                        }
                    }, o0, 54);
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, w0, this.$enabled, this.$readOnly, this.$mergedTextStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$visualTransformation, null, this.$interactionSource, x10, a0, o0, 0, 0x30000, 0x1000);
                }
            }, ((s)o2), 54), ((s)o2), a1.$stable | 0x30);
            p8 = p14;
            p9 = p15;
            p10 = p16;
            z4 = z8;
            textFieldColors1 = textFieldColors2;
            k02 = k04;
            k03 = k05;
            d1 = d2;
            b1 = b2;
            z7 = z10;
            v21 = v23;
            v22 = v24;
            o3 = o4;
            w11 = w12;
            p13 = p19;
            p12 = p17;
            p11 = p18;
            z5 = z9;
            w1 = w2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z4 = z;
            z5 = z1;
            k02 = k00;
            p7 = p0;
            p8 = p1;
            p9 = p2;
            p10 = p3;
            p11 = p4;
            p12 = p5;
            p13 = p6;
            z6 = z2;
            k03 = k01;
            d1 = d0;
            b1 = b0;
            z7 = z3;
            v21 = v;
            v22 = v1;
            o3 = o0;
            w11 = w10;
            textFieldColors1 = textFieldColors0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, l0, w1, z4, z5, k02, p7, p8, p9, p10, p11, p12, p13, z6, k03, d1, b1, z7, v21, v22, o3, w11, textFieldColors1, v2, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$changed2;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final o $interactionSource;
                final boolean $isError;
                final B $keyboardActions;
                final D $keyboardOptions;
                final p $label;
                final p $leadingIcon;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onValueChange;
                final p $placeholder;
                final p $prefix;
                final boolean $readOnly;
                final w1 $shape;
                final boolean $singleLine;
                final p $suffix;
                final p $supportingText;
                final k0 $textStyle;
                final p $trailingIcon;
                final Y $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$textStyle = k00;
                    this.$label = p0;
                    this.$placeholder = p1;
                    this.$leadingIcon = p2;
                    this.$trailingIcon = p3;
                    this.$prefix = p4;
                    this.$suffix = p5;
                    this.$supportingText = p6;
                    this.$isError = z2;
                    this.$visualTransformation = k01;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z3;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$interactionSource = o0;
                    this.$shape = w10;
                    this.$colors = textFieldColors0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$changed2 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    TextFieldKt.TextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$isError, this.$visualTransformation, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$interactionSource, this.$shape, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$changed2 & -920350135 | ((0x24924924 & this.$$changed2) >> 1 | 306783378 & this.$$changed2) | (306783378 & this.$$changed2) << 1 & (0x24924924 & this.$$changed2), this.$$default);
                }
            });
        }
    }

    public static final void TextField(String s, l l0, w w0, boolean z, boolean z1, k0 k00, p p0, p p1, p p2, p p3, p p4, p p5, p p6, boolean z2, androidx.compose.ui.text.input.k0 k01, D d0, B b0, boolean z3, int v, int v1, o o0, w1 w10, TextFieldColors textFieldColors0, androidx.compose.runtime.o o1, int v2, int v3, int v4, int v5) {
        TextFieldColors textFieldColors1;
        w1 w11;
        o o3;
        int v22;
        int v21;
        boolean z7;
        B b1;
        D d1;
        androidx.compose.ui.text.input.k0 k03;
        boolean z6;
        p p13;
        p p12;
        p p11;
        p p10;
        p p9;
        p p8;
        p p7;
        k0 k02;
        boolean z5;
        boolean z4;
        w w1;
        o o6;
        p p19;
        p p18;
        TextFieldColors textFieldColors2;
        w1 w12;
        o o4;
        int v24;
        int v23;
        boolean z10;
        B b2;
        D d2;
        androidx.compose.ui.text.input.k0 k05;
        p p17;
        p p16;
        p p15;
        p p14;
        k0 k04;
        boolean z9;
        boolean z8;
        w w2;
        int v25;
        int v20;
        int v19;
        int v18;
        int v17;
        int v16;
        int v15;
        int v14;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v6;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xD7B15C43);
        if((v5 & 1) == 0) {
            v6 = (v2 & 6) == 0 ? (((s)o2).changed(s) ? 4 : 2) | v2 : v2;
        }
        else {
            v6 = v2 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v6 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v5 & 4) != 0) {
            v6 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v6 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v6 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v8 = 0x2000;
        if((v5 & 16) != 0) {
            v6 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v6 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v6 |= ((v5 & 0x20) != 0 || !((s)o2).changed(k00) ? 0x10000 : 0x20000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v6 |= (((s)o2).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((v5 & 0x80) != 0) {
            v6 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v6 |= (((s)o2).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((v5 & 0x100) != 0) {
            v6 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v6 |= (((s)o2).changedInstance(p2) ? 0x4000000 : 0x2000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((v2 & 0x30000000) == 0) {
            v6 |= (((s)o2).changedInstance(p3) ? 0x20000000 : 0x10000000);
        }
        if((v5 & 0x400) == 0) {
            v9 = (v3 & 6) == 0 ? v3 | (((s)o2).changedInstance(p4) ? 4 : 2) : v3;
        }
        else {
            v9 = v3 | 6;
        }
        if((v5 & 0x800) == 0) {
            if((v3 & 0x30) == 0) {
                v10 = v5 & 0x800;
                v9 |= (((s)o2).changedInstance(p5) ? 0x20 : 16);
            }
            else {
                v10 = v5 & 0x800;
            }
            v11 = v9;
        }
        else {
            v10 = v5 & 0x800;
            v11 = v9 | 0x30;
        }
        if((v5 & 0x1000) == 0) {
            v13 = v5 & 0x1000;
            if((v3 & 0x180) == 0) {
                v12 = v5 & 0x400;
                v11 |= (((s)o2).changedInstance(p6) ? 0x100 : 0x80);
            }
            else {
                v12 = v5 & 0x400;
            }
        }
        else {
            v11 |= 0x180;
            v12 = v5 & 0x400;
            v13 = v5 & 0x1000;
        }
        if((v5 & 0x2000) != 0) {
            v11 |= 0xC00;
            v14 = v5 & 0x2000;
        }
        else if((v3 & 0xC00) == 0) {
            v14 = v5 & 0x2000;
            if(((s)o2).changed(z2)) {
                v7 = 0x800;
            }
            v11 |= v7;
        }
        else {
            v14 = v5 & 0x2000;
        }
        if((v5 & 0x4000) != 0) {
            v11 |= 0x6000;
            v15 = v5 & 0x4000;
        }
        else if((v3 & 0x6000) == 0) {
            v15 = v5 & 0x4000;
            if(((s)o2).changed(k01)) {
                v8 = 0x4000;
            }
            v11 |= v8;
        }
        else {
            v15 = v5 & 0x4000;
        }
        if((0x8000 & v5) != 0) {
            v11 |= 0x30000;
            v16 = 0x8000 & v5;
        }
        else if((v3 & 0x30000) == 0) {
            v16 = 0x8000 & v5;
            v11 |= (((s)o2).changed(d0) ? 0x20000 : 0x10000);
        }
        else {
            v16 = 0x8000 & v5;
        }
        if((0x10000 & v5) != 0) {
            v11 |= 0x180000;
            v17 = 0x10000 & v5;
        }
        else if((v3 & 0x180000) == 0) {
            v17 = 0x10000 & v5;
            v11 |= (((s)o2).changed(b0) ? 0x100000 : 0x80000);
        }
        else {
            v17 = 0x10000 & v5;
        }
        if((0x20000 & v5) != 0) {
            v11 |= 0xC00000;
            v18 = 0x20000 & v5;
        }
        else if((v3 & 0xC00000) == 0) {
            v18 = 0x20000 & v5;
            v11 |= (((s)o2).changed(z3) ? 0x800000 : 0x400000);
        }
        else {
            v18 = 0x20000 & v5;
        }
        if((0x6000000 & v3) == 0) {
            v11 |= ((0x40000 & v5) != 0 || !((s)o2).changed(v) ? 0x2000000 : 0x4000000);
        }
        if((0x80000 & v5) != 0) {
            v11 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v11 |= (((s)o2).changed(v1) ? 0x20000000 : 0x10000000);
        }
        if((0x100000 & v5) != 0) {
            v19 = v4 | 6;
            v20 = 0x100000 & v5;
        }
        else if((v4 & 6) == 0) {
            v20 = 0x100000 & v5;
            v19 = v4 | (((s)o2).changed(o0) ? 4 : 2);
        }
        else {
            v20 = 0x100000 & v5;
            v19 = v4;
        }
        if((v4 & 0x30) == 0) {
            v19 |= ((0x200000 & v5) != 0 || !((s)o2).changed(w10) ? 16 : 0x20);
        }
        if((v4 & 0x180) == 0) {
            v19 |= ((v5 & 0x400000) != 0 || !((s)o2).changed(textFieldColors0) ? 0x80 : 0x100);
        }
        if((v6 & 306783379) != 306783378 || (306783379 & v11) != 306783378 || (v19 & 0x93) != 0x92 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v5 & 4) == 0 ? w0 : w.Companion;
                z8 = (v5 & 8) == 0 ? z : true;
                z9 = (v5 & 16) == 0 ? z1 : false;
                k04 = (v5 & 0x20) == 0 ? k00 : ((k0)((s)o2).consume(TextKt.getLocalTextStyle()));
                o o5 = null;
                p7 = (v5 & 0x40) == 0 ? p0 : null;
                p14 = (v5 & 0x80) == 0 ? p1 : null;
                p15 = (v5 & 0x100) == 0 ? p2 : null;
                p16 = (v5 & 0x200) == 0 ? p3 : null;
                androidx.compose.ui.text.input.k0 k06 = v15 == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
                D d3 = v16 == 0 ? d0 : D.Companion.getDefault();
                B b3 = v17 == 0 ? b0 : B.Companion.getDefault();
                boolean z11 = v18 == 0 ? z3 : false;
                if((v5 & 0x40000) == 0) {
                    v25 = v;
                }
                else if(z11) {
                    v25 = 1;
                }
                else {
                    v25 = 0x7FFFFFFF;
                }
                if(v20 == 0) {
                    o5 = o0;
                }
                w1 w13 = (v5 & 0x200000) == 0 ? w10 : TextFieldDefaults.INSTANCE.getShape(((s)o2), 6);
                if((v5 & 0x400000) == 0) {
                    w12 = w13;
                    textFieldColors2 = textFieldColors0;
                }
                else {
                    w12 = w13;
                    textFieldColors2 = TextFieldDefaults.INSTANCE.colors(((s)o2), 6);
                }
                v24 = (0x80000 & v5) == 0 ? v1 : 1;
                k05 = k06;
                d2 = d3;
                o4 = o5;
                p18 = v12 == 0 ? p4 : null;
                b2 = b3;
                z10 = z11;
                p17 = v10 == 0 ? p5 : null;
                p19 = v13 == 0 ? p6 : null;
                z6 = v14 == 0 ? z2 : false;
                v23 = v25;
            }
            else {
                ((s)o2).skipToGroupEnd();
                w2 = w0;
                z8 = z;
                z9 = z1;
                k04 = k00;
                p7 = p0;
                p14 = p1;
                p15 = p2;
                p16 = p3;
                p17 = p5;
                z6 = z2;
                k05 = k01;
                d2 = d0;
                b2 = b0;
                z10 = z3;
                v23 = v;
                v24 = v1;
                o4 = o0;
                w12 = w10;
                textFieldColors2 = textFieldColors0;
                p18 = p4;
                p19 = p6;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(-508515290);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o6 = (o)object0;
            }
            else {
                o6 = o4;
            }
            ((s)o2).endReplaceGroup();
            ((s)o2).startReplaceGroup(-508509180);
            long v26 = k04.getColor-0d7_KjU();
            if(v26 == 16L) {
                v26 = textFieldColors2.textColor-XeAY9LY$material3_release(z8, z6, ((Boolean)FocusInteractionKt.collectIsFocusedAsState(o6, ((s)o2), 0).getValue()).booleanValue());
            }
            ((s)o2).endReplaceGroup();
            k0 k07 = k04.merge(new k0(v26, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null));
            CompositionLocalKt.CompositionLocalProvider(X.getLocalTextSelectionColors().provides(textFieldColors2.getTextSelectionColors()), b.rememberComposableLambda(0x6ED05103, true, new p(w2, z6, textFieldColors2, s, l0, z8, z9, k07, d2, b2, z10, v23, v24, k05, o6, p7, p14, p15, p16, p18, p17, p19, w12) {
                final TextFieldColors $colors;
                final boolean $enabled;
                final o $interactionSource;
                final boolean $isError;
                final B $keyboardActions;
                final D $keyboardOptions;
                final p $label;
                final p $leadingIcon;
                final int $maxLines;
                final k0 $mergedTextStyle;
                final int $minLines;
                final w $modifier;
                final l $onValueChange;
                final p $placeholder;
                final p $prefix;
                final boolean $readOnly;
                final w1 $shape;
                final boolean $singleLine;
                final p $suffix;
                final p $supportingText;
                final p $trailingIcon;
                final String $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$modifier = w0;
                    this.$isError = z;
                    this.$colors = textFieldColors0;
                    this.$value = s;
                    this.$onValueChange = l0;
                    this.$enabled = z1;
                    this.$readOnly = z2;
                    this.$mergedTextStyle = k00;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z3;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$visualTransformation = k01;
                    this.$interactionSource = o0;
                    this.$label = p0;
                    this.$placeholder = p1;
                    this.$leadingIcon = p2;
                    this.$trailingIcon = p3;
                    this.$prefix = p4;
                    this.$suffix = p5;
                    this.$supportingText = p6;
                    this.$shape = w10;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    String s = P.getString-2EP1pXo(C.default_error_message, o0, 0);
                    w w0 = SizeKt.defaultMinSize-VpY3zN4(TextFieldImplKt.defaultErrorSemantics(this.$modifier, this.$isError, s), TextFieldDefaults.INSTANCE.getMinWidth-D9Ej5fM(), TextFieldDefaults.INSTANCE.getMinHeight-D9Ej5fM());
                    x1 x10 = new x1(this.$colors.cursorColor-vNxB06k$material3_release(this.$isError), null);
                    a a0 = b.rememberComposableLambda(0xEED23C8D, true, new q(this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$shape, this.$colors) {
                        final TextFieldColors $colors;
                        final boolean $enabled;
                        final o $interactionSource;
                        final boolean $isError;
                        final p $label;
                        final p $leadingIcon;
                        final p $placeholder;
                        final p $prefix;
                        final w1 $shape;
                        final boolean $singleLine;
                        final p $suffix;
                        final p $supportingText;
                        final p $trailingIcon;
                        final String $value;
                        final androidx.compose.ui.text.input.k0 $visualTransformation;

                        {
                            this.$value = s;
                            this.$enabled = z;
                            this.$singleLine = z1;
                            this.$visualTransformation = k00;
                            this.$interactionSource = o0;
                            this.$isError = z2;
                            this.$label = p0;
                            this.$placeholder = p1;
                            this.$leadingIcon = p2;
                            this.$trailingIcon = p3;
                            this.$prefix = p4;
                            this.$suffix = p5;
                            this.$supportingText = p6;
                            this.$shape = w10;
                            this.$colors = textFieldColors0;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((p)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(p p0, androidx.compose.runtime.o o0, int v) {
                            int v1 = (v & 6) == 0 ? v | (((s)o0).changedInstance(p0) ? 4 : 2) : v;
                            if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            TextFieldDefaults.INSTANCE.DecorationBox(this.$value, p0, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$shape, this.$colors, null, null, o0, v1 << 3 & 0x70, 0x6000000, 0x30000);
                        }
                    }, o0, 54);
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, w0, this.$enabled, this.$readOnly, this.$mergedTextStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$visualTransformation, null, this.$interactionSource, x10, a0, o0, 0, 0x30000, 0x1000);
                }
            }, ((s)o2), 54), ((s)o2), a1.$stable | 0x30);
            p8 = p14;
            p9 = p15;
            p10 = p16;
            z4 = z8;
            textFieldColors1 = textFieldColors2;
            k02 = k04;
            k03 = k05;
            d1 = d2;
            b1 = b2;
            z7 = z10;
            v21 = v23;
            v22 = v24;
            o3 = o4;
            w11 = w12;
            p13 = p19;
            p12 = p17;
            p11 = p18;
            z5 = z9;
            w1 = w2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z4 = z;
            z5 = z1;
            k02 = k00;
            p7 = p0;
            p8 = p1;
            p9 = p2;
            p10 = p3;
            p11 = p4;
            p12 = p5;
            p13 = p6;
            z6 = z2;
            k03 = k01;
            d1 = d0;
            b1 = b0;
            z7 = z3;
            v21 = v;
            v22 = v1;
            o3 = o0;
            w11 = w10;
            textFieldColors1 = textFieldColors0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, l0, w1, z4, z5, k02, p7, p8, p9, p10, p11, p12, p13, z6, k03, d1, b1, z7, v21, v22, o3, w11, textFieldColors1, v2, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$changed2;
                final int $$default;
                final TextFieldColors $colors;
                final boolean $enabled;
                final o $interactionSource;
                final boolean $isError;
                final B $keyboardActions;
                final D $keyboardOptions;
                final p $label;
                final p $leadingIcon;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onValueChange;
                final p $placeholder;
                final p $prefix;
                final boolean $readOnly;
                final w1 $shape;
                final boolean $singleLine;
                final p $suffix;
                final p $supportingText;
                final k0 $textStyle;
                final p $trailingIcon;
                final String $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = s;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$textStyle = k00;
                    this.$label = p0;
                    this.$placeholder = p1;
                    this.$leadingIcon = p2;
                    this.$trailingIcon = p3;
                    this.$prefix = p4;
                    this.$suffix = p5;
                    this.$supportingText = p6;
                    this.$isError = z2;
                    this.$visualTransformation = k01;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z3;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$interactionSource = o0;
                    this.$shape = w10;
                    this.$colors = textFieldColors0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$changed2 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    TextFieldKt.TextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$isError, this.$visualTransformation, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$interactionSource, this.$shape, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$changed2 & -920350135 | ((0x24924924 & this.$$changed2) >> 1 | 306783378 & this.$$changed2) | (306783378 & this.$$changed2) << 1 & (0x24924924 & this.$$changed2), this.$$default);
                }
            });
        }
    }

    public static final void TextFieldLayout(w w0, p p0, p p1, q q0, p p2, p p3, p p4, p p5, boolean z, float f, p p6, p p7, O0 o00, androidx.compose.runtime.o o0, int v, int v1) {
        float f10;
        int v6;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(-1830307184);
        int v2 = 4;
        int v3 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        int v4 = 16;
        if((v & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        int v5 = 0x80;
        if((v & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v3 |= (((s)o1).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v3 |= (((s)o1).changedInstance(p4) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= (((s)o1).changedInstance(p5) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x20000000 : 0x10000000);
        }
        if((v1 & 6) == 0) {
            if(!((s)o1).changedInstance(p6)) {
                v2 = 2;
            }
            v6 = v1 | v2;
        }
        else {
            v6 = v1;
        }
        if((v1 & 0x30) == 0) {
            if(((s)o1).changedInstance(p7)) {
                v4 = 0x20;
            }
            v6 |= v4;
        }
        if((v1 & 0x180) == 0) {
            if(((s)o1).changed(o00)) {
                v5 = 0x100;
            }
            v6 |= v5;
        }
        if((306783379 & v3) != 306783378 || (v6 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((((0xE000000 & v3) == 0x4000000 ? 1 : 0) | ((0x70000000 & v3) == 0x20000000 ? 1 : 0) | ((v6 & 0x380) == 0x100 ? 1 : 0)) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new TextFieldMeasurePolicy(z, f, o00);
                s0.updateRememberedValue(object0);
            }
            LayoutDirection layoutDirection0 = (LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f1 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
            f f2 = g.Companion;
            U7.a a0 = f2.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            Updater.set-impl(s0, ((TextFieldMeasurePolicy)object0), f2.getSetMeasurePolicy());
            Updater.set-impl(s0, f1, f2.getSetResolvedCompositionLocals());
            p p8 = f2.getSetCompositeKeyHash();
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p8);
            }
            Updater.set-impl(s0, w1, f2.getSetModifier());
            p6.invoke(s0, ((int)(v6 & 14)));
            s0.startReplaceGroup(0x4FF5ED83);
            if(p2 != null) {
                w w2 = androidx.compose.ui.layout.P.layoutId(w.Companion, "Leading").then(TextFieldImplKt.getIconDefaultSizeModifier());
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
                int v8 = k.getCurrentCompositeKeyHash(s0, 0);
                F f3 = s0.getCurrentCompositionLocalMap();
                w w3 = androidx.compose.ui.n.materializeModifier(s0, w2);
                U7.a a1 = f2.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a1);
                }
                else {
                    s0.useNode();
                }
                p p9 = z.e(f2, s0, n00, s0, f3);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v8)) {
                    z.w(v8, s0, v8, p9);
                }
                Updater.set-impl(s0, w3, f2.getSetModifier());
                j0.x(v3 >> 12 & 14, p2, s0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x4FF61126);
            if(p3 != null) {
                w w4 = androidx.compose.ui.layout.P.layoutId(w.Companion, "Trailing").then(TextFieldImplKt.getIconDefaultSizeModifier());
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
                int v9 = k.getCurrentCompositeKeyHash(s0, 0);
                F f4 = s0.getCurrentCompositionLocalMap();
                w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
                U7.a a2 = f2.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p10 = z.e(f2, s0, n01, s0, f4);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v9)) {
                    z.w(v9, s0, v9, p10);
                }
                Updater.set-impl(s0, w5, f2.getSetModifier());
                j0.x(v3 >> 15 & 14, p3, s0);
            }
            s0.endReplaceGroup();
            float f5 = PaddingKt.calculateStartPadding(o00, layoutDirection0);
            float f6 = PaddingKt.calculateEndPadding(o00, layoutDirection0);
            if(p2 != null) {
                f5 = Z7.B.coerceAtLeast(f5 - TextFieldImplKt.getHorizontalIconPadding(), 0.0f);
            }
            if(p3 != null) {
                f6 = Z7.B.coerceAtLeast(f6 - TextFieldImplKt.getHorizontalIconPadding(), 0.0f);
            }
            s0.startReplaceGroup(0x4FF688BC);
            if(p4 != null) {
                w w6 = PaddingKt.padding-qDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(w.Companion, "Prefix"), TextFieldImplKt.getMinTextLineHeight(), 0.0f, 2, null), null, false, 3, null), f5, 0.0f, TextFieldImplKt.getPrefixSuffixTextPadding(), 0.0f, 10, null);
                n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                int v10 = k.getCurrentCompositeKeyHash(s0, 0);
                F f7 = s0.getCurrentCompositionLocalMap();
                w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
                U7.a a3 = f2.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a3);
                }
                else {
                    s0.useNode();
                }
                p p11 = z.e(f2, s0, n02, s0, f7);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v10)) {
                    z.w(v10, s0, v10, p11);
                }
                Updater.set-impl(s0, w7, f2.getSetModifier());
                j0.x(v3 >> 18 & 14, p4, s0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x4FF6B77A);
            if(p5 != null) {
                w w8 = PaddingKt.padding-qDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(w.Companion, "Suffix"), TextFieldImplKt.getMinTextLineHeight(), 0.0f, 2, null), null, false, 3, null), TextFieldImplKt.getPrefixSuffixTextPadding(), 0.0f, f6, 0.0f, 10, null);
                n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                int v11 = k.getCurrentCompositeKeyHash(s0, 0);
                F f8 = s0.getCurrentCompositionLocalMap();
                w w9 = androidx.compose.ui.n.materializeModifier(s0, w8);
                U7.a a4 = f2.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a4);
                }
                else {
                    s0.useNode();
                }
                p p12 = z.e(f2, s0, n03, s0, f8);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v11)) {
                    z.w(v11, s0, v11, p12);
                }
                Updater.set-impl(s0, w9, f2.getSetModifier());
                j0.x(v3 >> 21 & 14, p5, s0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x4FF6E724);
            if(p1 == null) {
                f10 = f5;
            }
            else {
                w w10 = PaddingKt.padding-qDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(w.Companion, "Label"), g0.k.lerp-Md-fbLM(TextFieldImplKt.getMinTextLineHeight(), TextFieldImplKt.getMinFocusedLabelLineHeight(), f), 0.0f, 2, null), null, false, 3, null), f5, 0.0f, f6, 0.0f, 10, null);
                n0 n04 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                int v12 = k.getCurrentCompositeKeyHash(s0, 0);
                F f9 = s0.getCurrentCompositionLocalMap();
                w w11 = androidx.compose.ui.n.materializeModifier(s0, w10);
                U7.a a5 = f2.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a5);
                }
                else {
                    s0.useNode();
                }
                p p13 = z.e(f2, s0, n04, s0, f9);
                if(s0.getInserting()) {
                    f10 = f5;
                    z.w(v12, s0, v12, p13);
                }
                else {
                    f10 = f5;
                    if(!A.areEqual(s0.rememberedValue(), v12)) {
                        z.w(v12, s0, v12, p13);
                    }
                }
                Updater.set-impl(s0, w11, f2.getSetModifier());
                j0.x(v3 >> 6 & 14, p1, s0);
            }
            s0.endReplaceGroup();
            t t0 = w.Companion;
            w w12 = SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(t0, TextFieldImplKt.getMinTextLineHeight(), 0.0f, 2, null), null, false, 3, null);
            if(p5 != null) {
                f6 = 0.0f;
            }
            w w13 = PaddingKt.padding-qDBjuR0$default(w12, (p4 == null ? f10 : 0.0f), 0.0f, f6, 0.0f, 10, null);
            s0.startReplaceGroup(0x4FF75E6B);
            if(q0 != null) {
                q0.invoke(androidx.compose.ui.layout.P.layoutId(t0, "Hint").then(w13), s0, ((int)(v3 >> 6 & 0x70)));
            }
            s0.endReplaceGroup();
            w w14 = androidx.compose.ui.layout.P.layoutId(t0, "TextField").then(w13);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n05 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), true);
            int v13 = k.getCurrentCompositeKeyHash(s0, 0);
            F f11 = s0.getCurrentCompositionLocalMap();
            w w15 = androidx.compose.ui.n.materializeModifier(s0, w14);
            U7.a a6 = f2.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a6);
            }
            else {
                s0.useNode();
            }
            p p14 = z.e(f2, s0, n05, s0, f11);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v13)) {
                z.w(v13, s0, v13, p14);
            }
            Updater.set-impl(s0, w15, f2.getSetModifier());
            p0.invoke(s0, ((int)(v3 >> 3 & 14)));
            s0.endNode();
            s0.startReplaceGroup(0x4FF78960);
            if(p7 != null) {
                w w16 = PaddingKt.padding(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(t0, "Supporting"), TextFieldImplKt.getMinSupportingTextLineHeight(), 0.0f, 2, null), null, false, 3, null), TextFieldDefaults.supportingTextPadding-a9UjIt4$material3_release$default(TextFieldDefaults.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                n0 n06 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v14 = k.getCurrentCompositeKeyHash(s0, 0);
                F f12 = s0.getCurrentCompositionLocalMap();
                w w17 = androidx.compose.ui.n.materializeModifier(s0, w16);
                U7.a a7 = f2.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a7);
                }
                else {
                    s0.useNode();
                }
                p p15 = z.e(f2, s0, n06, s0, f12);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v14)) {
                    z.w(v14, s0, v14, p15);
                }
                Updater.set-impl(s0, w17, f2.getSetModifier());
                j0.x(v6 >> 3 & 14, p7, s0);
            }
            boolean z1 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, p1, q0, p2, p3, p4, p5, z, f, p6, p7, o00, v, v1) {
                final int $$changed;
                final int $$changed1;
                final float $animationProgress;
                final p $container;
                final p $label;
                final p $leading;
                final w $modifier;
                final O0 $paddingValues;
                final q $placeholder;
                final p $prefix;
                final boolean $singleLine;
                final p $suffix;
                final p $supporting;
                final p $textField;
                final p $trailing;

                {
                    this.$modifier = w0;
                    this.$textField = p0;
                    this.$label = p1;
                    this.$placeholder = q0;
                    this.$leading = p2;
                    this.$trailing = p3;
                    this.$prefix = p4;
                    this.$suffix = p5;
                    this.$singleLine = z;
                    this.$animationProgress = f;
                    this.$container = p6;
                    this.$supporting = p7;
                    this.$paddingValues = o00;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    TextFieldKt.TextFieldLayout(this.$modifier, this.$textField, this.$label, this.$placeholder, this.$leading, this.$trailing, this.$prefix, this.$suffix, this.$singleLine, this.$animationProgress, this.$container, this.$supporting, this.$paddingValues, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
                }
            });
        }
    }

    // 去混淆评级： 低(20)
    public static final int a(boolean z, int v, int v1, N0 n00) {
        return z ? ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n00.getHeight(), v) : v1;
    }

    public static final int access$calculateHeight-mKXJcVc(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, float f, long v8, float f1, O0 o00) {
        float f2 = o00.calculateTopPadding-D9Ej5fM();
        float f3 = j.constructor-impl(o00.calculateBottomPadding-D9Ej5fM() + f2) * f1;
        if(v1 > 0) {
            f3 = f * f3 + (1.0f - f) * (TextFieldImplKt.getTextFieldPadding() * 2.0f * f1);
        }
        return Math.max(c.getMinHeight-impl(v8), Math.max(v2, Math.max(v3, W7.d.roundToInt(f3 + ((float)i0.b.lerp(0, v1, f)) + ((float)M7.f.maxOf(v, new int[]{v6, v4, v5, i0.b.lerp(v1, 0, f)}))))) + v7);
    }

    public static final int access$calculateWidth-yeHjK3Y(int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7) {
        return Math.max(Math.max(v4 + (v2 + v3), Math.max(v6 + (v2 + v3), v5)) + v + v1, c.getMinWidth-impl(v7));
    }

    public static final void access$placeWithLabel(M0 m00, int v, int v1, N0 n00, N0 n01, N0 n02, N0 n03, N0 n04, N0 n05, N0 n06, N0 n07, N0 n08, boolean z, int v2, int v3, float f, float f1) {
        M0.place-70tqf50$default(m00, n07, u.Companion.getZero-nOcc-ac(), 0.0f, 2, null);
        int v4 = v1 - TextFieldImplKt.heightOrZero(n08);
        if(n03 != null) {
            M0.placeRelative$default(m00, n03, 0, ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n03.getHeight(), v4), 0.0f, 4, null);
        }
        if(n01 != null) {
            int v5 = z ? ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n01.getHeight(), v4) : W7.d.roundToInt(TextFieldImplKt.getTextFieldPadding() * f1);
            M0.placeRelative$default(m00, n01, TextFieldImplKt.widthOrZero(n03), v5 - W7.d.roundToInt(((float)(v5 - v2)) * f), 0.0f, 4, null);
        }
        if(n05 != null) {
            M0.placeRelative$default(m00, n05, TextFieldImplKt.widthOrZero(n03), v3, 0.0f, 4, null);
        }
        int v6 = TextFieldImplKt.widthOrZero(n03) + TextFieldImplKt.widthOrZero(n05);
        M0.placeRelative$default(m00, n00, v6, v3, 0.0f, 4, null);
        if(n02 != null) {
            M0.placeRelative$default(m00, n02, v6, v3, 0.0f, 4, null);
        }
        if(n06 != null) {
            M0.placeRelative$default(m00, n06, v - TextFieldImplKt.widthOrZero(n04) - n06.getWidth(), v3, 0.0f, 4, null);
        }
        if(n04 != null) {
            M0.placeRelative$default(m00, n04, v - n04.getWidth(), ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n04.getHeight(), v4), 0.0f, 4, null);
        }
        if(n08 != null) {
            M0.placeRelative$default(m00, n08, 0, v4, 0.0f, 4, null);
        }
    }

    public static final void access$placeWithoutLabel(M0 m00, int v, int v1, N0 n00, N0 n01, N0 n02, N0 n03, N0 n04, N0 n05, N0 n06, N0 n07, boolean z, float f, O0 o00) {
        M0.place-70tqf50$default(m00, n06, u.Companion.getZero-nOcc-ac(), 0.0f, 2, null);
        int v2 = v1 - TextFieldImplKt.heightOrZero(n07);
        int v3 = W7.d.roundToInt(o00.calculateTopPadding-D9Ej5fM() * f);
        if(n02 != null) {
            M0.placeRelative$default(m00, n02, 0, ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n02.getHeight(), v2), 0.0f, 4, null);
        }
        if(n04 != null) {
            M0.placeRelative$default(m00, n04, TextFieldImplKt.widthOrZero(n02), TextFieldKt.a(z, v2, v3, n04), 0.0f, 4, null);
        }
        int v4 = TextFieldImplKt.widthOrZero(n02) + TextFieldImplKt.widthOrZero(n04);
        M0.placeRelative$default(m00, n00, v4, TextFieldKt.a(z, v2, v3, n00), 0.0f, 4, null);
        if(n01 != null) {
            M0.placeRelative$default(m00, n01, v4, TextFieldKt.a(z, v2, v3, n01), 0.0f, 4, null);
        }
        if(n05 != null) {
            M0.placeRelative$default(m00, n05, v - TextFieldImplKt.widthOrZero(n03) - n05.getWidth(), TextFieldKt.a(z, v2, v3, n05), 0.0f, 4, null);
        }
        if(n03 != null) {
            M0.placeRelative$default(m00, n03, v - n03.getWidth(), ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n03.getHeight(), v2), 0.0f, 4, null);
        }
        if(n07 != null) {
            M0.placeRelative$default(m00, n07, 0, v2, 0.0f, 4, null);
        }
    }

    public static final int access$substractConstraintSafely(int v, int v1) {
        return v == 0x7FFFFFFF ? 0x7FFFFFFF : v - v1;
    }

    public static final w drawIndicatorLine(w w0, a2 a20) {
        return i.drawWithContent(w0, new l(a20) {
            final a2 $indicatorBorder;

            {
                this.$indicatorBorder = a20;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                ((androidx.compose.ui.node.Y)f0).drawContent();
                float f1 = ((androidx.compose.ui.node.Y)f0).toPx-0680j_4(((r)this.$indicatorBorder.getValue()).getWidth-D9Ej5fM());
                float f2 = O.r.getHeight-impl(((androidx.compose.ui.node.Y)f0).getSize-NH-jbRc()) - f1 / 2.0f;
                DrawScope.drawLine-1RTmtNc$default(((androidx.compose.ui.node.Y)f0), ((r)this.$indicatorBorder.getValue()).getBrush(), O.j.Offset(0.0f, f2), O.j.Offset(O.r.getWidth-impl(((androidx.compose.ui.node.Y)f0).getSize-NH-jbRc()), f2), f1, 0, null, 0.0f, null, 0, 0x1F0, null);
            }
        });
    }

    public static final float getTextFieldWithLabelVerticalPadding() {
        return TextFieldKt.a;
    }
}

