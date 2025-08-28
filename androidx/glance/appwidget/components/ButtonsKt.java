package androidx.glance.appwidget.components;

import U7.a;
import U7.p;
import a1.b;
import a1.i;
import android.os.Build.VERSION;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.B;
import androidx.glance.ImageKt;
import androidx.glance.appwidget.f0;
import androidx.glance.appwidget.g0;
import androidx.glance.appwidget.g;
import androidx.glance.c;
import androidx.glance.h;
import androidx.glance.k;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.f;
import androidx.glance.layout.v;
import androidx.glance.y;
import androidx.glance.z;
import kotlin.L;

public abstract class ButtonsKt {
    public static final void CircleIconButton(B b0, String s, a a0, y y0, boolean z, f1.a a1, f1.a a2, String s1, o o0, int v, int v1) {
        f1.a a4;
        boolean z1;
        y y1;
        String s2;
        f1.a a5;
        int v4;
        String s3;
        f1.a a6;
        int v3;
        f1.a a3;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x85766FE5);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(y0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o1).changed(a1) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                a3 = a2;
                v3 = ((s)o1).changed(a3) ? 0x100000 : 0x80000;
            }
            else {
                a3 = a2;
                v3 = 0x80000;
            }
            v2 |= v3;
        }
        else {
            a3 = a2;
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y1 = (v1 & 8) == 0 ? y0 : y.Companion;
                z1 = (v1 & 16) == 0 ? z : true;
                if((v1 & 0x20) == 0) {
                    a4 = a1;
                }
                else {
                    a4 = z.INSTANCE.getColors(((s)o1), z.$stable).getBackground();
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    a6 = a3;
                }
                else {
                    a6 = z.INSTANCE.getColors(((s)o1), z.$stable).getOnSurface();
                    v2 &= 0xFFC7FFFF;
                }
                s3 = (v1 & 0x80) == 0 ? s1 : null;
                v4 = v2;
                a5 = a6;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                s3 = s1;
                v4 = v2;
                y1 = y0;
                z1 = z;
                a4 = a1;
                a5 = a3;
            }
            ((s)o1).endDefaults();
            s2 = s3;
            ButtonsKt.CircleIconButton(b0, s, i.action(s3, a0, ((s)o1), v4 >> 21 & 14 | v4 >> 3 & 0x70, 0), y1, z1, a4, a5, ((s)o1), v4 & 0x3FFC7E, 0);
            a3 = a5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s2 = s1;
            y1 = y0;
            z1 = z;
            a4 = a1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, s, a0, y1, z1, a4, a3, s2, v, v1) {
                final int $$changed;
                final int $$default;
                final f1.a $backgroundColor;
                final f1.a $contentColor;
                final String $contentDescription;
                final boolean $enabled;
                final B $imageProvider;
                final String $key;
                final y $modifier;
                final a $onClick;

                {
                    this.$imageProvider = b0;
                    this.$contentDescription = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$backgroundColor = a1;
                    this.$contentColor = a2;
                    this.$key = s1;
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
                    ButtonsKt.CircleIconButton(this.$imageProvider, this.$contentDescription, this.$onClick, this.$modifier, this.$enabled, this.$backgroundColor, this.$contentColor, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void CircleIconButton(B b0, String s, a1.a a0, y y0, boolean z, f1.a a1, f1.a a2, o o0, int v, int v1) {
        f1.a a5;
        y y2;
        boolean z2;
        f1.a a6;
        int v4;
        f1.a a4;
        int v3;
        f1.a a3;
        boolean z1;
        y y1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x22CE5AA0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            y1 = y0;
        }
        else if((v & 0xC00) == 0) {
            y1 = y0;
            v2 |= (((s)o1).changed(y1) ? 0x800 : 0x400);
        }
        else {
            y1 = y0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z1 = z;
        }
        else if((v & 0x6000) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        else {
            z1 = z;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                a3 = a1;
                v3 = ((s)o1).changed(a3) ? 0x20000 : 0x10000;
            }
            else {
                a3 = a1;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            a3 = a1;
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                a4 = a2;
                v4 = ((s)o1).changed(a4) ? 0x100000 : 0x80000;
            }
            else {
                a4 = a2;
                v4 = 0x80000;
            }
            v2 |= v4;
        }
        else {
            a4 = a2;
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 8) != 0) {
                    y1 = y.Companion;
                }
                if((v1 & 16) != 0) {
                    z1 = true;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    a3 = z.INSTANCE.getColors(((s)o1), z.$stable).getBackground();
                }
                if((v1 & 0x40) == 0) {
                label_85:
                    z2 = z1;
                    a5 = a3;
                    a6 = a4;
                }
                else {
                    v2 &= 0xFFC7FFFF;
                    a6 = z.INSTANCE.getColors(((s)o1), z.$stable).getOnSurface();
                    z2 = z1;
                    a5 = a3;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                goto label_85;
            }
            ((s)o1).endDefaults();
            ButtonsKt.a(b0, s, a6, a5, IconButtonShape.Circle, a0, y1, z2, ((s)o1), v2 & 14 | 0x6000 | v2 & 0x70 | v2 >> 12 & 0x380 | v2 >> 6 & 0x1C00 | 0x70000 & v2 << 9 | 0x380000 & v2 << 9 | v2 << 9 & 0x1C00000);
            z1 = z2;
            a4 = a6;
            y2 = y1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y2 = y1;
            a5 = a3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, s, a0, y2, z1, a5, a4, v, v1) {
                final int $$changed;
                final int $$default;
                final f1.a $backgroundColor;
                final f1.a $contentColor;
                final String $contentDescription;
                final boolean $enabled;
                final B $imageProvider;
                final y $modifier;
                final a1.a $onClick;

                {
                    this.$imageProvider = b0;
                    this.$contentDescription = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$backgroundColor = a1;
                    this.$contentColor = a2;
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
                    ButtonsKt.CircleIconButton(this.$imageProvider, this.$contentDescription, this.$onClick, this.$modifier, this.$enabled, this.$backgroundColor, this.$contentColor, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void FilledButton(String s, a a0, y y0, boolean z, B b0, h h0, int v, String s1, o o0, int v1, int v2) {
        String s2;
        boolean z2;
        y y2;
        int v4;
        h h1;
        String s3;
        B b1;
        boolean z1;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(2020625259);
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
            b1 = b0;
        }
        else if((v1 & 0x6000) == 0) {
            b1 = b0;
            v3 |= (((s)o1).changed(b1) ? 0x4000 : 0x2000);
        }
        else {
            b1 = b0;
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
                    b1 = null;
                }
                if((v2 & 0x20) == 0) {
                    h1 = h0;
                }
                else {
                    h1 = androidx.glance.i.INSTANCE.buttonColors(null, null, ((s)o1), androidx.glance.i.$stable << 6, 3);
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
            ButtonsKt.FilledButton(s, i.action(s3, a0, ((s)o1), v3 >> 21 & 14 | v3 & 0x70, 0), y1, z1, b1, h1, v4, ((s)o1), 0xFF8E & v3 | h.$stable << 15 | 0x70000 & v3 | v3 & 0x380000, 0);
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
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, y2, z2, b1, h1, v4, s2, v1, v2) {
                final int $$changed;
                final int $$default;
                final h $colors;
                final boolean $enabled;
                final B $icon;
                final String $key;
                final int $maxLines;
                final y $modifier;
                final a $onClick;
                final String $text;

                {
                    this.$text = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$icon = b0;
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
                    ButtonsKt.FilledButton(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$icon, this.$colors, this.$maxLines, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void FilledButton(String s, a1.a a0, y y0, boolean z, B b0, h h0, int v, o o0, int v1, int v2) {
        B b2;
        y y2;
        h h1;
        y y3;
        int v5;
        int v4;
        B b1;
        boolean z1;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xEC89D418);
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
            b1 = b0;
        }
        else if((v1 & 0x6000) == 0) {
            b1 = b0;
            v3 |= (((s)o1).changed(b1) ? 0x4000 : 0x2000);
        }
        else {
            b1 = b0;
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
                if((v2 & 4) != 0) {
                    y1 = y.Companion;
                }
                if((v2 & 8) != 0) {
                    z1 = true;
                }
                if((v2 & 16) != 0) {
                    b1 = null;
                }
                if((v2 & 0x20) != 0) {
                    h0 = androidx.glance.i.INSTANCE.buttonColors(null, null, ((s)o1), androidx.glance.i.$stable << 6, 3);
                    v3 &= 0xFFF8FFFF;
                }
                if((v2 & 0x40) == 0) {
                label_75:
                    h1 = h0;
                    y3 = y1;
                    b2 = b1;
                    v5 = v4;
                }
                else {
                    h1 = h0;
                    v5 = 0x7FFFFFFF;
                    y3 = y1;
                    b2 = b1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                goto label_75;
            }
            ((s)o1).endDefaults();
            ButtonsKt.b(s, a0, y3, z1, b2, h1.getContentColor(), g0.glance_component_btn_filled, h1.getBackgroundColor(), v5, ((s)o1), 0xFFFE & v3 | v3 << 6 & 0xE000000, 0);
            v4 = v5;
            y2 = y3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            h1 = h0;
            y2 = y1;
            b2 = b1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, y2, z1, b2, h1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final h $colors;
                final boolean $enabled;
                final B $icon;
                final int $maxLines;
                final y $modifier;
                final a1.a $onClick;
                final String $text;

                {
                    this.$text = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$icon = b0;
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
                    ButtonsKt.FilledButton(this.$text, this.$onClick, this.$modifier, this.$enabled, this.$icon, this.$colors, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void OutlineButton(String s, f1.a a0, a a1, y y0, boolean z, B b0, int v, String s1, o o0, int v1, int v2) {
        String s2;
        boolean z1;
        y y2;
        int v4;
        B b1;
        y y1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x570FB4BD);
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
            v3 |= (((s)o1).changed(a1) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            y1 = y0;
        }
        else if((v1 & 0xC00) == 0) {
            y1 = y0;
            v3 |= (((s)o1).changed(y1) ? 0x800 : 0x400);
        }
        else {
            y1 = y0;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
            b1 = b0;
        }
        else if((0x30000 & v1) == 0) {
            b1 = b0;
            v3 |= (((s)o1).changed(b1) ? 0x20000 : 0x10000);
        }
        else {
            b1 = b0;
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
            if((v2 & 8) != 0) {
                y1 = y.Companion;
            }
            boolean z2 = (v2 & 16) == 0 ? z : true;
            String s3 = null;
            B b2 = (v2 & 0x20) == 0 ? b1 : null;
            v4 = (v2 & 0x40) == 0 ? v : 0x7FFFFFFF;
            if((v2 & 0x80) == 0) {
                s3 = s1;
            }
            ButtonsKt.OutlineButton(s, a0, i.action(s3, a1, o1, v3 >> 21 & 14 | v3 >> 3 & 0x70, 0), y1, z2, b2, v4, o1, v3 & 0x3FFC7E, 0);
            b1 = b2;
            z1 = z2;
            s2 = s3;
            y2 = y1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v4 = v;
            y2 = y1;
            z1 = z;
            s2 = s1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, a1, y2, z1, b1, v4, s2, v1, v2) {
                final int $$changed;
                final int $$default;
                final f1.a $contentColor;
                final boolean $enabled;
                final B $icon;
                final String $key;
                final int $maxLines;
                final y $modifier;
                final a $onClick;
                final String $text;

                {
                    this.$text = s;
                    this.$contentColor = a0;
                    this.$onClick = a1;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$icon = b0;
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
                    ButtonsKt.OutlineButton(this.$text, this.$contentColor, this.$onClick, this.$modifier, this.$enabled, this.$icon, this.$maxLines, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void OutlineButton(String s, f1.a a0, a1.a a1, y y0, boolean z, B b0, int v, o o0, int v1, int v2) {
        B b1;
        y y1;
        int v4;
        boolean z1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x4D3204FE);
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
            v3 |= (((s)o1).changed(a1) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(y0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            z1 = z;
        }
        else if((v1 & 0x6000) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        else {
            z1 = z;
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(b0) ? 0x20000 : 0x10000);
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
            y y2 = (v2 & 8) == 0 ? y0 : y.Companion;
            boolean z2 = (v2 & 16) == 0 ? z1 : true;
            b1 = (v2 & 0x20) == 0 ? b0 : null;
            int v5 = (v2 & 0x40) == 0 ? v4 : 0x7FFFFFFF;
            ButtonsKt.b(s, a1, y2, z2, b1, a0, g0.glance_component_btn_outline, a0, v5, o1, v3 & 14 | v3 >> 3 & 0x70 | v3 >> 3 & 0x380 | v3 >> 3 & 0x1C00 | v3 >> 3 & 0xE000 | v3 << 12 & 0x70000 | v3 << 18 & 0x1C00000 | v3 << 6 & 0xE000000, 0);
            z1 = z2;
            v4 = v5;
            y1 = y2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y1 = y0;
            b1 = b0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, a0, a1, y1, z1, b1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final f1.a $contentColor;
                final boolean $enabled;
                final B $icon;
                final int $maxLines;
                final y $modifier;
                final a1.a $onClick;
                final String $text;

                {
                    this.$text = s;
                    this.$contentColor = a0;
                    this.$onClick = a1;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$icon = b0;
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
                    ButtonsKt.OutlineButton(this.$text, this.$contentColor, this.$onClick, this.$modifier, this.$enabled, this.$icon, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void SquareIconButton(B b0, String s, a a0, y y0, boolean z, f1.a a1, f1.a a2, String s1, o o0, int v, int v1) {
        f1.a a4;
        boolean z1;
        y y1;
        String s2;
        f1.a a5;
        int v4;
        String s3;
        f1.a a6;
        int v3;
        f1.a a3;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x73802138);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(y0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o1).changed(a1) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                a3 = a2;
                v3 = ((s)o1).changed(a3) ? 0x100000 : 0x80000;
            }
            else {
                a3 = a2;
                v3 = 0x80000;
            }
            v2 |= v3;
        }
        else {
            a3 = a2;
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y1 = (v1 & 8) == 0 ? y0 : y.Companion;
                z1 = (v1 & 16) == 0 ? z : true;
                if((v1 & 0x20) == 0) {
                    a4 = a1;
                }
                else {
                    a4 = z.INSTANCE.getColors(((s)o1), z.$stable).getPrimary();
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    a6 = a3;
                }
                else {
                    a6 = z.INSTANCE.getColors(((s)o1), z.$stable).getOnPrimary();
                    v2 &= 0xFFC7FFFF;
                }
                s3 = (v1 & 0x80) == 0 ? s1 : null;
                v4 = v2;
                a5 = a6;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                s3 = s1;
                v4 = v2;
                y1 = y0;
                z1 = z;
                a4 = a1;
                a5 = a3;
            }
            ((s)o1).endDefaults();
            s2 = s3;
            ButtonsKt.SquareIconButton(b0, s, i.action(s3, a0, ((s)o1), v4 >> 21 & 14 | v4 >> 3 & 0x70, 0), y1, z1, a4, a5, ((s)o1), v4 & 0x3FFC7E, 0);
            a3 = a5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s2 = s1;
            y1 = y0;
            z1 = z;
            a4 = a1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, s, a0, y1, z1, a4, a3, s2, v, v1) {
                final int $$changed;
                final int $$default;
                final f1.a $backgroundColor;
                final f1.a $contentColor;
                final String $contentDescription;
                final boolean $enabled;
                final B $imageProvider;
                final String $key;
                final y $modifier;
                final a $onClick;

                {
                    this.$imageProvider = b0;
                    this.$contentDescription = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$backgroundColor = a1;
                    this.$contentColor = a2;
                    this.$key = s1;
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
                    ButtonsKt.SquareIconButton(this.$imageProvider, this.$contentDescription, this.$onClick, this.$modifier, this.$enabled, this.$backgroundColor, this.$contentColor, this.$key, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void SquareIconButton(B b0, String s, a1.a a0, y y0, boolean z, f1.a a1, f1.a a2, o o0, int v, int v1) {
        f1.a a5;
        y y2;
        boolean z2;
        f1.a a6;
        int v4;
        f1.a a4;
        int v3;
        f1.a a3;
        boolean z1;
        y y1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1007880115);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            y1 = y0;
        }
        else if((v & 0xC00) == 0) {
            y1 = y0;
            v2 |= (((s)o1).changed(y1) ? 0x800 : 0x400);
        }
        else {
            y1 = y0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z1 = z;
        }
        else if((v & 0x6000) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x4000 : 0x2000);
        }
        else {
            z1 = z;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                a3 = a1;
                v3 = ((s)o1).changed(a3) ? 0x20000 : 0x10000;
            }
            else {
                a3 = a1;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            a3 = a1;
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                a4 = a2;
                v4 = ((s)o1).changed(a4) ? 0x100000 : 0x80000;
            }
            else {
                a4 = a2;
                v4 = 0x80000;
            }
            v2 |= v4;
        }
        else {
            a4 = a2;
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 8) != 0) {
                    y1 = y.Companion;
                }
                if((v1 & 16) != 0) {
                    z1 = true;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    a3 = z.INSTANCE.getColors(((s)o1), z.$stable).getPrimary();
                }
                if((v1 & 0x40) == 0) {
                label_85:
                    z2 = z1;
                    a5 = a3;
                    a6 = a4;
                }
                else {
                    v2 &= 0xFFC7FFFF;
                    a6 = z.INSTANCE.getColors(((s)o1), z.$stable).getOnPrimary();
                    z2 = z1;
                    a5 = a3;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                goto label_85;
            }
            ((s)o1).endDefaults();
            ButtonsKt.a(b0, s, a6, a5, IconButtonShape.Square, a0, y1, z2, ((s)o1), v2 & 14 | 0x6000 | v2 & 0x70 | v2 >> 12 & 0x380 | v2 >> 6 & 0x1C00 | 0x70000 & v2 << 9 | 0x380000 & v2 << 9 | v2 << 9 & 0x1C00000);
            z1 = z2;
            a4 = a6;
            y2 = y1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y2 = y1;
            a5 = a3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, s, a0, y2, z1, a5, a4, v, v1) {
                final int $$changed;
                final int $$default;
                final f1.a $backgroundColor;
                final f1.a $contentColor;
                final String $contentDescription;
                final boolean $enabled;
                final B $imageProvider;
                final y $modifier;
                final a1.a $onClick;

                {
                    this.$imageProvider = b0;
                    this.$contentDescription = s;
                    this.$onClick = a0;
                    this.$modifier = y0;
                    this.$enabled = z;
                    this.$backgroundColor = a1;
                    this.$contentColor = a2;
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
                    ButtonsKt.SquareIconButton(this.$imageProvider, this.$contentDescription, this.$onClick, this.$modifier, this.$enabled, this.$backgroundColor, this.$contentColor, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void a(B b0, String s, f1.a a0, f1.a a1, IconButtonShape iconButtonShape0, a1.a a2, y y0, boolean z, o o0, int v) {
        y y1;
        o o1 = ((s)o0).startRestartGroup(104489556);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(a1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(iconButtonShape0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o1).changed(a2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o1).changed(y0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v1) != 4793490 || !((s)o1).getSkipping()) {
            if(a1 == null) {
                y1 = y.Companion;
            }
            else {
                B b1 = ImageKt.ImageProvider(iconButtonShape0.getShape());
                k k0 = k.Companion.tint(a1);
                y1 = c.background-PLcKuY0$default(y.Companion, b1, 0, k0, 2, null);
            }
            f f0 = f.Companion.getCenter();
            y y2 = y.Companion;
            y y3 = g.enabled(b.clickable(v.size-3ABfNKs(y2, iconButtonShape0.getDefaultSize-D9Ej5fM()).then(y0).then(y1), a2, iconButtonShape0.getRipple()), z);
            int v2 = iconButtonShape0.getCornerRadius();
            if(Build.VERSION.SDK_INT >= 0x1F) {
                y2 = androidx.glance.appwidget.B.cornerRadius(y2, v2);
            }
            BoxKt.Box(y3.then(y2), f0, androidx.compose.runtime.internal.b.composableLambda(o1, 0x322BFCB2, true, new ButtonsKt.M3IconButton.1(a0, b0, s)), o1, f.$stable << 3 | 0x180, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ButtonsKt.M3IconButton.2(b0, s, a0, a1, iconButtonShape0, a2, y0, z, v));
        }
    }

    public static final void access$M3IconButton(B b0, String s, f1.a a0, f1.a a1, IconButtonShape iconButtonShape0, a1.a a2, y y0, boolean z, o o0, int v) {
        ButtonsKt.a(b0, s, a0, a1, iconButtonShape0, a2, y0, z, o0, v);
    }

    public static final void access$M3TextButton(String s, a1.a a0, y y0, boolean z, B b0, f1.a a1, int v, f1.a a2, int v1, o o0, int v2, int v3) {
        ButtonsKt.b(s, a0, y0, z, b0, a1, v, a2, v1, o0, v2, v3);
    }

    public static final boolean access$isAtLeastApi31() [...] // Inlined contents

    public static final void b(String s, a1.a a0, y y0, boolean z, B b0, f1.a a1, int v, f1.a a2, int v1, o o0, int v2, int v3) {
        boolean z2;
        boolean z1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(1704543196);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(y0) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            z1 = z;
        }
        else if((v2 & 0xC00) == 0) {
            z1 = z;
            v4 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(b0) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((s)o1).changed(a1) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changed(a2) ? 0x800000 : 0x400000);
        }
        if((v3 & 0x100) != 0) {
            v4 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v4) != 0x2492492 || !((s)o1).getSkipping()) {
            if((v3 & 8) != 0) {
                z1 = true;
            }
            androidx.compose.runtime.internal.a a3 = androidx.compose.runtime.internal.b.composableLambda(o1, 0xF863E0E3, true, new ButtonsKt.M3TextButton.Text.1(s, a1, v1));
            y y1 = g.enabled(c.background-PLcKuY0$default(PaddingKt.padding-qDBjuR0(y0, 16.0f, 10.0f, (b0 == null ? 16.0f : 24.0f), 10.0f), ImageKt.ImageProvider(v), 0, k.Companion.tint(a2), 2, null), z1);
            int v5 = Build.VERSION.SDK_INT;
            y y2 = b.clickable(y1, a0, (v5 < 0x1F ? g0.glance_component_m3_button_ripple : 0));
            int v6 = f0.glance_component_button_corners;
            y y3 = v5 >= 0x1F ? androidx.glance.appwidget.B.cornerRadius(y.Companion, v6) : y.Companion;
            z2 = z1;
            BoxKt.Box(y2.then(y3), f.Companion.getCenter(), androidx.compose.runtime.internal.b.composableLambda(o1, 180493370, true, new ButtonsKt.M3TextButton.1(b0, 18.0f, a3, a1)), o1, f.$stable << 3 | 0x180, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            z2 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ButtonsKt.M3TextButton.2(s, a0, y0, z2, b0, a1, v, a2, v1, v2, v3));
        }
    }
}

