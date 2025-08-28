package net.daum.android.cafe.activity.search;

import M7.e;
import java.util.Comparator;
import net.daum.android.cafe.model.RecentKeyword;

public final class i implements Comparator {
    public i() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((RecentKeyword)object1).getDate(), ((RecentKeyword)object0).getDate());
    }
}

