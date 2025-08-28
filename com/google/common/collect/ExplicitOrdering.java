package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.List;

final class ExplicitOrdering extends H5 implements Serializable {
    final ImmutableMap rankMap;
    private static final long serialVersionUID;

    public ExplicitOrdering(ImmutableMap immutableMap0) {
        super();
        this.rankMap = immutableMap0;
    }

    public ExplicitOrdering(List list0) {
        this(T4.e(list0));
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return this.rank(object0) - this.rank(object1);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof ExplicitOrdering ? this.rankMap.equals(((ExplicitOrdering)object0).rankMap) : false;
    }

    @Override
    public int hashCode() {
        return this.rankMap.hashCode();
    }

    private int rank(Object object0) {
        Integer integer0 = (Integer)this.rankMap.get(object0);
        if(integer0 == null) {
            throw new Ordering.IncomparableValueException(object0);
        }
        return (int)integer0;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.rankMap.keySet());
        return a.i(s.length() + 19, "Ordering.explicit(", s, ")");
    }
}

