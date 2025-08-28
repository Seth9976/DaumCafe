package net.daum.android.cafe.activity.cafe.search.suggest;

import M7.e;
import java.util.Comparator;
import net.daum.android.cafe.model.SearchHistory;

public final class d implements Comparator {
    public d() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((SearchHistory)object1).getDate(), ((SearchHistory)object0).getDate());
    }
}

