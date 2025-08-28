package androidx.glance.appwidget.components;

import U7.p;
import U7.q;
import android.content.Context;
import android.os.Build.VERSION;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.appwidget.B;
import androidx.glance.appwidget.c;
import androidx.glance.layout.BoxKt;
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.g;
import androidx.glance.layout.h;
import androidx.glance.layout.v;
import androidx.glance.m;
import androidx.glance.y;
import androidx.glance.z;
import f1.a;
import kotlin.L;

public abstract class ScaffoldKt {
    public static final void Scaffold-hGBTI10(y y0, p p0, a a0, float f, p p1, o o0, int v, int v1) {
        y y1;
        y y2;
        float f1;
        int v3;
        a a1;
        p p2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x75EB0C7);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            p2 = p0;
        }
        else if((v & 0x30) == 0) {
            p2 = p0;
            v2 |= (((s)o1).changed(p2) ? 0x20 : 16);
        }
        else {
            p2 = p0;
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                a1 = a0;
                v3 = ((s)o1).changed(a1) ? 0x100 : 0x80;
            }
            else {
                a1 = a0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            a1 = a0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            f1 = f;
        }
        else if((v & 0xC00) == 0) {
            f1 = f;
            v2 |= (((s)o1).changed(f1) ? 0x800 : 0x400);
        }
        else {
            f1 = f;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(p1) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y2 = (v1 & 1) == 0 ? y0 : y.Companion;
                if((v1 & 2) != 0) {
                    p2 = null;
                }
                if((v1 & 4) != 0) {
                    a1 = z.INSTANCE.getColors(((s)o1), z.$stable).getWidgetBackground();
                }
                if((v1 & 8) != 0) {
                    f1 = 12.0f;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                y2 = y0;
            }
            ((s)o1).endDefaults();
            y y3 = c.appWidgetBackground(androidx.glance.c.background(v.fillMaxSize(y2), a1));
            boolean z = ((Context)((s)o1).consume(m.getLocalContext())).getResources().getResourceName(0x1050008) != null;
            if(Build.VERSION.SDK_INT >= 0x1F && z) {
                y3 = B.cornerRadius(y3, 0x1050008);
            }
            BoxKt.Box(y3, null, b.composableLambda(((s)o1), 0xAED39FA5, true, new p(p2, f1, p1) {
                final p $content;
                final float $horizontalPadding;
                final p $titleBar;

                {
                    this.$titleBar = p0;
                    this.$horizontalPadding = f;
                    this.$content = p1;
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
                    ColumnKt.Column-K4GKKTE(v.fillMaxSize(y.Companion), 0, 0, b.composableLambda(o0, 0x87BD606F, true, new q(this.$horizontalPadding, this.$content) {
                        final p $content;
                        final float $horizontalPadding;
                        final p $titleBar;

                        {
                            this.$titleBar = p0;
                            this.$horizontalPadding = f;
                            this.$content = p1;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((g)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(g g0, o o0, int v) {
                            p p0 = this.$titleBar;
                            ((s)o0).startReplaceableGroup(1546176406);
                            if(p0 != null) {
                                p0.invoke(((s)o0), 0);
                            }
                            ((s)o0).endReplaceableGroup();
                            BoxKt.Box(((h)g0).defaultWeight(PaddingKt.padding-VpY3zN4$default(y.Companion, this.$horizontalPadding, 0.0f, 2, null)), null, this.$content, ((s)o0), 0, 2);
                        }
                    }), o0, 0xC00, 6);
                }
            }), ((s)o1), 0x180, 2);
            y1 = y2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y1 = y0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y1, p2, a1, f1, p1, v, v1) {
                final int $$changed;
                final int $$default;
                final a $backgroundColor;
                final p $content;
                final float $horizontalPadding;
                final y $modifier;
                final p $titleBar;

                {
                    this.$modifier = y0;
                    this.$titleBar = p0;
                    this.$backgroundColor = a0;
                    this.$horizontalPadding = f;
                    this.$content = p1;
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
                    ScaffoldKt.Scaffold-hGBTI10(this.$modifier, this.$titleBar, this.$backgroundColor, this.$horizontalPadding, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }
}

