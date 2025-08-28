package net.daum.android.cafe.activity.search.result.name;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.FanCafeSupportModel;

public final class a implements net.daum.android.cafe.v5.presentation.base.a {
    public a(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((FanCafeSupportModel)a0));
    }

    public b from(FanCafeSupportModel fanCafeSupportModel0) {
        A.checkNotNullParameter(fanCafeSupportModel0, "model");
        return new b(fanCafeSupportModel0.isStarjoin(), fanCafeSupportModel0.isManage());
    }
}

