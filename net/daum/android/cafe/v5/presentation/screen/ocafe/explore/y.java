package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CategoryTypeModel;

public abstract class y {
    public static final int $stable;

    public y(s s0) {
        super();
    }

    // 去混淆评级： 低(20)
    public final CategoryTypeModel getTableBadgeType() {
        return this instanceof w ? ((w)this).getCategory().getCategoryType() : null;
    }
}

