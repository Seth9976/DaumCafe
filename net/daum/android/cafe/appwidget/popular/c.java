package net.daum.android.cafe.appwidget.popular;

import U7.p;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.GlanceThemeKt;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.y0;
import androidx.glance.state.PreferencesGlanceStateDefinition;
import kotlin.L;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import net.daum.android.cafe.model.popular.PopularPage;

public final class c implements p {
    public final int b;
    public final Ref.BooleanRef c;
    public final Ref.ObjectRef d;
    public final PopularWidget e;

    public c(Ref.BooleanRef ref$BooleanRef0, Ref.ObjectRef ref$ObjectRef0, PopularWidget popularWidget0, int v) {
        this.b = v;
        this.c = ref$BooleanRef0;
        this.d = ref$ObjectRef0;
        this.e = popularWidget0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        int v = (int)(((Integer)object1));
        if(this.b != 0) {
            if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            if(!this.c.element) {
                Ref.ObjectRef ref$ObjectRef0 = this.d;
                if(ref$ObjectRef0.element != null && !((PopularPage)ref$ObjectRef0.element).getCards().isEmpty()) {
                    ((s)(((o)object0))).startReplaceGroup(1964577005);
                    PopularWidgetComposeKt.PopularWidgetList(((PopularPage)ref$ObjectRef0.element), ((s)(((o)object0))), 0);
                    ((s)(((o)object0))).endReplaceGroup();
                    return L.INSTANCE;
                }
            }
            ((s)(((o)object0))).startReplaceGroup(0x7518110E);
            this.e.b(((s)(((o)object0))), PreferencesGlanceStateDefinition.$stable | y0.$stable | GlanceAppWidget.$stable);
            ((s)(((o)object0))).endReplaceGroup();
            return L.INSTANCE;
        }
        if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        GlanceThemeKt.GlanceTheme(null, b.rememberComposableLambda(0xF01B4459, true, new c(this.c, this.d, this.e, 1), ((o)object0), 54), ((o)object0), 0x30, 1);
        return L.INSTANCE;
    }
}

