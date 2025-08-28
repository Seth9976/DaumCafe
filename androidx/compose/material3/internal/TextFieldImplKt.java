package androidx.compose.material3.internal;

import B.e;
import O.r;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.e0;
import androidx.compose.animation.j0;
import androidx.compose.animation.n;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.material3.W0;
import androidx.compose.material3.Y2;
import androidx.compose.material3.Z;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.P0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.Q;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.text.input.k0;
import androidx.compose.ui.text.m0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.d;
import g0.j;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.u;

public abstract class TextFieldImplKt {
    public static final String ContainerId = "Container";
    public static final String LabelId = "Label";
    public static final String LeadingId = "Leading";
    public static final String PlaceholderId = "Hint";
    public static final String PrefixId = "Prefix";
    public static final String SuffixId = "Suffix";
    public static final String SupportingId = "Supporting";
    public static final int TextFieldAnimationDuration = 150;
    public static final String TextFieldId = "TextField";
    public static final String TrailingId = "Trailing";
    public static final long a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final w i;

    static {
        TextFieldImplKt.a = d.Constraints(0, 0, 0, 0);
        TextFieldImplKt.b = 16.0f;
        TextFieldImplKt.c = 12.0f;
        TextFieldImplKt.d = 4.0f;
        TextFieldImplKt.e = 2.0f;
        TextFieldImplKt.f = 24.0f;
        TextFieldImplKt.g = 16.0f;
        TextFieldImplKt.h = 16.0f;
        TextFieldImplKt.i = SizeKt.defaultMinSize-VpY3zN4(w.Companion, 48.0f, 48.0f);
    }

