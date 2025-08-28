package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u009D\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\f\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u0012\u000E\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u001A\u0018\u00010\u0019\u0012\u0006\u0010\u001B\u001A\u00020\f\u0012\u0006\u0010\u001C\u001A\u00020\f\u0012\u0006\u0010\u001D\u001A\u00020\u0005\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\t\u00108\u001A\u00020\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u0005H\u00C6\u0003J\t\u0010:\u001A\u00020\u0005H\u00C6\u0003J\t\u0010;\u001A\u00020\bH\u00C6\u0003J\t\u0010<\u001A\u00020\bH\u00C6\u0003J\t\u0010=\u001A\u00020\u0005H\u00C6\u0003J\t\u0010>\u001A\u00020\fH\u00C6\u0003J\t\u0010?\u001A\u00020\u000EH\u00C6\u0003J\t\u0010@\u001A\u00020\fH\u00C6\u0003J\u000B\u0010A\u001A\u0004\u0018\u00010\u0011H\u00C6\u0003J\t\u0010B\u001A\u00020\u0013H\u00C6\u0003J\u000B\u0010C\u001A\u0004\u0018\u00010\u0015H\u00C6\u0003J\u000B\u0010D\u001A\u0004\u0018\u00010\u0017H\u00C6\u0003J\u0011\u0010E\u001A\n\u0012\u0004\u0012\u00020\u001A\u0018\u00010\u0019H\u00C6\u0003J\t\u0010F\u001A\u00020\fH\u00C6\u0003J\t\u0010G\u001A\u00020\fH\u00C6\u0003J\t\u0010H\u001A\u00020\u0005H\u00C6\u0003J\u00C1\u0001\u0010I\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\f2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u001A\u0018\u00010\u00192\b\b\u0002\u0010\u001B\u001A\u00020\f2\b\b\u0002\u0010\u001C\u001A\u00020\f2\b\b\u0002\u0010\u001D\u001A\u00020\u0005H\u00C6\u0001J\u0013\u0010J\u001A\u00020\f2\b\u0010K\u001A\u0004\u0018\u00010LH\u00D6\u0003J\t\u0010M\u001A\u00020\bH\u00D6\u0001J\t\u0010N\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010#R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010\t\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010&R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010#R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010)R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u000F\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010)R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0013\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0013\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0019\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u001A\u0018\u00010\u0019\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00105R\u0011\u0010\u001B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u0010)R\u0011\u0010\u001C\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010)R\u0011\u0010\u001D\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010#\u00A8\u0006O"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "title", "commentCount", "", "recommendCount", "writerProfileId", "isCloseComment", "", "createdAt", "Ljava/time/OffsetDateTime;", "isNew", "postThumbnail", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "contentSummary", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "table", "Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "writer", "Lnet/daum/android/cafe/v5/domain/model/ProfileModel;", "bestComments", "", "Lnet/daum/android/cafe/v5/domain/model/BestCommentSummaryModel;", "didIRecommend", "isBlinded", "latestCommentId", "<init>", "(JLjava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;Lnet/daum/android/cafe/v5/domain/model/ProfileModel;Ljava/util/List;ZZLjava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getCommentCount", "()I", "getRecommendCount", "getWriterProfileId", "()Z", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getPostThumbnail", "()Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "getContentSummary", "()Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "getWriter", "()Lnet/daum/android/cafe/v5/domain/model/ProfileModel;", "getBestComments", "()Ljava/util/List;", "getDidIRecommend", "getLatestCommentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostForListModel implements a {
    public static final int $stable = 8;
    private final List bestComments;
    private final int commentCount;
    private final ContentSummaryModel contentSummary;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean isBlinded;
    private final boolean isCloseComment;
    private final boolean isNew;
    private final String latestCommentId;
    private final String postId;
    private final OcafePostThumbnailModel postThumbnail;
    private final int recommendCount;
    private final TableSummaryModel table;
    private final long tableId;
    private final String title;
    private final ProfileModel writer;
    private final String writerProfileId;

    public PostForListModel(long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailModel ocafePostThumbnailModel0, ContentSummaryModel contentSummaryModel0, TableSummaryModel tableSummaryModel0, ProfileModel profileModel0, List list0, boolean z2, boolean z3, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(s3, "latestCommentId");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.commentCount = v1;
        this.recommendCount = v2;
        this.writerProfileId = s2;
        this.isCloseComment = z;
        this.createdAt = offsetDateTime0;
        this.isNew = z1;
        this.postThumbnail = ocafePostThumbnailModel0;
        this.contentSummary = contentSummaryModel0;
        this.table = tableSummaryModel0;
        this.writer = profileModel0;
        this.bestComments = list0;
        this.didIRecommend = z2;
        this.isBlinded = z3;
        this.latestCommentId = s3;
    }

    public final long component1() {
        return this.tableId;
    }

    public final OcafePostThumbnailModel component10() {
        return this.postThumbnail;
    }

    public final ContentSummaryModel component11() {
        return this.contentSummary;
    }

    public final TableSummaryModel component12() {
        return this.table;
    }

    public final ProfileModel component13() {
        return this.writer;
    }

    public final List component14() {
        return this.bestComments;
    }

    public final boolean component15() {
        return this.didIRecommend;
    }

    public final boolean component16() {
        return this.isBlinded;
    }

    public final String component17() {
        return this.latestCommentId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.commentCount;
    }

    public final int component5() {
        return this.recommendCount;
    }

    public final String component6() {
        return this.writerProfileId;
    }

    public final boolean component7() {
        return this.isCloseComment;
    }

    public final OffsetDateTime component8() {
        return this.createdAt;
    }

    public final boolean component9() {
        return this.isNew;
    }

    public final PostForListModel copy(long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailModel ocafePostThumbnailModel0, ContentSummaryModel contentSummaryModel0, TableSummaryModel tableSummaryModel0, ProfileModel profileModel0, List list0, boolean z2, boolean z3, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(s3, "latestCommentId");
        return new PostForListModel(v, s, s1, v1, v2, s2, z, offsetDateTime0, z1, ocafePostThumbnailModel0, contentSummaryModel0, tableSummaryModel0, profileModel0, list0, z2, z3, s3);
    }

    public static PostForListModel copy$default(PostForListModel postForListModel0, long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailModel ocafePostThumbnailModel0, ContentSummaryModel contentSummaryModel0, TableSummaryModel tableSummaryModel0, ProfileModel profileModel0, List list0, boolean z2, boolean z3, String s3, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : postForListModel0.tableId;
        String s4 = (v3 & 2) == 0 ? s : postForListModel0.postId;
        String s5 = (v3 & 4) == 0 ? s1 : postForListModel0.title;
        int v5 = (v3 & 8) == 0 ? v1 : postForListModel0.commentCount;
        int v6 = (v3 & 16) == 0 ? v2 : postForListModel0.recommendCount;
        String s6 = (v3 & 0x20) == 0 ? s2 : postForListModel0.writerProfileId;
        boolean z4 = (v3 & 0x40) == 0 ? z : postForListModel0.isCloseComment;
        OffsetDateTime offsetDateTime1 = (v3 & 0x80) == 0 ? offsetDateTime0 : postForListModel0.createdAt;
        boolean z5 = (v3 & 0x100) == 0 ? z1 : postForListModel0.isNew;
        OcafePostThumbnailModel ocafePostThumbnailModel1 = (v3 & 0x200) == 0 ? ocafePostThumbnailModel0 : postForListModel0.postThumbnail;
        ContentSummaryModel contentSummaryModel1 = (v3 & 0x400) == 0 ? contentSummaryModel0 : postForListModel0.contentSummary;
        TableSummaryModel tableSummaryModel1 = (v3 & 0x800) == 0 ? tableSummaryModel0 : postForListModel0.table;
        ProfileModel profileModel1 = (v3 & 0x1000) == 0 ? profileModel0 : postForListModel0.writer;
        List list1 = (v3 & 0x2000) == 0 ? list0 : postForListModel0.bestComments;
        boolean z6 = (v3 & 0x4000) == 0 ? z2 : postForListModel0.didIRecommend;
        boolean z7 = (v3 & 0x8000) == 0 ? z3 : postForListModel0.isBlinded;
        return (v3 & 0x10000) == 0 ? postForListModel0.copy(v4, s4, s5, v5, v6, s6, z4, offsetDateTime1, z5, ocafePostThumbnailModel1, contentSummaryModel1, tableSummaryModel1, profileModel1, list1, z6, z7, s3) : postForListModel0.copy(v4, s4, s5, v5, v6, s6, z4, offsetDateTime1, z5, ocafePostThumbnailModel1, contentSummaryModel1, tableSummaryModel1, profileModel1, list1, z6, z7, postForListModel0.latestCommentId);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostForListModel)) {
            return false;
        }
        if(this.tableId != ((PostForListModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((PostForListModel)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostForListModel)object0).title)) {
            return false;
        }
        if(this.commentCount != ((PostForListModel)object0).commentCount) {
            return false;
        }
        if(this.recommendCount != ((PostForListModel)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostForListModel)object0).writerProfileId)) {
            return false;
        }
        if(this.isCloseComment != ((PostForListModel)object0).isCloseComment) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((PostForListModel)object0).createdAt)) {
            return false;
        }
        if(this.isNew != ((PostForListModel)object0).isNew) {
            return false;
        }
        if(!A.areEqual(this.postThumbnail, ((PostForListModel)object0).postThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((PostForListModel)object0).contentSummary)) {
            return false;
        }
        if(!A.areEqual(this.table, ((PostForListModel)object0).table)) {
            return false;
        }
        if(!A.areEqual(this.writer, ((PostForListModel)object0).writer)) {
            return false;
        }
        if(!A.areEqual(this.bestComments, ((PostForListModel)object0).bestComments)) {
            return false;
        }
        if(this.didIRecommend != ((PostForListModel)object0).didIRecommend) {
            return false;
        }
        return this.isBlinded == ((PostForListModel)object0).isBlinded ? A.areEqual(this.latestCommentId, ((PostForListModel)object0).latestCommentId) : false;
    }

    public final List getBestComments() {
        return this.bestComments;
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

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final String getLatestCommentId() {
        return this.latestCommentId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final OcafePostThumbnailModel getPostThumbnail() {
        return this.postThumbnail;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final TableSummaryModel getTable() {
        return this.table;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ProfileModel getWriter() {
        return this.writer;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        int v = j0.f(z.c(this.createdAt, j0.f(j0.e(j0.c(this.recommendCount, j0.c(this.commentCount, j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title), 0x1F), 0x1F), 0x1F, this.writerProfileId), 0x1F, this.isCloseComment), 0x1F), 0x1F, this.isNew);
        int v1 = 0;
        int v2 = this.postThumbnail == null ? 0 : this.postThumbnail.hashCode();
        int v3 = this.contentSummary.hashCode();
        int v4 = this.table == null ? 0 : this.table.hashCode();
        int v5 = this.writer == null ? 0 : this.writer.hashCode();
        List list0 = this.bestComments;
        if(list0 != null) {
            v1 = list0.hashCode();
        }
        return this.latestCommentId.hashCode() + j0.f(j0.f(((((v3 + (v + v2) * 0x1F) * 0x1F + v4) * 0x1F + v5) * 0x1F + v1) * 0x1F, 0x1F, this.didIRecommend), 0x1F, this.isBlinded);
    }

    public final boolean isBlinded() {
        return this.isBlinded;
    }

    public final boolean isCloseComment() {
        return this.isCloseComment;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostForListModel(tableId=", this.tableId, ", postId=", this.postId);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.isCloseComment);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", postThumbnail=");
        stringBuilder0.append(this.postThumbnail);
        stringBuilder0.append(", contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", table=");
        stringBuilder0.append(this.table);
        stringBuilder0.append(", writer=");
        stringBuilder0.append(this.writer);
        stringBuilder0.append(", bestComments=");
        stringBuilder0.append(this.bestComments);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", isBlinded=");
        stringBuilder0.append(this.isBlinded);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", latestCommentId=", this.latestCommentId, ")");
    }
}

