package net.daum.android.cafe.v5.presentation.model;

import G5.t;
import Zd.c;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.domain.usecase.block.a;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.CommentStatus;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0001bB\u00A9\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0017\u001A\u00020\u0013\u0012\u0006\u0010\u0018\u001A\u00020\u0013\u0012\u0006\u0010\u0019\u001A\u00020\u0013\u0012\u0006\u0010\u001A\u001A\u00020\u001B\u0012\u0006\u0010\u001C\u001A\u00020\u0013\u0012\u0006\u0010\u001D\u001A\u00020\u0001\u0012\b\b\u0002\u0010\u001E\u001A\u00020\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0006\u0010?\u001A\u00020@J\u0006\u0010A\u001A\u00020@J\u0006\u0010B\u001A\u00020\u0013J\u0006\u0010C\u001A\u00020\u0013J\u0006\u0010D\u001A\u00020EJ\u0006\u0010F\u001A\u00020\u0013J\u0006\u0010G\u001A\u00020\u0013J\t\u0010H\u001A\u00020\u0003H\u00C6\u0003J\t\u0010I\u001A\u00020\u0003H\u00C6\u0003J\t\u0010J\u001A\u00020\u0006H\u00C6\u0003J\t\u0010K\u001A\u00020\bH\u00C6\u0003J\t\u0010L\u001A\u00020\nH\u00C6\u0003J\t\u0010M\u001A\u00020\nH\u00C6\u0003J\t\u0010N\u001A\u00020\rH\u00C6\u0003J\u000B\u0010O\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010P\u001A\u00020\u0003H\u00C6\u0003J\t\u0010Q\u001A\u00020\u0011H\u00C6\u0003J\t\u0010R\u001A\u00020\u0013H\u00C6\u0003J\u000F\u0010S\u001A\b\u0012\u0004\u0012\u00020\u00160\u0015H\u00C6\u0003J\t\u0010T\u001A\u00020\u0013H\u00C6\u0003J\t\u0010U\u001A\u00020\u0013H\u00C6\u0003J\t\u0010V\u001A\u00020\u0013H\u00C6\u0003J\t\u0010W\u001A\u00020\u001BH\u00C6\u0003J\t\u0010X\u001A\u00020\u0013H\u00C6\u0003J\t\u0010Y\u001A\u00020\u0001H\u00C2\u0003J\t\u0010Z\u001A\u00020\u0003H\u00C6\u0003J\u00CF\u0001\u0010[\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\r2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u00032\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0017\u001A\u00020\u00132\b\b\u0002\u0010\u0018\u001A\u00020\u00132\b\b\u0002\u0010\u0019\u001A\u00020\u00132\b\b\u0002\u0010\u001A\u001A\u00020\u001B2\b\b\u0002\u0010\u001C\u001A\u00020\u00132\b\b\u0002\u0010\u001D\u001A\u00020\u00012\b\b\u0002\u0010\u001E\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010\\\u001A\u00020\u00132\b\u0010]\u001A\u0004\u0018\u00010^H\u00D6\u0003J\t\u0010_\u001A\u00020\bH\u00D6\u0001J\t\u0010`\u001A\u00020\u0013H\u0096\u0001J\t\u0010a\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010)R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010\"R\u0011\u0010\u000F\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010\"R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u00101R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00160\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0011\u0010\u0017\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u00101R\u0011\u0010\u0018\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00101R\u0011\u0010\u0019\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00101R\u0011\u0010\u001A\u001A\u00020\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00107R\u0011\u0010\u001C\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u00101R\u000E\u0010\u001D\u001A\u00020\u0001X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u001E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u0010\"R\u0011\u00109\u001A\u00020\u00138F\u00A2\u0006\u0006\u001A\u0004\b:\u00101R\u0011\u0010;\u001A\u00020\u00138F\u00A2\u0006\u0006\u001A\u0004\b;\u00101R\u001A\u0010<\u001A\u00020\u0013X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b<\u00101\"\u0004\b=\u0010>\u00A8\u0006c"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfile;", "commentId", "", "content", "writer", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentWriter;", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "commentType", "Lnet/daum/android/cafe/v5/presentation/model/CommentType;", "mentionedNickname", "rootCommentId", "status", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/CommentStatus;", "isPostWriter", "", "attachments", "", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment;", "isFirstComment", "didIRecommend", "didIWrite", "badgeType", "Lnet/daum/android/cafe/v5/presentation/model/BadgeType;", "isNew", "_blockedProfile", "commentsString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OtableCommentWriter;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/presentation/model/CommentType;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/CommentStatus;ZLjava/util/List;ZZZLnet/daum/android/cafe/v5/presentation/model/BadgeType;ZLnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfile;Ljava/lang/String;)V", "getCommentId", "()Ljava/lang/String;", "getContent", "getWriter", "()Lnet/daum/android/cafe/v5/presentation/model/OtableCommentWriter;", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "getCommentType", "()Lnet/daum/android/cafe/v5/presentation/model/CommentType;", "getMentionedNickname", "getRootCommentId", "getStatus", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/comments/CommentStatus;", "()Z", "getAttachments", "()Ljava/util/List;", "getDidIRecommend", "getDidIWrite", "getBadgeType", "()Lnet/daum/android/cafe/v5/presentation/model/BadgeType;", "getCommentsString", "hasBadge", "getHasBadge", "isShowMoreButtons", "isHightLightOnce", "setHightLightOnce", "(Z)V", "commentIdAsLong", "", "rootCommentIdAsLong", "getAndResetHightLight", "isDeleted", "toRequestCommentId", "Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;", "isReply", "isParentComment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "", "hashCode", "isBlocked", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostComment implements a {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public static boolean a(net.daum.android.cafe.v5.domain.usecase.block.b b0, OtablePostCommentModel otablePostCommentModel0) {
            return Companion.from$lambda$1(b0, otablePostCommentModel0);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(net.daum.android.cafe.v5.domain.base.a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((OtablePostCommentModel)a0), b0);
        }

        public OtablePostComment from(OtablePostCommentModel otablePostCommentModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            A.checkNotNullParameter(otablePostCommentModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            String s = otablePostCommentModel0.getCommentId();
            String s1 = otablePostCommentModel0.getContent();
            OtableCommentWriter otableCommentWriter0 = OtableCommentWriter.Companion.from(otablePostCommentModel0.getWriter());
            int v = otablePostCommentModel0.getRecommendCount();
            OffsetDateTime offsetDateTime0 = otablePostCommentModel0.getCreatedAt();
            OffsetDateTime offsetDateTime1 = otablePostCommentModel0.getUpdatedAt();
            CommentType commentType0 = CommentType.Companion.from(otablePostCommentModel0.getCommentType());
            String s2 = otablePostCommentModel0.getMentionedNickname();
            String s3 = otablePostCommentModel0.getRootCommentId();
            CommentStatus commentStatus0 = CommentStatus.Companion.from(otablePostCommentModel0.getStatus());
            boolean z = otablePostCommentModel0.getWriter().isPostWriter();
            Iterable iterable0 = otablePostCommentModel0.getAttachments();
            net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Companion otableCommentAttachment$Companion0 = OtableCommentAttachment.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(otableCommentAttachment$Companion0.from(((OtableCommentAttachmentModel)object0)));
            }
            BadgeType badgeType0 = BadgeType.Companion.from(otablePostCommentModel0.getBadgeType());
            t t0 = new t(7, b0, otablePostCommentModel0);
            kotlinx.serialization.json.b.Default.getSerializersModule();
            return new OtablePostComment(s, s1, otableCommentWriter0, v, offsetDateTime0, offsetDateTime1, commentType0, s2, s3, commentStatus0, z, arrayList0, otablePostCommentModel0.isFirstComment(), otablePostCommentModel0.getDidIRecommend(), otablePostCommentModel0.getDidIWrite(), badgeType0, otablePostCommentModel0.isNew(), t0, kotlinx.serialization.json.b.Default.encodeToString(OtablePostCommentModel.Companion.serializer(), otablePostCommentModel0));
        }

        private static final boolean from$lambda$1(net.daum.android.cafe.v5.domain.usecase.block.b b0, OtablePostCommentModel otablePostCommentModel0) {
            return b0.invoke(otablePostCommentModel0.getWriter().getProfileId());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final a _blockedProfile;
    private final List attachments;
    private final BadgeType badgeType;
    private final String commentId;
    private final CommentType commentType;
    private final String commentsString;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean didIWrite;
    private final boolean isFirstComment;
    private boolean isHightLightOnce;
    private final boolean isNew;
    private final boolean isPostWriter;
    private final String mentionedNickname;
    private final int recommendCount;
    private final String rootCommentId;
    private final CommentStatus status;
    private final OffsetDateTime updatedAt;
    private final OtableCommentWriter writer;

    static {
        OtablePostComment.Companion = new Companion(null);
        OtablePostComment.$stable = 8;
    }

    public OtablePostComment(String s, String s1, OtableCommentWriter otableCommentWriter0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentType commentType0, String s2, String s3, CommentStatus commentStatus0, boolean z, List list0, boolean z1, boolean z2, boolean z3, BadgeType badgeType0, boolean z4, a a0, String s4) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriter0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentType0, "commentType");
        A.checkNotNullParameter(s3, "rootCommentId");
        A.checkNotNullParameter(commentStatus0, "status");
        A.checkNotNullParameter(list0, "attachments");
        A.checkNotNullParameter(badgeType0, "badgeType");
        A.checkNotNullParameter(a0, "_blockedProfile");
        A.checkNotNullParameter(s4, "commentsString");
        super();
        this.commentId = s;
        this.content = s1;
        this.writer = otableCommentWriter0;
        this.recommendCount = v;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.commentType = commentType0;
        this.mentionedNickname = s2;
        this.rootCommentId = s3;
        this.status = commentStatus0;
        this.isPostWriter = z;
        this.attachments = list0;
        this.isFirstComment = z1;
        this.didIRecommend = z2;
        this.didIWrite = z3;
        this.badgeType = badgeType0;
        this.isNew = z4;
        this._blockedProfile = a0;
        this.commentsString = s4;
    }

    public OtablePostComment(String s, String s1, OtableCommentWriter otableCommentWriter0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentType commentType0, String s2, String s3, CommentStatus commentStatus0, boolean z, List list0, boolean z1, boolean z2, boolean z3, BadgeType badgeType0, boolean z4, a a0, String s4, int v1, s s5) {
        this(s, s1, otableCommentWriter0, v, offsetDateTime0, offsetDateTime1, commentType0, s2, s3, commentStatus0, z, list0, z1, z2, z3, badgeType0, z4, a0, ((v1 & 0x40000) == 0 ? s4 : ""));
    }

    public final long commentIdAsLong() {
        return c.toLongOrDefault(this.commentId, 0L);
    }

    public final String component1() {
        return this.commentId;
    }

    public final CommentStatus component10() {
        return this.status;
    }

    public final boolean component11() {
        return this.isPostWriter;
    }

    public final List component12() {
        return this.attachments;
    }

    public final boolean component13() {
        return this.isFirstComment;
    }

    public final boolean component14() {
        return this.didIRecommend;
    }

    public final boolean component15() {
        return this.didIWrite;
    }

    public final BadgeType component16() {
        return this.badgeType;
    }

    public final boolean component17() {
        return this.isNew;
    }

    private final a component18() {
        return this._blockedProfile;
    }

    public final String component19() {
        return this.commentsString;
    }

    public final String component2() {
        return this.content;
    }

    public final OtableCommentWriter component3() {
        return this.writer;
    }

    public final int component4() {
        return this.recommendCount;
    }

    public final OffsetDateTime component5() {
        return this.createdAt;
    }

    public final OffsetDateTime component6() {
        return this.updatedAt;
    }

    public final CommentType component7() {
        return this.commentType;
    }

    public final String component8() {
        return this.mentionedNickname;
    }

    public final String component9() {
        return this.rootCommentId;
    }

    public final OtablePostComment copy(String s, String s1, OtableCommentWriter otableCommentWriter0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentType commentType0, String s2, String s3, CommentStatus commentStatus0, boolean z, List list0, boolean z1, boolean z2, boolean z3, BadgeType badgeType0, boolean z4, a a0, String s4) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriter0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentType0, "commentType");
        A.checkNotNullParameter(s3, "rootCommentId");
        A.checkNotNullParameter(commentStatus0, "status");
        A.checkNotNullParameter(list0, "attachments");
        A.checkNotNullParameter(badgeType0, "badgeType");
        A.checkNotNullParameter(a0, "_blockedProfile");
        A.checkNotNullParameter(s4, "commentsString");
        return new OtablePostComment(s, s1, otableCommentWriter0, v, offsetDateTime0, offsetDateTime1, commentType0, s2, s3, commentStatus0, z, list0, z1, z2, z3, badgeType0, z4, a0, s4);
    }

    public static OtablePostComment copy$default(OtablePostComment otablePostComment0, String s, String s1, OtableCommentWriter otableCommentWriter0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentType commentType0, String s2, String s3, CommentStatus commentStatus0, boolean z, List list0, boolean z1, boolean z2, boolean z3, BadgeType badgeType0, boolean z4, a a0, String s4, int v1, Object object0) {
        String s5 = (v1 & 1) == 0 ? s : otablePostComment0.commentId;
        String s6 = (v1 & 2) == 0 ? s1 : otablePostComment0.content;
        OtableCommentWriter otableCommentWriter1 = (v1 & 4) == 0 ? otableCommentWriter0 : otablePostComment0.writer;
        int v2 = (v1 & 8) == 0 ? v : otablePostComment0.recommendCount;
        OffsetDateTime offsetDateTime2 = (v1 & 16) == 0 ? offsetDateTime0 : otablePostComment0.createdAt;
        OffsetDateTime offsetDateTime3 = (v1 & 0x20) == 0 ? offsetDateTime1 : otablePostComment0.updatedAt;
        CommentType commentType1 = (v1 & 0x40) == 0 ? commentType0 : otablePostComment0.commentType;
        String s7 = (v1 & 0x80) == 0 ? s2 : otablePostComment0.mentionedNickname;
        String s8 = (v1 & 0x100) == 0 ? s3 : otablePostComment0.rootCommentId;
        CommentStatus commentStatus1 = (v1 & 0x200) == 0 ? commentStatus0 : otablePostComment0.status;
        boolean z5 = (v1 & 0x400) == 0 ? z : otablePostComment0.isPostWriter;
        List list1 = (v1 & 0x800) == 0 ? list0 : otablePostComment0.attachments;
        boolean z6 = (v1 & 0x1000) == 0 ? z1 : otablePostComment0.isFirstComment;
        boolean z7 = (v1 & 0x2000) == 0 ? z2 : otablePostComment0.didIRecommend;
        boolean z8 = (v1 & 0x4000) == 0 ? z3 : otablePostComment0.didIWrite;
        BadgeType badgeType1 = (v1 & 0x8000) == 0 ? badgeType0 : otablePostComment0.badgeType;
        boolean z9 = (v1 & 0x10000) == 0 ? z4 : otablePostComment0.isNew;
        a a1 = (v1 & 0x20000) == 0 ? a0 : otablePostComment0._blockedProfile;
        return (v1 & 0x40000) == 0 ? otablePostComment0.copy(s5, s6, otableCommentWriter1, v2, offsetDateTime2, offsetDateTime3, commentType1, s7, s8, commentStatus1, z5, list1, z6, z7, z8, badgeType1, z9, a1, s4) : otablePostComment0.copy(s5, s6, otableCommentWriter1, v2, offsetDateTime2, offsetDateTime3, commentType1, s7, s8, commentStatus1, z5, list1, z6, z7, z8, badgeType1, z9, a1, otablePostComment0.commentsString);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePostComment)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((OtablePostComment)object0).commentId)) {
            return false;
        }
        if(!A.areEqual(this.content, ((OtablePostComment)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writer, ((OtablePostComment)object0).writer)) {
            return false;
        }
        if(this.recommendCount != ((OtablePostComment)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OtablePostComment)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.updatedAt, ((OtablePostComment)object0).updatedAt)) {
            return false;
        }
        if(this.commentType != ((OtablePostComment)object0).commentType) {
            return false;
        }
        if(!A.areEqual(this.mentionedNickname, ((OtablePostComment)object0).mentionedNickname)) {
            return false;
        }
        if(!A.areEqual(this.rootCommentId, ((OtablePostComment)object0).rootCommentId)) {
            return false;
        }
        if(this.status != ((OtablePostComment)object0).status) {
            return false;
        }
        if(this.isPostWriter != ((OtablePostComment)object0).isPostWriter) {
            return false;
        }
        if(!A.areEqual(this.attachments, ((OtablePostComment)object0).attachments)) {
            return false;
        }
        if(this.isFirstComment != ((OtablePostComment)object0).isFirstComment) {
            return false;
        }
        if(this.didIRecommend != ((OtablePostComment)object0).didIRecommend) {
            return false;
        }
        if(this.didIWrite != ((OtablePostComment)object0).didIWrite) {
            return false;
        }
        if(this.badgeType != ((OtablePostComment)object0).badgeType) {
            return false;
        }
        if(this.isNew != ((OtablePostComment)object0).isNew) {
            return false;
        }
        return A.areEqual(this._blockedProfile, ((OtablePostComment)object0)._blockedProfile) ? A.areEqual(this.commentsString, ((OtablePostComment)object0).commentsString) : false;
    }

    public final boolean getAndResetHightLight() {
        boolean z = this.isHightLightOnce;
        this.isHightLightOnce = false;
        return z;
    }

    public final List getAttachments() {
        return this.attachments;
    }

    public final BadgeType getBadgeType() {
        return this.badgeType;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final CommentType getCommentType() {
        return this.commentType;
    }

    public final String getCommentsString() {
        return this.commentsString;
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

    public final boolean getDidIWrite() {
        return this.didIWrite;
    }

    public final boolean getHasBadge() {
        return this.badgeType.isValid();
    }

    public final String getMentionedNickname() {
        return this.mentionedNickname;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final CommentStatus getStatus() {
        return this.status;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final OtableCommentWriter getWriter() {
        return this.writer;
    }

    @Override
    public int hashCode() {
        int v = z.c(this.updatedAt, z.c(this.createdAt, j0.c(this.recommendCount, (this.writer.hashCode() + j0.e(this.commentId.hashCode() * 0x1F, 0x1F, this.content)) * 0x1F, 0x1F), 0x1F), 0x1F);
        int v1 = this.commentType.hashCode();
        return this.mentionedNickname == null ? this.commentsString.hashCode() + (this._blockedProfile.hashCode() + j0.f((this.badgeType.hashCode() + j0.f(j0.f(j0.f(j0.i(this.attachments, j0.f((this.status.hashCode() + j0.e((v1 + v) * 961, 0x1F, this.rootCommentId)) * 0x1F, 0x1F, this.isPostWriter), 0x1F), 0x1F, this.isFirstComment), 0x1F, this.didIRecommend), 0x1F, this.didIWrite)) * 0x1F, 0x1F, this.isNew)) * 0x1F : this.commentsString.hashCode() + (this._blockedProfile.hashCode() + j0.f((this.badgeType.hashCode() + j0.f(j0.f(j0.f(j0.i(this.attachments, j0.f((this.status.hashCode() + j0.e(((v1 + v) * 0x1F + this.mentionedNickname.hashCode()) * 0x1F, 0x1F, this.rootCommentId)) * 0x1F, 0x1F, this.isPostWriter), 0x1F), 0x1F, this.isFirstComment), 0x1F, this.didIRecommend), 0x1F, this.didIWrite)) * 0x1F, 0x1F, this.isNew)) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.a
    public boolean isBlocked() {
        return this._blockedProfile.isBlocked();
    }

    public final boolean isDeleted() {
        return this.status == CommentStatus.DELETED;
    }

    public final boolean isFirstComment() {
        return this.isFirstComment;
    }

    public final boolean isHightLightOnce() {
        return this.isHightLightOnce;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final boolean isParentComment() {
        return A.areEqual(this.commentId, this.rootCommentId);
    }

    public final boolean isPostWriter() {
        return this.isPostWriter;
    }

    public final boolean isReply() {
        return !A.areEqual(this.commentId, this.rootCommentId);
    }

    public final boolean isShowMoreButtons() {
        return this.badgeType != BadgeType.BOT;
    }

    public final long rootCommentIdAsLong() {
        return c.toLongOrDefault(this.rootCommentId, 0L);
    }

    public final void setHightLightOnce(boolean z) {
        this.isHightLightOnce = z;
    }

    public final OtableRequestCommentId toRequestCommentId() {
        return new OtableRequestCommentId(this.commentId, this.rootCommentId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OtablePostComment(commentId=", this.commentId, ", content=", this.content, ", writer=");
        stringBuilder0.append(this.writer);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(", commentType=");
        stringBuilder0.append(this.commentType);
        stringBuilder0.append(", mentionedNickname=");
        stringBuilder0.append(this.mentionedNickname);
        stringBuilder0.append(", rootCommentId=");
        stringBuilder0.append(this.rootCommentId);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", isPostWriter=");
        stringBuilder0.append(this.isPostWriter);
        stringBuilder0.append(", attachments=");
        stringBuilder0.append(this.attachments);
        stringBuilder0.append(", isFirstComment=");
        stringBuilder0.append(this.isFirstComment);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", didIWrite=");
        stringBuilder0.append(this.didIWrite);
        stringBuilder0.append(", badgeType=");
        stringBuilder0.append(this.badgeType);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", _blockedProfile=");
        stringBuilder0.append(this._blockedProfile);
        stringBuilder0.append(", commentsString=");
        return j0.r(stringBuilder0, this.commentsString, ")");
    }
}

