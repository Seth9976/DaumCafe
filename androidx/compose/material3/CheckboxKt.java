package androidx.compose.material3;

import G.d;
import O.c;
import O.r;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.U;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.m;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.w;
import g0.j;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.u;

public abstract class CheckboxKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        CheckboxKt.a = 2.0f;
        CheckboxKt.b = 20.0f;
        CheckboxKt.c = 2.0f;
        CheckboxKt.d = 2.0f;
    }

    public static final void Checkbox(boolean z, l l0, w w0, boolean z1, z z2, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        z z6;
        boolean z5;
        w w2;
        o o4;
        int v5;
        int v3;
        z z4;
        boolean z3;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1406741137);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z3 = z1;
        }
        else if((v & 0xC00) == 0) {
            z3 = z1;
            v2 |= (((s)o2).changed(z3) ? 0x800 : 0x400);
        }
        else {
            z3 = z1;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                z4 = z2;
                v3 = ((s)o2).changed(z4) ? 0x4000 : 0x2000;
            }
            else {
                z4 = z2;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            z4 = z2;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            a a0 = null;
            int v4 = 1;
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) != 0) {
                    z3 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    z4 = A.INSTANCE.colors(((s)o2), 6);
                }
                if((v1 & 0x20) == 0) {
                    v5 = v2;
                    o4 = o0;
                }
                else {
                    v5 = v2;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                v5 = v2;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            ToggleableState toggleableState0 = a0.a.ToggleableState(z);
            ((s)o2).startReplaceGroup(0x3E66FB2A);
            if(l0 != null) {
                if((v5 & 14) != 4) {
                    v4 = 0;
                }
                Object object0 = ((s)o2).rememberedValue();
                if((((v5 & 0x70) == 0x20 ? 1 : 0) | v4) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = new a(l0, z) {
                        final boolean $checked;
                        final l $onCheckedChange;

                        {
                            this.$onCheckedChange = l0;
                            this.$checked = z;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$onCheckedChange.invoke(Boolean.valueOf(!this.$checked));
                        }
                    };
                    ((s)o2).updateRememberedValue(object0);
                }
                a0 = (a)object0;
            }
            ((s)o2).endReplaceGroup();
            CheckboxKt.TriStateCheckbox(toggleableState0, a0, w1, z3, z4, o4, ((s)o2), v5 & 0x7FF80, 0);
            o3 = o4;
            w2 = w1;
            z5 = z3;
            z6 = z4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z5 = z3;
            z6 = z4;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w2, z5, z6, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final z $colors;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final l $onCheckedChange;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$colors = z2;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CheckboxKt.Checkbox(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TriStateCheckbox(ToggleableState toggleableState0, a a0, w w0, boolean z, z z1, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        z z5;
        boolean z4;
        w w1;
        w w4;
        w w2;
        int v4;
        o o4;
        z z7;
        boolean z6;
        int v3;
        z z3;
        boolean z2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1608358065);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(toggleableState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z2 = z;
        }
        else if((v & 0xC00) == 0) {
            z2 = z;
            v2 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                z3 = z1;
                v3 = ((s)o2).changed(z3) ? 0x4000 : 0x2000;
            }
            else {
                z3 = z1;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            z3 = z1;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                if((v1 & 8) != 0) {
                    z2 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    z3 = A.INSTANCE.colors(((s)o2), 6);
                }
                if((v1 & 0x20) == 0) {
                    z6 = z2;
                    z7 = z3;
                    o4 = o0;
                    v4 = v2;
                    w2 = w3;
                }
                else {
                    w2 = w3;
                    o4 = null;
                    z6 = z2;
                    z7 = z3;
                    v4 = v2;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                z6 = z2;
                z7 = z3;
                o4 = o0;
                v4 = v2;
                w2 = w0;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0xFA343D3E);
            if(a0 == null) {
                w4 = w.Companion;
            }
            else {
                int v5 = androidx.compose.ui.semantics.l.Companion.getCheckbox-o7Vup1c();
                U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, j.constructor-impl(d.INSTANCE.getStateLayerSize-D9Ej5fM() / 2.0f), 0L, ((s)o2), 54, 4);
                androidx.compose.ui.semantics.l l0 = androidx.compose.ui.semantics.l.box-impl(v5);
                w4 = ToggleableKt.triStateToggleable-O2vRcR0(w.Companion, toggleableState0, o4, u0, z6, l0, a0);
            }
            ((s)o2).endReplaceGroup();
            w w5 = a0 == null ? w.Companion : O0.minimumInteractiveComponentSize(w.Companion);
            w1 = w2;
            CheckboxKt.a(z6, toggleableState0, PaddingKt.padding-3ABfNKs(w2.then(w5).then(w4), CheckboxKt.a), z7, ((s)o2), v4 >> 9 & 14 | v4 << 3 & 0x70 | v4 >> 3 & 0x1C00);
            z4 = z6;
            z5 = z7;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z4 = z2;
            z5 = z3;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(toggleableState0, a0, w1, z4, z5, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final z $colors;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final ToggleableState $state;

                {
                    this.$state = toggleableState0;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = z1;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    CheckboxKt.TriStateCheckbox(this.$state, this.$onClick, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(boolean z, ToggleableState toggleableState0, w w0, z z1, androidx.compose.runtime.o o0, int v) {
        float f3;
        float f2;
        float f1;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(2007131616);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(toggleableState0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            int v2 = v1 >> 3 & 14;
            Transition transition0 = TransitionKt.updateTransition(toggleableState0, null, o1, v2, 2);
            CheckboxKt.CheckboxImpl.checkDrawFraction.1 checkboxKt$CheckboxImpl$checkDrawFraction$10 = CheckboxKt.CheckboxImpl.checkDrawFraction.1.INSTANCE;
            u u0 = u.INSTANCE;
            F0 f00 = H0.getVectorConverter(u0);
            ToggleableState toggleableState1 = (ToggleableState)transition0.getCurrentState();
            ((s)o1).startReplaceGroup(1800065638);
            int[] arr_v = B.$EnumSwitchMapping$0;
            int v3 = arr_v[toggleableState1.ordinal()];
            float f = 0.0f;
            if(v3 == 1) {
                f1 = 1.0f;
            }
            else {
                switch(v3) {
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
            ((s)o1).endReplaceGroup();
            Float float0 = f1;
            ToggleableState toggleableState2 = (ToggleableState)transition0.getTargetState();
            ((s)o1).startReplaceGroup(1800065638);
            switch(arr_v[toggleableState2.ordinal()]) {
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
            ((s)o1).endReplaceGroup();
            a2 a20 = TransitionKt.createTransitionAnimation(transition0, float0, f2, ((H)checkboxKt$CheckboxImpl$checkDrawFraction$10.invoke(transition0.getSegment(), ((s)o1), 0)), f00, "FloatAnimation", ((s)o1), 0);
            CheckboxKt.CheckboxImpl.checkCenterGravitationShiftFraction.1 checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$10 = CheckboxKt.CheckboxImpl.checkCenterGravitationShiftFraction.1.INSTANCE;
            F0 f01 = H0.getVectorConverter(u0);
            ToggleableState toggleableState3 = (ToggleableState)transition0.getCurrentState();
            ((s)o1).startReplaceGroup(0xAAF22C6F);
            switch(arr_v[toggleableState3.ordinal()]) {
                case 1: 
                case 2: {
                    f3 = 0.0f;
                    break;
                }
                case 3: {
                    f3 = 1.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            ((s)o1).endReplaceGroup();
            Float float1 = f3;
            ToggleableState toggleableState4 = (ToggleableState)transition0.getTargetState();
            ((s)o1).startReplaceGroup(0xAAF22C6F);
            switch(arr_v[toggleableState4.ordinal()]) {
                case 1: 
                case 2: {
                    break;
                }
                case 3: {
                    f = 1.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            ((s)o1).endReplaceGroup();
            a2 a21 = TransitionKt.createTransitionAnimation(transition0, float1, f, ((H)checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$10.invoke(transition0.getSegment(), ((s)o1), 0)), f01, "FloatAnimation", ((s)o1), 0);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new x(null, null, null, 7, null);
                ((s)o1).updateRememberedValue(object0);
            }
            a2 a22 = z1.checkmarkColor$material3_release(toggleableState0, ((s)o1), v1 >> 6 & 0x70 | v2);
            int v4 = v1 >> 3 & 0x380 | v1 & 0x7E;
            a2 a23 = z1.boxColor$material3_release(z, toggleableState0, ((s)o1), v4);
            a2 a24 = z1.borderColor$material3_release(z, toggleableState0, ((s)o1), v4);
            w w1 = SizeKt.requiredSize-3ABfNKs(SizeKt.wrapContentSize$default(w0, g.Companion.getCenter(), false, 2, null), CheckboxKt.b);
            boolean z2 = ((s)o1).changed(a23);
            boolean z3 = ((s)o1).changed(a24);
            boolean z4 = ((s)o1).changed(a22);
            boolean z5 = ((s)o1).changed(a20);
            boolean z6 = ((s)o1).changed(a21);
            Object object1 = ((s)o1).rememberedValue();
            if((z2 | z3 | z4 | z5 | z6) != 0 || object1 == n0.getEmpty()) {
                object1 = new CheckboxKt.CheckboxImpl.1.1(a23, a24, a22, a20, a21, ((x)object0));
                ((s)o1).updateRememberedValue(object1);
            }
            CanvasKt.Canvas(w1, ((l)object1), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new CheckboxKt.CheckboxImpl.2(z, toggleableState0, w0, z1, v));
        }
    }

    public static final void access$CheckboxImpl(boolean z, ToggleableState toggleableState0, w w0, z z1, androidx.compose.runtime.o o0, int v) {
        CheckboxKt.a(z, toggleableState0, w0, z1, o0, v);
    }

    public static final void access$drawBox-1wkBAMs(DrawScope drawScope0, long v, long v1, float f, float f1) {
        androidx.compose.ui.graphics.drawscope.o o0 = new androidx.compose.ui.graphics.drawscope.o(f1, 0.0f, 0, 0, null, 30, null);
        float f2 = r.getWidth-impl(drawScope0.getSize-NH-jbRc());
        if(b0.equals-impl0(v, v1)) {
            DrawScope.drawRoundRect-u-Aw5IA$default(drawScope0, v, 0L, O.s.Size(f2, f2), c.CornerRadius$default(f, 0.0f, 2, null), m.INSTANCE, 0.0f, null, 0, 0xE2, null);
            return;
        }
        float f3 = f2 - 2.0f * f1;
        DrawScope.drawRoundRect-u-Aw5IA$default(drawScope0, v, O.j.Offset(f1, f1), O.s.Size(f3, f3), c.CornerRadius$default(Math.max(0.0f, f - f1), 0.0f, 2, null), m.INSTANCE, 0.0f, null, 0, 0xE0, null);
        DrawScope.drawRoundRect-u-Aw5IA$default(drawScope0, v1, O.j.Offset(f1 / 2.0f, f1 / 2.0f), O.s.Size(f2 - f1, f2 - f1), c.CornerRadius$default(f - f1 / 2.0f, 0.0f, 2, null), o0, 0.0f, null, 0, 0xE0, null);
    }

    public static final void access$drawCheck-3IgeMak(DrawScope drawScope0, long v, float f, float f1, float f2, x x0) {
        androidx.compose.ui.graphics.drawscope.o o0 = new androidx.compose.ui.graphics.drawscope.o(f2, 0.0f, B1.Companion.getSquare-KaPHkGw(), 0, null, 26, null);
        float f3 = r.getWidth-impl(drawScope0.getSize-NH-jbRc());
        ((androidx.compose.ui.graphics.r)x0.getCheckPath()).reset();
        ((androidx.compose.ui.graphics.r)x0.getCheckPath()).moveTo(0.2f * f3, (f1 * 0.5f + (1.0f - f1) * 0.5f) * f3);
        ((androidx.compose.ui.graphics.r)x0.getCheckPath()).lineTo((f1 * 0.5f + (1.0f - f1) * 0.4f) * f3, (f1 * 0.5f + (1.0f - f1) * 0.7f) * f3);
        ((androidx.compose.ui.graphics.r)x0.getCheckPath()).lineTo(0.8f * f3, f3 * (f1 * 0.5f + (1.0f - f1) * 0.3f));
        ((y)x0.getPathMeasure()).setPath(x0.getCheckPath(), false);
        ((androidx.compose.ui.graphics.r)x0.getPathToDraw()).reset();
        ((y)x0.getPathMeasure()).getSegment(0.0f, ((y)x0.getPathMeasure()).getLength() * f, x0.getPathToDraw(), true);
        DrawScope.drawPath-LG529CI$default(drawScope0, x0.getPathToDraw(), v, 0.0f, o0, null, 0, 52, null);
    }

    public static final float access$getRadiusSize$p() {
        return CheckboxKt.d;
    }

    public static final float access$getStrokeWidth$p() {
        return CheckboxKt.c;
    }
}

