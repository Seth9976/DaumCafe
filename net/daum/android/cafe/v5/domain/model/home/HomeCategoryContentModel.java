package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J;\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryContentModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "commentCnt", "", "readUrl", "", "representationImage", "schemeUrl", "title", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCommentCnt", "()J", "getReadUrl", "()Ljava/lang/String;", "getRepresentationImage", "getSchemeUrl", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCategoryContentModel implements a {
    public static final int $stable;
    private final long commentCnt;
    private final String readUrl;
    private final String representationImage;
    private final String schemeUrl;
    private final String title;

    public HomeCategoryContentModel(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "readUrl");
        A.checkNotNullParameter(s1, "representationImage");
        A.checkNotNullParameter(s2, "schemeUrl");
        A.checkNotNullParameter(s3, "title");
        super();
        this.commentCnt = v;
        this.readUrl = s;
        this.representationImage = s1;
        this.schemeUrl = s2;
        this.title = s3;
    }

    public final long component1() {
        return this.commentCnt;
    }

    public final String component2() {
        return this.readUrl;
    }

    public final String component3() {
        return this.representationImage;
    }

    public final String component4() {
        return this.schemeUrl;
    }

    public final String component5() {
        return this.title;
    }

    public final HomeCategoryContentModel copy(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "readUrl");
        A.checkNotNullParameter(s1, "representationImage");
        A.checkNotNullParameter(s2, "schemeUrl");
        A.checkNotNullParameter(s3, "title");
        return new HomeCategoryContentModel(v, s, s1, s2, s3);
    }

    public static HomeCategoryContentModel copy$default(HomeCategoryContentModel homeCategoryContentModel0, long v, String s, String s1, String s2, String s3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeCategoryContentModel0.commentCnt;
        }
        if((v1 & 2) != 0) {
            s = homeCategoryContentModel0.readUrl;
        }
        if((v1 & 4) != 0) {
            s1 = homeCategoryContentModel0.representationImage;
        }
        if((v1 & 8) != 0) {
            s2 = homeCategoryContentModel0.schemeUrl;
        }
        if((v1 & 16) != 0) {
            s3 = homeCategoryContentModel0.title;
        }
        return homeCategoryContentModel0.copy(v, s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryContentModel)) {
            return false;
        }
        if(this.commentCnt != ((HomeCategoryContentModel)object0).commentCnt) {
            return false;
        }
        if(!A.areEqual(this.readUrl, ((HomeCategoryContentModel)object0).readUrl)) {
            return false;
        }
        if(!A.areEqual(this.representationImage, ((HomeCategoryContentModel)object0).representationImage)) {
            return false;
        }
        return A.areEqual(this.schemeUrl, ((HomeCategoryContentModel)object0).schemeUrl) ? A.areEqual(this.title, ((HomeCategoryContentModel)object0).title) : false;
    }

    public final long getCommentCnt() {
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
        return this.title.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.commentCnt) * 0x1F, 0x1F, this.readUrl), 0x1F, this.representationImage), 0x1F, this.schemeUrl);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeCategoryContentModel(commentCnt=", this.commentCnt, ", readUrl=", this.readUrl);
        z.z(stringBuilder0, ", representationImage=", this.representationImage, ", schemeUrl=", this.schemeUrl);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", title=", this.title, ")");
    }
}

