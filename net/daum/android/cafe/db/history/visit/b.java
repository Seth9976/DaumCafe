package net.daum.android.cafe.db.history.visit;

import java.time.LocalDate;
import kotlin.jvm.internal.A;

public final class b extends h {
    public static final int $stable = 8;
    public String j;
    public String k;

    public b(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "userId");
        LocalDate localDate0 = LocalDate.now();
        A.checkNotNullExpressionValue(localDate0, "now(...)");
        super(s, localDate0, VisitLogType.CAFE_FOLDER);
        this.j = s1;
        this.k = s2;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public String getFldid() {
        return this.k;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public String getGrpcode() {
        return this.j;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public void setFldid(String s) {
        this.k = s;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public void setGrpcode(String s) {
        this.j = s;
    }
}

