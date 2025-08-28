package androidx.glance;

import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import e1.a;
import kotlin.L;

public abstract class GlanceThemeKt {
    public static final void GlanceTheme(a a0, p p0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x8A1D722E);
        int v2 = (v & 6) == 0 ? ((v1 & 1) != 0 || !((s)o1).changed(a0) ? 2 : 4) | v : v;
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(p0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 1) != 0) {
                    v2 &= -15;
                }
            }
            else if((v1 & 1) != 0) {
                a0 = (a)((s)o1).consume(m.getLocalColors());
                v2 &= -15;
            }
            ((s)o1).endDefaults();
            CompositionLocalKt.CompositionLocalProvider(new a1[]{m.getLocalColors().provides(a0)}, p0, ((s)o1), v2 & 0x70);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final a $colors;
                final p $content;

                {
                    this.$colors = a0;
                    this.$content = p0;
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
                    GlanceThemeKt.GlanceTheme(this.$colors, this.$content, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }
}

