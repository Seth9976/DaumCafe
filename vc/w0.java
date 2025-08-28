package Vc;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.appwidget.popular.PopularWidgetComposeKt;
import net.daum.android.cafe.appwidget.trend.k;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.Q;

public final class w0 implements p {
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;

    public w0(Object object0, boolean z, int v, int v1) {
        this.b = v1;
        this.e = object0;
        this.c = z;
        this.d = v;
        super();
    }

    public w0(boolean z, Object object0, int v, int v1) {
        this.b = v1;
        this.c = z;
        this.e = object0;
        this.d = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        switch(this.b) {
            case 0: {
                z0.HomeTopLoggedIn(((LoggedIn)this.e), this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 1: {
                PopularWidgetComposeKt.PopularCardItem(((PopularContent)this.e), this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 2: {
                k.b(this.c, ((HomeTrendKeywordItem)this.e), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            default: {
                Q.PersonalTableEnterConditionColumn(this.c, ((l)this.e), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
        }
    }
}