    public static final void CommonDecorationBox(TextFieldType textFieldType0, String s, p p0, k0 k00, p p1, p p2, p p3, p p4, p p5, p p6, p p7, boolean z, boolean z1, boolean z2, m m0, O0 o00, TextFieldColors textFieldColors0, p p8, o o0, int v, int v1, int v2) {
        p p14;
        boolean z6;
        boolean z5;
        boolean z4;
        p p13;
        p p12;
        p p11;
        p p10;
        p p9;
        p p23;
        a a6;
        p p22;
        a a5;
        p p21;
        a a4;
        p p20;
        float f5;
        float f4;
        float f3;
        float f2;
        float f1;
        InputPhase inputPhase0;
        Object object1;
        boolean z3;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x5A44F6EF);
        if((v2 & 1) == 0) {
            v3 = (v & 6) == 0 ? (((s)o1).changed(textFieldType0) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        int v4 = 16;
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        int v5 = 0x80;
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changed(k00) ? 0x800 : 0x400);
        }
        int v7 = 0x2000;
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(p3) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v3 |= (((s)o1).changedInstance(p4) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o1).changedInstance(p5) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o1).changedInstance(p6) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x400) == 0) {
            v8 = (v1 & 6) == 0 ? v1 | (((s)o1).changedInstance(p7) ? 4 : 2) : v1;
        }
        else {
            v8 = v1 | 6;
        }
        if((v2 & 0x800) == 0) {
            if((v1 & 0x30) == 0) {
                v9 = v2 & 0x800;
                if(((s)o1).changed(z)) {
                    v4 = 0x20;
                }
                v8 |= v4;
            }
            else {
                v9 = v2 & 0x800;
            }
            v10 = v8;
        }
        else {
            v9 = v2 & 0x800;
            v10 = v8 | 0x30;
        }
        if((v2 & 0x1000) == 0) {
            v12 = v2 & 0x1000;
            if((v1 & 0x180) == 0) {
                v11 = v2 & 0x400;
                if(((s)o1).changed(z1)) {
                    v5 = 0x100;
                }
                v10 |= v5;
            }
            else {
                v11 = v2 & 0x400;
            }
        }
        else {
            v10 |= 0x180;
            v11 = v2 & 0x400;
            v12 = v2 & 0x1000;
        }
        if((v2 & 0x2000) != 0) {
            v10 |= 0xC00;
            v13 = v2 & 0x2000;
            z3 = z2;
        }
        else if((v1 & 0xC00) == 0) {
            v13 = v2 & 0x2000;
            z3 = z2;
            if(((s)o1).changed(z3)) {
                v6 = 0x800;
            }
            v10 |= v6;
        }
        else {
            v13 = v2 & 0x2000;
            z3 = z2;
        }
        if((v2 & 0x4000) != 0) {
            v10 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            if(((s)o1).changed(m0)) {
                v7 = 0x4000;
            }
            v10 |= v7;
        }
        if((0x8000 & v2) != 0) {
            v10 |= 0x30000;
        }
        else if((v1 & 0x30000) == 0) {
            v10 |= (((s)o1).changed(o00) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x10000) != 0) {
            v10 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v10 |= (((s)o1).changed(textFieldColors0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x20000) != 0) {
            v10 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v10 |= (((s)o1).changedInstance(p8) ? 0x800000 : 0x400000);
        }
        if((306783379 & v3) != 306783378 || (0x492493 & v10) != 4793490 || !((s)o1).getSkipping()) {
            p p15 = (v2 & 0x20) == 0 ? p2 : null;
            p p16 = (v2 & 0x40) == 0 ? p3 : null;
            p p17 = (v2 & 0x80) == 0 ? p4 : null;
            p p18 = (v2 & 0x200) == 0 ? p6 : null;
            p p19 = v11 == 0 ? p7 : null;
            z4 = v9 == 0 ? z : false;
            boolean z7 = v12 == 0 ? z1 : true;
            if(v13 != 0) {
                z3 = false;
            }
            s s1 = (s)o1;
            Object object0 = s1.rememberedValue();
            if((((v3 & 0x1C00) == 0x800 ? 1 : 0) | ((v3 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object1 = k00.filter(new i(s, null, null, 6, null));
                s1.updateRememberedValue(object1);
            }
            else {
                object1 = object0;
            }
            String s2 = ((i0)object1).getText().getText();
            boolean z8 = ((Boolean)FocusInteractionKt.collectIsFocusedAsState(m0, s1, v10 >> 12 & 14).getValue()).booleanValue();
            if(z8) {
                inputPhase0 = InputPhase.Focused;
            }
            else {
                inputPhase0 = s2.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
            }
            long v14 = textFieldColors0.labelColor-XeAY9LY$material3_release(z7, z3, z8);
            Y2 y20 = W0.INSTANCE.getTypography(s1, 6);
            androidx.compose.ui.text.k0 k01 = y20.getBodyLarge();
            androidx.compose.ui.text.k0 k02 = y20.getBodySmall();
            long v15 = k01.getColor-0d7_KjU();
            a0 a00 = b0.Companion;
            p12 = (v2 & 0x100) == 0 ? p5 : null;
            boolean z9 = b0.equals-impl0(v15, a00.getUnspecified-0d7_KjU()) && !b0.equals-impl0(k02.getColor-0d7_KjU(), a00.getUnspecified-0d7_KjU()) || !b0.equals-impl0(k01.getColor-0d7_KjU(), a00.getUnspecified-0d7_KjU()) && b0.equals-impl0(k02.getColor-0d7_KjU(), a00.getUnspecified-0d7_KjU());
            long v16 = k02.getColor-0d7_KjU();
            if(z9 && v16 == 16L) {
                v16 = v14;
            }
            long v17 = k01.getColor-0d7_KjU();
            if(z9 && v17 == 16L) {
                v17 = v14;
            }
            long v18 = v16;
            Transition transition0 = TransitionKt.updateTransition(inputPhase0, "TextFieldInputState", s1, 0x30, 0);
            TextFieldImplKt.TextFieldTransitionScope.labelProgress.1 textFieldImplKt$TextFieldTransitionScope$labelProgress$10 = TextFieldImplKt.TextFieldTransitionScope.labelProgress.1.INSTANCE;
            u u0 = u.INSTANCE;
            F0 f00 = H0.getVectorConverter(u0);
            InputPhase inputPhase1 = (InputPhase)transition0.getCurrentState();
            s1.startReplaceGroup(0x8699F621);
            int[] arr_v = S.$EnumSwitchMapping$1;
            int v19 = arr_v[inputPhase1.ordinal()];
            float f = 1.0f;
            if(v19 == 1) {
                f1 = 1.0f;
            }
            else {
                switch(v19) {
                    case 2: {
                        f1 = 0.0f;
                        break;
                    }
                    case 3: {
                        f1 = 1.0f;
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            s1.endReplaceGroup();
            Float float0 = f1;
            InputPhase inputPhase2 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(0x8699F621);
            switch(arr_v[inputPhase2.ordinal()]) {
                case 2: {
                    f2 = 0.0f;
                    break;
                }
                case 1: 
                case 3: {
                    f2 = 1.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            s1.endReplaceGroup();
            a2 a20 = TransitionKt.createTransitionAnimation(transition0, float0, f2, ((H)textFieldImplKt$TextFieldTransitionScope$labelProgress$10.invoke(transition0.getSegment(), s1, 0)), f00, "LabelProgress", s1, 0x30000);
            TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1 textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$10 = TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1.INSTANCE;
            F0 f01 = H0.getVectorConverter(u0);
            InputPhase inputPhase3 = (InputPhase)transition0.getCurrentState();
            s1.startReplaceGroup(0x55952420);
            switch(arr_v[inputPhase3.ordinal()]) {
                case 1: {
                    f3 = 1.0f;
                    break;
                }
                case 2: {
                    f3 = p1 == null ? 1.0f : 0.0f;
                    break;
                }
                case 3: {
                    f3 = 0.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            s1.endReplaceGroup();
            Float float1 = f3;
            InputPhase inputPhase4 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(0x55952420);
            switch(arr_v[inputPhase4.ordinal()]) {
                case 1: {
                    f4 = 1.0f;
                    break;
                }
                case 2: {
                    f4 = p1 == null ? 1.0f : 0.0f;
                    break;
                }
                case 3: {
                    f4 = 0.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            s1.endReplaceGroup();
            a2 a21 = TransitionKt.createTransitionAnimation(transition0, float1, f4, ((H)textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$10.invoke(transition0.getSegment(), s1, 0)), f01, "PlaceholderOpacity", s1, 0x30000);
            TextFieldImplKt.TextFieldTransitionScope.prefixSuffixOpacity.1 textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$10 = TextFieldImplKt.TextFieldTransitionScope.prefixSuffixOpacity.1.INSTANCE;
            F0 f02 = H0.getVectorConverter(u0);
            InputPhase inputPhase5 = (InputPhase)transition0.getCurrentState();
            s1.startReplaceGroup(1128033978);
            switch(arr_v[inputPhase5.ordinal()]) {
                case 2: {
                    f5 = p1 == null ? 1.0f : 0.0f;
                    break;
                }
                case 1: 
                case 3: {
                    f5 = 1.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            s1.endReplaceGroup();
            Float float2 = f5;
            InputPhase inputPhase6 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(1128033978);
            switch(arr_v[inputPhase6.ordinal()]) {
                case 2: {
                    if(p1 != null) {
                        f = 0.0f;
                    }
                    break;
                }
                case 1: 
                case 3: {
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            s1.endReplaceGroup();
            a2 a22 = TransitionKt.createTransitionAnimation(transition0, float2, f, ((H)textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$10.invoke(transition0.getSegment(), s1, 0)), f02, "PrefixSuffixOpacity", s1, 0x30000);
            TextFieldImplKt.TextFieldTransitionScope.labelTextStyleColor.1 textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$10 = TextFieldImplKt.TextFieldTransitionScope.labelTextStyleColor.1.INSTANCE;
            InputPhase inputPhase7 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(0xF998B741);
            long v20 = arr_v[inputPhase7.ordinal()] == 1 ? v18 : v17;
            s1.endReplaceGroup();
            androidx.compose.ui.graphics.colorspace.i i0 = b0.getColorSpace-impl(v20);
            boolean z10 = s1.changed(i0);
            Object object2 = s1.rememberedValue();
            if(z10 || object2 == o.Companion.getEmpty()) {
                object2 = (F0)n.getVectorConverter(a00).invoke(i0);
                s1.updateRememberedValue(object2);
            }
            InputPhase inputPhase8 = (InputPhase)transition0.getCurrentState();
            s1.startReplaceGroup(0xF998B741);
            long v21 = arr_v[inputPhase8.ordinal()] == 1 ? v18 : v17;
            s1.endReplaceGroup();
            b0 b00 = b0.box-impl(v21);
            InputPhase inputPhase9 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(0xF998B741);
            if(arr_v[inputPhase9.ordinal()] != 1) {
                v18 = v17;
            }
            s1.endReplaceGroup();
            a2 a23 = TransitionKt.createTransitionAnimation(transition0, b00, b0.box-impl(v18), ((H)textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$10.invoke(transition0.getSegment(), s1, 0)), ((F0)object2), "LabelTextStyleColor", s1, 0x30000);
            TextFieldImplKt.TextFieldTransitionScope.labelContentColor.1 textFieldImplKt$TextFieldTransitionScope$labelContentColor$10 = TextFieldImplKt.TextFieldTransitionScope.labelContentColor.1.INSTANCE;
            InputPhase inputPhase10 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(0x3CFF1B76);
            s1.endReplaceGroup();
            androidx.compose.ui.graphics.colorspace.i i1 = b0.getColorSpace-impl(v14);
            boolean z11 = s1.changed(i1);
            Object object3 = s1.rememberedValue();
            if(z11 || object3 == o.Companion.getEmpty()) {
                object3 = (F0)n.getVectorConverter(a00).invoke(i1);
                s1.updateRememberedValue(object3);
            }
            InputPhase inputPhase11 = (InputPhase)transition0.getCurrentState();
            s1.startReplaceGroup(0x3CFF1B76);
            s1.endReplaceGroup();
            b0 b01 = b0.box-impl(v14);
            InputPhase inputPhase12 = (InputPhase)transition0.getTargetState();
            s1.startReplaceGroup(0x3CFF1B76);
            s1.endReplaceGroup();
            a2 a24 = TransitionKt.createTransitionAnimation(transition0, b01, b0.box-impl(v14), ((H)textFieldImplKt$TextFieldTransitionScope$labelContentColor$10.invoke(transition0.getSegment(), s1, 0)), ((F0)object3), "LabelContentColor", s1, 0x30000);
            float f6 = ((Number)a20.getValue()).floatValue();
            s1.startReplaceGroup(-156998101);
            a a0 = p1 == null ? null : b.rememberComposableLambda(0xB64B33A0, true, new p(k01, k02, f6, a24, p1, z9, a23) {
                final androidx.compose.ui.text.k0 $bodyLarge;
                final androidx.compose.ui.text.k0 $bodySmall;
                final p $it;
                final a2 $labelContentColor;
                final float $labelProgressValue;
                final a2 $labelTextStyleColor;
                final boolean $overrideLabelTextStyleColor;

                {
                    this.$bodyLarge = k00;
                    this.$bodySmall = k01;
                    this.$labelProgressValue = f;
                    this.$labelContentColor = a20;
                    this.$it = p0;
                    this.$overrideLabelTextStyleColor = z;
                    this.$labelTextStyleColor = a21;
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
                    androidx.compose.ui.text.k0 k00 = m0.lerp(this.$bodyLarge, this.$bodySmall, this.$labelProgressValue);
                    androidx.compose.ui.text.k0 k01 = this.$overrideLabelTextStyleColor ? androidx.compose.ui.text.k0.copy-p1EtxEg$default(k00, ((b0)this.$labelTextStyleColor.getValue()).unbox-impl(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null) : k00;
                    TextFieldImplKt.access$Decoration-3J-VO9M(((b0)this.$labelContentColor.getValue()).unbox-impl(), k01, this.$it, o0, 0);
                }
            }, s1, 54);
            s1.endReplaceGroup();
            long v22 = textFieldColors0.placeholderColor-XeAY9LY$material3_release(z7, z3, z8);
            Object object4 = s1.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object4 == n0.getEmpty()) {
                object4 = N1.derivedStateOf(N1.structuralEqualityPolicy(), new U7.a(a21) {
                    final a2 $placeholderAlpha;

                    {
                        this.$placeholderAlpha = a20;
                        super(0);
                    }

                    public final Boolean invoke() {
                        return ((Number)this.$placeholderAlpha.getValue()).floatValue() > 0.0f;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s1.updateRememberedValue(object4);
            }
            s1.startReplaceGroup(-156965270);
            a a1 = p15 == null || s2.length() != 0 || !((Boolean)((a2)object4).getValue()).booleanValue() ? null : b.rememberComposableLambda(-660524084, true, new q(a21, v22, k01, p15) {
                final androidx.compose.ui.text.k0 $bodyLarge;
                final p $placeholder;
                final a2 $placeholderAlpha;
                final long $placeholderColor;

                {
                    this.$placeholderAlpha = a20;
                    this.$placeholderColor = v;
                    this.$bodyLarge = k00;
                    this.$placeholder = p0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(w w0, o o0, int v) {
                    if((v & 6) == 0) {
                        v |= (((s)o0).changed(w0) ? 4 : 2);
                    }
                    if((v & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    boolean z = ((s)o0).changed(this.$placeholderAlpha);
                    a2 a20 = this.$placeholderAlpha;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final a2 $placeholderAlpha;

                            {
                                this.$placeholderAlpha = a20;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                ((q1)x00).setAlpha(((Number)this.$placeholderAlpha.getValue()).floatValue());
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    w w1 = w0.graphicsLayer(w0, ((l)object0));
                    long v1 = this.$placeholderColor;
                    androidx.compose.ui.text.k0 k00 = this.$bodyLarge;
                    p p0 = this.$placeholder;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = androidx.compose.ui.n.materializeModifier(((s)o0), w1);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p1);
                    }
                    Updater.set-impl(((s)o1), w2, f1.getSetModifier());
                    TextFieldImplKt.access$Decoration-3J-VO9M(v1, k00, p0, ((s)o0), 0);
                    ((s)o0).endNode();
                }
            }, s1, 54);
            s1.endReplaceGroup();
            long v23 = textFieldColors0.prefixColor-XeAY9LY$material3_release(z7, z3, z8);
            Object object5 = s1.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = N1.derivedStateOf(N1.structuralEqualityPolicy(), new U7.a(a22) {
                    final a2 $prefixSuffixAlpha;

                    {
                        this.$prefixSuffixAlpha = a20;
                        super(0);
                    }

                    public final Boolean invoke() {
                        return ((Number)this.$prefixSuffixAlpha.getValue()).floatValue() > 0.0f;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                s1.updateRememberedValue(object5);
            }
            s1.startReplaceGroup(-156940524);
            a a2 = p12 == null || !((Boolean)((a2)object5).getValue()).booleanValue() ? null : b.rememberComposableLambda(0x105AFDE6, true, new p(a22, v23, k01, p12) {
                final androidx.compose.ui.text.k0 $bodyLarge;
                final p $prefix;
                final long $prefixColor;
                final a2 $prefixSuffixAlpha;

                {
                    this.$prefixSuffixAlpha = a20;
                    this.$prefixColor = v;
                    this.$bodyLarge = k00;
                    this.$prefix = p0;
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
                    t t0 = w.Companion;
                    boolean z = ((s)o0).changed(this.$prefixSuffixAlpha);
                    a2 a20 = this.$prefixSuffixAlpha;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final a2 $prefixSuffixAlpha;

                            {
                                this.$prefixSuffixAlpha = a20;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                ((q1)x00).setAlpha(((Number)this.$prefixSuffixAlpha.getValue()).floatValue());
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    w w0 = w0.graphicsLayer(t0, ((l)object0));
                    long v1 = this.$prefixColor;
                    androidx.compose.ui.text.k0 k00 = this.$bodyLarge;
                    p p0 = this.$prefix;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p1);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    TextFieldImplKt.access$Decoration-3J-VO9M(v1, k00, p0, ((s)o0), 0);
                    ((s)o0).endNode();
                }
            }, s1, 54);
            s1.endReplaceGroup();
            long v24 = textFieldColors0.suffixColor-XeAY9LY$material3_release(z7, z3, z8);
            s1.startReplaceGroup(0xF6A58F94);
            a a3 = p18 == null || !((Boolean)((a2)object5).getValue()).booleanValue() ? null : b.rememberComposableLambda(0xA5079665, true, new p(a22, v24, k01, p18) {
                final androidx.compose.ui.text.k0 $bodyLarge;
                final a2 $prefixSuffixAlpha;
                final p $suffix;
                final long $suffixColor;

                {
                    this.$prefixSuffixAlpha = a20;
                    this.$suffixColor = v;
                    this.$bodyLarge = k00;
                    this.$suffix = p0;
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
                    t t0 = w.Companion;
                    boolean z = ((s)o0).changed(this.$prefixSuffixAlpha);
                    a2 a20 = this.$prefixSuffixAlpha;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final a2 $prefixSuffixAlpha;

                            {
                                this.$prefixSuffixAlpha = a20;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((x0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(x0 x00) {
                                ((q1)x00).setAlpha(((Number)this.$prefixSuffixAlpha.getValue()).floatValue());
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    w w0 = w0.graphicsLayer(t0, ((l)object0));
                    long v1 = this.$suffixColor;
                    androidx.compose.ui.text.k0 k00 = this.$bodyLarge;
                    p p0 = this.$suffix;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p1);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    TextFieldImplKt.access$Decoration-3J-VO9M(v1, k00, p0, ((s)o0), 0);
                    ((s)o0).endNode();
                }
            }, s1, 54);
            s1.endReplaceGroup();
            long v25 = textFieldColors0.leadingIconColor-XeAY9LY$material3_release(z7, z3, z8);
            s1.startReplaceGroup(-156902962);
            if(p16 == null) {
                p20 = null;
                a4 = null;
            }
            else {
                p20 = p16;
                a4 = b.rememberComposableLambda(-130107406, true, new p(v25, p20) {
                    final p $it;
                    final long $leadingIconColor;

                    {
                        this.$leadingIconColor = v;
                        this.$it = p0;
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
                        TextFieldImplKt.access$Decoration-Iv8Zu3U(this.$leadingIconColor, this.$it, o0, 0);
                    }
                }, s1, 54);
            }
            s1.endReplaceGroup();
            long v26 = textFieldColors0.trailingIconColor-XeAY9LY$material3_release(z7, z3, z8);
            s1.startReplaceGroup(0xF6A5FD0F);
            if(p17 == null) {
                p21 = null;
                a5 = null;
            }
            else {
                p21 = p17;
                a5 = b.rememberComposableLambda(0x7BF77BE6, true, new p(v26, p21) {
                    final p $it;
                    final long $trailingIconColor;

                    {
                        this.$trailingIconColor = v;
                        this.$it = p0;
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
                        TextFieldImplKt.access$Decoration-Iv8Zu3U(this.$trailingIconColor, this.$it, o0, 0);
                    }
                }, s1, 54);
            }
            s1.endReplaceGroup();
            long v27 = textFieldColors0.supportingTextColor-XeAY9LY$material3_release(z7, z3, z8);
            s1.startReplaceGroup(0xF6A6220A);
            if(p19 == null) {
                p22 = null;
                a6 = null;
            }
            else {
                p22 = p19;
                a6 = b.rememberComposableLambda(1263707005, true, new p(v27, k02, p22) {
                    final androidx.compose.ui.text.k0 $bodySmall;
                    final p $it;
                    final long $supportingTextColor;

                    {
                        this.$supportingTextColor = v;
                        this.$bodySmall = k00;
                        this.$it = p0;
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
                        TextFieldImplKt.access$Decoration-3J-VO9M(this.$supportingTextColor, this.$bodySmall, this.$it, o0, 0);
                    }
                }, s1, 54);
            }
            s1.endReplaceGroup();
            switch(S.$EnumSwitchMapping$0[textFieldType0.ordinal()]) {
                case 1: {
                    z5 = z7;
                    p23 = p20;
                    s1.startReplaceGroup(-568105095);
                    a a7 = b.rememberComposableLambda(1750327932, true, new p(p8) {
                        final p $container;

                        {
                            this.$container = p0;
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
                            w w0 = P.layoutId(w.Companion, "Container");
                            p p0 = this.$container;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            U7.a a0 = f1.getConstructor();
                            if(((s)o0).getApplier() == null) {
                                k.invalidApplier();
                            }
                            ((s)o0).startReusableNode();
                            if(((s)o0).getInserting()) {
                                ((s)o0).createNode(a0);
                            }
                            else {
                                ((s)o0).useNode();
                            }
                            o o1 = Updater.constructor-impl(((s)o0));
                            p p1 = z.e(f1, o1, n00, o1, f0);
                            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p1);
                            }
                            boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                        }
                    }, s1, 54);
                    TextFieldKt.TextFieldLayout(w.Companion, p0, a0, a1, a4, a5, a2, a3, z4, f6, a7, a6, o00, s1, v3 >> 3 & 0x70 | 6 | v10 << 21 & 0xE000000, v10 >> 9 & 0x380 | 6);
                    s1.endReplaceGroup();
                    break;
                }
                case 2: {
                    s1.startReplaceGroup(0xDE33FB91);
                    Object object6 = s1.rememberedValue();
                    if(object6 == n0.getEmpty()) {
                        object6 = S1.mutableStateOf$default(r.box-impl(r.Companion.getZero-NH-jbRc()), null, 2, null);
                        s1.updateRememberedValue(object6);
                    }
                    z5 = z7;
                    p23 = p20;
                    a a8 = b.rememberComposableLambda(0x96014D9, true, new p(((D0)object6), o00, p8) {
                        final p $container;
                        final O0 $contentPadding;
                        final D0 $labelSize;

                        {
                            this.$labelSize = d00;
                            this.$contentPadding = o00;
                            this.$container = p0;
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
                            w w0 = OutlinedTextFieldKt.outlineCutout(P.layoutId(w.Companion, "Container"), new MutablePropertyReference0Impl() {
                                {
                                    super(object0, D0.class, "value", "getValue()Ljava/lang/Object;", 0);
                                }

                                @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
                                public Object get() {
                                    return ((D0)this.receiver).getValue();
                                }

                                @Override  // kotlin.jvm.internal.MutablePropertyReference0Impl
                                public void set(Object object0) {
                                    ((D0)this.receiver).setValue(object0);
                                }
                            }, this.$contentPadding);
                            p p0 = this.$container;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                            f f1 = androidx.compose.ui.node.g.Companion;
                            U7.a a0 = f1.getConstructor();
                            if(((s)o0).getApplier() == null) {
                                k.invalidApplier();
                            }
                            ((s)o0).startReusableNode();
                            if(((s)o0).getInserting()) {
                                ((s)o0).createNode(a0);
                            }
                            else {
                                ((s)o0).useNode();
                            }
                            o o1 = Updater.constructor-impl(((s)o0));
                            p p1 = z.e(f1, o1, n00, o1, f0);
                            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p1);
                            }
                            boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                        }
                    }, s1, 54);
                    t t0 = w.Companion;
                    boolean z12 = s1.changed(f6);
                    Object object7 = s1.rememberedValue();
                    if(z12 || object7 == n0.getEmpty()) {
                        object7 = new l(f6, ((D0)object6)) {
                            final float $labelProgressValue;
                            final D0 $labelSize;

                            {
                                this.$labelProgressValue = f;
                                this.$labelSize = d00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke-uvyYCjk(((r)object0).unbox-impl());
                                return L.INSTANCE;
                            }

                            public final void invoke-uvyYCjk(long v) {
                                float f = r.getWidth-impl(v) * this.$labelProgressValue;
                                float f1 = r.getHeight-impl(v) * this.$labelProgressValue;
                                if(r.getWidth-impl(((r)this.$labelSize.getValue()).unbox-impl()) != f || r.getHeight-impl(((r)this.$labelSize.getValue()).unbox-impl()) != f1) {
                                    r r0 = r.box-impl(O.s.Size(f, f1));
                                    this.$labelSize.setValue(r0);
                                }
                            }
                        };
                        s1.updateRememberedValue(object7);
                    }
                    OutlinedTextFieldKt.OutlinedTextFieldLayout(t0, p0, a1, a0, a4, a5, a2, a3, z4, f6, ((l)object7), a8, a6, o00, s1, v3 >> 3 & 0x70 | 6 | v10 << 21 & 0xE000000, v10 >> 6 & 0x1C00 | 0x30);
                    s1.endReplaceGroup();
                    break;
                }
                default: {
                    s1.startReplaceGroup(0xDE4EA561);
                    s1.endReplaceGroup();
                    z5 = z7;
                    p23 = p20;
                }
            }
            p11 = p21;
            z6 = z3;
            p14 = p22;
            p13 = p18;
            p10 = p23;
            p9 = p15;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p9 = p2;
            p10 = p3;
            p11 = p4;
            p12 = p5;
            p13 = p6;
            z4 = z;
            z5 = z1;
            z6 = z3;
            p14 = p7;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textFieldType0, s, p0, k00, p1, p9, p10, p11, p12, p13, p14, z4, z5, z6, m0, o00, textFieldColors0, p8, v, v1, v2) {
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
                final boolean $singleLine;
                final p $suffix;
                final p $supportingText;
                final p $trailingIcon;
                final TextFieldType $type;
                final String $value;
                final k0 $visualTransformation;

                {
                    this.$type = textFieldType0;
                    this.$value = s;
                    this.$innerTextField = p0;
                    this.$visualTransformation = k00;
                    this.$label = p1;
                    this.$placeholder = p2;
                    this.$leadingIcon = p3;
                    this.$trailingIcon = p4;
                    this.$prefix = p5;
                    this.$suffix = p6;
                    this.$supportingText = p7;
                    this.$singleLine = z;
                    this.$enabled = z1;
                    this.$isError = z2;
                    this.$interactionSource = m0;
                    this.$contentPadding = o00;
                    this.$colors = textFieldColors0;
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
                    TextFieldImplKt.CommonDecorationBox(this.$type, this.$value, this.$innerTextField, this.$visualTransformation, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$singleLine, this.$enabled, this.$isError, this.$interactionSource, this.$contentPadding, this.$colors, this.$container, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void access$Decoration-3J-VO9M(long v, androidx.compose.ui.text.k0 k00, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x480B140C);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(k00) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v, k00, p0, o1, v2 & 0x3FE);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TextFieldImplKt.Decoration.1(v, k00, p0, v1));
        }
    }

    public static final void access$Decoration-Iv8Zu3U(long v, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(660142980);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v)), p0, o1, v2 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TextFieldImplKt.Decoration.2(v, p0, v1));
        }
    }

    public static final a2 animateBorderStrokeAsState-NuRrP5Q(boolean z, boolean z1, boolean z2, TextFieldColors textFieldColors0, float f, float f1, o o0, int v) {
        a2 a21;
        a2 a20;
        long v1 = textFieldColors0.indicatorColor-XeAY9LY$material3_release(z, z1, z2);
        if(z) {
            ((s)o0).startReplaceGroup(0x3CFA90AE);
            a20 = e0.animateColorAsState-euL9pac(v1, androidx.compose.animation.core.f.tween$default(150, 0, null, 6, null), null, null, ((s)o0), 0x30, 12);
        }
        else {
            ((s)o0).startReplaceGroup(1023165505);
            a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((s)o0), 0);
        }
        ((s)o0).endReplaceGroup();
        if(z) {
            ((s)o0).startReplaceGroup(0x3CFDDA29);
            a21 = AnimateAsStateKt.animateDpAsState-AjpBEmI((z2 ? f : f1), androidx.compose.animation.core.f.tween$default(150, 0, null, 6, null), null, null, ((s)o0), 0x30, 12);
            ((s)o0).endReplaceGroup();
            return N1.rememberUpdatedState(androidx.compose.foundation.s.BorderStroke-cXLIe8U(((j)a21.getValue()).unbox-impl(), ((b0)a20.getValue()).unbox-impl()), o0, 0);
        }
        ((s)o0).startReplaceGroup(0x3D010A74);
        a21 = N1.rememberUpdatedState(j.box-impl(f1), ((s)o0), v >> 15 & 14);
        ((s)o0).endReplaceGroup();
        return N1.rememberUpdatedState(androidx.compose.foundation.s.BorderStroke-cXLIe8U(((j)a21.getValue()).unbox-impl(), ((b0)a20.getValue()).unbox-impl()), o0, 0);
    }

    // 去混淆评级： 低(20)
    public static final w defaultErrorSemantics(w w0, boolean z, String s) {
        return z ? androidx.compose.ui.semantics.q.semantics$default(w0, false, new l(s) {
            final String $defaultErrorMessage;

            {
                this.$defaultErrorMessage = s;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.error(w0, this.$defaultErrorMessage);
            }
        }, 1, null) : w0;
    }

    public static final float getHorizontalIconPadding() {
        return TextFieldImplKt.c;
    }

    public static final w getIconDefaultSizeModifier() {
        return TextFieldImplKt.i;
    }

    public static final Object getLayoutId(J j0) {
        Object object0 = j0.getParentData();
        androidx.compose.ui.layout.S s0 = object0 instanceof androidx.compose.ui.layout.S ? ((androidx.compose.ui.layout.S)object0) : null;
        return s0 == null ? null : ((Q)s0).getLayoutId();
    }

    public static final float getMinFocusedLabelLineHeight() {
        return TextFieldImplKt.g;
    }

    public static final float getMinSupportingTextLineHeight() {
        return TextFieldImplKt.h;
    }

    public static final float getMinTextLineHeight() {
        return TextFieldImplKt.f;
    }

    public static final float getPrefixSuffixTextPadding() {
        return TextFieldImplKt.e;
    }

    public static final float getSupportingTopPadding() {
        return TextFieldImplKt.d;
    }

    public static final float getTextFieldPadding() {
        return TextFieldImplKt.b;
    }

    public static final long getZeroConstraints() {
        return TextFieldImplKt.a;
    }

    public static final int heightOrZero(N0 n00) {
        return n00 == null ? 0 : n00.getHeight();
    }

    public static final w textFieldBackground(w w0, androidx.compose.ui.graphics.i0 i00, w1 w10) {
        return androidx.compose.ui.draw.i.drawWithCache(w0, new l(w10, i00) {
            final androidx.compose.ui.graphics.i0 $color;
            final w1 $shape;

            {
                this.$shape = w10;
                this.$color = i00;
                super(1);
            }

            public final androidx.compose.ui.draw.j invoke(CacheDrawScope cacheDrawScope0) {
                long v = cacheDrawScope0.getSize-NH-jbRc();
                LayoutDirection layoutDirection0 = cacheDrawScope0.getLayoutDirection();
                return cacheDrawScope0.onDrawBehind(new l(this.$color) {
                    final androidx.compose.ui.graphics.i0 $color;
                    final androidx.compose.ui.graphics.O0 $outline;

                    {
                        this.$outline = o00;
                        this.$color = i00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        long v = this.$color.invoke-0d7_KjU();
                        P0.drawOutline-wDX37Ww$default(drawScope0, this.$outline, v, 0.0f, null, null, 0, 60, null);
                    }
                });
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((CacheDrawScope)object0));
            }
        });
    }

    public static final int widthOrZero(N0 n00) {
        return n00 == null ? 0 : n00.getWidth();
    }
}

