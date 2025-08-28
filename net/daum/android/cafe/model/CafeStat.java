package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J1\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000F¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/model/CafeStat;", "Ljava/io/Serializable;", "grpid", "", "homeVisitCnt", "", "newArticleCnt", "newMemberCnt", "<init>", "(Ljava/lang/String;III)V", "getGrpid", "()Ljava/lang/String;", "setGrpid", "(Ljava/lang/String;)V", "getHomeVisitCnt", "()I", "getNewArticleCnt", "getNewMemberCnt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeStat implements Serializable {
    public static final int $stable = 8;
    private String grpid;
    private final int homeVisitCnt;
    private final int newArticleCnt;
    private final int newMemberCnt;

    public CafeStat() {
        this(null, 0, 0, 0, 15, null);
    }

    public CafeStat(String s, int v, int v1, int v2) {
        A.checkNotNullParameter(s, "grpid");
        super();
        this.grpid = s;
        this.homeVisitCnt = v;
        this.newArticleCnt = v1;
        this.newMemberCnt = v2;
    }

    public CafeStat(String s, int v, int v1, int v2, int v3, s s1) {
        if((v3 & 1) != 0) {
            s = "";
        }
        if((v3 & 2) != 0) {
            v = 0;
        }
        if((v3 & 4) != 0) {
            v1 = 0;
        }
        if((v3 & 8) != 0) {
            v2 = 0;
        }
        this(s, v, v1, v2);
    }

    public final String component1() {
        return this.grpid;
    }

    public final int component2() {
        return this.homeVisitCnt;
    }

    public final int component3() {
        return this.newArticleCnt;
    }

    public final int component4() {
        return this.newMemberCnt;
    }

    public final CafeStat copy(String s, int v, int v1, int v2) {
        A.checkNotNullParameter(s, "grpid");
        return new CafeStat(s, v, v1, v2);
    }

    public static CafeStat copy$default(CafeStat cafeStat0, String s, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            s = cafeStat0.grpid;
        }
        if((v3 & 2) != 0) {
            v = cafeStat0.homeVisitCnt;
        }
        if((v3 & 4) != 0) {
            v1 = cafeStat0.newArticleCnt;
        }
        if((v3 & 8) != 0) {
            v2 = cafeStat0.newMemberCnt;
        }
        return cafeStat0.copy(s, v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafeStat)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((CafeStat)object0).grpid)) {
            return false;
        }
        if(this.homeVisitCnt != ((CafeStat)object0).homeVisitCnt) {
            return false;
        }
        return this.newArticleCnt == ((CafeStat)object0).newArticleCnt ? this.newMemberCnt == ((CafeStat)object0).newMemberCnt : false;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final int getHomeVisitCnt() {
        return this.homeVisitCnt;
    }

    public final int getNewArticleCnt() {
        return this.newArticleCnt;
    }

    public final int getNewMemberCnt() {
        return this.newMemberCnt;
    }

    @Override
    public int hashCode() {
        return this.newMemberCnt + j0.c(this.newArticleCnt, j0.c(this.homeVisitCnt, this.grpid.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    public final void setGrpid(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.grpid = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.v("CafeStat(grpid=", this.homeVisitCnt, this.grpid, ", homeVisitCnt=", ", newArticleCnt=");
        stringBuilder0.append(this.newArticleCnt);
        stringBuilder0.append(", newMemberCnt=");
        stringBuilder0.append(this.newMemberCnt);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

