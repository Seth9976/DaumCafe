package net.daum.android.cafe.activity.cafe.home.edit;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class r implements a {
    public r(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((CafeDataModel)a0));
    }

    public net.daum.android.cafe.activity.cafe.home.edit.s from(CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(cafeDataModel0, "model");
        return new net.daum.android.cafe.activity.cafe.home.edit.s(cafeDataModel0.getIconImage(), cafeDataModel0.getHomeImage(), null, null, cafeDataModel0.getDefaultIconImage(), cafeDataModel0.getDefaultHomeImage(), cafeDataModel0.isDefaultIconImage(), cafeDataModel0.isDefaultHomeImage(), 12, null);
    }
}

