package androidx.glance.appwidget;

import U7.a;
import U7.p;
import a1.c;
import a1.i;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.appwidget.action.g;
import androidx.glance.b;
import androidx.glance.text.m;
import androidx.glance.y;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class SwitchKt {
    public static final void Switch(boolean z, a a0, y y0, String s, m m0, D0 d00, int v, o o0, int v1, int v2) {
        int v5;
        D0 d02;
        m m2;
        String s2;
        y y2;
        String s3;
        int v7;
        int v6;
        int v4;
        D0 d01;
        m m1;
        String s1;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x3A8F3A1B);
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
            s1 = s;
        }
        else if((v1 & 0xC00) == 0) {
            s1 = s;
            v3 |= (((s)o1).changed(s1) ? 0x800 : 0x400);
        }
        else {
            s1 = s;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            m1 = m0;
        }
        else if((v1 & 0x6000) == 0) {
            m1 = m0;
            v3 |= (((s)o1).changed(m1) ? 0x4000 : 0x2000);
        }
        else {
            m1 = m0;
        }
        if((0x30000 & v1) == 0) {
            if((v2 & 0x20) == 0) {
                d01 = d00;
                v4 = ((s)o1).changed(d01) ? 0x20000 : 0x10000;
            }
            else {
                d01 = d00;
                v4 = 0x10000;
            }
            v3 |= v4;
        }
        else {
            d01 = d00;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    s1 = "";
                }
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                    d01 = F0.INSTANCE.colors(((s)o1), 6);
                }
                if((v2 & 0x40) == 0) {
                label_85:
                    v6 = v3;
                    s3 = s1;
                    m2 = m1;
                    d02 = d01;
                    v7 = v;
                }
                else {
                    v6 = v3;
                    v7 = 0x7FFFFFFF;
                    s3 = s1;
                    m2 = m1;
                    d02 = d01;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                goto label_85;
            }
            ((s)o1).endDefaults();
            SwitchKt.a(z, i.action(null, a0, ((s)o1), v6 & 0x70, 1), y1, s3, m2, d02, v7, ((s)o1), v6 & 0x3FFF8E, 0);
            s2 = s3;
            y2 = y1;
            v5 = v7;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y2 = y1;
            s2 = s1;
            m2 = m1;
            d02 = d01;
            v5 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, y2, s2, m2, d02, v5, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final D0 $colors;
                final int $maxLines;
                final y $modifier;
                final a $onCheckedChange;
                final m $style;
                final String $text;

                {
                    this.$checked = z;
                    this.$onCheckedChange = a0;
                    this.$modifier = y0;
                    this.$text = s;
                    this.$style = m0;
                    this.$colors = d00;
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
                    SwitchKt.Switch(this.$checked, this.$onCheckedChange, this.$modifier, this.$text, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void Switch(boolean z, a a0, y y0, String s, m m0, D0 d00, int v, String s1, o o0, int v1, int v2) {
        int v4;
        D0 d01;
        m m2;
        String s4;
        y y2;
        String s3;
        D0 d02;
        m m3;
        int v5;
        m m1;
        String s2;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x2F64D28A);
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
            s2 = s;
        }
        else if((v1 & 0xC00) == 0) {
            s2 = s;
            v3 |= (((s)o1).changed(s2) ? 0x800 : 0x400);
        }
        else {
            s2 = s;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            m1 = m0;
        }
        else if((v1 & 0x6000) == 0) {
            m1 = m0;
            v3 |= (((s)o1).changed(m1) ? 0x4000 : 0x2000);
        }
        else {
            m1 = m0;
        }
        if((0x30000 & v1) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(d00) ? 0x10000 : 0x20000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v3) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    s2 = "";
                }
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                if((v2 & 0x20) == 0) {
                    d02 = d00;
                }
                else {
                    d02 = F0.INSTANCE.colors(((s)o1), 6);
                    v3 &= 0xFFF8FFFF;
                }
                v5 = (v2 & 0x40) == 0 ? v : 0x7FFFFFFF;
                s3 = (v2 & 0x80) == 0 ? s1 : null;
                m3 = m1;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                v5 = v;
                s3 = s1;
                m3 = m1;
                d02 = d00;
            }
            ((s)o1).endDefaults();
            SwitchKt.a(z, i.action(s3, a0, ((s)o1), v3 >> 21 & 14 | v3 & 0x70, 0), y1, s2, m3, d02, v5, ((s)o1), v3 & 0x3FFF8E, 0);
            s4 = s2;
            y2 = y1;
            v4 = v5;
            d01 = d02;
            m2 = m3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s3 = s1;
            y2 = y1;
            s4 = s2;
            m2 = m1;
            d01 = d00;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, y2, s4, m2, d01, v4, s3, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final D0 $colors;
                final String $key;
                final int $maxLines;
                final y $modifier;
                final a $onCheckedChange;
                final m $style;
                final String $text;

                {
                    this.$checked = z;
                    this.$onCheckedChange = a0;
                    this.$modifier = y0;
                    this.$text = s;
                    this.$style = m0;
                    this.$colors = d00;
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
                    SwitchKt.Switch(this.$checked, this.$onCheckedChange, this.$modifier, this.$text, this.$style, this.$colors, this.$maxLines, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void Switch(boolean z, a1.a a0, y y0, String s, m m0, D0 d00, int v, o o0, int v1, int v2) {
        D0 d02;
        String s2;
        m m2;
        String s3;
        int v7;
        int v6;
        int v5;
        int v4;
        D0 d01;
        m m1;
        String s1;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xF8785029);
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
            s1 = s;
        }
        else if((v1 & 0xC00) == 0) {
            s1 = s;
            v3 |= (((s)o1).changed(s1) ? 0x800 : 0x400);
        }
        else {
            s1 = s;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            m1 = m0;
        }
        else if((v1 & 0x6000) == 0) {
            m1 = m0;
            v3 |= (((s)o1).changed(m1) ? 0x4000 : 0x2000);
        }
        else {
            m1 = m0;
        }
        if((0x30000 & v1) == 0) {
            if((v2 & 0x20) == 0) {
                d01 = d00;
                v4 = ((s)o1).changed(d01) ? 0x20000 : 0x10000;
            }
            else {
                d01 = d00;
                v4 = 0x10000;
            }
            v3 |= v4;
        }
        else {
            d01 = d00;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
            v5 = v;
        }
        else if((0x180000 & v1) == 0) {
            v5 = v;
            v3 |= (((s)o1).changed(v5) ? 0x100000 : 0x80000);
        }
        else {
            v5 = v;
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    s1 = "";
                }
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                    d01 = F0.INSTANCE.colors(((s)o1), 6);
                }
                if((v2 & 0x40) == 0) {
                label_86:
                    v6 = v3;
                    s3 = s1;
                    m2 = m1;
                    d02 = d01;
                    v7 = v5;
                }
                else {
                    v6 = v3;
                    v7 = 0x7FFFFFFF;
                    s3 = s1;
                    m2 = m1;
                    d02 = d01;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                goto label_86;
            }
            ((s)o1).endDefaults();
            SwitchKt.a(z, a0, y1, s3, m2, d02, v7, ((s)o1), v6 & 0x3FFFFE, 0);
            m1 = m2;
            v5 = v7;
            s2 = s3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s2 = s1;
            d02 = d01;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, y1, s2, m1, d02, v5, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final D0 $colors;
                final int $maxLines;
                final y $modifier;
                final a1.a $onCheckedChange;
                final m $style;
                final String $text;

                {
                    this.$checked = z;
                    this.$onCheckedChange = a0;
                    this.$modifier = y0;
                    this.$text = s;
                    this.$style = m0;
                    this.$colors = d00;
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
                    SwitchKt.Switch(this.$checked, this.$onCheckedChange, this.$modifier, this.$text, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void a(boolean z, a1.a a0, y y0, String s, m m0, D0 d00, int v, o o0, int v1, int v2) {
        D0 d01;
        m m2;
        String s1;
        y y1;
        int v4;
        D0 d02;
        String s3;
        y y2;
        int v5;
        m m1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x29AEA801);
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
            v3 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            m1 = m0;
        }
        else if((v1 & 0x6000) == 0) {
            m1 = m0;
            v3 |= (((s)o1).changed(m1) ? 0x4000 : 0x2000);
        }
        else {
            m1 = m0;
        }
        if((0x30000 & v1) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(d00) ? 0x10000 : 0x20000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            s s2 = (s)o1;
            s2.startDefaults();
            if((v1 & 1) == 0 || s2.getDefaultsInvalid()) {
                y2 = (v2 & 4) == 0 ? y0 : y.Companion;
                s3 = (v2 & 8) == 0 ? s : "";
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                d02 = (v2 & 0x20) == 0 ? d00 : F0.INSTANCE.colors(s2, 6);
                v5 = (v2 & 0x40) == 0 ? v : 0x7FFFFFFF;
            }
            else {
                s2.skipToGroupEnd();
                v5 = v;
                y2 = y0;
                s3 = s;
                d02 = d00;
            }
            s2.endDefaults();
            y y3 = a0 == null ? y2 : y2.then(new c(new g(a0, z), 0, 2, null));
            s2.startReplaceableGroup(0xF0DFE2C5);
            boolean z1 = s2.changed(d02);
            Object object0 = s2.rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new SwitchKt.SwitchElement.1.1(d02);
                s2.updateRememberedValue(object0);
            }
            s2.endReplaceableGroup();
            s2.startReplaceableGroup(0xBD7CCD0A);
            s2.startReplaceableGroup(0x7076B8D0);
            if(!(s2.getApplier() instanceof b)) {
                k.invalidApplier();
            }
            s2.startNode();
            if(s2.getInserting()) {
                s2.createNode(new SwitchKt.SwitchElement..inlined.GlanceNode.1(((a)object0)));
            }
            else {
                s2.useNode();
            }
            Updater.set-impl(s2, Boolean.valueOf(z), SwitchKt.SwitchElement.2.1.INSTANCE);
            Updater.set-impl(s2, s3, SwitchKt.SwitchElement.2.2.INSTANCE);
            Updater.set-impl(s2, y3, SwitchKt.SwitchElement.2.3.INSTANCE);
            Updater.set-impl(s2, m1, SwitchKt.SwitchElement.2.4.INSTANCE);
            Updater.set-impl(s2, d02, SwitchKt.SwitchElement.2.5.INSTANCE);
            SwitchKt.SwitchElement.2.6 switchKt$SwitchElement$2$60 = SwitchKt.SwitchElement.2.6.INSTANCE;
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v5)) {
                s2.updateRememberedValue(v5);
                s2.apply(v5, switchKt$SwitchElement$2$60);
            }
            s2.endNode();
            s2.endReplaceableGroup();
            s2.endReplaceableGroup();
            y1 = y2;
            s1 = s3;
            d01 = d02;
            v4 = v5;
            m2 = m1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v4 = v;
            y1 = y0;
            s1 = s;
            m2 = m1;
            d01 = d00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SwitchKt.SwitchElement.3(z, a0, y1, s1, m2, d01, v4, v1, v2));
        }
    }

    public static final void access$SwitchElement(boolean z, a1.a a0, y y0, String s, m m0, D0 d00, int v, o o0, int v1, int v2) {
        SwitchKt.a(z, a0, y0, s, m0, d00, v, o0, v1, v2);
    }
}

