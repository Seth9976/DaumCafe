package androidx.compose.ui.text;

import M7.e;
import java.util.Comparator;

public final class h implements Comparator {
    public h() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((g)object0).getStart(), ((g)object1).getStart());
    }
}

