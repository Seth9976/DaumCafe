package androidx.compose.foundation.text;

import R.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.input.d;
import androidx.compose.foundation.text.input.g;
import androidx.compose.foundation.text.input.i;
import androidx.compose.foundation.text.input.internal.TextFieldCoreModifier;
import androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.i0;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.n;
import androidx.compose.foundation.text.input.q;
import androidx.compose.foundation.text.input.r;
import androidx.compose.foundation.text.input.u;
import androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.R1;
import androidx.compose.ui.platform.T1;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.t;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.v;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import g0.k;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class BasicTextFieldKt {
    public static final BasicTextFieldKt.DefaultTextFieldDecorator.1 a;
    public static final long b;

    static {
        BasicTextFieldKt.a = BasicTextFieldKt.DefaultTextFieldDecorator.1.INSTANCE;
        BasicTextFieldKt.b = k.DpSize-YgX7TsA(40.0f, 40.0f);
    }

    public static final void BasicTextField(u u0, w w0, boolean z, boolean z1, d d0, k0 k00, D d1, g g0, r r0, p p0, o o0, P p1, i i0, n n0, ScrollState scrollState0, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        ScrollState scrollState1;
        n n1;
        i i1;
        P p3;
        o o3;
        p p2;
        r r1;
        g g1;
        D d3;
        k0 k01;
        d d2;
        boolean z3;
        boolean z2;
        w w1;
        int v14;
        ScrollState scrollState2;
        n n2;
        i i2;
        P p5;
        p p4;
        r r2;
        g g2;
        D d5;
        k0 k02;
        d d4;
        boolean z4;
        w w2;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v7;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x1BFB15B1);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(u0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        int v4 = 0x100;
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        int v5 = 0x400;
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x800 : 0x400);
        }
        int v6 = 0x2000;
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(d0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changed(d1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o2).changed(g0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o2).changed(r0) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
            v7 = v2 & 0x200;
        }
        else if((v & 0x30000000) == 0) {
            v7 = v2 & 0x200;
            v3 |= (((s)o2).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        else {
            v7 = v2 & 0x200;
        }
        if((v2 & 0x400) != 0) {
            v8 = v1 | 6;
            v9 = v2 & 0x400;
        }
        else if((v1 & 6) == 0) {
            v9 = v2 & 0x400;
            v8 = v1 | (((s)o2).changed(o0) ? 4 : 2);
        }
        else {
            v9 = v2 & 0x400;
            v8 = v1;
        }
        if((v2 & 0x800) == 0) {
            if((v1 & 0x30) == 0) {
                v10 = v2 & 0x800;
                v8 |= (((s)o2).changed(p1) ? 0x20 : 16);
            }
            else {
                v10 = v2 & 0x800;
            }
            v11 = v8;
        }
        else {
            v10 = v2 & 0x800;
            v11 = v8 | 0x30;
        }
        if((v2 & 0x1000) == 0) {
            v13 = v2 & 0x1000;
            if((v1 & 0x180) == 0) {
                v12 = v2 & 0x100;
                if(!((s)o2).changed(i0)) {
                    v4 = 0x80;
                }
                v11 |= v4;
            }
            else {
                v12 = v2 & 0x100;
            }
        }
        else {
            v11 |= 0x180;
            v12 = v2 & 0x100;
            v13 = v2 & 0x1000;
        }
        if((v2 & 0x2000) != 0) {
            v11 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            if(((v1 & 0x1000) == 0 ? ((s)o2).changed(n0) : ((s)o2).changedInstance(n0))) {
                v5 = 0x800;
            }
            v11 |= v5;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 0x4000) == 0 && ((s)o2).changed(scrollState0)) {
                v6 = 0x4000;
            }
            v11 |= v6;
        }
        if((306783379 & v3) != 306783378 || (v11 & 9363) != 9362 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v2 & 2) == 0 ? w0 : w.Companion;
                z4 = (v2 & 4) == 0 ? z : true;
                z3 = (v2 & 8) == 0 ? z1 : false;
                n n3 = null;
                d4 = (v2 & 16) == 0 ? d0 : null;
                k02 = (v2 & 0x20) == 0 ? k00 : k0.Companion.getDefault();
                d5 = (v2 & 0x40) == 0 ? d1 : D.Companion.getDefault();
                g2 = (v2 & 0x80) == 0 ? g0 : null;
                r r3 = v12 == 0 ? r0 : r.Companion.getDefault();
                P p6 = v10 == 0 ? p1 : c.INSTANCE.getCursorBrush();
                if((v2 & 0x2000) == 0) {
                    n3 = n0;
                }
                if((v2 & 0x4000) == 0) {
                    scrollState2 = scrollState0;
                }
                else {
                    v11 &= 0xFFFF1FFF;
                    scrollState2 = ScrollKt.rememberScrollState(0, ((s)o2), 0, 1);
                }
                v14 = v11;
                n2 = n3;
                i2 = v13 == 0 ? i0 : null;
                r2 = r3;
                p4 = v7 == 0 ? p0 : null;
                o3 = v9 == 0 ? o0 : null;
                p5 = p6;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x4000) != 0) {
                    v11 &= 0xFFFF1FFF;
                }
                w2 = w0;
                z4 = z;
                z3 = z1;
                d4 = d0;
                k02 = k00;
                d5 = d1;
                g2 = g0;
                r2 = r0;
                p4 = p0;
                p5 = p1;
                i2 = i0;
                n2 = n0;
                scrollState2 = scrollState0;
                v14 = v11;
                o3 = o0;
            }
            ((s)o2).endDefaults();
            BasicTextFieldKt.BasicTextField(u0, w2, z4, z3, d4, k02, d5, g2, r2, p4, o3, p5, null, i2, n2, scrollState2, false, ((s)o2), v3 & 0x7FFFFFFE, v14 & 14 | 0x180 | v14 & 0x70 | v14 << 3 & 0x1C00 | 0xE000 & v14 << 3 | v14 << 3 & 0x70000, 0x10000);
            z2 = z4;
            i1 = i2;
            n1 = n2;
            scrollState1 = scrollState2;
            p2 = p4;
            r1 = r2;
            d3 = d5;
            w1 = w2;
            k01 = k02;
            p3 = p5;
            g1 = g2;
            d2 = d4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            z3 = z1;
            d2 = d0;
            k01 = k00;
            d3 = d1;
            g1 = g0;
            r1 = r0;
            p2 = p0;
            o3 = o0;
            p3 = p1;
            i1 = i0;
            n1 = n0;
            scrollState1 = scrollState0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(u0, w1, z2, z3, d2, k01, d3, g1, r1, p2, o3, p3, i1, n1, scrollState1, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final n $decorator;
                final boolean $enabled;
                final d $inputTransformation;
                final o $interactionSource;
                final D $keyboardOptions;
                final r $lineLimits;
                final w $modifier;
                final g $onKeyboardAction;
                final p $onTextLayout;
                final i $outputTransformation;
                final boolean $readOnly;
                final ScrollState $scrollState;
                final u $state;
                final k0 $textStyle;

                {
                    this.$state = u0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$inputTransformation = d0;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d1;
                    this.$lineLimits = r0;
                    this.$onTextLayout = p0;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p1;
                    this.$decorator = n0;
                    this.$scrollState = scrollState0;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.BasicTextField(this.$state, this.$modifier, this.$enabled, this.$readOnly, this.$inputTransformation, this.$textStyle, this.$keyboardOptions, null, this.$lineLimits, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, null, this.$decorator, this.$scrollState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void BasicTextField(u u0, w w0, boolean z, boolean z1, d d0, k0 k00, D d1, g g0, r r0, p p0, o o0, P p1, androidx.compose.foundation.text.input.internal.p p2, i i0, n n0, ScrollState scrollState0, boolean z2, androidx.compose.runtime.o o1, int v, int v1, int v2) {
        w w1;
        boolean z5;
        ScrollState scrollState1;
        n n1;
        i i1;
        androidx.compose.foundation.text.input.internal.p p5;
        P p4;
        o o3;
        p p3;
        r r1;
        g g1;
        D d3;
        k0 k01;
        d d2;
        boolean z4;
        boolean z3;
        d d6;
        androidx.compose.foundation.text.input.internal.p p11;
        o o7;
        o o6;
        P p8;
        int v13;
        boolean z8;
        ScrollState scrollState2;
        n n2;
        i i2;
        androidx.compose.foundation.text.input.internal.p p7;
        o o4;
        p p6;
        r r2;
        g g2;
        D d5;
        k0 k02;
        d d4;
        boolean z7;
        boolean z6;
        w w2;
        ScrollState scrollState3;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v7;
        int v6;
        int v3;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x398702F5);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(u0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        int v4 = 0x400;
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x800 : 0x400);
        }
        int v5 = 0x2000;
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(d0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o2).changed(d1) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o2).changed(g0) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o2).changed(r0) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
            v6 = v2 & 0x200;
        }
        else if((v & 0x30000000) == 0) {
            v6 = v2 & 0x200;
            v3 |= (((s)o2).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        else {
            v6 = v2 & 0x200;
        }
        if((v2 & 0x400) != 0) {
            v7 = v1 | 6;
            v8 = v2 & 0x400;
        }
        else if((v1 & 6) == 0) {
            v8 = v2 & 0x400;
            v7 = (((s)o2).changed(o0) ? 4 : 2) | v1;
        }
        else {
            v8 = v2 & 0x400;
            v7 = v1;
        }
        if((v2 & 0x800) != 0) {
            v7 |= 0x30;
            v9 = v2 & 0x800;
            v10 = v2 & 0x100;
        }
        else if((v1 & 0x30) == 0) {
            v9 = v2 & 0x800;
            v10 = v2 & 0x100;
            v7 |= (((s)o2).changed(p1) ? 0x20 : 16);
        }
        else {
            v9 = v2 & 0x800;
            v10 = v2 & 0x100;
        }
        if((v2 & 0x1000) != 0) {
            v7 |= 0x180;
            v11 = v2 & 0x1000;
        }
        else if((v1 & 0x180) == 0) {
            v11 = v2 & 0x1000;
            v7 |= (((s)o2).changed(p2) ? 0x100 : 0x80);
        }
        else {
            v11 = v2 & 0x1000;
        }
        if((v2 & 0x2000) != 0) {
            v7 |= 0xC00;
            v12 = v2 & 0x2000;
        }
        else if((v1 & 0xC00) == 0) {
            v12 = v2 & 0x2000;
            if(((s)o2).changed(i0)) {
                v4 = 0x800;
            }
            v7 |= v4;
        }
        else {
            v12 = v2 & 0x2000;
        }
        if((v2 & 0x4000) != 0) {
            v7 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            if(((v1 & 0x8000) == 0 ? ((s)o2).changed(n0) : ((s)o2).changedInstance(n0))) {
                v5 = 0x4000;
            }
            v7 |= v5;
        }
        if((v1 & 0x30000) == 0) {
            v7 |= ((v2 & 0x8000) != 0 || !((s)o2).changed(scrollState0) ? 0x10000 : 0x20000);
        }
        if((v2 & 0x10000) != 0) {
            v7 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v7 |= (((s)o2).changed(z2) ? 0x100000 : 0x80000);
        }
        if((306783379 & v3) != 306783378 || (0x92493 & v7) != 0x92492 || !((s)o2).getSkipping()) {
            s s0 = (s)o2;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v2 & 2) == 0 ? w0 : w.Companion;
                z6 = (v2 & 4) == 0 ? z : true;
                z7 = (v2 & 8) == 0 ? z1 : false;
                d4 = (v2 & 16) == 0 ? d0 : null;
                k02 = (v2 & 0x20) == 0 ? k00 : k0.Companion.getDefault();
                d5 = (v2 & 0x40) == 0 ? d1 : D.Companion.getDefault();
                g2 = (v2 & 0x80) == 0 ? g0 : null;
                r2 = v10 == 0 ? r0 : r.Companion.getDefault();
                p p9 = v6 == 0 ? p0 : null;
                o o5 = v8 == 0 ? o0 : null;
                P p10 = v9 == 0 ? p1 : c.INSTANCE.getCursorBrush();
                p7 = v11 == 0 ? p2 : null;
                i i3 = v12 == 0 ? i0 : null;
                if((v2 & 0x8000) == 0) {
                    scrollState3 = scrollState0;
                }
                else {
                    scrollState3 = ScrollKt.rememberScrollState(0, s0, 0, 1);
                    v7 &= 0xFFF8FFFF;
                }
                if((v2 & 0x10000) == 0) {
                    z8 = z2;
                    v13 = v7;
                    scrollState2 = scrollState3;
                    i2 = i3;
                    p6 = p9;
                    o4 = o5;
                    p8 = p10;
                }
                else {
                    v13 = v7;
                    scrollState2 = scrollState3;
                    i2 = i3;
                    p6 = p9;
                    o4 = o5;
                    p8 = p10;
                    z8 = false;
                }
                n2 = (v2 & 0x4000) == 0 ? n0 : null;
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 0x8000) != 0) {
                    v7 &= 0xFFF8FFFF;
                }
                w2 = w0;
                z6 = z;
                z7 = z1;
                d4 = d0;
                k02 = k00;
                d5 = d1;
                g2 = g0;
                r2 = r0;
                p6 = p0;
                o4 = o0;
                p7 = p2;
                i2 = i0;
                n2 = n0;
                scrollState2 = scrollState0;
                z8 = z2;
                v13 = v7;
                p8 = p1;
            }
            s0.endDefaults();
            e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection0 = (LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
            R1 r10 = (R1)s0.consume(CompositionLocalsKt.getLocalWindowInfo());
            boolean z9 = A.areEqual(r2, q.INSTANCE);
            if(o4 == null) {
                s0.startReplaceGroup(96938805);
                Object object0 = s0.rememberedValue();
                o6 = null;
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    s0.updateRememberedValue(object0);
                }
                o7 = (o)object0;
                s0.endReplaceGroup();
            }
            else {
                o6 = o4;
                s0.startReplaceGroup(0xB5DD1FE2);
                s0.endReplaceGroup();
                o7 = o6;
            }
            Orientation orientation0 = z9 ? Orientation.Horizontal : Orientation.Vertical;
            boolean z10 = ((Boolean)FocusInteractionKt.collectIsFocusedAsState(o7, s0, 0).getValue()).booleanValue();
            boolean z11 = ((Boolean)HoverInteractionKt.collectIsHoveredAsState(o7, s0, 0).getValue()).booleanValue();
            boolean z12 = ((T1)r10).isWindowFocused();
            Object object1 = s0.rememberedValue();
            if((((v13 & 0x380) == 0x100 ? 1 : 0) | ((v3 & 14) == 4 ? 1 : 0) | ((v13 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                if(p7 == null) {
                    p11 = i0.INSTANCE;
                    if(!z9) {
                        p11 = null;
                    }
                }
                else {
                    p11 = p7;
                }
                object1 = new TransformedTextFieldState(u0, d4, p11, i2);
                s0.updateRememberedValue(object1);
            }
            boolean z13 = s0.changed(((TransformedTextFieldState)object1));
            Object object2 = s0.rememberedValue();
            if(z13 || object2 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object2 = new TextLayoutState();
                s0.updateRememberedValue(object2);
            }
            boolean z14 = s0.changed(((TransformedTextFieldState)object1));
            Object object3 = s0.rememberedValue();
            if(z14 || object3 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object3 = new TextFieldSelectionState(((TransformedTextFieldState)object1), ((TextLayoutState)object2), e0, z6, z7, z10 && z12, z8);
                s0.updateRememberedValue(object3);
            }
            a a0 = (a)s0.consume(CompositionLocalsKt.getLocalHapticFeedback());
            x0 x00 = (x0)s0.consume(CompositionLocalsKt.getLocalClipboardManager());
            s1 s10 = (s1)s0.consume(CompositionLocalsKt.getLocalTextToolbar());
            boolean z15 = s0.changed(((TransformedTextFieldState)object1));
            boolean z16 = s0.changedInstance(((TextFieldSelectionState)object3));
            boolean z17 = s0.changedInstance(a0);
            boolean z18 = s0.changedInstance(x00);
            boolean z19 = s0.changedInstance(s10);
            boolean z20 = s0.changed(e0);
            Object object4 = s0.rememberedValue();
            if((z15 | (v3 & 0xE000) == 0x4000 | z16 | z17 | z18 | z19 | z20 | ((v3 & 0x380) == 0x100 ? 1 : 0) | ((v3 & 0x1C00) == 0x800 ? 1 : 0) | ((0x380000 & v13) == 0x100000 ? 1 : 0)) != 0 || object4 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object4 = new U7.a(((TransformedTextFieldState)object1), d4, ((TextFieldSelectionState)object3), a0, x00, s10, e0, z6, z7, z8) {
                    final x0 $currentClipboardManager;
                    final a $currentHapticFeedback;
                    final s1 $currentTextToolbar;
                    final e $density;
                    final boolean $enabled;
                    final d $inputTransformation;
                    final boolean $isPassword;
                    final boolean $readOnly;
                    final TextFieldSelectionState $textFieldSelectionState;
                    final TransformedTextFieldState $transformedState;

                    {
                        this.$transformedState = transformedTextFieldState0;
                        this.$inputTransformation = d0;
                        this.$textFieldSelectionState = textFieldSelectionState0;
                        this.$currentHapticFeedback = a0;
                        this.$currentClipboardManager = x00;
                        this.$currentTextToolbar = s10;
                        this.$density = e0;
                        this.$enabled = z;
                        this.$readOnly = z1;
                        this.$isPassword = z2;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$transformedState.update(this.$inputTransformation);
                        this.$textFieldSelectionState.update(this.$currentHapticFeedback, this.$currentClipboardManager, this.$currentTextToolbar, this.$density, this.$enabled, this.$readOnly, this.$isPassword);
                    }
                };
                s0.updateRememberedValue(object4);
            }
            EffectsKt.SideEffect(((U7.a)object4), s0, 0);
            boolean z21 = s0.changedInstance(((TextFieldSelectionState)object3));
            Object object5 = s0.rememberedValue();
            if(z21 || object5 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object5 = new l(((TextFieldSelectionState)object3)) {
                    final TextFieldSelectionState $textFieldSelectionState;

                    {
                        this.$textFieldSelectionState = textFieldSelectionState0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        return new androidx.compose.foundation.text.d(this.$textFieldSelectionState);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object5);
            }
            EffectsKt.DisposableEffect(((TextFieldSelectionState)object3), ((l)object5), s0, 0);
            w w3 = androidx.compose.ui.input.pointer.u.pointerHoverIcon$default(Q.scrollable$default(FocusableKt.focusable(w2.then(new TextFieldDecoratorModifier(((TransformedTextFieldState)object1), ((TextLayoutState)object2), ((TextFieldSelectionState)object3), d4, z6, z7, d5, g2, z9, o7)), z6, o7), scrollState2, orientation0, z6 && ((TextFieldSelectionState)object3).getDirectDragGestureInitiator() == TextFieldSelectionState.InputType.None, M.INSTANCE.reverseDirection(layoutDirection0, orientation0, false), null, o7, 16, null), j0.getTextPointerIcon(), false, 2, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), true);
            int v14 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p12 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                d6 = d4;
                z.w(v14, s0, v14, p12);
            }
            else {
                d6 = d4;
                if(!A.areEqual(s0.rememberedValue(), v14)) {
                    z.w(v14, s0, v14, p12);
                }
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            ContextMenu_androidKt.ContextMenuArea(((TextFieldSelectionState)object3), z6, b.rememberComposableLambda(0xD7DF2601, true, new p(n2, r2, ((TextLayoutState)object2), k02, z10, z12, z11, ((TransformedTextFieldState)object1), ((TextFieldSelectionState)object3), p8, z6, z7, scrollState2, orientation0, z9, p6) {
                final P $cursorBrush;
                final n $decorator;
                final boolean $enabled;
                final boolean $isDragHovered;
                final boolean $isFocused;
                final boolean $isWindowFocused;
                final r $lineLimits;
                final p $onTextLayout;
                final Orientation $orientation;
                final boolean $readOnly;
                final ScrollState $scrollState;
                final boolean $singleLine;
                final TextFieldSelectionState $textFieldSelectionState;
                final TextLayoutState $textLayoutState;
                final k0 $textStyle;
                final TransformedTextFieldState $transformedState;

                {
                    this.$decorator = n0;
                    this.$lineLimits = r0;
                    this.$textLayoutState = textLayoutState0;
                    this.$textStyle = k00;
                    this.$isFocused = z;
                    this.$isWindowFocused = z1;
                    this.$isDragHovered = z2;
                    this.$transformedState = transformedTextFieldState0;
                    this.$textFieldSelectionState = textFieldSelectionState0;
                    this.$cursorBrush = p0;
                    this.$enabled = z3;
                    this.$readOnly = z4;
                    this.$scrollState = scrollState0;
                    this.$orientation = orientation0;
                    this.$singleLine = z5;
                    this.$onTextLayout = p1;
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
                    ((BasicTextFieldKt.DefaultTextFieldDecorator.1)(this.$decorator == null ? BasicTextFieldKt.access$getDefaultTextFieldDecorator$p() : this.$decorator)).Decoration(b.rememberComposableLambda(0x755F253E, true, new p(this.$textLayoutState, this.$textStyle, this.$isFocused, this.$isWindowFocused, this.$isDragHovered, this.$transformedState, this.$textFieldSelectionState, this.$cursorBrush, this.$enabled, this.$readOnly, this.$scrollState, this.$orientation, this.$singleLine, this.$onTextLayout) {
                        final P $cursorBrush;
                        final boolean $enabled;
                        final boolean $isDragHovered;
                        final boolean $isFocused;
                        final boolean $isWindowFocused;
                        final r $lineLimits;
                        final p $onTextLayout;
                        final Orientation $orientation;
                        final boolean $readOnly;
                        final ScrollState $scrollState;
                        final boolean $singleLine;
                        final TextFieldSelectionState $textFieldSelectionState;
                        final TextLayoutState $textLayoutState;
                        final k0 $textStyle;
                        final TransformedTextFieldState $transformedState;

                        {
                            this.$lineLimits = r0;
                            this.$textLayoutState = textLayoutState0;
                            this.$textStyle = k00;
                            this.$isFocused = z;
                            this.$isWindowFocused = z1;
                            this.$isDragHovered = z2;
                            this.$transformedState = transformedTextFieldState0;
                            this.$textFieldSelectionState = textFieldSelectionState0;
                            this.$cursorBrush = p0;
                            this.$enabled = z3;
                            this.$readOnly = z4;
                            this.$scrollState = scrollState0;
                            this.$orientation = orientation0;
                            this.$singleLine = z5;
                            this.$onTextLayout = p1;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.o o0, int v) {
                            boolean z5;
                            int v2;
                            int v1;
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            r r0 = this.$lineLimits;
                            if(r0 instanceof androidx.compose.foundation.text.input.p) {
                                v1 = ((androidx.compose.foundation.text.input.p)r0).getMinHeightInLines();
                                v2 = ((androidx.compose.foundation.text.input.p)this.$lineLimits).getMaxHeightInLines();
                            }
                            else {
                                v1 = 1;
                                v2 = 1;
                            }
                            t t0 = w.Companion;
                            w w0 = androidx.compose.ui.draw.f.clipToBounds(TextFieldSizeKt.textFieldMinSize(HeightInLinesModifierKt.heightInLines(SizeKt.heightIn-VpY3zN4$default(t0, this.$textLayoutState.getMinHeightForSingleLineField-D9Ej5fM(), 0.0f, 2, null), this.$textStyle, v1, v2), this.$textStyle)).then(new TextFieldCoreModifier(this.$isFocused && this.$isWindowFocused, this.$isDragHovered, this.$textLayoutState, this.$transformedState, this.$textFieldSelectionState, this.$cursorBrush, this.$enabled && !this.$readOnly, this.$scrollState, this.$orientation));
                            TextLayoutState textLayoutState0 = this.$textLayoutState;
                            TransformedTextFieldState transformedTextFieldState0 = this.$transformedState;
                            k0 k00 = this.$textStyle;
                            boolean z = this.$singleLine;
                            p p0 = this.$onTextLayout;
                            boolean z1 = this.$enabled;
                            boolean z2 = this.$isFocused;
                            boolean z3 = this.$isWindowFocused;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), true);
                            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
                            s s0 = (s)o0;
                            F f0 = s0.getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
                            boolean z4 = this.$readOnly;
                            f f1 = androidx.compose.ui.node.g.Companion;
                            TextFieldSelectionState textFieldSelectionState0 = this.$textFieldSelectionState;
                            U7.a a0 = f1.getConstructor();
                            if(s0.getApplier() == null) {
                                androidx.compose.runtime.k.invalidApplier();
                            }
                            s0.startReusableNode();
                            if(s0.getInserting()) {
                                s0.createNode(a0);
                            }
                            else {
                                s0.useNode();
                            }
                            p p1 = z.e(f1, s0, n00, s0, f0);
                            if(s0.getInserting()) {
                                z5 = z3;
                                z.w(v3, s0, v3, p1);
                            }
                            else {
                                z5 = z3;
                                if(!A.areEqual(s0.rememberedValue(), v3)) {
                                    z.w(v3, s0, v3, p1);
                                }
                            }
                            Updater.set-impl(s0, w1, f1.getSetModifier());
                            BoxKt.Box(androidx.compose.foundation.relocation.c.bringIntoViewRequester(t0, textLayoutState0.getBringIntoViewRequester()).then(new TextFieldTextLayoutModifier(textLayoutState0, transformedTextFieldState0, k00, z, p0)), s0, 0);
                            if(!z1 || !z2 || !z5 || !textFieldSelectionState0.isInTouchMode()) {
                                s0.startReplaceGroup(0xB103B9C0);
                            }
                            else {
                                s0.startReplaceGroup(0xB0FE01BA);
                                BasicTextFieldKt.TextFieldSelectionHandles(textFieldSelectionState0, s0, 0);
                                if(z4) {
                                    s0.startReplaceGroup(0xB1036480);
                                }
                                else {
                                    s0.startReplaceGroup(0xB100BD0B);
                                    BasicTextFieldKt.TextFieldCursorHandle(textFieldSelectionState0, s0, 0);
                                }
                                s0.endReplaceGroup();
                            }
                            s0.endReplaceGroup();
                            s0.endNode();
                        }
                    }, o0, 54), o0, 6);
                }
            }, s0, 54), s0, v3 >> 3 & 0x70 | 0x180);
            s0.endNode();
            p3 = p6;
            p4 = p8;
            o3 = o6;
            w1 = w2;
            z4 = z7;
            z3 = z6;
            p5 = p7;
            n1 = n2;
            g1 = g2;
            scrollState1 = scrollState2;
            z5 = z8;
            i1 = i2;
            k01 = k02;
            r1 = r2;
            d3 = d5;
            d2 = d6;
        }
        else {
            ((s)o2).skipToGroupEnd();
            z3 = z;
            z4 = z1;
            d2 = d0;
            k01 = k00;
            d3 = d1;
            g1 = g0;
            r1 = r0;
            p3 = p0;
            o3 = o0;
            p4 = p1;
            p5 = p2;
            i1 = i0;
            n1 = n0;
            scrollState1 = scrollState0;
            z5 = z2;
            w1 = w0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(u0, w1, z3, z4, d2, k01, d3, g1, r1, p3, o3, p4, p5, i1, n1, scrollState1, z5, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final androidx.compose.foundation.text.input.internal.p $codepointTransformation;
                final P $cursorBrush;
                final n $decorator;
                final boolean $enabled;
                final d $inputTransformation;
                final o $interactionSource;
                final boolean $isPassword;
                final D $keyboardOptions;
                final r $lineLimits;
                final w $modifier;
                final g $onKeyboardAction;
                final p $onTextLayout;
                final i $outputTransformation;
                final boolean $readOnly;
                final ScrollState $scrollState;
                final u $state;
                final k0 $textStyle;

                {
                    this.$state = u0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$inputTransformation = d0;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d1;
                    this.$lineLimits = r0;
                    this.$onTextLayout = p0;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p1;
                    this.$codepointTransformation = p2;
                    this.$decorator = n0;
                    this.$scrollState = scrollState0;
                    this.$isPassword = z2;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.BasicTextField(this.$state, this.$modifier, this.$enabled, this.$readOnly, this.$inputTransformation, this.$textStyle, this.$keyboardOptions, null, this.$lineLimits, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$codepointTransformation, null, this.$decorator, this.$scrollState, this.$isPassword, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void BasicTextField(androidx.compose.ui.text.input.Y y0, l l0, w w0, boolean z, boolean z1, k0 k00, D d0, B b0, boolean z2, int v, int v1, androidx.compose.ui.text.input.k0 k01, l l1, o o0, P p0, U7.q q0, androidx.compose.runtime.o o1, int v2, int v3, int v4) {
        U7.q q1;
        P p1;
        o o3;
        l l2;
        androidx.compose.ui.text.input.k0 k03;
        int v15;
        int v14;
        boolean z5;
        B b1;
        D d1;
        k0 k02;
        boolean z4;
        boolean z3;
        w w1;
        U7.q q2;
        P p2;
        o o4;
        l l3;
        androidx.compose.ui.text.input.k0 k05;
        int v18;
        int v17;
        boolean z8;
        B b2;
        D d2;
        k0 k04;
        boolean z7;
        boolean z6;
        w w2;
        P p3;
        boolean z12;
        boolean z11;
        B b4;
        int v19;
        int v13;
        int v12;
        int v11;
        int v9;
        int v5;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1804514146);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o2).changed(y0) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v5 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v5 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v7 = 0x2000;
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v5 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        int v8 = 0x10000;
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o2).changed(d0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v5 |= (((s)o2).changed(b0) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v5 |= (((s)o2).changed(z2) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v2) == 0) {
            v5 |= ((v4 & 0x200) != 0 || !((s)o2).changed(v) ? 0x10000000 : 0x20000000);
        }
        if((v4 & 0x400) == 0) {
            v9 = (v3 & 6) == 0 ? v3 | (((s)o2).changed(v1) ? 4 : 2) : v3;
        }
        else {
            v9 = v3 | 6;
        }
        if((v4 & 0x800) != 0) {
            v9 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v9 |= (((s)o2).changed(k01) ? 0x20 : 16);
        }
        int v10 = v9;
        if((v4 & 0x1000) != 0) {
            v10 |= 0x180;
            v11 = v4 & 0x1000;
        }
        else if((v3 & 0x180) == 0) {
            v11 = v4 & 0x1000;
            v10 |= (((s)o2).changedInstance(l1) ? 0x100 : 0x80);
        }
        else {
            v11 = v4 & 0x1000;
        }
        if((v4 & 0x2000) != 0) {
            v10 |= 0xC00;
            v12 = v4 & 0x2000;
        }
        else if((v3 & 0xC00) == 0) {
            v12 = v4 & 0x2000;
            if(((s)o2).changed(o0)) {
                v6 = 0x800;
            }
            v10 |= v6;
        }
        else {
            v12 = v4 & 0x2000;
        }
        if((v4 & 0x4000) != 0) {
            v10 |= 0x6000;
            v13 = v4 & 0x4000;
        }
        else if((v3 & 0x6000) == 0) {
            v13 = v4 & 0x4000;
            if(((s)o2).changed(p0)) {
                v7 = 0x4000;
            }
            v10 |= v7;
        }
        else {
            v13 = v4 & 0x4000;
        }
        if((0x8000 & v4) != 0) {
            v10 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            if(((s)o2).changedInstance(q0)) {
                v8 = 0x20000;
            }
            v10 |= v8;
        }
        if((306783379 & v5) != 306783378 || (74899 & v10) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            int v16 = 0;
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v4 & 4) == 0 ? w0 : w.Companion;
                boolean z9 = (v4 & 16) == 0 ? z1 : false;
                k0 k06 = (v4 & 0x20) == 0 ? k00 : k0.Companion.getDefault();
                D d3 = (v4 & 0x40) == 0 ? d0 : D.Companion.getDefault();
                B b3 = (v4 & 0x80) == 0 ? b0 : B.Companion.getDefault();
                boolean z10 = (v4 & 0x100) == 0 ? z2 : false;
                if((v4 & 0x200) == 0) {
                    v19 = v;
                }
                else {
                    v19 = z10 ? 1 : 0x7FFFFFFF;
                    v5 &= 0x8FFFFFFF;
                }
                androidx.compose.ui.text.input.k0 k07 = (v4 & 0x800) == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
                l l4 = v11 == 0 ? l1 : androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10.INSTANCE;
                if(v13 == 0) {
                    b4 = b3;
                    z11 = z9;
                    z12 = z10;
                    p3 = p0;
                }
                else {
                    b4 = b3;
                    z11 = z9;
                    z12 = z10;
                    p3 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
                }
                if((0x8000 & v4) == 0) {
                    z7 = z11;
                    b2 = b4;
                    q2 = q0;
                    p2 = p3;
                }
                else {
                    z7 = z11;
                    b2 = b4;
                    p2 = p3;
                    q2 = h.INSTANCE.getLambda-2$foundation_release();
                }
                v18 = (v4 & 0x400) == 0 ? v1 : 1;
                d2 = d3;
                k04 = k06;
                k05 = k07;
                z6 = (v4 & 8) == 0 ? z : true;
                v17 = v19;
                l3 = l4;
                o4 = v12 == 0 ? o0 : null;
                z8 = z12;
                w2 = w3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v4 & 0x200) != 0) {
                    v5 &= 0x8FFFFFFF;
                }
                w2 = w0;
                z6 = z;
                z7 = z1;
                k04 = k00;
                d2 = d0;
                b2 = b0;
                z8 = z2;
                v17 = v;
                v18 = v1;
                k05 = k01;
                l3 = l1;
                o4 = o0;
                p2 = p0;
                q2 = q0;
            }
            ((s)o2).endDefaults();
            v v20 = d2.toImeOptions$foundation_release(z8);
            if((v5 & 0x70) == 0x20) {
                v16 = 1;
            }
            Object object0 = ((s)o2).rememberedValue();
            if((((v5 & 14) == 4 ? 1 : 0) | v16) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new l(y0, l0) {
                    final l $onValueChange;
                    final androidx.compose.ui.text.input.Y $value;

                    {
                        this.$value = y0;
                        this.$onValueChange = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.text.input.Y)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.text.input.Y y0) {
                        if(!A.areEqual(this.$value, y0)) {
                            this.$onValueChange.invoke(y0);
                        }
                    }
                };
                ((s)o2).updateRememberedValue(object0);
            }
            CoreTextFieldKt.CoreTextField(y0, ((l)object0), w2, k04, k05, l3, o4, p2, !z8, (z8 ? 1 : v17), (z8 ? 1 : v18), v20, b2, z6, z7, q2, ((s)o2), v5 & 910 | v5 >> 6 & 0x1C00 | 0xE000 & v10 << 9 | 0x70000 & v10 << 9 | 0x380000 & v10 << 9 | v10 << 9 & 0x1C00000, v5 & 0xE000 | (v5 >> 15 & 0x380 | v5 & 0x1C00) | 0x70000 & v10, 0);
            w1 = w2;
            z3 = z6;
            z4 = z7;
            k02 = k04;
            b1 = b2;
            v14 = v17;
            z5 = z8;
            d1 = d2;
            v15 = v18;
            k03 = k05;
            l2 = l3;
            o3 = o4;
            p1 = p2;
            q1 = q2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z;
            z4 = z1;
            k02 = k00;
            d1 = d0;
            b1 = b0;
            z5 = z2;
            v14 = v;
            v15 = v1;
            k03 = k01;
            l2 = l1;
            o3 = o0;
            p1 = p0;
            q1 = q0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, l0, w1, z3, z4, k02, d1, b1, z5, v14, v15, k03, l2, o3, p1, q1, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final U7.q $decorationBox;
                final boolean $enabled;
                final o $interactionSource;
                final B $keyboardActions;
                final D $keyboardOptions;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final l $onValueChange;
                final boolean $readOnly;
                final boolean $singleLine;
                final k0 $textStyle;
                final androidx.compose.ui.text.input.Y $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z2;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$visualTransformation = k01;
                    this.$onTextLayout = l1;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p0;
                    this.$decorationBox = q0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$decorationBox, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10 extends Lambda implements l {
            public static final androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10 INSTANCE;

            static {
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10.INSTANCE = new androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10();
            }

            public androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.text.a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.text.a0 a00) {
            }
        }

    }

    @kotlin.f
    public static final void BasicTextField(androidx.compose.ui.text.input.Y y0, l l0, w w0, boolean z, boolean z1, k0 k00, D d0, B b0, boolean z2, int v, androidx.compose.ui.text.input.k0 k01, l l1, o o0, P p0, U7.q q0, androidx.compose.runtime.o o1, int v1, int v2, int v3) {
        U7.q q1;
        P p1;
        o o3;
        l l2;
        androidx.compose.ui.text.input.k0 k03;
        int v12;
        boolean z5;
        B b1;
        D d1;
        k0 k02;
        boolean z4;
        boolean z3;
        w w1;
        B b3;
        o o5;
        o o4;
        int v11;
        int v10;
        int v9;
        int v7;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-560482651);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o2).changed(y0) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v5 = 0x400;
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v6 = 0x2000;
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v4 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((s)o2).changed(d0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o2).changed(b0) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o2).changed(z2) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((s)o2).changed(v) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v7 = (v2 & 6) == 0 ? v2 | (((s)o2).changed(k01) ? 4 : 2) : v2;
        }
        else {
            v7 = v2 | 6;
        }
        if((v3 & 0x800) != 0) {
            v7 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v7 |= (((s)o2).changedInstance(l1) ? 0x20 : 16);
        }
        int v8 = v7;
        if((v3 & 0x1000) == 0) {
            v10 = v3 & 0x1000;
            if((v2 & 0x180) == 0) {
                v9 = v3 & 0x800;
                v8 |= (((s)o2).changed(o0) ? 0x100 : 0x80);
            }
            else {
                v9 = v3 & 0x800;
            }
        }
        else {
            v8 |= 0x180;
            v9 = v3 & 0x800;
            v10 = v3 & 0x1000;
        }
        if((v3 & 0x2000) != 0) {
            v8 |= 0xC00;
            v11 = v3 & 0x2000;
        }
        else if((v2 & 0xC00) == 0) {
            v11 = v3 & 0x2000;
            if(((s)o2).changed(p0)) {
                v5 = 0x800;
            }
            v8 |= v5;
        }
        else {
            v11 = v3 & 0x2000;
        }
        if((v3 & 0x4000) != 0) {
            v8 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            if(((s)o2).changedInstance(q0)) {
                v6 = 0x4000;
            }
            v8 |= v6;
        }
        if((306783379 & v4) != 306783378 || (v8 & 9363) != 9362 || !((s)o2).getSkipping()) {
            w w2 = (v3 & 4) == 0 ? w0 : w.Companion;
            boolean z6 = (v3 & 8) == 0 ? z : true;
            boolean z7 = (v3 & 16) == 0 ? z1 : false;
            k0 k04 = (v3 & 0x20) == 0 ? k00 : k0.Companion.getDefault();
            D d2 = (v3 & 0x40) == 0 ? d0 : D.Companion.getDefault();
            B b2 = (v3 & 0x80) == 0 ? b0 : B.Companion.getDefault();
            boolean z8 = (v3 & 0x100) == 0 ? z2 : false;
            int v13 = (v3 & 0x200) == 0 ? v : 0x7FFFFFFF;
            androidx.compose.ui.text.input.k0 k05 = (v3 & 0x400) == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
            l l3 = v9 == 0 ? l1 : androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16.INSTANCE;
            if(v10 == 0) {
                o4 = o0;
            }
            else {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o4 = (o)object0;
            }
            if(v11 == 0) {
                o5 = o4;
                b3 = b2;
                p1 = p0;
            }
            else {
                o5 = o4;
                b3 = b2;
                p1 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
            }
            U7.q q2 = (v3 & 0x4000) == 0 ? q0 : h.INSTANCE.getLambda-4$foundation_release();
            BasicTextFieldKt.BasicTextField(y0, l0, w2, z6, z7, k04, d2, b3, z8, v13, 1, k05, l3, o5, p1, q2, o2, v4 & 0x7FFFFFFE, v8 << 3 & 0x70 | 6 | v8 << 3 & 0x380 | v8 << 3 & 0x1C00 | 0xE000 & v8 << 3 | v8 << 3 & 0x70000, 0);
            q1 = q2;
            z5 = z8;
            v12 = v13;
            w1 = w2;
            k02 = k04;
            b1 = b3;
            z4 = z7;
            z3 = z6;
            l2 = l3;
            o3 = o5;
            k03 = k05;
            d1 = d2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z;
            z4 = z1;
            k02 = k00;
            d1 = d0;
            b1 = b0;
            z5 = z2;
            v12 = v;
            k03 = k01;
            l2 = l1;
            o3 = o0;
            p1 = p0;
            q1 = q0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y0, l0, w1, z3, z4, k02, d1, b1, z5, v12, k03, l2, o3, p1, q1, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final U7.q $decorationBox;
                final boolean $enabled;
                final o $interactionSource;
                final B $keyboardActions;
                final D $keyboardOptions;
                final int $maxLines;
                final w $modifier;
                final l $onTextLayout;
                final l $onValueChange;
                final boolean $readOnly;
                final boolean $singleLine;
                final k0 $textStyle;
                final androidx.compose.ui.text.input.Y $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = y0;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z2;
                    this.$maxLines = v;
                    this.$visualTransformation = k01;
                    this.$onTextLayout = l1;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p0;
                    this.$decorationBox = q0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$decorationBox, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16 extends Lambda implements l {
            public static final androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16 INSTANCE;

            static {
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16.INSTANCE = new androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16();
            }

            public androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.16() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.text.a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.text.a0 a00) {
            }
        }

    }

    public static final void BasicTextField(String s, l l0, w w0, boolean z, boolean z1, k0 k00, D d0, B b0, boolean z2, int v, int v1, androidx.compose.ui.text.input.k0 k01, l l1, o o0, P p0, U7.q q0, androidx.compose.runtime.o o1, int v2, int v3, int v4) {
        U7.q q1;
        P p1;
        o o3;
        l l2;
        androidx.compose.ui.text.input.k0 k03;
        int v16;
        int v15;
        boolean z5;
        B b1;
        D d1;
        k0 k02;
        boolean z4;
        boolean z3;
        w w1;
        boolean z13;
        U7.q q2;
        int v19;
        o o4;
        l l3;
        androidx.compose.ui.text.input.k0 k05;
        int v18;
        int v17;
        boolean z9;
        B b2;
        D d2;
        k0 k04;
        boolean z8;
        boolean z7;
        boolean z11;
        int v20;
        B b4;
        int v14;
        int v13;
        int v12;
        int v11;
        int v9;
        int v5;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x3857730F);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o2).changed(s) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v5 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v5 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v7 = 0x2000;
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v5 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        int v8 = 0x20000;
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o2).changed(d0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v5 |= (((s)o2).changed(b0) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v5 |= (((s)o2).changed(z2) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v2) == 0) {
            v5 |= ((v4 & 0x200) != 0 || !((s)o2).changed(v) ? 0x10000000 : 0x20000000);
        }
        if((v4 & 0x400) == 0) {
            v9 = (v3 & 6) == 0 ? v3 | (((s)o2).changed(v1) ? 4 : 2) : v3;
        }
        else {
            v9 = v3 | 6;
        }
        if((v4 & 0x800) != 0) {
            v9 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v9 |= (((s)o2).changed(k01) ? 0x20 : 16);
        }
        int v10 = v9;
        if((v4 & 0x1000) == 0) {
            v11 = v4 & 0x1000;
            if((v3 & 0x180) == 0) {
                v12 = v4 & 0x800;
                v10 |= (((s)o2).changedInstance(l1) ? 0x100 : 0x80);
            }
            else {
                v12 = v4 & 0x800;
            }
        }
        else {
            v10 |= 0x180;
            v11 = v4 & 0x1000;
            v12 = v4 & 0x800;
        }
        if((v4 & 0x2000) != 0) {
            v10 |= 0xC00;
            v13 = v4 & 0x2000;
        }
        else if((v3 & 0xC00) == 0) {
            v13 = v4 & 0x2000;
            if(((s)o2).changed(o0)) {
                v6 = 0x800;
            }
            v10 |= v6;
        }
        else {
            v13 = v4 & 0x2000;
        }
        if((v4 & 0x4000) != 0) {
            v10 |= 0x6000;
            v14 = v4 & 0x4000;
        }
        else if((v3 & 0x6000) == 0) {
            v14 = v4 & 0x4000;
            if(((s)o2).changed(p0)) {
                v7 = 0x4000;
            }
            v10 |= v7;
        }
        else {
            v14 = v4 & 0x4000;
        }
        if((0x8000 & v4) != 0) {
            v10 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            if(!((s)o2).changedInstance(q0)) {
                v8 = 0x10000;
            }
            v10 |= v8;
        }
        if((306783379 & v5) != 306783378 || (74899 & v10) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            boolean z6 = true;
            if((v2 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v4 & 4) == 0 ? w0 : w.Companion;
                z7 = (v4 & 8) == 0 ? z : true;
                z8 = (v4 & 16) == 0 ? z1 : false;
                k04 = (v4 & 0x20) == 0 ? k00 : k0.Companion.getDefault();
                d2 = (v4 & 0x40) == 0 ? d0 : D.Companion.getDefault();
                B b3 = (v4 & 0x80) == 0 ? b0 : B.Companion.getDefault();
                boolean z10 = (v4 & 0x100) == 0 ? z2 : false;
                if((v4 & 0x200) == 0) {
                    v17 = v;
                }
                else {
                    v17 = z10 ? 1 : 0x7FFFFFFF;
                    v5 &= 0x8FFFFFFF;
                }
                v18 = (v4 & 0x400) == 0 ? v1 : 1;
                k05 = v12 == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
                l3 = v11 == 0 ? l1 : androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6.INSTANCE;
                o4 = v13 == 0 ? o0 : null;
                if(v14 == 0) {
                    b4 = b3;
                    v20 = v5;
                    z11 = z10;
                    p1 = p0;
                }
                else {
                    b4 = b3;
                    v20 = v5;
                    z11 = z10;
                    p1 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
                }
                if((0x8000 & v4) == 0) {
                    b2 = b4;
                    v19 = v20;
                    z9 = z11;
                    q2 = q0;
                }
                else {
                    v19 = v20;
                    z9 = z11;
                    q2 = h.INSTANCE.getLambda-1$foundation_release();
                    b2 = b4;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v4 & 0x200) != 0) {
                    v5 &= 0x8FFFFFFF;
                }
                w1 = w0;
                z7 = z;
                z8 = z1;
                k04 = k00;
                d2 = d0;
                b2 = b0;
                z9 = z2;
                v17 = v;
                v18 = v1;
                k05 = k01;
                l3 = l1;
                o4 = o0;
                p1 = p0;
                v19 = v5;
                q2 = q0;
            }
            ((s)o2).endDefaults();
            Object object0 = ((s)o2).rememberedValue();
            androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(new androidx.compose.ui.text.input.Y(s, 0L, null, 6, null), null, 2, null);
                ((s)o2).updateRememberedValue(object0);
            }
            androidx.compose.ui.text.input.Y y0 = androidx.compose.ui.text.input.Y.copy-3r_uNRQ$default(((androidx.compose.ui.text.input.Y)((D0)object0).getValue()), s, 0L, null, 6, null);
            boolean z12 = ((s)o2).changed(y0);
            Object object1 = ((s)o2).rememberedValue();
            if(z12 || object1 == n0.getEmpty()) {
                object1 = new U7.a(y0, ((D0)object0)) {
                    final androidx.compose.ui.text.input.Y $textFieldValue;
                    final D0 $textFieldValueState$delegate;

                    {
                        this.$textFieldValue = y0;
                        this.$textFieldValueState$delegate = d00;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        if(!h0.equals-impl0(this.$textFieldValue.getSelection-d9O1mEE(), BasicTextFieldKt.access$BasicTextField$lambda$21(this.$textFieldValueState$delegate).getSelection-d9O1mEE()) || !A.areEqual(this.$textFieldValue.getComposition-MzsxiRA(), BasicTextFieldKt.access$BasicTextField$lambda$21(this.$textFieldValueState$delegate).getComposition-MzsxiRA())) {
                            BasicTextFieldKt.access$BasicTextField$lambda$22(this.$textFieldValueState$delegate, this.$textFieldValue);
                        }
                    }
                };
                ((s)o2).updateRememberedValue(object1);
            }
            EffectsKt.SideEffect(((U7.a)object1), ((s)o2), 0);
            Object object2 = ((s)o2).rememberedValue();
            if((v19 & 14) != 4 && object2 != n0.getEmpty()) {
                z13 = z8;
            }
            else {
                z13 = z8;
                object2 = S1.mutableStateOf$default(s, null, 2, null);
                ((s)o2).updateRememberedValue(object2);
            }
            v v21 = d2.toImeOptions$foundation_release(z9);
            boolean z14 = ((s)o2).changed(((D0)object2));
            z5 = z9;
            if((v19 & 0x70) != 0x20) {
                z6 = false;
            }
            Object object3 = ((s)o2).rememberedValue();
            if((z14 | z6) != 0 || object3 == n0.getEmpty()) {
                object3 = new l(l0, ((D0)object0), ((D0)object2)) {
                    final D0 $lastTextValue$delegate;
                    final l $onValueChange;
                    final D0 $textFieldValueState$delegate;

                    {
                        this.$onValueChange = l0;
                        this.$textFieldValueState$delegate = d00;
                        this.$lastTextValue$delegate = d01;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.text.input.Y)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.text.input.Y y0) {
                        BasicTextFieldKt.access$BasicTextField$lambda$22(this.$textFieldValueState$delegate, y0);
                        boolean z = A.areEqual(BasicTextFieldKt.access$BasicTextField$lambda$25(this.$lastTextValue$delegate), y0.getText());
                        String s = y0.getText();
                        BasicTextFieldKt.access$BasicTextField$lambda$26(this.$lastTextValue$delegate, s);
                        if(!z) {
                            String s1 = y0.getText();
                            this.$onValueChange.invoke(s1);
                        }
                    }
                };
                ((s)o2).updateRememberedValue(object3);
            }
            CoreTextFieldKt.CoreTextField(y0, ((l)object3), w1, k04, k05, l3, o4, p1, !z9, (z9 ? 1 : v17), (z9 ? 1 : v18), v21, b2, z7, z13, q2, ((s)o2), v19 & 0x380 | v19 >> 6 & 0x1C00 | 0xE000 & v10 << 9 | 0x70000 & v10 << 9 | 0x380000 & v10 << 9 | v10 << 9 & 0x1C00000, v19 >> 15 & 0x380 | v19 & 0x1C00 | v19 & 0xE000 | v10 & 0x70000, 0);
            q1 = q2;
            z4 = z13;
            v16 = v18;
            v15 = v17;
            d1 = d2;
            k02 = k04;
            z3 = z7;
            o3 = o4;
            k03 = k05;
            l2 = l3;
            b1 = b2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z;
            z4 = z1;
            k02 = k00;
            d1 = d0;
            b1 = b0;
            z5 = z2;
            v15 = v;
            v16 = v1;
            k03 = k01;
            l2 = l1;
            o3 = o0;
            p1 = p0;
            q1 = q0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, l0, w1, z3, z4, k02, d1, b1, z5, v15, v16, k03, l2, o3, p1, q1, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final U7.q $decorationBox;
                final boolean $enabled;
                final o $interactionSource;
                final B $keyboardActions;
                final D $keyboardOptions;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final l $onValueChange;
                final boolean $readOnly;
                final boolean $singleLine;
                final k0 $textStyle;
                final String $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = s;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z2;
                    this.$maxLines = v;
                    this.$minLines = v1;
                    this.$visualTransformation = k01;
                    this.$onTextLayout = l1;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p0;
                    this.$decorationBox = q0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$minLines, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$decorationBox, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6 extends Lambda implements l {
            public static final androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6 INSTANCE;

            static {
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6.INSTANCE = new androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6();
            }

            public androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.6() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.text.a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.text.a0 a00) {
            }
        }

    }

    @kotlin.f
    public static final void BasicTextField(String s, l l0, w w0, boolean z, boolean z1, k0 k00, D d0, B b0, boolean z2, int v, androidx.compose.ui.text.input.k0 k01, l l1, o o0, P p0, U7.q q0, androidx.compose.runtime.o o1, int v1, int v2, int v3) {
        U7.q q1;
        P p1;
        o o3;
        l l2;
        androidx.compose.ui.text.input.k0 k03;
        int v12;
        boolean z5;
        B b1;
        D d1;
        k0 k02;
        boolean z4;
        boolean z3;
        w w1;
        B b3;
        o o5;
        o o4;
        int v11;
        int v10;
        int v9;
        int v7;
        int v4;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-454732590);
        if((v3 & 1) == 0) {
            v4 = (v1 & 6) == 0 ? (((s)o2).changed(s) ? 4 : 2) | v1 : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v4 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v4 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        int v5 = 0x400;
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v4 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        int v6 = 0x2000;
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v4 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v4 |= (((s)o2).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v4 |= (((s)o2).changed(d0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v4 |= (((s)o2).changed(b0) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v4 |= (((s)o2).changed(z2) ? 0x4000000 : 0x2000000);
        }
        if((v3 & 0x200) != 0) {
            v4 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v4 |= (((s)o2).changed(v) ? 0x20000000 : 0x10000000);
        }
        if((v3 & 0x400) == 0) {
            v7 = (v2 & 6) == 0 ? v2 | (((s)o2).changed(k01) ? 4 : 2) : v2;
        }
        else {
            v7 = v2 | 6;
        }
        if((v3 & 0x800) != 0) {
            v7 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v7 |= (((s)o2).changedInstance(l1) ? 0x20 : 16);
        }
        int v8 = v7;
        if((v3 & 0x1000) == 0) {
            v10 = v3 & 0x1000;
            if((v2 & 0x180) == 0) {
                v9 = v3 & 0x800;
                v8 |= (((s)o2).changed(o0) ? 0x100 : 0x80);
            }
            else {
                v9 = v3 & 0x800;
            }
        }
        else {
            v8 |= 0x180;
            v9 = v3 & 0x800;
            v10 = v3 & 0x1000;
        }
        if((v3 & 0x2000) != 0) {
            v8 |= 0xC00;
            v11 = v3 & 0x2000;
        }
        else if((v2 & 0xC00) == 0) {
            v11 = v3 & 0x2000;
            if(((s)o2).changed(p0)) {
                v5 = 0x800;
            }
            v8 |= v5;
        }
        else {
            v11 = v3 & 0x2000;
        }
        if((v3 & 0x4000) != 0) {
            v8 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            if(((s)o2).changedInstance(q0)) {
                v6 = 0x4000;
            }
            v8 |= v6;
        }
        if((306783379 & v4) != 306783378 || (v8 & 9363) != 9362 || !((s)o2).getSkipping()) {
            w w2 = (v3 & 4) == 0 ? w0 : w.Companion;
            boolean z6 = (v3 & 8) == 0 ? z : true;
            boolean z7 = (v3 & 16) == 0 ? z1 : false;
            k0 k04 = (v3 & 0x20) == 0 ? k00 : k0.Companion.getDefault();
            D d2 = (v3 & 0x40) == 0 ? d0 : D.Companion.getDefault();
            B b2 = (v3 & 0x80) == 0 ? b0 : B.Companion.getDefault();
            boolean z8 = (v3 & 0x100) == 0 ? z2 : false;
            int v13 = (v3 & 0x200) == 0 ? v : 0x7FFFFFFF;
            androidx.compose.ui.text.input.k0 k05 = (v3 & 0x400) == 0 ? k01 : androidx.compose.ui.text.input.k0.Companion.getNone();
            l l3 = v9 == 0 ? l1 : androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13.INSTANCE;
            if(v10 == 0) {
                o4 = o0;
            }
            else {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o4 = (o)object0;
            }
            if(v11 == 0) {
                o5 = o4;
                b3 = b2;
                p1 = p0;
            }
            else {
                o5 = o4;
                b3 = b2;
                p1 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
            }
            U7.q q2 = (v3 & 0x4000) == 0 ? q0 : h.INSTANCE.getLambda-3$foundation_release();
            BasicTextFieldKt.BasicTextField(s, l0, w2, z6, z7, k04, d2, b3, z8, v13, 1, k05, l3, o5, p1, q2, o2, v4 & 0x7FFFFFFE, v8 << 3 & 0x70 | 6 | v8 << 3 & 0x380 | v8 << 3 & 0x1C00 | 0xE000 & v8 << 3 | v8 << 3 & 0x70000, 0);
            q1 = q2;
            z5 = z8;
            v12 = v13;
            w1 = w2;
            k02 = k04;
            b1 = b3;
            z4 = z7;
            z3 = z6;
            l2 = l3;
            o3 = o5;
            k03 = k05;
            d1 = d2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z;
            z4 = z1;
            k02 = k00;
            d1 = d0;
            b1 = b0;
            z5 = z2;
            v12 = v;
            k03 = k01;
            l2 = l1;
            o3 = o0;
            p1 = p0;
            q1 = q0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, l0, w1, z3, z4, k02, d1, b1, z5, v12, k03, l2, o3, p1, q1, v1, v2, v3) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $cursorBrush;
                final U7.q $decorationBox;
                final boolean $enabled;
                final o $interactionSource;
                final B $keyboardActions;
                final D $keyboardOptions;
                final int $maxLines;
                final w $modifier;
                final l $onTextLayout;
                final l $onValueChange;
                final boolean $readOnly;
                final boolean $singleLine;
                final k0 $textStyle;
                final String $value;
                final androidx.compose.ui.text.input.k0 $visualTransformation;

                {
                    this.$value = s;
                    this.$onValueChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$readOnly = z1;
                    this.$textStyle = k00;
                    this.$keyboardOptions = d0;
                    this.$keyboardActions = b0;
                    this.$singleLine = z2;
                    this.$maxLines = v;
                    this.$visualTransformation = k01;
                    this.$onTextLayout = l1;
                    this.$interactionSource = o0;
                    this.$cursorBrush = p0;
                    this.$decorationBox = q0;
                    this.$$changed = v1;
                    this.$$changed1 = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.BasicTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$visualTransformation, this.$onTextLayout, this.$interactionSource, this.$cursorBrush, this.$decorationBox, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13 extends Lambda implements l {
            public static final androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13 INSTANCE;

            static {
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13.INSTANCE = new androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13();
            }

            public androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.13() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.text.a0)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.text.a0 a00) {
            }
        }

    }

    public static final void TextFieldCursorHandle(TextFieldSelectionState textFieldSelectionState0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x76B52065);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(textFieldSelectionState0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changed(textFieldSelectionState0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = N1.derivedStateOf(new U7.a(textFieldSelectionState0) {
                    final TextFieldSelectionState $selectionState;

                    {
                        this.$selectionState = textFieldSelectionState0;
                        super(0);
                    }

                    public final androidx.compose.foundation.text.input.internal.selection.e invoke() {
                        return this.$selectionState.getCursorHandleState$foundation_release(false);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                ((s)o1).updateRememberedValue(object0);
            }
            if(((androidx.compose.foundation.text.input.internal.selection.e)((a2)object0).getValue()).getVisible()) {
                ((s)o1).startReplaceGroup(0xED197E04);
                boolean z1 = ((s)o1).changedInstance(textFieldSelectionState0);
                Object object1 = ((s)o1).rememberedValue();
                if(z1 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object1 = new androidx.compose.foundation.text.e(textFieldSelectionState0);
                    ((s)o1).updateRememberedValue(object1);
                }
                t t0 = w.Companion;
                boolean z2 = ((s)o1).changedInstance(textFieldSelectionState0);
                Object object2 = ((s)o1).rememberedValue();
                if(z2 || object2 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object2 = new p(textFieldSelectionState0, null) {
                        final TextFieldSelectionState $selectionState;
                        private Object L$0;
                        int label;

                        {
                            this.$selectionState = textFieldSelectionState0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new androidx.compose.foundation.text.BasicTextFieldKt.TextFieldCursorHandle.2.1(this.$selectionState, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(H h0, kotlin.coroutines.d d0) {
                            return ((androidx.compose.foundation.text.BasicTextFieldKt.TextFieldCursorHandle.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    this.label = 1;
                                    return this.$selectionState.cursorHandleGestures(((H)this.L$0), this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    ((s)o1).updateRememberedValue(object2);
                }
                AndroidCursorHandle_androidKt.CursorHandle-USBMPiE(((androidx.compose.foundation.text.selection.k)object1), androidx.compose.ui.input.pointer.Q.pointerInput(t0, textFieldSelectionState0, ((p)object2)), BasicTextFieldKt.b, ((s)o1), 0x180, 0);
            }
            else {
                ((s)o1).startReplaceGroup(0xED1FF93E);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textFieldSelectionState0, v) {
                final int $$changed;
                final TextFieldSelectionState $selectionState;

                {
                    this.$selectionState = textFieldSelectionState0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.TextFieldCursorHandle(this.$selectionState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void TextFieldSelectionHandles(TextFieldSelectionState textFieldSelectionState0, androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x78B77004);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(textFieldSelectionState0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.derivedStateOf(new U7.a(textFieldSelectionState0) {
                    final TextFieldSelectionState $selectionState;

                    {
                        this.$selectionState = textFieldSelectionState0;
                        super(0);
                    }

                    public final androidx.compose.foundation.text.input.internal.selection.e invoke() {
                        return this.$selectionState.getSelectionHandleState$foundation_release(true, false);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s0.updateRememberedValue(object0);
            }
            if(((androidx.compose.foundation.text.input.internal.selection.e)((a2)object0).getValue()).getVisible()) {
                s0.startReplaceGroup(0xAF4BFE85);
                boolean z = s0.changedInstance(textFieldSelectionState0);
                Object object1 = s0.rememberedValue();
                if(z || object1 == n0.getEmpty()) {
                    object1 = new androidx.compose.foundation.text.f(textFieldSelectionState0);
                    s0.updateRememberedValue(object1);
                }
                ResolvedTextDirection resolvedTextDirection0 = ((androidx.compose.foundation.text.input.internal.selection.e)((a2)object0).getValue()).getDirection();
                boolean z1 = ((androidx.compose.foundation.text.input.internal.selection.e)((a2)object0).getValue()).getHandlesCrossed();
                t t0 = w.Companion;
                boolean z2 = s0.changedInstance(textFieldSelectionState0);
                Object object2 = s0.rememberedValue();
                if(z2 || object2 == n0.getEmpty()) {
                    object2 = new p(textFieldSelectionState0, null) {
                        final TextFieldSelectionState $selectionState;
                        private Object L$0;
                        int label;

                        {
                            this.$selectionState = textFieldSelectionState0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new androidx.compose.foundation.text.BasicTextFieldKt.TextFieldSelectionHandles.2.1(this.$selectionState, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(H h0, kotlin.coroutines.d d0) {
                            return ((androidx.compose.foundation.text.BasicTextFieldKt.TextFieldSelectionHandles.2.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    this.label = 1;
                                    return this.$selectionState.selectionHandleGestures(((H)this.L$0), true, this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    s0.updateRememberedValue(object2);
                }
                w w0 = androidx.compose.ui.input.pointer.Q.pointerInput(t0, textFieldSelectionState0, ((p)object2));
                AndroidSelectionHandles_androidKt.SelectionHandle-pzduO1o(((androidx.compose.foundation.text.selection.k)object1), true, resolvedTextDirection0, z1, BasicTextFieldKt.b, w0, s0, 0x6030, 0);
            }
            else {
                s0.startReplaceGroup(0xAF54CADD);
            }
            s0.endReplaceGroup();
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = N1.derivedStateOf(new U7.a(textFieldSelectionState0) {
                    final TextFieldSelectionState $selectionState;

                    {
                        this.$selectionState = textFieldSelectionState0;
                        super(0);
                    }

                    public final androidx.compose.foundation.text.input.internal.selection.e invoke() {
                        return this.$selectionState.getSelectionHandleState$foundation_release(false, false);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s0.updateRememberedValue(object3);
            }
            if(((androidx.compose.foundation.text.input.internal.selection.e)((a2)object3).getValue()).getVisible()) {
                s0.startReplaceGroup(0xAF5944C6);
                boolean z3 = s0.changedInstance(textFieldSelectionState0);
                Object object4 = s0.rememberedValue();
                if(z3 || object4 == n0.getEmpty()) {
                    object4 = new androidx.compose.foundation.text.g(textFieldSelectionState0);
                    s0.updateRememberedValue(object4);
                }
                ResolvedTextDirection resolvedTextDirection1 = ((androidx.compose.foundation.text.input.internal.selection.e)((a2)object3).getValue()).getDirection();
                boolean z4 = ((androidx.compose.foundation.text.input.internal.selection.e)((a2)object3).getValue()).getHandlesCrossed();
                t t1 = w.Companion;
                boolean z5 = s0.changedInstance(textFieldSelectionState0);
                Object object5 = s0.rememberedValue();
                if(z5 || object5 == n0.getEmpty()) {
                    object5 = new p(textFieldSelectionState0, null) {
                        final TextFieldSelectionState $selectionState;
                        private Object L$0;
                        int label;

                        {
                            this.$selectionState = textFieldSelectionState0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new androidx.compose.foundation.text.BasicTextFieldKt.TextFieldSelectionHandles.4.1(this.$selectionState, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(H h0, kotlin.coroutines.d d0) {
                            return ((androidx.compose.foundation.text.BasicTextFieldKt.TextFieldSelectionHandles.4.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    this.label = 1;
                                    return this.$selectionState.selectionHandleGestures(((H)this.L$0), false, this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    s0.updateRememberedValue(object5);
                }
                w w1 = androidx.compose.ui.input.pointer.Q.pointerInput(t1, textFieldSelectionState0, ((p)object5));
                AndroidSelectionHandles_androidKt.SelectionHandle-pzduO1o(((androidx.compose.foundation.text.selection.k)object4), false, resolvedTextDirection1, z4, BasicTextFieldKt.b, w1, s0, 0x6030, 0);
            }
            else {
                s0.startReplaceGroup(0xAF620D5D);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textFieldSelectionState0, v) {
                final int $$changed;
                final TextFieldSelectionState $selectionState;

                {
                    this.$selectionState = textFieldSelectionState0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    BasicTextFieldKt.TextFieldSelectionHandles(this.$selectionState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final androidx.compose.ui.text.input.Y access$BasicTextField$lambda$21(D0 d00) {
        return (androidx.compose.ui.text.input.Y)d00.getValue();
    }

    public static final void access$BasicTextField$lambda$22(D0 d00, androidx.compose.ui.text.input.Y y0) {
        d00.setValue(y0);
    }

    public static final String access$BasicTextField$lambda$25(D0 d00) {
        return (String)d00.getValue();
    }

    public static final void access$BasicTextField$lambda$26(D0 d00, String s) {
        d00.setValue(s);
    }

    public static final n access$getDefaultTextFieldDecorator$p() {
        return BasicTextFieldKt.a;
    }
}

