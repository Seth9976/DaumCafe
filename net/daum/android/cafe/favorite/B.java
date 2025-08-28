package net.daum.android.cafe.favorite;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.CafeDataModel;

public final class b {
    public b(s s0) {
        super();
    }

    public final FavoriteActionInfo.Cafe create(CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(cafeDataModel0, "model");
        return new FavoriteActionInfo.Cafe(cafeDataModel0, null);
    }

    public final FavoriteActionInfo.Cafe createFromMyCafe(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "cafe");
        return new FavoriteActionInfo.Cafe(cafe0, true, null);
    }
}

