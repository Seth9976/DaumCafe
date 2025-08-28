package net.daum.android.cafe.db.history.visit;

import java.time.LocalDate;
import kotlin.jvm.internal.A;

public final class a extends h {
    public static final int $stable = 8;
    public String j;
    public String k;
    public String l;

    public a(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "userId");
        LocalDate localDate0 = LocalDate.now();
        A.checkNotNullExpressionValue(localDate0, "now(...)");
        super(s, localDate0, VisitLogType.CAFE_ARTICLE);
        this.j = s1;
        this.k = s2;
        this.l = s3;
    }

    @Override  // net.daum.android.cafe.db.history.visit.h
    public String getDataid() {
        return this.l;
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
    public void setDataid(String s) {
        this.l = s;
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

