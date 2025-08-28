package Wc;

import U7.p;
import a1.b;
import a1.d;
import a1.e;
import a1.f;
import a1.g;
import ad.c;
import androidx.compose.runtime.o;
import androidx.glance.appwidget.action.l;
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.v;
import androidx.glance.y;
import kotlin.L;
import net.daum.android.cafe.appwidget.popular.WidgetSchemeTabAction;
import net.daum.android.cafe.appwidget.trend.a;
import net.daum.android.cafe.appwidget.trend.k;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.N;

public final class s implements p {
    public final int b;
    public final int c;
    public final int d;

    public s(int v, int v1, int v2) {
        this.b = v2;
        this.c = v;
        this.d = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                t.HomeTitleEmoji(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                c.a(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                y y0 = androidx.glance.c.background-PLcKuY0$default(PaddingKt.padding-qDBjuR0(v.fillMaxHeight(v.fillMaxWidth(y.Companion)), 15.0f, 15.0f, 15.0f, 0.0f), k.getWidgetBackground(this.c, this.d, ((o)object0), 0), 0, null, 6, null);
                f f0 = g.actionParametersOf(new e[]{new d("daumcafe").to("daumcafe://searchtop?type=trend")});
                y y1 = b.clickable(y0, l.actionRunCallback(WidgetSchemeTabAction.class, f0));
                int v = androidx.glance.layout.f.Companion.getStart-PGIyAqw();
                ColumnKt.Column-K4GKKTE(y1, androidx.glance.layout.f.Companion.getTop-mnfRV0w(), v, a.INSTANCE.getLambda$-1252784704$app_prodRelease(), ((o)object0), 0xC00, 0);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.t.a(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).intValue();
                N.h(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.g.a(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.e.a(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.b.a(this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
        }
    }
}

