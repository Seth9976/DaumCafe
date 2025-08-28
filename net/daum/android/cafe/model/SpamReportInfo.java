package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB/\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J1\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\n¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/model/SpamReportInfo;", "Ljava/io/Serializable;", "grpcode", "", "grpId", "fldid", "dataId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpcode", "()Ljava/lang/String;", "getGrpId", "getFldid", "getDataId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SpamReportInfo implements Serializable {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/SpamReportInfo$Companion;", "", "<init>", "()V", "fromArticle", "Lnet/daum/android/cafe/model/SpamReportInfo;", "article", "Lnet/daum/android/cafe/model/Article;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final SpamReportInfo fromArticle(Article article0) {
            return article0 == null ? new SpamReportInfo(null, null, null, null, 15, null) : new SpamReportInfo(article0.getGrpcode(), article0.getGrpid(), article0.getFldid(), article0.getDataidToString());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String dataId;
    private final String fldid;
    private final String grpId;
    private final String grpcode;

    static {
        SpamReportInfo.Companion = new Companion(null);
    }

    public SpamReportInfo() {
        this(null, null, null, null, 15, null);
    }

    public SpamReportInfo(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "grpId");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s3, "dataId");
        super();
        this.grpcode = s;
        this.grpId = s1;
        this.fldid = s2;
        this.dataId = s3;
    }

    public SpamReportInfo(String s, String s1, String s2, String s3, int v, s s4) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            s1 = "";
        }
        if((v & 4) != 0) {
            s2 = "";
        }
        if((v & 8) != 0) {
            s3 = "";
        }
        this(s, s1, s2, s3);
    }

    public final String component1() {
        return this.grpcode;
    }

    public final String component2() {
        return this.grpId;
    }

    public final String component3() {
        return this.fldid;
    }

    public final String component4() {
        return this.dataId;
    }

    public final SpamReportInfo copy(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "grpId");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s3, "dataId");
        return new SpamReportInfo(s, s1, s2, s3);
    }

    public static SpamReportInfo copy$default(SpamReportInfo spamReportInfo0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = spamReportInfo0.grpcode;
        }
        if((v & 2) != 0) {
            s1 = spamReportInfo0.grpId;
        }
        if((v & 4) != 0) {
            s2 = spamReportInfo0.fldid;
        }
        if((v & 8) != 0) {
            s3 = spamReportInfo0.dataId;
        }
        return spamReportInfo0.copy(s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SpamReportInfo)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((SpamReportInfo)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.grpId, ((SpamReportInfo)object0).grpId)) {
            return false;
        }
        return A.areEqual(this.fldid, ((SpamReportInfo)object0).fldid) ? A.areEqual(this.dataId, ((SpamReportInfo)object0).dataId) : false;
    }

    public static final SpamReportInfo fromArticle(Article article0) {
        return SpamReportInfo.Companion.fromArticle(article0);
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpId() {
        return this.grpId;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    @Override
    public int hashCode() {
        return this.dataId.hashCode() + j0.e(j0.e(this.grpcode.hashCode() * 0x1F, 0x1F, this.grpId), 0x1F, this.fldid);
    }

    @Override
    public String toString() {
        return a.t(a.w("SpamReportInfo(grpcode=", this.grpcode, ", grpId=", this.grpId, ", fldid="), this.fldid, ", dataId=", this.dataId, ")");
    }
}

