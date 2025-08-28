package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\bHÆ\u0003J\t\u0010\u001C\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001E\u001A\u00020\u0005HÆ\u0003JO\u0010\u001F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\u0005HÆ\u0001J\u0013\u0010 \u001A\u00020!2\b\u0010\"\u001A\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001A\u00020%HÖ\u0001J\t\u0010&\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000B\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTablePostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "contentSummary", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "createdAt", "", "postId", "tableId", "", "title", "writerProfileId", "writerProfileNickname", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentSummary", "()Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "getCreatedAt", "()Ljava/lang/String;", "getPostId", "getTableId", "()J", "getTitle", "getWriterProfileId", "getWriterProfileNickname", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendTablePostModel implements a {
    public static final int $stable;
    private final ContentSummaryModel contentSummary;
    private final String createdAt;
    private final String postId;
    private final long tableId;
    private final String title;
    private final String writerProfileId;
    private final String writerProfileNickname;

    public HomeRecommendTablePostModel(ContentSummaryModel contentSummaryModel0, String s, String s1, long v, String s2, String s3, String s4) {
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(s, "createdAt");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(s4, "writerProfileNickname");
        super();
        this.contentSummary = contentSummaryModel0;
        this.createdAt = s;
        this.postId = s1;
        this.tableId = v;
        this.title = s2;
        this.writerProfileId = s3;
        this.writerProfileNickname = s4;
    }

    public final ContentSummaryModel component1() {
        return this.contentSummary;
    }

    public final String component2() {
        return this.createdAt;
    }

    public final String component3() {
        return this.postId;
    }

    public final long component4() {
        return this.tableId;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.writerProfileId;
    }

    public final String component7() {
        return this.writerProfileNickname;
    }

    public final HomeRecommendTablePostModel copy(ContentSummaryModel contentSummaryModel0, String s, String s1, long v, String s2, String s3, String s4) {
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(s, "createdAt");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(s4, "writerProfileNickname");
        return new HomeRecommendTablePostModel(contentSummaryModel0, s, s1, v, s2, s3, s4);
    }

    public static HomeRecommendTablePostModel copy$default(HomeRecommendTablePostModel homeRecommendTablePostModel0, ContentSummaryModel contentSummaryModel0, String s, String s1, long v, String s2, String s3, String s4, int v1, Object object0) {
        ContentSummaryModel contentSummaryModel1 = (v1 & 1) == 0 ? contentSummaryModel0 : homeRecommendTablePostModel0.contentSummary;
        String s5 = (v1 & 2) == 0 ? s : homeRecommendTablePostModel0.createdAt;
        String s6 = (v1 & 4) == 0 ? s1 : homeRecommendTablePostModel0.postId;
        long v2 = (v1 & 8) == 0 ? v : homeRecommendTablePostModel0.tableId;
        String s7 = (v1 & 16) == 0 ? s2 : homeRecommendTablePostModel0.title;
        String s8 = (v1 & 0x20) == 0 ? s3 : homeRecommendTablePostModel0.writerProfileId;
        return (v1 & 0x40) == 0 ? homeRecommendTablePostModel0.copy(contentSummaryModel1, s5, s6, v2, s7, s8, s4) : homeRecommendTablePostModel0.copy(contentSummaryModel1, s5, s6, v2, s7, s8, homeRecommendTablePostModel0.writerProfileNickname);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendTablePostModel)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((HomeRecommendTablePostModel)object0).contentSummary)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((HomeRecommendTablePostModel)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.postId, ((HomeRecommendTablePostModel)object0).postId)) {
            return false;
        }
        if(this.tableId != ((HomeRecommendTablePostModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.title, ((HomeRecommendTablePostModel)object0).title)) {
            return false;
        }
        return A.areEqual(this.writerProfileId, ((HomeRecommendTablePostModel)object0).writerProfileId) ? A.areEqual(this.writerProfileNickname, ((HomeRecommendTablePostModel)object0).writerProfileNickname) : false;
    }

    public final ContentSummaryModel getContentSummary() {
        return this.contentSummary;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    public final String getWriterProfileNickname() {
        return this.writerProfileNickname;
    }

    @Override
    public int hashCode() {
        return this.writerProfileNickname.hashCode() + j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(j0.e(this.contentSummary.hashCode() * 0x1F, 0x1F, this.createdAt), 0x1F, this.postId), 0x1F, this.tableId), 0x1F, this.title), 0x1F, this.writerProfileId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeRecommendTablePostModel(contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        z.z(stringBuilder0, ", title=", this.title, ", writerProfileId=", this.writerProfileId);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", writerProfileNickname=", this.writerProfileNickname, ")");
    }
}

