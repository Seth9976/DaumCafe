package androidx.compose.material3;

import G.l0;
import O.r;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.C;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.E;
import g0.F;
import g0.c;
import g0.e;
import g0.j;
import g0.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class OutlinedTextFieldKt {
    public static final float a;
    public static final long b;

    static {
        OutlinedTextFieldKt.a = 4.0f;
        long v = l0.INSTANCE.getBodySmallLineHeight-XSAIIZE();
        F.checkArithmetic--R2X_6o(v);
        OutlinedTextFieldKt.b = F.pack(v & 0xFF00000000L, E.getValue-impl(v) / 2.0f);
    }

    public static final void OutlinedTextField(Y y0, l l0, w w0, boolean z, boolean z1, k0 k00, p p0, p p1, p p2, p p3, p p4, p p5, p p6, boolean z2, androidx.compose.ui.text.input.k0 k01, D d0, B b0, boolean z3, int v, int v1, o o0, w1 w10, TextFieldColors textFieldColors0, androidx.compose.runtime.o o1, int v2, int v3, int v4, int v5) {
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
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1570442800);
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
                w1 w13 = (v5 & 0x200000) == 0 ? w10 : OutlinedTextFieldDefaults.INSTANCE.getShape(((s)o2), 6);
                if((v5 & 0x400000) == 0) {
                    w12 = w13;
                    textFieldColors2 = textFieldColors0;
                }
                else {
                    w12 = w13;
                    textFieldColors2 = OutlinedTextFieldDefaults.INSTANCE.colors(((s)o2), 6);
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
            ((s)o2).startReplaceGroup(0x1CF6244);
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
            ((s)o2).startReplaceGroup(0x1CF7A22);
            long v26 = k04.getColor-0d7_KjU();
            if(v26 == 16L) {
                v26 = textFieldColors2.textColor-XeAY9LY$material3_release(z8, z6, ((Boolean)FocusInteractionKt.collectIsFocusedAsState(o6, ((s)o2), 0).getValue()).booleanValue());
            }
            ((s)o2).endReplaceGroup();
            k0 k07 = k04.merge(new k0(v26, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null));
            Object object1 = ((s)o2).consume(CompositionLocalsKt.getLocalDensity());
            CompositionLocalKt.CompositionLocalProvider(X.getLocalTextSelectionColors().provides(textFieldColors2.getTextSelectionColors()), b.rememberComposableLambda(0x6D21A690, true, new p(w2, p7, ((e)object1), z6, textFieldColors2, y0, l0, z8, z9, k07, d2, b2, z10, v23, v24, k05, o6, p14, p15, p16, p18, p17, p19, w12) {
                final TextFieldColors $colors;
                final e $density;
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
                    this.$label = p0;
                    this.$density = e0;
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
                    w w0 = this.$modifier;
                    w w1 = this.$label == null ? w.Companion : PaddingKt.padding-qDBjuR0$default(q.semantics(w.Companion, true, androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.3.1.INSTANCE), 0.0f, this.$density.toDp-GaN1DYA(OutlinedTextFieldKt.getOutlinedTextFieldTopPadding()), 0.0f, 0.0f, 13, null);
                    w w2 = w0.then(w1);
                    String s = P.getString-2EP1pXo(C.default_error_message, o0, 0);
                    w w3 = SizeKt.defaultMinSize-VpY3zN4(TextFieldImplKt.defaultErrorSemantics(w2, this.$isError, s), OutlinedTextFieldDefaults.INSTANCE.getMinWidth-D9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.getMinHeight-D9Ej5fM());
                    x1 x10 = new x1(this.$colors.cursorColor-vNxB06k$material3_release(this.$isError), null);
                    a a0 = b.rememberComposableLambda(-757328870, true, new U7.q(this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$colors, this.$shape) {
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
                            this.$colors = textFieldColors0;
                            this.$shape = w10;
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
                            a a0 = b.rememberComposableLambda(0xF3BB32D, true, new p(this.$isError, this.$interactionSource, this.$colors, this.$shape) {
                                final TextFieldColors $colors;
                                final boolean $enabled;
                                final o $interactionSource;
                                final boolean $isError;
                                final w1 $shape;

                                {
                                    this.$enabled = z;
                                    this.$isError = z1;
                                    this.$interactionSource = o0;
                                    this.$colors = textFieldColors0;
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
                                    OutlinedTextFieldDefaults.INSTANCE.Container-4EFweAY(this.$enabled, this.$isError, this.$interactionSource, null, this.$colors, this.$shape, 0.0f, 0.0f, o0, 0x6000000, 200);
                                }
                            }, o0, 54);
                            OutlinedTextFieldDefaults.INSTANCE.DecorationBox(s, p0, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$colors, null, a0, o0, v1 << 3 & 0x70, 0xD80000, 0x8000);
                        }
                    }, o0, 54);
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, w3, this.$enabled, this.$readOnly, this.$mergedTextStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$visualTransformation, null, this.$interactionSource, x10, a0, o0, 0, 0x30000, 0x1000);

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.3.1 extends Lambda implements l {
                        public static final androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.3.1 INSTANCE;

                        static {
                            androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.3.1.INSTANCE = new androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.3.1();
                        }

                        public androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.3.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                        }
                    }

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
                    OutlinedTextFieldKt.OutlinedTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$isError, this.$visualTransformation, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$interactionSource, this.$shape, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$changed2 & -920350135 | ((0x24924924 & this.$$changed2) >> 1 | 306783378 & this.$$changed2) | (306783378 & this.$$changed2) << 1 & (0x24924924 & this.$$changed2), this.$$default);
                }
            });
        }
    }

    public static final void OutlinedTextField(String s, l l0, w w0, boolean z, boolean z1, k0 k00, p p0, p p1, p p2, p p3, p p4, p p5, p p6, boolean z2, androidx.compose.ui.text.input.k0 k01, D d0, B b0, boolean z3, int v, int v1, o o0, w1 w10, TextFieldColors textFieldColors0, androidx.compose.runtime.o o1, int v2, int v3, int v4, int v5) {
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
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1922450045);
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
                w1 w13 = (v5 & 0x200000) == 0 ? w10 : OutlinedTextFieldDefaults.INSTANCE.getShape(((s)o2), 6);
                if((v5 & 0x400000) == 0) {
                    w12 = w13;
                    textFieldColors2 = textFieldColors0;
                }
                else {
                    w12 = w13;
                    textFieldColors2 = OutlinedTextFieldDefaults.INSTANCE.colors(((s)o2), 6);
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
            ((s)o2).startReplaceGroup(30062948);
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
            ((s)o2).startReplaceGroup(30069058);
            long v26 = k04.getColor-0d7_KjU();
            if(v26 == 16L) {
                v26 = textFieldColors2.textColor-XeAY9LY$material3_release(z8, z6, ((Boolean)FocusInteractionKt.collectIsFocusedAsState(o6, ((s)o2), 0).getValue()).booleanValue());
            }
            ((s)o2).endReplaceGroup();
            k0 k07 = k04.merge(new k0(v26, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null));
            Object object1 = ((s)o2).consume(CompositionLocalsKt.getLocalDensity());
            CompositionLocalKt.CompositionLocalProvider(X.getLocalTextSelectionColors().provides(textFieldColors2.getTextSelectionColors()), b.rememberComposableLambda(0x8F873243, true, new p(w2, p7, ((e)object1), z6, textFieldColors2, s, l0, z8, z9, k07, d2, b2, z10, v23, v24, k05, o6, p14, p15, p16, p18, p17, p19, w12) {
                final TextFieldColors $colors;
                final e $density;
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
                    this.$label = p0;
                    this.$density = e0;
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
                    w w0 = this.$modifier;
                    w w1 = this.$label == null ? w.Companion : PaddingKt.padding-qDBjuR0$default(q.semantics(w.Companion, true, androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.1.1.INSTANCE), 0.0f, this.$density.toDp-GaN1DYA(OutlinedTextFieldKt.getOutlinedTextFieldTopPadding()), 0.0f, 0.0f, 13, null);
                    w w2 = w0.then(w1);
                    String s = P.getString-2EP1pXo(C.default_error_message, o0, 0);
                    w w3 = SizeKt.defaultMinSize-VpY3zN4(TextFieldImplKt.defaultErrorSemantics(w2, this.$isError, s), OutlinedTextFieldDefaults.INSTANCE.getMinWidth-D9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.getMinHeight-D9Ej5fM());
                    x1 x10 = new x1(this.$colors.cursorColor-vNxB06k$material3_release(this.$isError), null);
                    a a0 = b.rememberComposableLambda(0x57E4C9CD, true, new U7.q(this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$colors, this.$shape) {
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
                            this.$colors = textFieldColors0;
                            this.$shape = w10;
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
                            a a0 = b.rememberComposableLambda(2108828640, true, new p(this.$isError, this.$interactionSource, this.$colors, this.$shape) {
                                final TextFieldColors $colors;
                                final boolean $enabled;
                                final o $interactionSource;
                                final boolean $isError;
                                final w1 $shape;

                                {
                                    this.$enabled = z;
                                    this.$isError = z1;
                                    this.$interactionSource = o0;
                                    this.$colors = textFieldColors0;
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
                                    OutlinedTextFieldDefaults.INSTANCE.Container-4EFweAY(this.$enabled, this.$isError, this.$interactionSource, null, this.$colors, this.$shape, 0.0f, 0.0f, o0, 0x6000000, 200);
                                }
                            }, o0, 54);
                            OutlinedTextFieldDefaults.INSTANCE.DecorationBox(this.$value, p0, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$colors, null, a0, o0, v1 << 3 & 0x70, 0xD80000, 0x8000);
                        }
                    }, o0, 54);
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, w3, this.$enabled, this.$readOnly, this.$mergedTextStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$visualTransformation, null, this.$interactionSource, x10, a0, o0, 0, 0x30000, 0x1000);

                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    final class androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.1.1 extends Lambda implements l {
                        public static final androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.1.1 INSTANCE;

                        static {
                            androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.1.1.INSTANCE = new androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.1.1();
                        }

                        public androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField.1.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.ui.semantics.w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.semantics.w w0) {
                        }
                    }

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
                    OutlinedTextFieldKt.OutlinedTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$isError, this.$visualTransformation, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$interactionSource, this.$shape, this.$colors, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$changed2 & -920350135 | ((0x24924924 & this.$$changed2) >> 1 | 306783378 & this.$$changed2) | (306783378 & this.$$changed2) << 1 & (0x24924924 & this.$$changed2), this.$$default);
                }
            });
        }
    }

    public static final void OutlinedTextFieldLayout(w w0, p p0, U7.q q0, p p1, p p2, p p3, p p4, p p5, boolean z, float f, l l0, p p6, p p7, O0 o00, androidx.compose.runtime.o o0, int v, int v1) {
        float f9;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(1408290209);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        int v3 = 16;
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        int v4 = 0x80;
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        int v5 = 0x400;
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p4) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p5) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20000000 : 0x10000000);
        }
        int v6 = (v1 & 6) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            if(((s)o1).changedInstance(p6)) {
                v3 = 0x20;
            }
            v6 |= v3;
        }
        if((v1 & 0x180) == 0) {
            if(((s)o1).changedInstance(p7)) {
                v4 = 0x100;
            }
            v6 |= v4;
        }
        if((v1 & 0xC00) == 0) {
            if(((s)o1).changed(o00)) {
                v5 = 0x800;
            }
            v6 |= v5;
        }
        if((306783379 & v2) != 306783378 || (v6 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((((v6 & 14) == 4 ? 1 : 0) | ((0xE000000 & v2) == 0x4000000 ? 1 : 0) | ((0x70000000 & v2) == 0x20000000 ? 1 : 0) | ((v6 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new OutlinedTextFieldMeasurePolicy(l0, z, f, o00);
                s0.updateRememberedValue(object0);
            }
            LayoutDirection layoutDirection0 = (LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f1 = s0.getCurrentCompositionLocalMap();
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
            Updater.set-impl(s0, ((OutlinedTextFieldMeasurePolicy)object0), f2.getSetMeasurePolicy());
            Updater.set-impl(s0, f1, f2.getSetResolvedCompositionLocals());
            p p8 = f2.getSetCompositeKeyHash();
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p8);
            }
            Updater.set-impl(s0, w1, f2.getSetModifier());
            p6.invoke(s0, ((int)(v6 >> 3 & 14)));
            s0.startReplaceGroup(250370369);
            if(p2 != null) {
                w w2 = androidx.compose.ui.layout.P.layoutId(w.Companion, "Leading").then(TextFieldImplKt.getIconDefaultSizeModifier());
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
                int v8 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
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
                j0.x(v2 >> 12 & 14, p2, s0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(250379492);
            if(p3 != null) {
                w w4 = androidx.compose.ui.layout.P.layoutId(w.Companion, "Trailing").then(TextFieldImplKt.getIconDefaultSizeModifier());
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getCenter(), false);
                int v9 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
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
                j0.x(v2 >> 15 & 14, p3, s0);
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
            s0.startReplaceGroup(250410106);
            if(p4 != null) {
                w w6 = PaddingKt.padding-qDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(w.Companion, "Prefix"), TextFieldImplKt.getMinTextLineHeight(), 0.0f, 2, null), null, false, 3, null), f5, 0.0f, TextFieldImplKt.getPrefixSuffixTextPadding(), 0.0f, 10, null);
                n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                int v10 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f7 = s0.getCurrentCompositionLocalMap();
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
                j0.x(v2 >> 18 & 14, p4, s0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(250422072);
            if(p5 == null) {
                f9 = f6;
            }
            else {
                w w8 = PaddingKt.padding-qDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(w.Companion, "Suffix"), TextFieldImplKt.getMinTextLineHeight(), 0.0f, 2, null), null, false, 3, null), TextFieldImplKt.getPrefixSuffixTextPadding(), 0.0f, f6, 0.0f, 10, null);
                n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                int v11 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f8 = s0.getCurrentCompositionLocalMap();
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
                if(s0.getInserting()) {
                    f9 = f6;
                    z.w(v11, s0, v11, p12);
                }
                else {
                    f9 = f6;
                    if(!A.areEqual(s0.rememberedValue(), v11)) {
                        z.w(v11, s0, v11, p12);
                    }
                }
                Updater.set-impl(s0, w9, f2.getSetModifier());
                j0.x(v2 >> 21 & 14, p5, s0);
            }
            s0.endReplaceGroup();
            t t0 = w.Companion;
            w w10 = SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(t0, TextFieldImplKt.getMinTextLineHeight(), 0.0f, 2, null), null, false, 3, null);
            if(p4 != null) {
                f5 = 0.0f;
            }
            w w11 = PaddingKt.padding-qDBjuR0$default(w10, f5, 0.0f, (p5 == null ? f9 : 0.0f), 0.0f, 10, null);
            s0.startReplaceGroup(250444361);
            if(q0 != null) {
                q0.invoke(androidx.compose.ui.layout.P.layoutId(t0, "Hint").then(w11), s0, ((int)(v2 >> 3 & 0x70)));
            }
            s0.endReplaceGroup();
            w w12 = androidx.compose.ui.layout.P.layoutId(t0, "TextField").then(w11);
            d d0 = androidx.compose.ui.g.Companion;
            n0 n04 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), true);
            int v12 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f10 = s0.getCurrentCompositionLocalMap();
            w w13 = androidx.compose.ui.n.materializeModifier(s0, w12);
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
            p p13 = z.e(f2, s0, n04, s0, f10);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v12)) {
                z.w(v12, s0, v12, p13);
            }
            Updater.set-impl(s0, w13, f2.getSetModifier());
            p0.invoke(s0, ((int)(v2 >> 3 & 14)));
            s0.endNode();
            s0.startReplaceGroup(250455481);
            if(p1 != null) {
                w w14 = androidx.compose.ui.layout.P.layoutId(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(t0, g0.k.lerp-Md-fbLM(TextFieldImplKt.getMinTextLineHeight(), TextFieldImplKt.getMinFocusedLabelLineHeight(), f), 0.0f, 2, null), null, false, 3, null), "Label");
                n0 n05 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v13 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f11 = s0.getCurrentCompositionLocalMap();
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
                j0.x(v2 >> 9 & 14, p1, s0);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(250473414);
            if(p7 != null) {
                w w16 = PaddingKt.padding(SizeKt.wrapContentHeight$default(SizeKt.heightIn-VpY3zN4$default(androidx.compose.ui.layout.P.layoutId(t0, "Supporting"), TextFieldImplKt.getMinSupportingTextLineHeight(), 0.0f, 2, null), null, false, 3, null), TextFieldDefaults.supportingTextPadding-a9UjIt4$material3_release$default(TextFieldDefaults.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                n0 n06 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v14 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f12 = s0.getCurrentCompositionLocalMap();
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
                j0.x(v6 >> 6 & 14, p7, s0);
            }
            boolean z1 = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, q0, p1, p2, p3, p4, p5, z, f, l0, p6, p7, o00, v, v1) {
                final int $$changed;
                final int $$changed1;
                final float $animationProgress;
                final p $container;
                final p $label;
                final p $leading;
                final w $modifier;
                final l $onLabelMeasured;
                final O0 $paddingValues;
                final U7.q $placeholder;
                final p $prefix;
                final boolean $singleLine;
                final p $suffix;
                final p $supporting;
                final p $textField;
                final p $trailing;

                {
                    this.$modifier = w0;
                    this.$textField = p0;
                    this.$placeholder = q0;
                    this.$label = p1;
                    this.$leading = p2;
                    this.$trailing = p3;
                    this.$prefix = p4;
                    this.$suffix = p5;
                    this.$singleLine = z;
                    this.$animationProgress = f;
                    this.$onLabelMeasured = l0;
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
                    OutlinedTextFieldKt.OutlinedTextFieldLayout(this.$modifier, this.$textField, this.$placeholder, this.$label, this.$leading, this.$trailing, this.$prefix, this.$suffix, this.$singleLine, this.$animationProgress, this.$onLabelMeasured, this.$container, this.$supporting, this.$paddingValues, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
                }
            });
        }
    }

    public static final int a(boolean z, int v, int v1, N0 n00, N0 n01) {
        if(z) {
            v1 = ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n01.getHeight(), v);
        }
        return Math.max(v1, TextFieldImplKt.heightOrZero(n00) / 2);
    }

    public static final int access$calculateHeight-mKXJcVc(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, float f, long v8, float f1, O0 o00) {
        int v9 = M7.f.maxOf(v4, new int[]{v6, v2, v3, i0.b.lerp(v5, 0, f)});
        float f2 = o00.calculateTopPadding-D9Ej5fM() * f1;
        return Math.max(c.getMinHeight-impl(v8), Math.max(v, Math.max(v1, W7.d.roundToInt(f * Math.max(f2, ((float)v5) / 2.0f) + (1.0f - f) * f2 + ((float)v9) + o00.calculateBottomPadding-D9Ej5fM() * f1))) + v7);
    }

    public static final int access$calculateWidth-DHJA7U0(int v, int v1, int v2, int v3, int v4, int v5, int v6, float f, long v7, float f1, O0 o00) {
        float f2 = o00.calculateLeftPadding-u2uoSUM(LayoutDirection.Ltr);
        return Math.max(Math.max(v4 + (v2 + v3), Math.max(v6 + (v2 + v3), i0.b.lerp(v5, 0, f))) + v + v1, Math.max(W7.d.roundToInt((((float)v5) + j.constructor-impl(o00.calculateRightPadding-u2uoSUM(LayoutDirection.Ltr) + f2) * f1) * f), c.getMinWidth-impl(v7)));
    }

    public static final void access$place(M0 m00, int v, int v1, N0 n00, N0 n01, N0 n02, N0 n03, N0 n04, N0 n05, N0 n06, N0 n07, N0 n08, float f, boolean z, float f1, LayoutDirection layoutDirection0, O0 o00) {
        M0.place-70tqf50$default(m00, n07, u.Companion.getZero-nOcc-ac(), 0.0f, 2, null);
        int v2 = v - TextFieldImplKt.heightOrZero(n08);
        int v3 = W7.d.roundToInt(o00.calculateTopPadding-D9Ej5fM() * f1);
        int v4 = W7.d.roundToInt(PaddingKt.calculateStartPadding(o00, layoutDirection0) * f1);
        float f2 = TextFieldImplKt.getHorizontalIconPadding();
        if(n00 != null) {
            M0.placeRelative$default(m00, n00, 0, ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n00.getHeight(), v2), 0.0f, 4, null);
        }
        if(n05 != null) {
            int v5 = i0.b.lerp((z ? ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n05.getHeight(), v2) : v3), -(n05.getHeight() / 2), f);
            M0.placeRelative$default(m00, n05, W7.d.roundToInt((n00 == null ? 0.0f : (((float)TextFieldImplKt.widthOrZero(n00)) - f2 * f1) * (1.0f - f))) + v4, v5, 0.0f, 4, null);
        }
        if(n02 != null) {
            M0.placeRelative$default(m00, n02, TextFieldImplKt.widthOrZero(n00), OutlinedTextFieldKt.a(z, v2, v3, n05, n02), 0.0f, 4, null);
        }
        int v6 = TextFieldImplKt.widthOrZero(n02) + TextFieldImplKt.widthOrZero(n00);
        M0.placeRelative$default(m00, n04, v6, OutlinedTextFieldKt.a(z, v2, v3, n05, n04), 0.0f, 4, null);
        if(n06 != null) {
            M0.placeRelative$default(m00, n06, v6, OutlinedTextFieldKt.a(z, v2, v3, n05, n06), 0.0f, 4, null);
        }
        if(n03 != null) {
            M0.placeRelative$default(m00, n03, v1 - TextFieldImplKt.widthOrZero(n01) - n03.getWidth(), OutlinedTextFieldKt.a(z, v2, v3, n05, n03), 0.0f, 4, null);
        }
        if(n01 != null) {
            M0.placeRelative$default(m00, n01, v1 - n01.getWidth(), ((androidx.compose.ui.k)androidx.compose.ui.g.Companion.getCenterVertically()).align(n01.getHeight(), v2), 0.0f, 4, null);
        }
        if(n08 != null) {
            M0.placeRelative$default(m00, n08, 0, v2, 0.0f, 4, null);
        }
    }

    public static final int access$substractConstraintSafely(int v, int v1) {
        return v == 0x7FFFFFFF ? 0x7FFFFFFF : v - v1;
    }

    public static final long getOutlinedTextFieldTopPadding() {
        return OutlinedTextFieldKt.b;
    }

    public static final w outlineCutout(w w0, U7.a a0, O0 o00) {
        return i.drawWithContent(w0, new l(a0, o00) {
            final U7.a $labelSize;
            final O0 $paddingValues;

            {
                this.$labelSize = a0;
                this.$paddingValues = o00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                long v = ((r)this.$labelSize.invoke()).unbox-impl();
                float f1 = r.getWidth-impl(v);
                if(f1 > 0.0f) {
                    androidx.compose.ui.node.Y y0 = (androidx.compose.ui.node.Y)f0;
                    float f2 = y0.toPx-0680j_4(OutlinedTextFieldKt.a);
                    LayoutDirection layoutDirection0 = y0.getLayoutDirection();
                    float f3 = y0.toPx-0680j_4(this.$paddingValues.calculateLeftPadding-u2uoSUM(layoutDirection0)) - f2;
                    float f4 = f2 * 2.0f + (f1 + f3);
                    float f5 = D1.$EnumSwitchMapping$0[y0.getLayoutDirection().ordinal()] == 1 ? r.getWidth-impl(y0.getSize-NH-jbRc()) - f4 : Z7.B.coerceAtLeast(f3, 0.0f);
                    if(D1.$EnumSwitchMapping$0[y0.getLayoutDirection().ordinal()] == 1) {
                        f4 = r.getWidth-impl(y0.getSize-NH-jbRc()) - Z7.B.coerceAtLeast(f3, 0.0f);
                    }
                    float f6 = r.getHeight-impl(v);
                    int v1 = Z.Companion.getDifference-rtfAjoo();
                    androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)y0.getDrawContext();
                    long v2 = b0.getSize-NH-jbRc();
                    b0.getCanvas().save();
                    try {
                        ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).clipRect-N_I0leg(f5, -f6 / 2.0f, f4, f6 / 2.0f, v1);
                        y0.drawContent();
                    }
                    catch(Throwable throwable0) {
                        B.e.A(b0, v2);
                        throw throwable0;
                    }
                    B.e.A(b0, v2);
                    return;
                }
                ((androidx.compose.ui.node.Y)f0).drawContent();
            }
        });
    }
}

