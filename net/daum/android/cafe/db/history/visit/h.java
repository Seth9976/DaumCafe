package net.daum.android.cafe.db.history.visit;

import java.time.LocalDate;
import kotlin.jvm.internal.A;

public class h {
    public static final int $stable = 8;
    public final String a;
    public LocalDate b;
    public VisitLogType c;
    public long d;
    public String e;
    public String f;
    public String g;
    public Long h;
    public String i;

    public h(String s, LocalDate localDate0, VisitLogType visitLogType0) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(localDate0, "date");
        A.checkNotNullParameter(visitLogType0, "type");
        super();
        this.a = s;
        this.b = localDate0;
        this.c = visitLogType0;
    }

    public final long getAutoId() {
        return this.d;
    }

    public String getDataid() {
        return this.g;
    }

    public final LocalDate getDate() {
        return this.b;
    }

    public String getFldid() {
        return this.f;
    }

    public String getGrpcode() {
        return this.e;
    }

    public String getPostid() {
        return this.i;
    }

    public Long getTableid() {
        return this.h;
    }

    public final VisitLogType getType() {
        return this.c;
    }

    public final String getUserId() {
        return this.a;
    }

    public final void setAutoId(long v) {
        this.d = v;
    }

    public void setDataid(String s) {
        this.g = s;
    }

    public final void setDate(LocalDate localDate0) {
        A.checkNotNullParameter(localDate0, "<set-?>");
        this.b = localDate0;
    }

    public void setFldid(String s) {
        this.f = s;
    }

    public void setGrpcode(String s) {
        this.e = s;
    }

    public void setPostid(String s) {
        this.i = s;
    }

    public void setTableid(Long long0) {
        this.h = long0;
    }

    public final void setType(VisitLogType visitLogType0) {
        A.checkNotNullParameter(visitLogType0, "<set-?>");
        this.c = visitLogType0;
    }
}

