package net.daum.android.cafe.db.history.visit;

import java.time.LocalDate;
import kotlin.jvm.internal.A;

public final class e extends h {
    public static final int $stable = 8;
    public Long j;
    public String k;

    public e(String s, Long long0, String s1) {
        A.checkNotNullParameter(s, "userId");
        LocalDate localDate0 = LocalDate.now();
        A.checkNotNullExpressionValue(localDate0, "now(...)");
        super(s, localDate0, VisitLogType.TABLE_POST);
        this.j = long0;
        this.k = s1;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public String getPostid() {
        return this.k;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public Long getTableid() {
        return this.j;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public void setPostid(String s) {
        this.k = s;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public void setTableid(Long long0) {
        this.j = long0;
    }
}

