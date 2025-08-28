package net.daum.android.cafe.activity.search.result.name;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.PopularCafeSupportModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class j implements a {
    public j(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((PopularCafeSupportModel)a0));
    }

    public k from(PopularCafeSupportModel popularCafeSupportModel0) {
        A.checkNotNullParameter(popularCafeSupportModel0, "model");
        return new k(popularCafeSupportModel0.getDisplayName());
    }
}

