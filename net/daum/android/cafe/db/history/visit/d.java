package net.daum.android.cafe.db.history.visit;

import java.time.LocalDate;
import kotlin.jvm.internal.A;

public final class d extends h {
    public static final int $stable = 8;
    public Long j;

    public d(String s, Long long0) {
        A.checkNotNullParameter(s, "userId");
        LocalDate localDate0 = LocalDate.now();
        A.checkNotNullExpressionValue(localDate0, "now(...)");
        super(s, localDate0, VisitLogType.TABLE);
        this.j = long0;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public Long getTableid() {
        return this.j;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public void setTableid(Long long0) {
        this.j = long0;
    }
}

