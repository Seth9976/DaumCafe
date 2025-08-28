package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u00A7\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\u0006\u0010\u000E\u001A\u00020\u0005\u0012\u0006\u0010\u000F\u001A\u00020\u0005\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0011\u0012\u0006\u0010\u0013\u001A\u00020\n\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u0012\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00050\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0019\u0012\u0006\u0010\u001A\u001A\u00020\u0005\u0012\u0006\u0010\u001B\u001A\u00020\n\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\t\u00108\u001A\u00020\u0005H\u00C6\u0003J\t\u00109\u001A\u00020\u0005H\u00C6\u0003J\t\u0010:\u001A\u00020\u0005H\u00C6\u0003J\t\u0010;\u001A\u00020\u0005H\u00C6\u0003J\t\u0010<\u001A\u00020\nH\u00C6\u0003J\t\u0010=\u001A\u00020\u0005H\u00C6\u0003J\t\u0010>\u001A\u00020\u0005H\u00C6\u0003J\t\u0010?\u001A\u00020\u0005H\u00C6\u0003J\t\u0010@\u001A\u00020\u0005H\u00C6\u0003J\t\u0010A\u001A\u00020\u0005H\u00C6\u0003J\t\u0010B\u001A\u00020\u0011H\u00C6\u0003J\t\u0010C\u001A\u00020\u0011H\u00C6\u0003J\t\u0010D\u001A\u00020\nH\u00C6\u0003J\u000B\u0010E\u001A\u0004\u0018\u00010\u0015H\u00C6\u0003J\u000F\u0010F\u001A\b\u0012\u0004\u0012\u00020\u00050\u0017H\u00C6\u0003J\t\u0010G\u001A\u00020\u0019H\u00C6\u0003J\t\u0010H\u001A\u00020\u0005H\u00C6\u0003J\t\u0010I\u001A\u00020\nH\u00C6\u0003J\u00CF\u0001\u0010J\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010\f\u001A\u00020\u00052\b\b\u0002\u0010\r\u001A\u00020\u00052\b\b\u0002\u0010\u000E\u001A\u00020\u00052\b\b\u0002\u0010\u000F\u001A\u00020\u00052\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00112\b\b\u0002\u0010\u0013\u001A\u00020\n2\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u00152\u000E\b\u0002\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00050\u00172\b\b\u0002\u0010\u0018\u001A\u00020\u00192\b\b\u0002\u0010\u001A\u001A\u00020\u00052\b\b\u0002\u0010\u001B\u001A\u00020\nH\u00C6\u0001J\u0013\u0010K\u001A\u00020\n2\b\u0010L\u001A\u0004\u0018\u00010MH\u00D6\u0003J\t\u0010N\u001A\u00020\u0011H\u00D6\u0001J\t\u0010O\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010!R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010!R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010!R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010!R\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010!R\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010!R\u0011\u0010\u000E\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010!R\u0011\u0010\u000F\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010!R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010-R\u0011\u0010\u0013\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010&R\u0013\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0017\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00050\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0011\u0010\u0018\u001A\u00020\u0019\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00105R\u0011\u0010\u001A\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u0010!R\u0011\u0010\u001B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010&\u00A8\u0006P"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchPostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "tableName", "", "tableImageUrl", "title", "content", "hasMoreContent", "", "postImageUrl", "postUrl", "tableUrl", "profileId", "nickname", "recommendCount", "", "commentCount", "didIRecommend", "postThumbnail", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "shots", "", "createdAt", "Ljava/time/OffsetDateTime;", "postId", "isNew", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)V", "getTableId", "()J", "getTableName", "()Ljava/lang/String;", "getTableImageUrl", "getTitle", "getContent", "getHasMoreContent", "()Z", "getPostImageUrl", "getPostUrl", "getTableUrl", "getProfileId", "getNickname", "getRecommendCount", "()I", "getCommentCount", "getDidIRecommend", "getPostThumbnail", "()Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "getShots", "()Ljava/util/List;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getPostId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeShotSearchPostModel implements a {
    public static final int $stable = 8;
    private final int commentCount;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean hasMoreContent;
    private final boolean isNew;
    private final String nickname;
    private final String postId;
    private final String postImageUrl;
    private final OcafePostThumbnailModel postThumbnail;
    private final String postUrl;
    private final String profileId;
    private final int recommendCount;
    private final List shots;
    private final long tableId;
    private final String tableImageUrl;
    private final String tableName;
    private final String tableUrl;
    private final String title;

    public OcafeShotSearchPostModel(long v, String s, String s1, String s2, String s3, boolean z, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z1, OcafePostThumbnailModel ocafePostThumbnailModel0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z2) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableImageUrl");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        A.checkNotNullParameter(s4, "postImageUrl");
        A.checkNotNullParameter(s5, "postUrl");
        A.checkNotNullParameter(s6, "tableUrl");
        A.checkNotNullParameter(s7, "profileId");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s9, "postId");
        super();
        this.tableId = v;
        this.tableName = s;
        this.tableImageUrl = s1;
        this.title = s2;
        this.content = s3;
        this.hasMoreContent = z;
        this.postImageUrl = s4;
        this.postUrl = s5;
        this.tableUrl = s6;
        this.profileId = s7;
        this.nickname = s8;
        this.recommendCount = v1;
        this.commentCount = v2;
        this.didIRecommend = z1;
        this.postThumbnail = ocafePostThumbnailModel0;
        this.shots = list0;
        this.createdAt = offsetDateTime0;
        this.postId = s9;
        this.isNew = z2;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component10() {
        return this.profileId;
    }

    public final String component11() {
        return this.nickname;
    }

    public final int component12() {
        return this.recommendCount;
    }

    public final int component13() {
        return this.commentCount;
    }

    public final boolean component14() {
        return this.didIRecommend;
    }

    public final OcafePostThumbnailModel component15() {
        return this.postThumbnail;
    }

    public final List component16() {
        return this.shots;
    }

    public final OffsetDateTime component17() {
        return this.createdAt;
    }

    public final String component18() {
        return this.postId;
    }

    public final boolean component19() {
        return this.isNew;
    }

    public final String component2() {
        return this.tableName;
    }

    public final String component3() {
        return this.tableImageUrl;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.content;
    }

    public final boolean component6() {
        return this.hasMoreContent;
    }

    public final String component7() {
        return this.postImageUrl;
    }

    public final String component8() {
        return this.postUrl;
    }

    public final String component9() {
        return this.tableUrl;
    }

    public final OcafeShotSearchPostModel copy(long v, String s, String s1, String s2, String s3, boolean z, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z1, OcafePostThumbnailModel ocafePostThumbnailModel0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z2) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableImageUrl");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        A.checkNotNullParameter(s4, "postImageUrl");
        A.checkNotNullParameter(s5, "postUrl");
        A.checkNotNullParameter(s6, "tableUrl");
        A.checkNotNullParameter(s7, "profileId");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s9, "postId");
        return new OcafeShotSearchPostModel(v, s, s1, s2, s3, z, s4, s5, s6, s7, s8, v1, v2, z1, ocafePostThumbnailModel0, list0, offsetDateTime0, s9, z2);
    }

    public static OcafeShotSearchPostModel copy$default(OcafeShotSearchPostModel ocafeShotSearchPostModel0, long v, String s, String s1, String s2, String s3, boolean z, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z1, OcafePostThumbnailModel ocafePostThumbnailModel0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : ocafeShotSearchPostModel0.tableId;
        String s10 = (v3 & 2) == 0 ? s : ocafeShotSearchPostModel0.tableName;
        String s11 = (v3 & 4) == 0 ? s1 : ocafeShotSearchPostModel0.tableImageUrl;
        String s12 = (v3 & 8) == 0 ? s2 : ocafeShotSearchPostModel0.title;
        String s13 = (v3 & 16) == 0 ? s3 : ocafeShotSearchPostModel0.content;
        boolean z3 = (v3 & 0x20) == 0 ? z : ocafeShotSearchPostModel0.hasMoreContent;
        String s14 = (v3 & 0x40) == 0 ? s4 : ocafeShotSearchPostModel0.postImageUrl;
        String s15 = (v3 & 0x80) == 0 ? s5 : ocafeShotSearchPostModel0.postUrl;
        String s16 = (v3 & 0x100) == 0 ? s6 : ocafeShotSearchPostModel0.tableUrl;
        String s17 = (v3 & 0x200) == 0 ? s7 : ocafeShotSearchPostModel0.profileId;
        String s18 = (v3 & 0x400) == 0 ? s8 : ocafeShotSearchPostModel0.nickname;
        int v5 = (v3 & 0x800) == 0 ? v1 : ocafeShotSearchPostModel0.recommendCount;
        int v6 = (v3 & 0x1000) == 0 ? v2 : ocafeShotSearchPostModel0.commentCount;
        boolean z4 = (v3 & 0x2000) == 0 ? z1 : ocafeShotSearchPostModel0.didIRecommend;
        OcafePostThumbnailModel ocafePostThumbnailModel1 = (v3 & 0x4000) == 0 ? ocafePostThumbnailModel0 : ocafeShotSearchPostModel0.postThumbnail;
        List list1 = (v3 & 0x8000) == 0 ? list0 : ocafeShotSearchPostModel0.shots;
        OffsetDateTime offsetDateTime1 = (v3 & 0x10000) == 0 ? offsetDateTime0 : ocafeShotSearchPostModel0.createdAt;
        String s19 = (v3 & 0x20000) == 0 ? s9 : ocafeShotSearchPostModel0.postId;
        return (v3 & 0x40000) == 0 ? ocafeShotSearchPostModel0.copy(v4, s10, s11, s12, s13, z3, s14, s15, s16, s17, s18, v5, v6, z4, ocafePostThumbnailModel1, list1, offsetDateTime1, s19, z2) : ocafeShotSearchPostModel0.copy(v4, s10, s11, s12, s13, z3, s14, s15, s16, s17, s18, v5, v6, z4, ocafePostThumbnailModel1, list1, offsetDateTime1, s19, ocafeShotSearchPostModel0.isNew);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeShotSearchPostModel)) {
            return false;
        }
        if(this.tableId != ((OcafeShotSearchPostModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OcafeShotSearchPostModel)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.tableImageUrl, ((OcafeShotSearchPostModel)object0).tableImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.title, ((OcafeShotSearchPostModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((OcafeShotSearchPostModel)object0).content)) {
            return false;
        }
        if(this.hasMoreContent != ((OcafeShotSearchPostModel)object0).hasMoreContent) {
            return false;
        }
        if(!A.areEqual(this.postImageUrl, ((OcafeShotSearchPostModel)object0).postImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.postUrl, ((OcafeShotSearchPostModel)object0).postUrl)) {
            return false;
        }
        if(!A.areEqual(this.tableUrl, ((OcafeShotSearchPostModel)object0).tableUrl)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeShotSearchPostModel)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeShotSearchPostModel)object0).nickname)) {
            return false;
        }
        if(this.recommendCount != ((OcafeShotSearchPostModel)object0).recommendCount) {
            return false;
        }
        if(this.commentCount != ((OcafeShotSearchPostModel)object0).commentCount) {
            return false;
        }
        if(this.didIRecommend != ((OcafeShotSearchPostModel)object0).didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.postThumbnail, ((OcafeShotSearchPostModel)object0).postThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.shots, ((OcafeShotSearchPostModel)object0).shots)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OcafeShotSearchPostModel)object0).createdAt)) {
            return false;
        }
        return A.areEqual(this.postId, ((OcafeShotSearchPostModel)object0).postId) ? this.isNew == ((OcafeShotSearchPostModel)object0).isNew : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final String getContent() {
        return this.content;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final boolean getHasMoreContent() {
        return this.hasMoreContent;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getPostImageUrl() {
        return this.postImageUrl;
    }

    public final OcafePostThumbnailModel getPostThumbnail() {
        return this.postThumbnail;
    }

    public final String getPostUrl() {
        return this.postUrl;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final List getShots() {
        return this.shots;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableImageUrl() {
        return this.tableImageUrl;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getTableUrl() {
        return this.tableUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.c(this.commentCount, j0.c(this.recommendCount, j0.e(j0.e(j0.e(j0.e(j0.e(j0.f(j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.tableName), 0x1F, this.tableImageUrl), 0x1F, this.title), 0x1F, this.content), 0x1F, this.hasMoreContent), 0x1F, this.postImageUrl), 0x1F, this.postUrl), 0x1F, this.tableUrl), 0x1F, this.profileId), 0x1F, this.nickname), 0x1F), 0x1F), 0x1F, this.didIRecommend);
        return this.postThumbnail == null ? Boolean.hashCode(this.isNew) + j0.e(z.c(this.createdAt, j0.i(this.shots, v * 0x1F, 0x1F), 0x1F), 0x1F, this.postId) : Boolean.hashCode(this.isNew) + j0.e(z.c(this.createdAt, j0.i(this.shots, (v + this.postThumbnail.hashCode()) * 0x1F, 0x1F), 0x1F), 0x1F, this.postId);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OcafeShotSearchPostModel(tableId=", this.tableId, ", tableName=", this.tableName);
        z.z(stringBuilder0, ", tableImageUrl=", this.tableImageUrl, ", title=", this.title);
        stringBuilder0.append(", content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", hasMoreContent=");
        stringBuilder0.append(this.hasMoreContent);
        z.z(stringBuilder0, ", postImageUrl=", this.postImageUrl, ", postUrl=", this.postUrl);
        z.z(stringBuilder0, ", tableUrl=", this.tableUrl, ", profileId=", this.profileId);
        stringBuilder0.append(", nickname=");
        stringBuilder0.append(this.nickname);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", postThumbnail=");
        stringBuilder0.append(this.postThumbnail);
        stringBuilder0.append(", shots=");
        stringBuilder0.append(this.shots);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

