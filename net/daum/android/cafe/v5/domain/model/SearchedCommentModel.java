package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\'\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u007F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0016\u0010\u0017J\t\u0010+\u001A\u00020\u0003H\u00C6\u0003J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\t\u0010-\u001A\u00020\u0006H\u00C6\u0003J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0003H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\u0010H\u00C6\u0003J\t\u00107\u001A\u00020\u0012H\u00C6\u0003J\t\u00108\u001A\u00020\u0012H\u00C6\u0003J\t\u00109\u001A\u00020\u0015H\u00C6\u0003J\u009F\u0001\u0010:\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00122\b\b\u0002\u0010\u0014\u001A\u00020\u0015H\u00C6\u0001J\u0013\u0010;\u001A\u00020\u00152\b\u0010<\u001A\u0004\u0018\u00010=H\u00D6\u0003J\t\u0010>\u001A\u00020\u0010H\u00D6\u0001J\t\u0010?\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0019R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0019R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0019R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0019R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0019R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0019R\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0019R\u0011\u0010\u000E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0019R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0011\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010(R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010*\u00A8\u0006@"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedCommentModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "commentId", "", "postId", "tableId", "", "tableName", "title", "content", "url", "imageUrl", "emoticonUrl", "postUrl", "nickname", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "isNew", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Z)V", "getCommentId", "()Ljava/lang/String;", "getPostId", "getTableId", "()J", "getTableName", "getTitle", "getContent", "getUrl", "getImageUrl", "getEmoticonUrl", "getPostUrl", "getNickname", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchedCommentModel implements a {
    public static final int $stable = 8;
    private final String commentId;
    private final String content;
    private final OffsetDateTime createdAt;
    private final String emoticonUrl;
    private final String imageUrl;
    private final boolean isNew;
    private final String nickname;
    private final String postId;
    private final String postUrl;
    private final int recommendCount;
    private final long tableId;
    private final String tableName;
    private final String title;
    private final OffsetDateTime updatedAt;
    private final String url;

    public SearchedCommentModel(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "tableName");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "content");
        A.checkNotNullParameter(s5, "url");
        A.checkNotNullParameter(s6, "imageUrl");
        A.checkNotNullParameter(s7, "emoticonUrl");
        A.checkNotNullParameter(s8, "postUrl");
        A.checkNotNullParameter(s9, "nickname");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        super();
        this.commentId = s;
        this.postId = s1;
        this.tableId = v;
        this.tableName = s2;
        this.title = s3;
        this.content = s4;
        this.url = s5;
        this.imageUrl = s6;
        this.emoticonUrl = s7;
        this.postUrl = s8;
        this.nickname = s9;
        this.recommendCount = v1;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.isNew = z;
    }

    public final String component1() {
        return this.commentId;
    }

    public final String component10() {
        return this.postUrl;
    }

    public final String component11() {
        return this.nickname;
    }

    public final int component12() {
        return this.recommendCount;
    }

    public final OffsetDateTime component13() {
        return this.createdAt;
    }

    public final OffsetDateTime component14() {
        return this.updatedAt;
    }

    public final boolean component15() {
        return this.isNew;
    }

    public final String component2() {
        return this.postId;
    }

    public final long component3() {
        return this.tableId;
    }

    public final String component4() {
        return this.tableName;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.content;
    }

    public final String component7() {
        return this.url;
    }

    public final String component8() {
        return this.imageUrl;
    }

    public final String component9() {
        return this.emoticonUrl;
    }

    public final SearchedCommentModel copy(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "tableName");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "content");
        A.checkNotNullParameter(s5, "url");
        A.checkNotNullParameter(s6, "imageUrl");
        A.checkNotNullParameter(s7, "emoticonUrl");
        A.checkNotNullParameter(s8, "postUrl");
        A.checkNotNullParameter(s9, "nickname");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        return new SearchedCommentModel(s, s1, v, s2, s3, s4, s5, s6, s7, s8, s9, v1, offsetDateTime0, offsetDateTime1, z);
    }

    public static SearchedCommentModel copy$default(SearchedCommentModel searchedCommentModel0, String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, int v2, Object object0) {
        String s10 = (v2 & 1) == 0 ? s : searchedCommentModel0.commentId;
        String s11 = (v2 & 2) == 0 ? s1 : searchedCommentModel0.postId;
        long v3 = (v2 & 4) == 0 ? v : searchedCommentModel0.tableId;
        String s12 = (v2 & 8) == 0 ? s2 : searchedCommentModel0.tableName;
        String s13 = (v2 & 16) == 0 ? s3 : searchedCommentModel0.title;
        String s14 = (v2 & 0x20) == 0 ? s4 : searchedCommentModel0.content;
        String s15 = (v2 & 0x40) == 0 ? s5 : searchedCommentModel0.url;
        String s16 = (v2 & 0x80) == 0 ? s6 : searchedCommentModel0.imageUrl;
        String s17 = (v2 & 0x100) == 0 ? s7 : searchedCommentModel0.emoticonUrl;
        String s18 = (v2 & 0x200) == 0 ? s8 : searchedCommentModel0.postUrl;
        String s19 = (v2 & 0x400) == 0 ? s9 : searchedCommentModel0.nickname;
        int v4 = (v2 & 0x800) == 0 ? v1 : searchedCommentModel0.recommendCount;
        OffsetDateTime offsetDateTime2 = (v2 & 0x1000) == 0 ? offsetDateTime0 : searchedCommentModel0.createdAt;
        OffsetDateTime offsetDateTime3 = (v2 & 0x2000) == 0 ? offsetDateTime1 : searchedCommentModel0.updatedAt;
        return (v2 & 0x4000) == 0 ? searchedCommentModel0.copy(s10, s11, v3, s12, s13, s14, s15, s16, s17, s18, s19, v4, offsetDateTime2, offsetDateTime3, z) : searchedCommentModel0.copy(s10, s11, v3, s12, s13, s14, s15, s16, s17, s18, s19, v4, offsetDateTime2, offsetDateTime3, searchedCommentModel0.isNew);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchedCommentModel)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((SearchedCommentModel)object0).commentId)) {
            return false;
        }
        if(!A.areEqual(this.postId, ((SearchedCommentModel)object0).postId)) {
            return false;
        }
        if(this.tableId != ((SearchedCommentModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((SearchedCommentModel)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.title, ((SearchedCommentModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((SearchedCommentModel)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.url, ((SearchedCommentModel)object0).url)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((SearchedCommentModel)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.emoticonUrl, ((SearchedCommentModel)object0).emoticonUrl)) {
            return false;
        }
        if(!A.areEqual(this.postUrl, ((SearchedCommentModel)object0).postUrl)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((SearchedCommentModel)object0).nickname)) {
            return false;
        }
        if(this.recommendCount != ((SearchedCommentModel)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((SearchedCommentModel)object0).createdAt)) {
            return false;
        }
        return A.areEqual(this.updatedAt, ((SearchedCommentModel)object0).updatedAt) ? this.isNew == ((SearchedCommentModel)object0).isNew : false;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getContent() {
        return this.content;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final String getEmoticonUrl() {
        return this.emoticonUrl;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getPostUrl() {
        return this.postUrl;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isNew) + z.c(this.updatedAt, z.c(this.createdAt, j0.c(this.recommendCount, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(this.commentId.hashCode() * 0x1F, 0x1F, this.postId), 0x1F, this.tableId), 0x1F, this.tableName), 0x1F, this.title), 0x1F, this.content), 0x1F, this.url), 0x1F, this.imageUrl), 0x1F, this.emoticonUrl), 0x1F, this.postUrl), 0x1F, this.nickname), 0x1F), 0x1F), 0x1F);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("SearchedCommentModel(commentId=", this.commentId, ", postId=", this.postId, ", tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", tableName=");
        stringBuilder0.append(this.tableName);
        z.z(stringBuilder0, ", title=", this.title, ", content=", this.content);
        z.z(stringBuilder0, ", url=", this.url, ", imageUrl=", this.imageUrl);
        z.z(stringBuilder0, ", emoticonUrl=", this.emoticonUrl, ", postUrl=", this.postUrl);
        stringBuilder0.append(", nickname=");
        stringBuilder0.append(this.nickname);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

