package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00050\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\t\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0014\u0010\u0015J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0005H\u00C6\u0003J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\tH\u00C6\u0003J\u000F\u0010+\u001A\b\u0012\u0004\u0012\u00020\u00050\u000BH\u00C6\u0003J\t\u0010,\u001A\u00020\rH\u00C6\u0003J\t\u0010-\u001A\u00020\u000FH\u00C6\u0003J\t\u0010.\u001A\u00020\tH\u00C6\u0003J\t\u0010/\u001A\u00020\u0012H\u00C6\u0003J\t\u00100\u001A\u00020\u0012H\u00C6\u0003J}\u00101\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00050\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\t2\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u0012H\u00C6\u0001J\u0013\u00102\u001A\u00020\t2\b\u00103\u001A\u0004\u0018\u000104H\u00D6\u0003J\t\u00105\u001A\u00020\u0012H\u00D6\u0001J\t\u00106\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0019R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u001CR\u0017\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00050\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0010\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u001CR\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010$\u00A8\u00067"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostDetailModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "title", "writerProfileId", "isCloseComment", "", "options", "", "status", "Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;", "createdAt", "Ljava/time/OffsetDateTime;", "isNew", "commentCount", "", "recommendCount", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;Ljava/time/OffsetDateTime;ZII)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getWriterProfileId", "()Z", "getOptions", "()Ljava/util/List;", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/PostStatusModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getCommentCount", "()I", "getRecommendCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostDetailModel implements a {
    public static final int $stable = 8;
    private final int commentCount;
    private final OffsetDateTime createdAt;
    private final boolean isCloseComment;
    private final boolean isNew;
    private final List options;
    private final String postId;
    private final int recommendCount;
    private final PostStatusModel status;
    private final long tableId;
    private final String title;
    private final String writerProfileId;

    public PostDetailModel(long v, String s, String s1, String s2, boolean z, List list0, PostStatusModel postStatusModel0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postStatusModel0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.writerProfileId = s2;
        this.isCloseComment = z;
        this.options = list0;
        this.status = postStatusModel0;
        this.createdAt = offsetDateTime0;
        this.isNew = z1;
        this.commentCount = v1;
        this.recommendCount = v2;
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.commentCount;
    }

    public final int component11() {
        return this.recommendCount;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.writerProfileId;
    }

    public final boolean component5() {
        return this.isCloseComment;
    }

    public final List component6() {
        return this.options;
    }

    public final PostStatusModel component7() {
        return this.status;
    }

    public final OffsetDateTime component8() {
        return this.createdAt;
    }

    public final boolean component9() {
        return this.isNew;
    }

    public final PostDetailModel copy(long v, String s, String s1, String s2, boolean z, List list0, PostStatusModel postStatusModel0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postStatusModel0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        return new PostDetailModel(v, s, s1, s2, z, list0, postStatusModel0, offsetDateTime0, z1, v1, v2);
    }

    public static PostDetailModel copy$default(PostDetailModel postDetailModel0, long v, String s, String s1, String s2, boolean z, List list0, PostStatusModel postStatusModel0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : postDetailModel0.tableId;
        String s3 = (v3 & 2) == 0 ? s : postDetailModel0.postId;
        String s4 = (v3 & 4) == 0 ? s1 : postDetailModel0.title;
        String s5 = (v3 & 8) == 0 ? s2 : postDetailModel0.writerProfileId;
        boolean z2 = (v3 & 16) == 0 ? z : postDetailModel0.isCloseComment;
        List list1 = (v3 & 0x20) == 0 ? list0 : postDetailModel0.options;
        PostStatusModel postStatusModel1 = (v3 & 0x40) == 0 ? postStatusModel0 : postDetailModel0.status;
        OffsetDateTime offsetDateTime1 = (v3 & 0x80) == 0 ? offsetDateTime0 : postDetailModel0.createdAt;
        boolean z3 = (v3 & 0x100) == 0 ? z1 : postDetailModel0.isNew;
        int v5 = (v3 & 0x200) == 0 ? v1 : postDetailModel0.commentCount;
        return (v3 & 0x400) == 0 ? postDetailModel0.copy(v4, s3, s4, s5, z2, list1, postStatusModel1, offsetDateTime1, z3, v5, v2) : postDetailModel0.copy(v4, s3, s4, s5, z2, list1, postStatusModel1, offsetDateTime1, z3, v5, postDetailModel0.recommendCount);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostDetailModel)) {
            return false;
        }
        if(this.tableId != ((PostDetailModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((PostDetailModel)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostDetailModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostDetailModel)object0).writerProfileId)) {
            return false;
        }
        if(this.isCloseComment != ((PostDetailModel)object0).isCloseComment) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostDetailModel)object0).options)) {
            return false;
        }
        if(this.status != ((PostDetailModel)object0).status) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((PostDetailModel)object0).createdAt)) {
            return false;
        }
        if(this.isNew != ((PostDetailModel)object0).isNew) {
            return false;
        }
        return this.commentCount == ((PostDetailModel)object0).commentCount ? this.recommendCount == ((PostDetailModel)object0).recommendCount : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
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

    public final PostStatusModel getStatus() {
        return this.status;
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

    @Override
    public int hashCode() {
        return this.recommendCount + j0.c(this.commentCount, j0.f(z.c(this.createdAt, (this.status.hashCode() + j0.i(this.options, j0.f(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title), 0x1F, this.writerProfileId), 0x1F, this.isCloseComment), 0x1F)) * 0x1F, 0x1F), 0x1F, this.isNew), 0x1F);
    }

    public final boolean isCloseComment() {
        return this.isCloseComment;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostDetailModel(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", title=", this.title, ", writerProfileId=", this.writerProfileId);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.isCloseComment);
        stringBuilder0.append(", options=");
        stringBuilder0.append(this.options);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

