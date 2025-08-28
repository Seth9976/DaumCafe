package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J;\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableRegularGuestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "imageUrl", "", "rank", "", "name", "totalPostCount", "totalCommentCount", "<init>", "(Ljava/lang/String;JLjava/lang/String;JJ)V", "getImageUrl", "()Ljava/lang/String;", "getRank", "()J", "getName", "getTotalPostCount", "getTotalCommentCount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRegularGuestModel implements a {
    public static final int $stable;
    private final String imageUrl;
    private final String name;
    private final long rank;
    private final long totalCommentCount;
    private final long totalPostCount;

    public OtableRegularGuestModel(String s, long v, String s1, long v1, long v2) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(s1, "name");
        super();
        this.imageUrl = s;
        this.rank = v;
        this.name = s1;
        this.totalPostCount = v1;
        this.totalCommentCount = v2;
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final long component2() {
        return this.rank;
    }

    public final String component3() {
        return this.name;
    }

    public final long component4() {
        return this.totalPostCount;
    }

    public final long component5() {
        return this.totalCommentCount;
    }

    public final OtableRegularGuestModel copy(String s, long v, String s1, long v1, long v2) {
        A.checkNotNullParameter(s, "imageUrl");
        A.checkNotNullParameter(s1, "name");
        return new OtableRegularGuestModel(s, v, s1, v1, v2);
    }

    public static OtableRegularGuestModel copy$default(OtableRegularGuestModel otableRegularGuestModel0, String s, long v, String s1, long v1, long v2, int v3, Object object0) {
        String s2 = (v3 & 1) == 0 ? s : otableRegularGuestModel0.imageUrl;
        long v4 = (v3 & 2) == 0 ? v : otableRegularGuestModel0.rank;
        String s3 = (v3 & 4) == 0 ? s1 : otableRegularGuestModel0.name;
        long v5 = (v3 & 8) == 0 ? v1 : otableRegularGuestModel0.totalPostCount;
        return (v3 & 16) == 0 ? otableRegularGuestModel0.copy(s2, v4, s3, v5, v2) : otableRegularGuestModel0.copy(s2, v4, s3, v5, otableRegularGuestModel0.totalCommentCount);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableRegularGuestModel)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableRegularGuestModel)object0).imageUrl)) {
            return false;
        }
        if(this.rank != ((OtableRegularGuestModel)object0).rank) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableRegularGuestModel)object0).name)) {
            return false;
        }
        return this.totalPostCount == ((OtableRegularGuestModel)object0).totalPostCount ? this.totalCommentCount == ((OtableRegularGuestModel)object0).totalCommentCount : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final long getRank() {
        return this.rank;
    }

    public final long getTotalCommentCount() {
        return this.totalCommentCount;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.totalCommentCount) + androidx.compose.ui.contentcapture.a.c(j0.e(androidx.compose.ui.contentcapture.a.c(this.imageUrl.hashCode() * 0x1F, 0x1F, this.rank), 0x1F, this.name), 0x1F, this.totalPostCount);
    }

    @Override
    public String toString() {
        return "OtableRegularGuestModel(imageUrl=" + this.imageUrl + ", rank=" + this.rank + ", name=" + this.name + ", totalPostCount=" + this.totalPostCount + ", totalCommentCount=" + this.totalCommentCount + ")";
    }
}

