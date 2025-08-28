package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\tHÆ\u0003J;\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\tHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceArticleModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "fldId", "", "dataId", "", "title", "boardName", "commentCount", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;I)V", "getFldId", "()Ljava/lang/String;", "getDataId", "()J", "getTitle", "getBoardName", "getCommentCount", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeHotPlaceArticleModel implements a {
    public static final int $stable;
    private final String boardName;
    private final int commentCount;
    private final long dataId;
    private final String fldId;
    private final String title;

    public HomeHotPlaceArticleModel(String s, long v, String s1, String s2, int v1) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "boardName");
        super();
        this.fldId = s;
        this.dataId = v;
        this.title = s1;
        this.boardName = s2;
        this.commentCount = v1;
    }

    public final String component1() {
        return this.fldId;
    }

    public final long component2() {
        return this.dataId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.boardName;
    }

    public final int component5() {
        return this.commentCount;
    }

    public final HomeHotPlaceArticleModel copy(String s, long v, String s1, String s2, int v1) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "boardName");
        return new HomeHotPlaceArticleModel(s, v, s1, s2, v1);
    }

    public static HomeHotPlaceArticleModel copy$default(HomeHotPlaceArticleModel homeHotPlaceArticleModel0, String s, long v, String s1, String s2, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = homeHotPlaceArticleModel0.fldId;
        }
        if((v2 & 2) != 0) {
            v = homeHotPlaceArticleModel0.dataId;
        }
        if((v2 & 4) != 0) {
            s1 = homeHotPlaceArticleModel0.title;
        }
        if((v2 & 8) != 0) {
            s2 = homeHotPlaceArticleModel0.boardName;
        }
        if((v2 & 16) != 0) {
            v1 = homeHotPlaceArticleModel0.commentCount;
        }
        return homeHotPlaceArticleModel0.copy(s, v, s1, s2, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeHotPlaceArticleModel)) {
            return false;
        }
        if(!A.areEqual(this.fldId, ((HomeHotPlaceArticleModel)object0).fldId)) {
            return false;
        }
        if(this.dataId != ((HomeHotPlaceArticleModel)object0).dataId) {
            return false;
        }
        if(!A.areEqual(this.title, ((HomeHotPlaceArticleModel)object0).title)) {
            return false;
        }
        return A.areEqual(this.boardName, ((HomeHotPlaceArticleModel)object0).boardName) ? this.commentCount == ((HomeHotPlaceArticleModel)object0).commentCount : false;
    }

    public final String getBoardName() {
        return this.boardName;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final long getDataId() {
        return this.dataId;
    }

    public final String getFldId() {
        return this.fldId;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.commentCount + j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.fldId.hashCode() * 0x1F, 0x1F, this.dataId), 0x1F, this.title), 0x1F, this.boardName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeHotPlaceArticleModel(fldId=");
        stringBuilder0.append(this.fldId);
        stringBuilder0.append(", dataId=");
        stringBuilder0.append(this.dataId);
        z.z(stringBuilder0, ", title=", this.title, ", boardName=", this.boardName);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

