package net.daum.android.cafe.model.popular.category;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0013\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J=\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\u0006HÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\f¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/model/popular/category/Content;", "", "title", "", "representationImage", "commentCnt", "", "readUrl", "schemeUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getRepresentationImage", "getCommentCnt", "()I", "getReadUrl", "getSchemeUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Content {
    public static final int $stable;
    private final int commentCnt;
    private final String readUrl;
    private final String representationImage;
    private final String schemeUrl;
    private final String title;

    public Content(String s, String s1, int v, String s2, String s3) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s2, "readUrl");
        A.checkNotNullParameter(s3, "schemeUrl");
        super();
        this.title = s;
        this.representationImage = s1;
        this.commentCnt = v;
        this.readUrl = s2;
        this.schemeUrl = s3;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.representationImage;
    }

    public final int component3() {
        return this.commentCnt;
    }

    public final String component4() {
        return this.readUrl;
    }

    public final String component5() {
        return this.schemeUrl;
    }

    public final Content copy(String s, String s1, int v, String s2, String s3) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s2, "readUrl");
        A.checkNotNullParameter(s3, "schemeUrl");
        return new Content(s, s1, v, s2, s3);
    }

    public static Content copy$default(Content content0, String s, String s1, int v, String s2, String s3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = content0.title;
        }
        if((v1 & 2) != 0) {
            s1 = content0.representationImage;
        }
        if((v1 & 4) != 0) {
            v = content0.commentCnt;
        }
        if((v1 & 8) != 0) {
            s2 = content0.readUrl;
        }
        if((v1 & 16) != 0) {
            s3 = content0.schemeUrl;
        }
        return content0.copy(s, s1, v, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Content)) {
            return false;
        }
        if(!A.areEqual(this.title, ((Content)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.representationImage, ((Content)object0).representationImage)) {
            return false;
        }
        if(this.commentCnt != ((Content)object0).commentCnt) {
            return false;
        }
        return A.areEqual(this.readUrl, ((Content)object0).readUrl) ? A.areEqual(this.schemeUrl, ((Content)object0).schemeUrl) : false;
    }

    public final int getCommentCnt() {
        return this.commentCnt;
    }

    public final String getReadUrl() {
        return this.readUrl;
    }

    public final String getRepresentationImage() {
        return this.representationImage;
    }

    public final String getSchemeUrl() {
        return this.schemeUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = this.title.hashCode();
        return this.representationImage == null ? this.schemeUrl.hashCode() + j0.e(j0.c(this.commentCnt, v * 961, 0x1F), 0x1F, this.readUrl) : this.schemeUrl.hashCode() + j0.e(j0.c(this.commentCnt, (v * 0x1F + this.representationImage.hashCode()) * 0x1F, 0x1F), 0x1F, this.readUrl);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("Content(title=", this.title, ", representationImage=", this.representationImage, ", commentCnt=");
        j0.y(this.commentCnt, ", readUrl=", this.readUrl, ", schemeUrl=", stringBuilder0);
        return j0.r(stringBuilder0, this.schemeUrl, ")");
    }
}

