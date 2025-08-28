package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u008D\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E\u0012\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0005H\u00C6\u0003J\t\u00101\u001A\u00020\u0005H\u00C6\u0003J\u000B\u00102\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\t\u00103\u001A\u00020\nH\u00C6\u0003J\t\u00104\u001A\u00020\nH\u00C6\u0003J\t\u00105\u001A\u00020\u0005H\u00C6\u0003J\u000F\u00106\u001A\b\u0012\u0004\u0012\u00020\u00050\u000EH\u00C6\u0003J\t\u00107\u001A\u00020\u0010H\u00C6\u0003J\u000F\u00108\u001A\b\u0012\u0004\u0012\u00020\u00050\u000EH\u00C6\u0003J\u000F\u00109\u001A\b\u0012\u0004\u0012\u00020\u00050\u000EH\u00C6\u0003J\t\u0010:\u001A\u00020\u0014H\u00C6\u0003J\t\u0010;\u001A\u00020\u0016H\u00C6\u0003J\u000B\u0010<\u001A\u0004\u0018\u00010\u0016H\u00C6\u0003J\u00AB\u0001\u0010=\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\u00052\u000E\b\u0002\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u00102\u000E\b\u0002\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E2\u000E\b\u0002\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E2\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u00162\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u00C6\u0001J\u0013\u0010>\u001A\u00020\u00102\b\u0010?\u001A\u0004\u0018\u00010@H\u00D6\u0003J\t\u0010A\u001A\u00020\nH\u00D6\u0001J\t\u0010B\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001DR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001DR\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\'R\u0017\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010&R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00050\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010&R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0013\u0010\u0017\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010-\u00A8\u0006C"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "title", "contentSummary", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "commentCount", "", "recommendCount", "writerProfileId", "options", "", "isCloseComment", "", "shots", "userShots", "status", "Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;IILjava/lang/String;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getContentSummary", "()Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "getCommentCount", "()I", "getRecommendCount", "getWriterProfileId", "getOptions", "()Ljava/util/List;", "()Z", "getShots", "getUserShots", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostModel implements a {
    public static final int $stable = 8;
    private final int commentCount;
    private final ContentSummaryModel contentSummary;
    private final OffsetDateTime createdAt;
    private final boolean isCloseComment;
    private final List options;
    private final String postId;
    private final int recommendCount;
    private final List shots;
    private final PostStatusModel status;
    private final long tableId;
    private final String title;
    private final OffsetDateTime updatedAt;
    private final List userShots;
    private final String writerProfileId;

    public PostModel(long v, String s, String s1, ContentSummaryModel contentSummaryModel0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusModel postStatusModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(list1, "shots");
        A.checkNotNullParameter(list2, "userShots");
        A.checkNotNullParameter(postStatusModel0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.contentSummary = contentSummaryModel0;
        this.commentCount = v1;
        this.recommendCount = v2;
        this.writerProfileId = s2;
        this.options = list0;
        this.isCloseComment = z;
        this.shots = list1;
        this.userShots = list2;
        this.status = postStatusModel0;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
    }

    public final long component1() {
        return this.tableId;
    }

    public final List component10() {
        return this.shots;
    }

    public final List component11() {
        return this.userShots;
    }

    public final PostStatusModel component12() {
        return this.status;
    }

    public final OffsetDateTime component13() {
        return this.createdAt;
    }

    public final OffsetDateTime component14() {
        return this.updatedAt;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final ContentSummaryModel component4() {
        return this.contentSummary;
    }

    public final int component5() {
        return this.commentCount;
    }

    public final int component6() {
        return this.recommendCount;
    }

    public final String component7() {
        return this.writerProfileId;
    }

    public final List component8() {
        return this.options;
    }

    public final boolean component9() {
        return this.isCloseComment;
    }

    public final PostModel copy(long v, String s, String s1, ContentSummaryModel contentSummaryModel0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusModel postStatusModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(list1, "shots");
        A.checkNotNullParameter(list2, "userShots");
        A.checkNotNullParameter(postStatusModel0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        return new PostModel(v, s, s1, contentSummaryModel0, v1, v2, s2, list0, z, list1, list2, postStatusModel0, offsetDateTime0, offsetDateTime1);
    }

    public static PostModel copy$default(PostModel postModel0, long v, String s, String s1, ContentSummaryModel contentSummaryModel0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusModel postStatusModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : postModel0.tableId;
        String s3 = (v3 & 2) == 0 ? s : postModel0.postId;
        String s4 = (v3 & 4) == 0 ? s1 : postModel0.title;
        ContentSummaryModel contentSummaryModel1 = (v3 & 8) == 0 ? contentSummaryModel0 : postModel0.contentSummary;
        int v5 = (v3 & 16) == 0 ? v1 : postModel0.commentCount;
        int v6 = (v3 & 0x20) == 0 ? v2 : postModel0.recommendCount;
        String s5 = (v3 & 0x40) == 0 ? s2 : postModel0.writerProfileId;
        List list3 = (v3 & 0x80) == 0 ? list0 : postModel0.options;
        boolean z1 = (v3 & 0x100) == 0 ? z : postModel0.isCloseComment;
        List list4 = (v3 & 0x200) == 0 ? list1 : postModel0.shots;
        List list5 = (v3 & 0x400) == 0 ? list2 : postModel0.userShots;
        PostStatusModel postStatusModel1 = (v3 & 0x800) == 0 ? postStatusModel0 : postModel0.status;
        OffsetDateTime offsetDateTime2 = (v3 & 0x1000) == 0 ? offsetDateTime0 : postModel0.createdAt;
        return (v3 & 0x2000) == 0 ? postModel0.copy(v4, s3, s4, contentSummaryModel1, v5, v6, s5, list3, z1, list4, list5, postStatusModel1, offsetDateTime2, offsetDateTime1) : postModel0.copy(v4, s3, s4, contentSummaryModel1, v5, v6, s5, list3, z1, list4, list5, postStatusModel1, offsetDateTime2, postModel0.updatedAt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostModel)) {
            return false;
        }
        if(this.tableId != ((PostModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((PostModel)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((PostModel)object0).contentSummary)) {
            return false;
        }
        if(this.commentCount != ((PostModel)object0).commentCount) {
            return false;
        }
        if(this.recommendCount != ((PostModel)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostModel)object0).writerProfileId)) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostModel)object0).options)) {
            return false;
        }
        if(this.isCloseComment != ((PostModel)object0).isCloseComment) {
            return false;
        }
        if(!A.areEqual(this.shots, ((PostModel)object0).shots)) {
            return false;
        }
        if(!A.areEqual(this.userShots, ((PostModel)object0).userShots)) {
            return false;
        }
        if(this.status != ((PostModel)object0).status) {
            return false;
        }
        return A.areEqual(this.createdAt, ((PostModel)object0).createdAt) ? A.areEqual(this.updatedAt, ((PostModel)object0).updatedAt) : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final ContentSummaryModel getContentSummary() {
        return this.contentSummary;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final List getOptions() {
        return this.options;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final List getShots() {
        return this.shots;
    }

    public final PostStatusModel getStatus() {
        return this.status;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final List getUserShots() {
        return this.userShots;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = z.c(this.createdAt, (this.status.hashCode() + j0.i(this.userShots, j0.i(this.shots, j0.f(j0.i(this.options, j0.e(j0.c(this.recommendCount, j0.c(this.commentCount, (j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title) + (this.contentSummary == null ? 0 : this.contentSummary.hashCode())) * 0x1F, 0x1F), 0x1F), 0x1F, this.writerProfileId), 0x1F), 0x1F, this.isCloseComment), 0x1F), 0x1F)) * 0x1F, 0x1F);
        OffsetDateTime offsetDateTime0 = this.updatedAt;
        if(offsetDateTime0 != null) {
            v = offsetDateTime0.hashCode();
        }
        return v1 + v;
    }

    public final boolean isCloseComment() {
        return this.isCloseComment;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostModel(tableId=", this.tableId, ", postId=", this.postId);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", options=");
        stringBuilder0.append(this.options);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.isCloseComment);
        stringBuilder0.append(", shots=");
        stringBuilder0.append(this.shots);
        stringBuilder0.append(", userShots=");
        stringBuilder0.append(this.userShots);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

