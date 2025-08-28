package net.daum.android.cafe.appwidget.trend;

import U7.p;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.c;
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.f;
import androidx.glance.layout.v;
import androidx.glance.y;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;

public final class h implements p {
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final HomeTrendKeywordItem g;

    public h(int v, int v1, boolean z, boolean z1, boolean z2, HomeTrendKeywordItem homeTrendKeywordItem0) {
        super();
        this.b = v;
        this.c = v1;
        this.d = z;
        this.e = z1;
        this.f = z2;
        this.g = homeTrendKeywordItem0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        y y0 = c.background-PLcKuY0$default(v.fillMaxWidth(y.Companion), k.getWidgetBackground(this.b, this.c, ((o)object0), 0), 0, null, 6, null);
        boolean z = this.d;
        boolean z1 = this.e;
        boolean z2 = this.f;
        if(z) {
            y0 = PaddingKt.padding-qDBjuR0(v.fillMaxHeight(y0), 16.0f, 16.0f, 16.0f, 0.0f);
        }
        else if(z1) {
            y0 = PaddingKt.padding-qDBjuR0(y0, 16.0f, 16.0f, 16.0f, 13.0f);
        }
        else if(z2) {
            y0 = PaddingKt.padding-qDBjuR0(v.fillMaxHeight(y0), 16.0f, 15.0f, 16.0f, 0.0f);
        }
        ColumnKt.Column-K4GKKTE(y0, f.Companion.getTop-mnfRV0w(), 0, b.rememberComposableLambda(-2085677690, true, new i(z2, this.g, z1, z), ((o)object0), 54), ((o)object0), 0xC00, 4);
        return L.INSTANCE;
    }
}

