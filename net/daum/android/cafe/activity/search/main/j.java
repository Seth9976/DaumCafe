package net.daum.android.cafe.activity.search.main;

import U7.p;
import a1.b;
import a1.d;
import a1.e;
import a1.f;
import a1.g;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.appwidget.action.l;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.v;
import androidx.glance.y;
import kotlin.L;
import net.daum.android.cafe.appwidget.popular.WidgetSchemeTabAction;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;

public final class j implements p {
    public final int b;
    public final Keyword c;
    public final int d;
    public final boolean e;

    public j(Keyword homeTrendKeywordItem$Keyword0, int v, boolean z) {
        this.b = 1;
        super();
        this.c = homeTrendKeywordItem$Keyword0;
        this.d = v;
        this.e = z;
    }

    public j(Keyword homeTrendKeywordItem$Keyword0, boolean z, int v) {
        this.b = 0;
        super();
        this.c = homeTrendKeywordItem$Keyword0;
        this.e = z;
        this.d = v;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            y y0 = v.fillMaxWidth(y.Companion);
            f f0 = g.actionParametersOf(new e[]{new d("daumcafe").to("daumcafe://searchtop?type=trend&keyword=" + this.c.getTerm())});
            RowKt.Row-lMAjyxE(b.clickable(y0, l.actionRunCallback(WidgetSchemeTabAction.class, f0)), 0, androidx.glance.layout.f.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.b.rememberComposableLambda(715024305, true, new net.daum.android.cafe.appwidget.trend.j(this.c, this.d, this.e), ((o)object0), 54), ((o)object0), 0xC00, 2);
            return L.INSTANCE;
        }
        ((Integer)object1).intValue();
        net.daum.android.cafe.activity.search.main.l.UpDownIcon(this.c, this.e, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
        return L.INSTANCE;
    }
}

