package net.daum.android.cafe.appwidget.trend;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;

public final class g implements p {
    public final int b;
    public final Keyword c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;

    public g(int v, Keyword homeTrendKeywordItem$Keyword0, boolean z, int v1, int v2, int v3) {
        super();
        this.b = v;
        this.c = homeTrendKeywordItem$Keyword0;
        this.d = z;
        this.e = v1;
        this.f = v2;
        this.g = v3;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        k.TrendKeywordListItem(this.b, this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
        return L.INSTANCE;
    }
}

