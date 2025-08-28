package Kb;

import java.util.Date;
import kotlin.jvm.internal.A;

public final class i {
    public static final int $stable;

    public i() {
        super();
    }

    public final long fromDate(Date date0) {
        A.checkNotNullParameter(date0, "date");
        return date0.getTime();
    }

    public final Date toDate(long v) {
        return new Date(v);
    }
}

