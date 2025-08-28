package androidx.glance.appwidget.components;

import U7.p;
import U7.q;
import android.annotation.SuppressLint;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.B;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.e;
import androidx.glance.layout.f;
import androidx.glance.layout.t;
import androidx.glance.layout.u;
import androidx.glance.layout.v;
import androidx.glance.text.TextKt;
import androidx.glance.text.c;
import androidx.glance.text.g;
import androidx.glance.text.m;
import androidx.glance.y;
import androidx.glance.z;
import f1.a;
import g0.E;
import g0.F;
import kotlin.L;

public abstract class TitleBarKt {
    @SuppressLint({"ComposableLambdaParameterNaming"})
    public static final void TitleBar(B b0, String s, a a0, a a1, y y0, c c0, q q0, o o0, int v, int v1) {
        q q1;
        y y1;
        a a5;
        a a4;
        c c1;
        a a6;
        int v4;
        a a3;
        int v3;
        a a2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xF9202D4E);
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
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                a2 = a0;
                v3 = ((s)o1).changed(a2) ? 0x100 : 0x80;
            }
            else {
                a2 = a0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            a2 = a0;
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                a3 = a1;
                v4 = ((s)o1).changed(a3) ? 0x800 : 0x400;
            }
            else {
                a3 = a1;
                v4 = 0x400;
            }
            v2 |= v4;
        }
        else {
            a3 = a1;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(y0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(c0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changed(q0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    a2 = z.INSTANCE.getColors(((s)o1), z.$stable).getOnSurface();
                }
                if((v1 & 8) != 0) {
                    a3 = z.INSTANCE.getColors(((s)o1), z.$stable).getOnSurface();
                }
                y1 = (v1 & 16) == 0 ? y0 : y.Companion;
                if((v1 & 0x20) != 0) {
                    c0 = null;
                }
                if((v1 & 0x40) == 0) {
                    c1 = c0;
                    a6 = a2;
                    q1 = q0;
                }
                else {
                    c1 = c0;
                    a6 = a2;
                    q1 = b.INSTANCE.getLambda-1$glance_appwidget_release();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                c1 = c0;
                a6 = a2;
                y1 = y0;
                q1 = q0;
            }
            ((s)o1).endDefaults();
            RowKt.Row-lMAjyxE(PaddingKt.padding-VpY3zN4$default(v.fillMaxWidth(y1), 0.0f, 4.0f, 1, null), 0, e.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.b.composableLambda(((s)o1), 1801178218, true, new q(q1, a6, b0, a3, c1, s) {
                final q $actions;
                final c $fontFamily;
                final a $iconColor;
                final B $startIcon;
                final a $textColor;
                final String $title;

                {
                    this.$actions = q0;
                    this.$iconColor = a0;
                    this.$startIcon = b0;
                    this.$textColor = a1;
                    this.$fontFamily = c0;
                    this.$title = s;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((t)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(t t0, o o0, int v) {
                    TitleBarKt.access$TitleBar$StartIcon(this.$iconColor, this.$startIcon, o0, 0);
                    TitleBarKt.access$TitleBar$Title(t0, this.$textColor, this.$fontFamily, this.$title, o0, v & 14);
                    this.$actions.invoke(t0, o0, ((int)(v & 14)));
                }
            }), ((s)o1), 0xC00, 2);
            a4 = a6;
            a5 = a3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            c1 = c0;
            a4 = a2;
            a5 = a3;
            y1 = y0;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, s, a4, a5, y1, c1, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final q $actions;
                final c $fontFamily;
                final a $iconColor;
                final y $modifier;
                final B $startIcon;
                final a $textColor;
                final String $title;

                {
                    this.$startIcon = b0;
                    this.$title = s;
                    this.$iconColor = a0;
                    this.$textColor = a1;
                    this.$modifier = y0;
                    this.$fontFamily = c0;
                    this.$actions = q0;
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
                    TitleBarKt.TitleBar(this.$startIcon, this.$title, this.$iconColor, this.$textColor, this.$modifier, this.$fontFamily, this.$actions, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final void access$TitleBar$StartIcon(a a0, B b0, o o0, int v) {
        ((s)o0).startReplaceableGroup(-1386071477);
        BoxKt.Box(PaddingKt.padding-qDBjuR0$default(v.size-3ABfNKs(y.Companion, 48.0f), 2.0f, 0.0f, 0.0f, 0.0f, 14, null), f.Companion.getCenter(), androidx.compose.runtime.internal.b.composableLambda(((s)o0), -100804051, true, new TitleBarKt.TitleBar.StartIcon.1(a0, b0)), ((s)o0), f.$stable << 3 | 0x180, 0);
        ((s)o0).endReplaceableGroup();
    }

    public static final void access$TitleBar$Title(t t0, a a0, c c0, String s, o o0, int v) {
        ((s)o0).startReplaceableGroup(0x8C2C41A6);
        int v1 = g.Companion.getMedium-WjrlUT0();
        m m0 = new m(a0, E.box-impl(F.getSp(16)), g.box-impl(v1), null, null, null, c0, 56, null);
        TextKt.Text(s, ((u)t0).defaultWeight(y.Companion), m0, 1, ((s)o0), 0xC00, 0);
        ((s)o0).endReplaceableGroup();
    }
}

