package net.daum.android.cafe.v5.domain.usecase.shot;

import java.util.Comparator;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;

public final class e implements Comparator {
    public final ShotSearchRequestModel b;

    public e(ShotSearchRequestModel shotSearchRequestModel0) {
        this.b = shotSearchRequestModel0;
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return M7.e.compareValues(((int)(!A.areEqual(((String)object0), this.b.getQuery()))), ((int)(!A.areEqual(((String)object1), this.b.getQuery()))));
    }
}

