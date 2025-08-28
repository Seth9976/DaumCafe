package net.daum.android.cafe.activity.search.result.name;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.GameCafeSupportModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class c implements a {
    public c(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((GameCafeSupportModel)a0));
    }

    public d from(GameCafeSupportModel gameCafeSupportModel0) {
        A.checkNotNullParameter(gameCafeSupportModel0, "model");
        return new d(gameCafeSupportModel0.getDisplayName());
    }
}

