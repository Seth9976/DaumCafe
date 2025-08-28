package net.daum.android.cafe.db.history.visit;

import java.time.LocalDate;
import kotlin.jvm.internal.A;

public final class c extends h {
    public static final int $stable = 8;
    public String j;

    public c(String s, String s1) {
        A.checkNotNullParameter(s, "userId");
        LocalDate localDate0 = LocalDate.now();
        A.checkNotNullExpressionValue(localDate0, "now(...)");
        super(s, localDate0, VisitLogType.CAFE);
        this.j = s1;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public String getGrpcode() {
        return this.j;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public void setGrpcode(String s) {
        this.j = s;
    }
}

