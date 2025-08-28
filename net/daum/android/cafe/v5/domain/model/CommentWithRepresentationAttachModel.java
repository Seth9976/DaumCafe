package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u0005\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0005H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\nH\u00C6\u0003J\t\u00107\u001A\u00020\fH\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\u0005H\u00C6\u0003J\t\u0010;\u001A\u00020\u0011H\u00C6\u0003J\t\u0010<\u001A\u00020\u0013H\u00C6\u0003J\t\u0010=\u001A\u00020\u0013H\u00C6\u0003J\t\u0010>\u001A\u00020\u0016H\u00C6\u0003J\u000B\u0010?\u001A\u0004\u0018\u00010\u0018H\u00C6\u0003J\u00A3\u0001\u0010@\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u00052\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00132\b\b\u0002\u0010\u0015\u001A\u00020\u00162\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u0018H\u00C6\u0001J\u0013\u0010A\u001A\u00020\u00162\b\u0010B\u001A\u0004\u0018\u00010CH\u00D6\u0003J\t\u0010D\u001A\u00020\nH\u00D6\u0001J\t\u0010E\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001CR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001CR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001CR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0013\u0010\r\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001CR\u0011\u0010\u000E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001CR\u0011\u0010\u000F\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001ER\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0011\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010,R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010.R\u0013\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100\u00A8\u0006F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CommentWithRepresentationAttachModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "commentId", "", "tableId", "", "postId", "content", "writerProfileId", "recommendCount", "", "commentType", "Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "replyTo", "rootCommentId", "parentCommentId", "status", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "isNew", "", "thumbnail", "Lnet/daum/android/cafe/v5/domain/model/RepresentationThumbnailModel;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/domain/model/CommentTypeModel;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/domain/model/CommentStatusModel;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/domain/model/RepresentationThumbnailModel;)V", "getCommentId", "()Ljava/lang/String;", "getTableId", "()J", "getPostId", "getContent", "getWriterProfileId", "getRecommendCount", "()I", "getCommentType", "()Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "getReplyTo", "getRootCommentId", "getParentCommentId", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "()Z", "getThumbnail", "()Lnet/daum/android/cafe/v5/domain/model/RepresentationThumbnailModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentWithRepresentationAttachModel implements a {
    public static final int $stable = 8;
    private final String commentId;
    private final CommentTypeModel commentType;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean isNew;
    private final long parentCommentId;
    private final String postId;
    private final int recommendCount;
    private final String replyTo;
    private final String rootCommentId;
    private final CommentStatusModel status;
    private final long tableId;
    private final RepresentationThumbnailModel thumbnail;
    private final OffsetDateTime updatedAt;
    private final String writerProfileId;

    public CommentWithRepresentationAttachModel(String s, long v, String s1, String s2, String s3, int v1, CommentTypeModel commentTypeModel0, String s4, String s5, long v2, CommentStatusModel commentStatusModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailModel representationThumbnailModel0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(commentTypeModel0, "commentType");
        A.checkNotNullParameter(s5, "rootCommentId");
        A.checkNotNullParameter(commentStatusModel0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        super();
        this.commentId = s;
        this.tableId = v;
        this.postId = s1;
        this.content = s2;
        this.writerProfileId = s3;
        this.recommendCount = v1;
        this.commentType = commentTypeModel0;
        this.replyTo = s4;
        this.rootCommentId = s5;
        this.parentCommentId = v2;
        this.status = commentStatusModel0;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.isNew = z;
        this.thumbnail = representationThumbnailModel0;
    }

    public final String component1() {
        return this.commentId;
    }

    public final long component10() {
        return this.parentCommentId;
    }

    public final CommentStatusModel component11() {
        return this.status;
    }

    public final OffsetDateTime component12() {
        return this.createdAt;
    }

    public final OffsetDateTime component13() {
        return this.updatedAt;
    }

    public final boolean component14() {
        return this.isNew;
    }

    public final RepresentationThumbnailModel component15() {
        return this.thumbnail;
    }

    public final long component2() {
        return this.tableId;
    }

    public final String component3() {
        return this.postId;
    }

    public final String component4() {
        return this.content;
    }

    public final String component5() {
        return this.writerProfileId;
    }

    public final int component6() {
        return this.recommendCount;
    }

    public final CommentTypeModel component7() {
        return this.commentType;
    }

    public final String component8() {
        return this.replyTo;
    }

    public final String component9() {
        return this.rootCommentId;
    }

    public final CommentWithRepresentationAttachModel copy(String s, long v, String s1, String s2, String s3, int v1, CommentTypeModel commentTypeModel0, String s4, String s5, long v2, CommentStatusModel commentStatusModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailModel representationThumbnailModel0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(commentTypeModel0, "commentType");
        A.checkNotNullParameter(s5, "rootCommentId");
        A.checkNotNullParameter(commentStatusModel0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        return new CommentWithRepresentationAttachModel(s, v, s1, s2, s3, v1, commentTypeModel0, s4, s5, v2, commentStatusModel0, offsetDateTime0, offsetDateTime1, z, representationThumbnailModel0);
    }

    public static CommentWithRepresentationAttachModel copy$default(CommentWithRepresentationAttachModel commentWithRepresentationAttachModel0, String s, long v, String s1, String s2, String s3, int v1, CommentTypeModel commentTypeModel0, String s4, String s5, long v2, CommentStatusModel commentStatusModel0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailModel representationThumbnailModel0, int v3, Object object0) {
        String s6 = (v3 & 1) == 0 ? s : commentWithRepresentationAttachModel0.commentId;
        long v4 = (v3 & 2) == 0 ? v : commentWithRepresentationAttachModel0.tableId;
        String s7 = (v3 & 4) == 0 ? s1 : commentWithRepresentationAttachModel0.postId;
        String s8 = (v3 & 8) == 0 ? s2 : commentWithRepresentationAttachModel0.content;
        String s9 = (v3 & 16) == 0 ? s3 : commentWithRepresentationAttachModel0.writerProfileId;
        int v5 = (v3 & 0x20) == 0 ? v1 : commentWithRepresentationAttachModel0.recommendCount;
        CommentTypeModel commentTypeModel1 = (v3 & 0x40) == 0 ? commentTypeModel0 : commentWithRepresentationAttachModel0.commentType;
        String s10 = (v3 & 0x80) == 0 ? s4 : commentWithRepresentationAttachModel0.replyTo;
        String s11 = (v3 & 0x100) == 0 ? s5 : commentWithRepresentationAttachModel0.rootCommentId;
        long v6 = (v3 & 0x200) == 0 ? v2 : commentWithRepresentationAttachModel0.parentCommentId;
        CommentStatusModel commentStatusModel1 = (v3 & 0x400) == 0 ? commentStatusModel0 : commentWithRepresentationAttachModel0.status;
        OffsetDateTime offsetDateTime2 = (v3 & 0x800) == 0 ? offsetDateTime0 : commentWithRepresentationAttachModel0.createdAt;
        OffsetDateTime offsetDateTime3 = (v3 & 0x1000) == 0 ? offsetDateTime1 : commentWithRepresentationAttachModel0.updatedAt;
        boolean z1 = (v3 & 0x2000) == 0 ? z : commentWithRepresentationAttachModel0.isNew;
        return (v3 & 0x4000) == 0 ? commentWithRepresentationAttachModel0.copy(s6, v4, s7, s8, s9, v5, commentTypeModel1, s10, s11, v6, commentStatusModel1, offsetDateTime2, offsetDateTime3, z1, representationThumbnailModel0) : commentWithRepresentationAttachModel0.copy(s6, v4, s7, s8, s9, v5, commentTypeModel1, s10, s11, v6, commentStatusModel1, offsetDateTime2, offsetDateTime3, z1, commentWithRepresentationAttachModel0.thumbnail);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CommentWithRepresentationAttachModel)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((CommentWithRepresentationAttachModel)object0).commentId)) {
            return false;
        }
        if(this.tableId != ((CommentWithRepresentationAttachModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((CommentWithRepresentationAttachModel)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.content, ((CommentWithRepresentationAttachModel)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((CommentWithRepresentationAttachModel)object0).writerProfileId)) {
            return false;
        }
        if(this.recommendCount != ((CommentWithRepresentationAttachModel)object0).recommendCount) {
            return false;
        }
        if(this.commentType != ((CommentWithRepresentationAttachModel)object0).commentType) {
            return false;
        }
        if(!A.areEqual(this.replyTo, ((CommentWithRepresentationAttachModel)object0).replyTo)) {
            return false;
        }
        if(!A.areEqual(this.rootCommentId, ((CommentWithRepresentationAttachModel)object0).rootCommentId)) {
            return false;
        }
        if(this.parentCommentId != ((CommentWithRepresentationAttachModel)object0).parentCommentId) {
            return false;
        }
        if(this.status != ((CommentWithRepresentationAttachModel)object0).status) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((CommentWithRepresentationAttachModel)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.updatedAt, ((CommentWithRepresentationAttachModel)object0).updatedAt)) {
            return false;
        }
        return this.isNew == ((CommentWithRepresentationAttachModel)object0).isNew ? A.areEqual(this.thumbnail, ((CommentWithRepresentationAttachModel)object0).thumbnail) : false;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final CommentTypeModel getCommentType() {
        return this.commentType;
    }

    public final String getContent() {
        return this.content;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final long getParentCommentId() {
        return this.parentCommentId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final String getReplyTo() {
        return this.replyTo;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final CommentStatusModel getStatus() {
        return this.status;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final RepresentationThumbnailModel getThumbnail() {
        return this.thumbnail;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(z.c(this.updatedAt, z.c(this.createdAt, (this.status.hashCode() + androidx.compose.ui.contentcapture.a.c(j0.e(((this.commentType.hashCode() + j0.c(this.recommendCount, j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.commentId.hashCode() * 0x1F, 0x1F, this.tableId), 0x1F, this.postId), 0x1F, this.content), 0x1F, this.writerProfileId), 0x1F)) * 0x1F + (this.replyTo == null ? 0 : this.replyTo.hashCode())) * 0x1F, 0x1F, this.rootCommentId), 0x1F, this.parentCommentId)) * 0x1F, 0x1F), 0x1F), 0x1F, this.isNew);
        RepresentationThumbnailModel representationThumbnailModel0 = this.thumbnail;
        if(representationThumbnailModel0 != null) {
            v = representationThumbnailModel0.hashCode();
        }
        return v1 + v;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CommentWithRepresentationAttachModel(commentId=");
        stringBuilder0.append(this.commentId);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        z.z(stringBuilder0, ", postId=", this.postId, ", content=", this.content);
        stringBuilder0.append(", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", commentType=");
        stringBuilder0.append(this.commentType);
        stringBuilder0.append(", replyTo=");
        stringBuilder0.append(this.replyTo);
        stringBuilder0.append(", rootCommentId=");
        stringBuilder0.append(this.rootCommentId);
        stringBuilder0.append(", parentCommentId=");
        stringBuilder0.append(this.parentCommentId);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", thumbnail=");
        stringBuilder0.append(this.thumbnail);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

