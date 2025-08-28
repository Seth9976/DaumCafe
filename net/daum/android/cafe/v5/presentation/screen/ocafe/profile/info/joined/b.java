package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.JoinedTableModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.TableRestrictionStatus;

public final class b implements a {
    public b(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((JoinedTableModel)a0));
    }

    public c from(JoinedTableModel joinedTableModel0) {
        A.checkNotNullParameter(joinedTableModel0, "model");
        return new c(joinedTableModel0.getTableId(), joinedTableModel0.getName(), new OcafeImage(joinedTableModel0.getImageUrl()), joinedTableModel0.getCreatedAt(), joinedTableModel0.getNewPostAt(), joinedTableModel0.getExistNewPost(), joinedTableModel0.getFavoriteCount(), TableRestrictionStatus.Companion.from(joinedTableModel0.getRestrictionStatus()));
    }
}

