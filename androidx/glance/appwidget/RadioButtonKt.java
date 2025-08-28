package androidx.glance.appwidget;

import U7.a;
import U7.l;
import U7.p;
import a1.b;
import a1.i;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.text.m;
import androidx.glance.x;
import androidx.glance.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class RadioButtonKt {
    public static final void RadioButton(boolean z, a a0, y y0, boolean z1, String s, m m0, k0 k00, int v, o o0, int v1, int v2) {
        int v4;
        String s2;
        boolean z3;
        y y2;
        k0 k01;
        m m1;
        String s3;
        boolean z4;
        int v6;
        int v5;
        k0 k02;
        String s1;
        boolean z2;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xD9C26378);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            y1 = y0;
        }
        else if((v1 & 0x180) == 0) {
            y1 = y0;
            v3 |= (((s)o1).changed(y1) ? 0x100 : 0x80);
        }
        else {
            y1 = y0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z2 = z1;
        }
        else if((v1 & 0xC00) == 0) {
            z2 = z1;
            v3 |= (((s)o1).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            s1 = s;
        }
        else if((v1 & 0x6000) == 0) {
            s1 = s;
            v3 |= (((s)o1).changed(s1) ? 0x4000 : 0x2000);
        }
        else {
            s1 = s;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(m0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    z2 = true;
                }
                if((v2 & 16) != 0) {
                    s1 = "";
                }
                if((v2 & 0x40) == 0) {
                    k02 = k00;
                }
                else {
                    k02 = l0.INSTANCE.colors(((s)o1), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    v5 = v;
                    v6 = v3;
                    k01 = k02;
                    s3 = s1;
                }
                else {
                    v6 = v3;
                    v5 = 0x7FFFFFFF;
                    s3 = s1;
                    k01 = k02;
                }
                m1 = (v2 & 0x20) == 0 ? m0 : null;
                z4 = z2;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                m1 = m0;
                k01 = k00;
                v5 = v;
                v6 = v3;
                z4 = z2;
                s3 = s1;
            }
            ((s)o1).endDefaults();
            RadioButtonKt.a(z, i.action(null, a0, ((s)o1), v6 & 0x70, 1), y1, z4, s3, m1, k01, v5, ((s)o1), v6 & 0x1FFFF8E, 0);
            s2 = s3;
            z3 = z4;
            y2 = y1;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            m1 = m0;
            k01 = k00;
            y2 = y1;
            z3 = z2;
            s2 = s1;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, y2, z3, s2, m1, k01, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final k0 $colors;
                final boolean $enabled;
                final int $maxLines;
                final y $modifier;
                final a $onClick;
                final m $style;
                final String $text;

                {
                    this.$checked = z;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z1;
                    this.$text = s;
                    this.$style = m0;
                    this.$colors = k00;
                    this.$maxLines = v;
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
                    RadioButtonKt.RadioButton(this.$checked, this.$onClick, this.$modifier, this.$enabled, this.$text, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void RadioButton(boolean z, a a0, y y0, boolean z1, String s, m m0, k0 k00, int v, String s1, o o0, int v1, int v2) {
        int v4;
        String s3;
        boolean z2;
        y y1;
        String s2;
        k0 k01;
        m m1;
        int v6;
        int v5;
        String s5;
        String s4;
        boolean z3;
        y y2;
        k0 k02;
        m m2;
        k0 k03;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x6690FD1D);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(y0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(m0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v3) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y2 = (v2 & 4) == 0 ? y0 : y.Companion;
                z3 = (v2 & 8) == 0 ? z1 : true;
                s4 = (v2 & 16) == 0 ? s : "";
                s5 = null;
                m2 = (v2 & 0x20) == 0 ? m0 : null;
                if((v2 & 0x40) == 0) {
                    k03 = k00;
                }
                else {
                    k03 = l0.INSTANCE.colors(((s)o1), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x100) == 0) {
                    s5 = s1;
                }
                k02 = k03;
                v5 = v3;
                v6 = (v2 & 0x80) == 0 ? v : 0x7FFFFFFF;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                m2 = m0;
                k02 = k00;
                y2 = y0;
                z3 = z1;
                s4 = s;
                s5 = s1;
                v5 = v3;
                v6 = v;
            }
            ((s)o1).endDefaults();
            RadioButtonKt.a(z, i.action(s5, a0, ((s)o1), v5 >> 24 & 14 | v5 & 0x70, 0), y2, z3, s4, m2, k02, v6, ((s)o1), v5 & 0x1FFFF8E, 0);
            y1 = y2;
            s3 = s4;
            k01 = k02;
            v4 = v6;
            z2 = z3;
            m1 = m2;
            s2 = s5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            m1 = m0;
            k01 = k00;
            s2 = s1;
            y1 = y0;
            z2 = z1;
            s3 = s;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, y1, z2, s3, m1, k01, v4, s2, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final k0 $colors;
                final boolean $enabled;
                final String $key;
                final int $maxLines;
                final y $modifier;
                final a $onClick;
                final m $style;
                final String $text;

                {
                    this.$checked = z;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z1;
                    this.$text = s;
                    this.$style = m0;
                    this.$colors = k00;
                    this.$maxLines = v;
                    this.$key = s1;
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
                    RadioButtonKt.RadioButton(this.$checked, this.$onClick, this.$modifier, this.$enabled, this.$text, this.$style, this.$colors, this.$maxLines, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void RadioButton(boolean z, a1.a a0, y y0, boolean z1, String s, m m0, k0 k00, int v, o o0, int v1, int v2) {
        k0 k01;
        String s2;
        y y2;
        int v4;
        m m1;
        String s3;
        boolean z3;
        int v5;
        k0 k02;
        m m2;
        k0 k03;
        String s1;
        boolean z2;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1703226720);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            y1 = y0;
        }
        else if((v1 & 0x180) == 0) {
            y1 = y0;
            v3 |= (((s)o1).changed(y1) ? 0x100 : 0x80);
        }
        else {
            y1 = y0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z2 = z1;
        }
        else if((v1 & 0xC00) == 0) {
            z2 = z1;
            v3 |= (((s)o1).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            s1 = s;
        }
        else if((v1 & 0x6000) == 0) {
            s1 = s;
            v3 |= (((s)o1).changed(s1) ? 0x4000 : 0x2000);
        }
        else {
            s1 = s;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(m0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    z2 = true;
                }
                if((v2 & 16) != 0) {
                    s1 = "";
                }
                if((v2 & 0x40) == 0) {
                    k03 = k00;
                }
                else {
                    k03 = l0.INSTANCE.colors(((s)o1), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x80) == 0) {
                    v4 = v;
                    v5 = v3;
                    k02 = k03;
                    s3 = s1;
                }
                else {
                    v5 = v3;
                    v4 = 0x7FFFFFFF;
                    s3 = s1;
                    k02 = k03;
                }
                m2 = (v2 & 0x20) == 0 ? m0 : null;
                z3 = z2;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                m2 = m0;
                k02 = k00;
                v4 = v;
                v5 = v3;
                z3 = z2;
                s3 = s1;
            }
            ((s)o1).endDefaults();
            RadioButtonKt.a(z, a0, y1, z3, s3, m2, k02, v4, ((s)o1), v5 & 0x1FFFFFE, 0);
            z2 = z3;
            s2 = s3;
            y2 = y1;
            k01 = k02;
            m1 = m2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            m1 = m0;
            v4 = v;
            y2 = y1;
            s2 = s1;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, y2, z2, s2, m1, k01, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final k0 $colors;
                final boolean $enabled;
                final int $maxLines;
                final y $modifier;
                final a1.a $onClick;
                final m $style;
                final String $text;

                {
                    this.$checked = z;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z1;
                    this.$text = s;
                    this.$style = m0;
                    this.$colors = k00;
                    this.$maxLines = v;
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
                    RadioButtonKt.RadioButton(this.$checked, this.$onClick, this.$modifier, this.$enabled, this.$text, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void a(boolean z, a1.a a0, y y0, boolean z1, String s, m m0, k0 k00, int v, o o0, int v1, int v2) {
        int v4;
        boolean z3;
        y y2;
        k0 k01;
        m m1;
        int v5;
        k0 k02;
        m m2;
        String s1;
        boolean z2;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(354884190);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            y1 = y0;
        }
        else if((v1 & 0x180) == 0) {
            y1 = y0;
            v3 |= (((s)o1).changed(y1) ? 0x100 : 0x80);
        }
        else {
            y1 = y0;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z2 = z1;
        }
        else if((v1 & 0xC00) == 0) {
            z2 = z1;
            v3 |= (((s)o1).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            s1 = s;
        }
        else if((v1 & 0x6000) == 0) {
            s1 = s;
            v3 |= (((s)o1).changed(s1) ? 0x4000 : 0x2000);
        }
        else {
            s1 = s;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(m0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o1).changed(k00) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            s s2 = (s)o1;
            s2.startDefaults();
            if((v1 & 1) == 0 || s2.getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    z2 = true;
                }
                if((v2 & 16) != 0) {
                    s1 = "";
                }
                m2 = (v2 & 0x20) == 0 ? m0 : null;
                k02 = (v2 & 0x40) == 0 ? k00 : l0.INSTANCE.colors(s2, 6);
                v5 = (v2 & 0x80) == 0 ? v : 0x7FFFFFFF;
            }
            else {
                s2.skipToGroupEnd();
                m2 = m0;
                k02 = k00;
                v5 = v;
            }
            s2.endDefaults();
            y y3 = !z2 || a0 == null ? y1 : b.clickable(y1, a0);
            s2.startReplaceableGroup(878504045);
            boolean z4 = s2.changed(k02);
            Object object0 = s2.rememberedValue();
            if(z4 || object0 == o.Companion.getEmpty()) {
                object0 = new RadioButtonKt.RadioButtonElement.1.1(k02);
                s2.updateRememberedValue(object0);
            }
            s2.endReplaceableGroup();
            s2.startReplaceableGroup(0xBD7CCD0A);
            s2.startReplaceableGroup(0x7076B8D0);
            if(!(s2.getApplier() instanceof androidx.glance.b)) {
                k.invalidApplier();
            }
            s2.startNode();
            if(s2.getInserting()) {
                s2.createNode(new RadioButtonKt.RadioButtonElement..inlined.GlanceNode.1(((a)object0)));
            }
            else {
                s2.useNode();
            }
            Updater.set-impl(s2, Boolean.valueOf(z), RadioButtonKt.RadioButtonElement.2.1.INSTANCE);
            Updater.set-impl(s2, y3, RadioButtonKt.RadioButtonElement.2.2.INSTANCE);
            Updater.set-impl(s2, Boolean.valueOf(z2), RadioButtonKt.RadioButtonElement.2.3.INSTANCE);
            Updater.set-impl(s2, s1, RadioButtonKt.RadioButtonElement.2.4.INSTANCE);
            Updater.set-impl(s2, m2, RadioButtonKt.RadioButtonElement.2.5.INSTANCE);
            Updater.set-impl(s2, k02, RadioButtonKt.RadioButtonElement.2.6.INSTANCE);
            RadioButtonKt.RadioButtonElement.2.7 radioButtonKt$RadioButtonElement$2$70 = RadioButtonKt.RadioButtonElement.2.7.INSTANCE;
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v5)) {
                s2.updateRememberedValue(v5);
                s2.apply(v5, radioButtonKt$RadioButtonElement$2$70);
            }
            s2.endNode();
            s2.endReplaceableGroup();
            s2.endReplaceableGroup();
            z3 = z2;
            m1 = m2;
            y2 = y1;
            v4 = v5;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            m1 = m0;
            k01 = k00;
            y2 = y1;
            z3 = z2;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new RadioButtonKt.RadioButtonElement.3(z, a0, y2, z3, s1, m1, k01, v4, v1, v2));
        }
    }

    public static final void access$RadioButtonElement(boolean z, a1.a a0, y y0, boolean z1, String s, m m0, k0 k00, int v, o o0, int v1, int v2) {
        RadioButtonKt.a(z, a0, y0, z1, s, m0, k00, v, o0, v1, v2);
    }

    public static final boolean isSelectableGroup(y y0) {
        return y0.any(androidx.glance.appwidget.RadioButtonKt.isSelectableGroup.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/glance/x;", "it", "", "invoke", "(Landroidx/glance/x;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.RadioButtonKt.isSelectableGroup.1 extends Lambda implements l {
            public static final androidx.glance.appwidget.RadioButtonKt.isSelectableGroup.1 INSTANCE;

            static {
                androidx.glance.appwidget.RadioButtonKt.isSelectableGroup.1.INSTANCE = new androidx.glance.appwidget.RadioButtonKt.isSelectableGroup.1();
            }

            public androidx.glance.appwidget.RadioButtonKt.isSelectableGroup.1() {
                super(1);
            }

            public final Boolean invoke(x x0) {
                return Boolean.valueOf(x0 instanceof x0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((x)object0));
            }
        }

    }

    public static final y selectableGroup(y y0) {
        return y0.then(x0.INSTANCE);
    }
}

