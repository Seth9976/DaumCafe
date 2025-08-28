package androidx.glance;

import U7.a;
import U7.p;
import a1.b;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.text.m;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class ButtonKt {
    public static final void Button(String s, a a0, y y0, boolean z, m m0, h h0, int v, o o0, int v1, int v2) {
        m m2;
        boolean z2;
        y y1;
        h h1;
        int v6;
        int v5;
        y y2;
        h h2;
        h h3;
        int v4;
        m m1;
        boolean z1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-650085672);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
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
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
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
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(h0) ? 0x10000 : 0x20000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
            v4 = v;
        }
        else if((0x180000 & v1) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x100000 : 0x80000);
        }
        else {
            v4 = v;
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y2 = (v2 & 4) == 0 ? y0 : y.Companion;
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                if((v2 & 0x20) == 0) {
                    h3 = h0;
                }
                else {
                    h3 = i.INSTANCE.buttonColors(null, null, ((s)o1), 0x180, 3);
                    v3 &= 0xFFF8FFFF;
                }
                if((v2 & 0x40) == 0) {
                    v6 = v3;
                    h2 = h3;
                    z2 = z1;
                    m2 = m1;
                    v5 = v4;
                }
                else {
                    h2 = h3;
                    v5 = 0x7FFFFFFF;
                    m2 = m1;
                    v6 = v3;
                    z2 = z1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                h2 = h0;
                y2 = y0;
                m2 = m1;
                v5 = v4;
                v6 = v3;
                z2 = z1;
            }
            ((s)o1).endDefaults();
            ButtonKt.ButtonElement(s, a1.i.action(null, a0, ((s)o1), v6 & 0x70, 1), y2, z2, m2, h2, v5, ((s)o1), v6 & 0x3FFF8E, 0);
            y1 = y2;
            h1 = h2;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            h1 = h0;
            y1 = y0;
            z2 = z1;
            m2 = m1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, y1, z2, m2, h1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final h $colors;
                final boolean $enabled;
                final int $maxLines;
                final y $modifier;
                final a $onClick;
                final m $style;
                final String $text;

                {
                    this.$text = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$style = m0;
                    this.$colors = h0;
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
                    ButtonKt.Button(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void Button(String s, a a0, y y0, boolean z, m m0, h h0, int v, String s1, o o0, int v1, int v2) {
        String s2;
        boolean z2;
        y y2;
        int v4;
        h h1;
        String s3;
        m m1;
        boolean z1;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xBDA0013F);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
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
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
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
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(h0) ? 0x10000 : 0x20000);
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
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                if((v2 & 0x20) == 0) {
                    h1 = h0;
                }
                else {
                    h1 = i.INSTANCE.buttonColors(null, null, ((s)o1), 0x180, 3);
                    v3 &= 0xFFF8FFFF;
                }
                v4 = (v2 & 0x40) == 0 ? v : 0x7FFFFFFF;
                s3 = (v2 & 0x80) == 0 ? s1 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                h1 = h0;
                v4 = v;
                s3 = s1;
            }
            ((s)o1).endDefaults();
            ButtonKt.ButtonElement(s, a1.i.action(s3, a0, ((s)o1), v3 >> 21 & 14 | v3 & 0x70, 0), y1, z1, m1, h1, v4, ((s)o1), v3 & 0x3FFF8E, 0);
            z2 = z1;
            y2 = y1;
            s2 = s3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            h1 = h0;
            v4 = v;
            y2 = y1;
            z2 = z1;
            s2 = s1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, y2, z2, m1, h1, v4, s2, v1, v2) {
                final int $$changed;
                final int $$default;
                final h $colors;
                final boolean $enabled;
                final String $key;
                final int $maxLines;
                final y $modifier;
                final a $onClick;
                final m $style;
                final String $text;

                {
                    this.$text = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$style = m0;
                    this.$colors = h0;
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
                    ButtonKt.Button(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$style, this.$colors, this.$maxLines, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void Button(String s, a1.a a0, y y0, boolean z, m m0, h h0, int v, o o0, int v1, int v2) {
        int v4;
        m m2;
        boolean z2;
        y y1;
        h h1;
        y y2;
        int v5;
        m m3;
        boolean z3;
        h h2;
        m m1;
        boolean z1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x4E261FC);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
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
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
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
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(h0) ? 0x10000 : 0x20000);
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
                y y3 = (v2 & 4) == 0 ? y0 : y.Companion;
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    m1 = null;
                }
                if((v2 & 0x20) != 0) {
                    h0 = i.INSTANCE.buttonColors(null, null, ((s)o1), 0x180, 3);
                    v3 &= 0xFFF8FFFF;
                }
                if((v2 & 0x40) == 0) {
                    h2 = h0;
                    z3 = z1;
                    m3 = m1;
                    v5 = v;
                    y2 = y3;
                }
                else {
                    h2 = h0;
                    y2 = y3;
                    v5 = 0x7FFFFFFF;
                    z3 = z1;
                    m3 = m1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                h2 = h0;
                z3 = z1;
                m3 = m1;
                v5 = v;
                y2 = y0;
            }
            ((s)o1).endDefaults();
            ButtonKt.ButtonElement(s, a0, y2, z3, m3, h2, v5, ((s)o1), v3 & 0x3FFFFE, 0);
            y1 = y2;
            z2 = z3;
            m2 = m3;
            h1 = h2;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            h1 = h0;
            y1 = y0;
            z2 = z1;
            m2 = m1;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, y1, z2, m2, h1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final h $colors;
                final boolean $enabled;
                final int $maxLines;
                final y $modifier;
                final a1.a $onClick;
                final m $style;
                final String $text;

                {
                    this.$text = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$style = m0;
                    this.$colors = h0;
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
                    ButtonKt.Button(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void ButtonElement(String s, a1.a a0, y y0, boolean z, m m0, h h0, int v, o o0, int v1, int v2) {
        m m1;
        boolean z1;
        y y1;
        h h1;
        m m3;
        y y3;
        m m2;
        h h2;
        int v5;
        boolean z2;
        int v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x1E403A18);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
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
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(m0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(h0) ? 0x10000 : 0x20000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
            v4 = v;
        }
        else if((0x180000 & v1) == 0) {
            v4 = v;
            v3 |= (((s)o1).changed(v4) ? 0x100000 : 0x80000);
        }
        else {
            v4 = v;
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y1 = (v2 & 4) == 0 ? y0 : y.Companion;
                z2 = (v2 & 8) == 0 ? z : true;
                if((v2 & 0x20) != 0) {
                    h0 = i.INSTANCE.buttonColors(null, null, ((s)o1), 0x180, 3);
                }
                v5 = (v2 & 0x40) == 0 ? v4 : 0x7FFFFFFF;
                h2 = h0;
                m2 = (v2 & 16) == 0 ? m0 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                y1 = y0;
                z2 = z;
                v5 = v4;
                h2 = h0;
                m2 = m0;
            }
            ((s)o1).endDefaults();
            y y2 = c.background((z2 ? b.clickable(y1, a0) : y1), h2.getBackgroundColor());
            if(m2 == null) {
                y3 = y2;
                m3 = new m(h2.getContentColor(), null, null, null, null, null, null, 0x7E, null);
            }
            else {
                y3 = y2;
                m3 = m.copy-KmPxOYk$default(m2, h2.getContentColor(), null, null, null, null, null, null, 0x7E, null);
                if(m3 == null) {
                    m3 = new m(h2.getContentColor(), null, null, null, null, null, null, 0x7E, null);
                }
            }
            androidx.glance.ButtonKt.ButtonElement.1 buttonKt$ButtonElement$10 = androidx.glance.ButtonKt.ButtonElement.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof androidx.glance.b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new GlanceNodeKt.GlanceNode..inlined.ComposeNode.1(buttonKt$ButtonElement$10));
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, s, androidx.glance.ButtonKt.ButtonElement.2.1.INSTANCE);
            Updater.set-impl(o2, y3, androidx.glance.ButtonKt.ButtonElement.2.2.INSTANCE);
            Updater.set-impl(o2, m3, androidx.glance.ButtonKt.ButtonElement.2.3.INSTANCE);
            Updater.set-impl(o2, h2, androidx.glance.ButtonKt.ButtonElement.2.4.INSTANCE);
            Updater.set-impl(o2, Boolean.valueOf(z2), androidx.glance.ButtonKt.ButtonElement.2.5.INSTANCE);
            androidx.glance.ButtonKt.ButtonElement.2.6 buttonKt$ButtonElement$2$60 = androidx.glance.ButtonKt.ButtonElement.2.6.INSTANCE;
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v5)) {
                ((s)o2).updateRememberedValue(v5);
                ((s)o2).apply(v5, buttonKt$ButtonElement$2$60);
            }
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
            z1 = z2;
            v4 = v5;
            h1 = h2;
            m1 = m2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            h1 = h0;
            y1 = y0;
            z1 = z;
            m1 = m0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, y1, z1, m1, h1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final h $colors;
                final boolean $enabled;
                final int $maxLines;
                final y $modifier;
                final a1.a $onClick;
                final m $style;
                final String $text;

                {
                    this.$text = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$style = m0;
                    this.$colors = h0;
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
                    ButtonKt.ButtonElement(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$style, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.ButtonKt.ButtonElement.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.ButtonKt.ButtonElement.1 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.1.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.1();
            }

            public androidx.glance.ButtonKt.ButtonElement.1() {
                super(0, androidx.glance.o.class, "<init>", "<init>()V", 0);
            }

            public final androidx.glance.o invoke() {
                return new androidx.glance.o();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/o;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/o;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ButtonKt.ButtonElement.2.1 extends Lambda implements p {
            public static final androidx.glance.ButtonKt.ButtonElement.2.1 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.2.1.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.2.1();
            }

            public androidx.glance.ButtonKt.ButtonElement.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.o)object0), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.o o0, String s) {
                o0.setText(s);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/o;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/o;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ButtonKt.ButtonElement.2.2 extends Lambda implements p {
            public static final androidx.glance.ButtonKt.ButtonElement.2.2 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.2.2.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.2.2();
            }

            public androidx.glance.ButtonKt.ButtonElement.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.o)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.o o0, y y0) {
                o0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/o;", "Landroidx/glance/text/m;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/o;Landroidx/glance/text/m;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ButtonKt.ButtonElement.2.3 extends Lambda implements p {
            public static final androidx.glance.ButtonKt.ButtonElement.2.3 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.2.3.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.2.3();
            }

            public androidx.glance.ButtonKt.ButtonElement.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.o)object0), ((m)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.o o0, m m0) {
                o0.setStyle(m0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/o;", "Landroidx/glance/h;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/o;Landroidx/glance/h;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ButtonKt.ButtonElement.2.4 extends Lambda implements p {
            public static final androidx.glance.ButtonKt.ButtonElement.2.4 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.2.4.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.2.4();
            }

            public androidx.glance.ButtonKt.ButtonElement.2.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.o)object0), ((h)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.o o0, h h0) {
                o0.setColors(h0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/o;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/o;Z)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ButtonKt.ButtonElement.2.5 extends Lambda implements p {
            public static final androidx.glance.ButtonKt.ButtonElement.2.5 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.2.5.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.2.5();
            }

            public androidx.glance.ButtonKt.ButtonElement.2.5() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.o)object0), ((Boolean)object1).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.o o0, boolean z) {
                o0.setEnabled(z);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/o;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.ButtonKt.ButtonElement.2.6 extends Lambda implements p {
            public static final androidx.glance.ButtonKt.ButtonElement.2.6 INSTANCE;

            static {
                androidx.glance.ButtonKt.ButtonElement.2.6.INSTANCE = new androidx.glance.ButtonKt.ButtonElement.2.6();
            }

            public androidx.glance.ButtonKt.ButtonElement.2.6() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.o o0, int v) {
                o0.setMaxLines(v);
            }
        }

    }

    public static final androidx.glance.text.a toEmittableText(androidx.glance.o o0) {
        androidx.glance.text.a a0 = new androidx.glance.text.a();
        a0.setModifier(o0.getModifier());
        a0.setText(o0.getText());
        a0.setStyle(o0.getStyle());
        a0.setMaxLines(o0.getMaxLines());
        return a0;
    }
}

