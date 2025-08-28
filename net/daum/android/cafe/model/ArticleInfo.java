package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\'\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/model/ArticleInfo;", "Ljava/io/Serializable;", "grpcode", "", "fldid", "dataid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "article", "Lnet/daum/android/cafe/model/Article;", "(Lnet/daum/android/cafe/model/Article;)V", "getGrpcode", "()Ljava/lang/String;", "getFldid", "getDataid", "mode", "getMode", "setMode", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleInfo implements Serializable {
    public static final int $stable = 8;
    private final String dataid;
    private final String fldid;
    private final String grpcode;
    private String mode;

    public ArticleInfo(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        super();
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
    }

    public ArticleInfo(Article article0) {
        A.checkNotNullParameter(article0, "article");
        String s = article0.getCafeInfo().getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        this(s, article0.getFldid(), article0.getDataidToString());
    }

    public final String component1() {
        return this.grpcode;
    }

    public final String component2() {
        return this.fldid;
    }

    public final String component3() {
        return this.dataid;
    }

    public final ArticleInfo copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        return new ArticleInfo(s, s1, s2);
    }

    public static ArticleInfo copy$default(ArticleInfo articleInfo0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = articleInfo0.grpcode;
        }
        if((v & 2) != 0) {
            s1 = articleInfo0.fldid;
        }
        if((v & 4) != 0) {
            s2 = articleInfo0.dataid;
        }
        return articleInfo0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ArticleInfo)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((ArticleInfo)object0).grpcode)) {
            return false;
        }
        return A.areEqual(this.fldid, ((ArticleInfo)object0).fldid) ? A.areEqual(this.dataid, ((ArticleInfo)object0).dataid) : false;
    }

    public final String getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getMode() {
        return this.mode;
    }

    @Override
    public int hashCode() {
        return this.dataid.hashCode() + j0.e(this.grpcode.hashCode() * 0x1F, 0x1F, this.fldid);
    }

    public final void setMode(String s) {
        this.mode = s;
    }

    @Override
    public String toString() {
        return j0.r(a.w("ArticleInfo(grpcode=", this.grpcode, ", fldid=", this.fldid, ", dataid="), this.dataid, ")");
    }
}

