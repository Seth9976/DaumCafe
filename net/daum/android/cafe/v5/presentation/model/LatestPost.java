package net.daum.android.cafe.v5.presentation.model;

import G5.t;
import android.content.Context;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.domain.model.BestCommentSummaryModel;
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel;
import net.daum.android.cafe.v5.domain.model.PostForListModel;
import net.daum.android.cafe.v5.domain.model.ProfileModel;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;
import net.daum.android.cafe.v5.domain.usecase.block.a;
import net.daum.android.cafe.v5.presentation.base.b;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0001mB\u00BB\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0004\u0012\u0006\u0010\u0012\u001A\u00020\u0004\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u000B\u0012\u0006\u0010\u0016\u001A\u00020\u0004\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u0004\u0012\u0006\u0010\u001A\u001A\u00020\u000B\u0012\u0006\u0010\u001B\u001A\u00020\b\u0012\b\b\u0002\u0010\u001C\u001A\u00020\u000B\u0012\u0006\u0010\u001D\u001A\u00020\u0004\u0012\u000E\b\u0002\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020 0\u001F\u0012\u0006\u0010!\u001A\u00020\u0002\u00A2\u0006\u0004\b\"\u0010#J\u000E\u0010\u0019\u001A\u00020\u00042\u0006\u0010O\u001A\u00020PJ\t\u0010Q\u001A\u00020\u0004H\u00C6\u0003J\t\u0010R\u001A\u00020\u0006H\u00C6\u0003J\t\u0010S\u001A\u00020\bH\u00C6\u0003J\t\u0010T\u001A\u00020\bH\u00C6\u0003J\t\u0010U\u001A\u00020\u000BH\u00C6\u0003J\t\u0010V\u001A\u00020\rH\u00C6\u0003J\t\u0010W\u001A\u00020\u0004H\u00C6\u0003J\t\u0010X\u001A\u00020\u0010H\u00C6\u0003J\t\u0010Y\u001A\u00020\u0004H\u00C6\u0003J\t\u0010Z\u001A\u00020\u0004H\u00C6\u0003J\t\u0010[\u001A\u00020\u0014H\u00C6\u0003J\t\u0010\\\u001A\u00020\u000BH\u00C6\u0003J\t\u0010]\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010^\u001A\u0004\u0018\u00010\u0018H\u00C6\u0003J\t\u0010_\u001A\u00020\u0004H\u00C6\u0003J\t\u0010`\u001A\u00020\u000BH\u00C6\u0003J\t\u0010a\u001A\u00020\bH\u00C6\u0003J\t\u0010b\u001A\u00020\u000BH\u00C6\u0003J\t\u0010c\u001A\u00020\u0004H\u00C6\u0003J\u000F\u0010d\u001A\b\u0012\u0004\u0012\u00020 0\u001FH\u00C6\u0003J\t\u0010e\u001A\u00020\u0002H\u00C2\u0003J\u00E3\u0001\u0010f\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00042\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\u00042\b\b\u0002\u0010\u0012\u001A\u00020\u00042\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u000B2\b\b\u0002\u0010\u0016\u001A\u00020\u00042\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001A\u00020\u00042\b\b\u0002\u0010\u001A\u001A\u00020\u000B2\b\b\u0002\u0010\u001B\u001A\u00020\b2\b\b\u0002\u0010\u001C\u001A\u00020\u000B2\b\b\u0002\u0010\u001D\u001A\u00020\u00042\u000E\b\u0002\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020 0\u001F2\b\b\u0002\u0010!\u001A\u00020\u0002H\u00C6\u0001J\u0013\u0010g\u001A\u00020\u000B2\b\u0010h\u001A\u0004\u0018\u00010iH\u00D6\u0003J\t\u0010j\u001A\u00020\bH\u00D6\u0001J\t\u0010k\u001A\u00020\u000BH\u0096\u0001J\t\u0010l\u001A\u00020\u0004H\u00D6\u0001R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u001A\u0010\u0007\u001A\u00020\bX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001A\u0010\t\u001A\u00020\bX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001A\u0010\n\u001A\u00020\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b.\u0010/\"\u0004\b0\u00101R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0011\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u0010%R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00106R\u0011\u0010\u0011\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010%R\u0011\u0010\u0012\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u0010%R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010:R\u0011\u0010\u0015\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010/R\u0011\u0010\u0016\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010%R\u0013\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b<\u0010=R\u0011\u0010\u0019\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010%R\u0011\u0010\u001A\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010/R\u0011\u0010\u001B\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b@\u0010)R\u001A\u0010\u001C\u001A\u00020\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010/\"\u0004\bA\u00101R\u0011\u0010\u001D\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\bB\u0010%R\u0017\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020 0\u001F\u00A2\u0006\b\n\u0000\u001A\u0004\bC\u0010DR\u000E\u0010!\u001A\u00020\u0002X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010E\u001A\u0004\u0018\u00010\bX\u0086\u000E\u00A2\u0006\u0010\n\u0002\u0010J\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0011\u0010K\u001A\u00020L8F\u00A2\u0006\u0006\u001A\u0004\bM\u0010N\u00A8\u0006n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfile;", "postId", "", "tableId", "", "commentCount", "", "recommendCount", "didIRecommend", "", "tableImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableName", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "author", "authorId", "date", "Ljava/time/OffsetDateTime;", "isNew", "title", "postThumbnail", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "content", "hasMoreContent", "contentImageCount", "isBlinded", "latestCommentId", "commentShortList", "", "Lnet/daum/android/cafe/v5/presentation/model/CommentShort;", "_blockedProfile", "<init>", "(Ljava/lang/String;JIIZLnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/TableType;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;ZLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;Ljava/lang/String;ZIZLjava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfile;)V", "getPostId", "()Ljava/lang/String;", "getTableId", "()J", "getCommentCount", "()I", "setCommentCount", "(I)V", "getRecommendCount", "setRecommendCount", "getDidIRecommend", "()Z", "setDidIRecommend", "(Z)V", "getTableImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTableName", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getAuthor", "getAuthorId", "getDate", "()Ljava/time/OffsetDateTime;", "getTitle", "getPostThumbnail", "()Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "getContent", "getHasMoreContent", "getContentImageCount", "setBlinded", "getLatestCommentId", "getCommentShortList", "()Ljava/util/List;", "index", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "readUnreadCheckable", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "getReadUnreadCheckable", "()Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "context", "Landroid/content/Context;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "", "hashCode", "isBlocked", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LatestPost extends LatestPostItem implements a {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPost$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPost;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public static boolean a(net.daum.android.cafe.v5.domain.usecase.block.b b0, String s) {
            return Companion.from$lambda$2(b0, s);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(net.daum.android.cafe.v5.domain.base.a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((PostForListModel)a0), b0);
        }

        public LatestPost from(PostForListModel postForListModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            List list1;
            String s6;
            TableTypeModel tableTypeModel0;
            String s4;
            String s1;
            A.checkNotNullParameter(postForListModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            ProfileModel profileModel0 = postForListModel0.getWriter();
            if(profileModel0 == null) {
                s1 = "";
            }
            else {
                String s = profileModel0.getProfileId();
                s1 = s == null ? "" : s;
            }
            String s2 = postForListModel0.getPostId();
            long v = postForListModel0.getTableId();
            TableSummaryModel tableSummaryModel0 = postForListModel0.getTable();
            OcafeImage ocafeImage0 = new OcafeImage((tableSummaryModel0 == null ? null : tableSummaryModel0.getImageUrl()));
            TableSummaryModel tableSummaryModel1 = postForListModel0.getTable();
            if(tableSummaryModel1 == null) {
                s4 = "";
            }
            else {
                String s3 = tableSummaryModel1.getName();
                s4 = s3 == null ? "" : s3;
            }
            net.daum.android.cafe.v5.presentation.model.TableType.Companion tableType$Companion0 = TableType.Companion;
            TableSummaryModel tableSummaryModel2 = postForListModel0.getTable();
            if(tableSummaryModel2 == null) {
                tableTypeModel0 = TableTypeModel.Public;
            }
            else {
                tableTypeModel0 = tableSummaryModel2.getTableType();
                if(tableTypeModel0 == null) {
                    tableTypeModel0 = TableTypeModel.Public;
                }
            }
            TableType tableType0 = tableType$Companion0.from(tableTypeModel0);
            ProfileModel profileModel1 = postForListModel0.getWriter();
            if(profileModel1 == null) {
                s6 = "";
            }
            else {
                String s5 = profileModel1.getNickname();
                s6 = s5 == null ? "" : s5;
            }
            OffsetDateTime offsetDateTime0 = postForListModel0.getCreatedAt();
            boolean z = postForListModel0.isNew();
            String s7 = postForListModel0.getTitle();
            String s8 = postForListModel0.getContentSummary().getContent();
            boolean z1 = postForListModel0.getContentSummary().getHasMoreContent();
            int v1 = postForListModel0.getContentSummary().getImageCount();
            int v2 = postForListModel0.getCommentCount();
            int v3 = postForListModel0.getRecommendCount();
            List list0 = postForListModel0.getBestComments();
            if(list0 == null) {
                list1 = h0.emptyList();
            }
            else {
                net.daum.android.cafe.v5.presentation.model.CommentShort.Companion commentShort$Companion0 = CommentShort.Companion;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    arrayList0.add(commentShort$Companion0.from(((BestCommentSummaryModel)object0)));
                }
                list1 = arrayList0;
            }
            boolean z2 = postForListModel0.getDidIRecommend();
            boolean z3 = postForListModel0.isBlinded();
            String s9 = postForListModel0.getLatestCommentId();
            OcafePostThumbnailModel ocafePostThumbnailModel0 = postForListModel0.getPostThumbnail();
            if(ocafePostThumbnailModel0 != null) {
                OcafePostThumbnail ocafePostThumbnail0 = OcafePostThumbnail.Companion.from(ocafePostThumbnailModel0);
                if(ocafePostThumbnail0 != null) {
                    return new LatestPost(s2, v, v2, v3, z2, ocafeImage0, s4, tableType0, s6, s1, offsetDateTime0, z, s7, ocafePostThumbnail0, s8, z1, v1, z3, s9, list1, new t(6, b0, s1));
                }
            }
            ContentSummaryModel contentSummaryModel0 = postForListModel0.getContentSummary();
            String s10 = contentSummaryModel0.representationImage();
            boolean z4 = contentSummaryModel0.isVideo();
            return new LatestPost(s2, v, v2, v3, z2, ocafeImage0, s4, tableType0, s6, s1, offsetDateTime0, z, s7, OcafePostThumbnail.Companion.from(s10, contentSummaryModel0.getImageCount(), z4), s8, z1, v1, z3, s9, list1, new t(6, b0, s1));
        }

        private static final boolean from$lambda$2(net.daum.android.cafe.v5.domain.usecase.block.b b0, String s) {
            return b0.invoke(s);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final a _blockedProfile;
    private final String author;
    private final String authorId;
    private int commentCount;
    private final List commentShortList;
    private final String content;
    private final int contentImageCount;
    private final OffsetDateTime date;
    private boolean didIRecommend;
    private final boolean hasMoreContent;
    private Integer index;
    private boolean isBlinded;
    private final boolean isNew;
    private final String latestCommentId;
    private final String postId;
    private final OcafePostThumbnail postThumbnail;
    private int recommendCount;
    private final long tableId;
    private final OcafeImage tableImage;
    private final String tableName;
    private final TableType tableType;
    private final String title;

    static {
        LatestPost.Companion = new Companion(null);
        LatestPost.$stable = 8;
    }

    public LatestPost(String s, long v, int v1, int v2, boolean z, OcafeImage ocafeImage0, String s1, TableType tableType0, String s2, String s3, OffsetDateTime offsetDateTime0, boolean z1, String s4, OcafePostThumbnail ocafePostThumbnail0, String s5, boolean z2, int v3, boolean z3, String s6, List list0, a a0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(ocafeImage0, "tableImage");
        A.checkNotNullParameter(s1, "tableName");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(s2, "author");
        A.checkNotNullParameter(s3, "authorId");
        A.checkNotNullParameter(offsetDateTime0, "date");
        A.checkNotNullParameter(s4, "title");
        A.checkNotNullParameter(s5, "content");
        A.checkNotNullParameter(s6, "latestCommentId");
        A.checkNotNullParameter(list0, "commentShortList");
        A.checkNotNullParameter(a0, "_blockedProfile");
        super(false, 1, null);
        this.postId = s;
        this.tableId = v;
        this.commentCount = v1;
        this.recommendCount = v2;
        this.didIRecommend = z;
        this.tableImage = ocafeImage0;
        this.tableName = s1;
        this.tableType = tableType0;
        this.author = s2;
        this.authorId = s3;
        this.date = offsetDateTime0;
        this.isNew = z1;
        this.title = s4;
        this.postThumbnail = ocafePostThumbnail0;
        this.content = s5;
        this.hasMoreContent = z2;
        this.contentImageCount = v3;
        this.isBlinded = z3;
        this.latestCommentId = s6;
        this.commentShortList = list0;
        this._blockedProfile = a0;
    }

    public LatestPost(String s, long v, int v1, int v2, boolean z, OcafeImage ocafeImage0, String s1, TableType tableType0, String s2, String s3, OffsetDateTime offsetDateTime0, boolean z1, String s4, OcafePostThumbnail ocafePostThumbnail0, String s5, boolean z2, int v3, boolean z3, String s6, List list0, a a0, int v4, s s7) {
        this(s, v, v1, v2, z, ocafeImage0, s1, tableType0, s2, s3, offsetDateTime0, z1, s4, ocafePostThumbnail0, s5, z2, v3, ((v4 & 0x20000) == 0 ? z3 : false), s6, ((v4 & 0x80000) == 0 ? list0 : h0.emptyList()), a0);
    }

    public final String component1() {
        return this.postId;
    }

    public final String component10() {
        return this.authorId;
    }

    public final OffsetDateTime component11() {
        return this.date;
    }

    public final boolean component12() {
        return this.isNew;
    }

    public final String component13() {
        return this.title;
    }

    public final OcafePostThumbnail component14() {
        return this.postThumbnail;
    }

    public final String component15() {
        return this.content;
    }

    public final boolean component16() {
        return this.hasMoreContent;
    }

    public final int component17() {
        return this.contentImageCount;
    }

    public final boolean component18() {
        return this.isBlinded;
    }

    public final String component19() {
        return this.latestCommentId;
    }

    public final long component2() {
        return this.tableId;
    }

    public final List component20() {
        return this.commentShortList;
    }

    private final a component21() {
        return this._blockedProfile;
    }

    public final int component3() {
        return this.commentCount;
    }

    public final int component4() {
        return this.recommendCount;
    }

    public final boolean component5() {
        return this.didIRecommend;
    }

    public final OcafeImage component6() {
        return this.tableImage;
    }

    public final String component7() {
        return this.tableName;
    }

    public final TableType component8() {
        return this.tableType;
    }

    public final String component9() {
        return this.author;
    }

    public final String content(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = this.postThumbnail != null || !T.isBlank(this.content) ? this.content : context0.getString(Z0.subscribe_content_default);
        A.checkNotNull(s);
        return T.trim(s).toString();
    }

    public final LatestPost copy(String s, long v, int v1, int v2, boolean z, OcafeImage ocafeImage0, String s1, TableType tableType0, String s2, String s3, OffsetDateTime offsetDateTime0, boolean z1, String s4, OcafePostThumbnail ocafePostThumbnail0, String s5, boolean z2, int v3, boolean z3, String s6, List list0, a a0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(ocafeImage0, "tableImage");
        A.checkNotNullParameter(s1, "tableName");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(s2, "author");
        A.checkNotNullParameter(s3, "authorId");
        A.checkNotNullParameter(offsetDateTime0, "date");
        A.checkNotNullParameter(s4, "title");
        A.checkNotNullParameter(s5, "content");
        A.checkNotNullParameter(s6, "latestCommentId");
        A.checkNotNullParameter(list0, "commentShortList");
        A.checkNotNullParameter(a0, "_blockedProfile");
        return new LatestPost(s, v, v1, v2, z, ocafeImage0, s1, tableType0, s2, s3, offsetDateTime0, z1, s4, ocafePostThumbnail0, s5, z2, v3, z3, s6, list0, a0);
    }

    public static LatestPost copy$default(LatestPost latestPost0, String s, long v, int v1, int v2, boolean z, OcafeImage ocafeImage0, String s1, TableType tableType0, String s2, String s3, OffsetDateTime offsetDateTime0, boolean z1, String s4, OcafePostThumbnail ocafePostThumbnail0, String s5, boolean z2, int v3, boolean z3, String s6, List list0, a a0, int v4, Object object0) {
        String s7 = (v4 & 1) == 0 ? s : latestPost0.postId;
        long v5 = (v4 & 2) == 0 ? v : latestPost0.tableId;
        int v6 = (v4 & 4) == 0 ? v1 : latestPost0.commentCount;
        int v7 = (v4 & 8) == 0 ? v2 : latestPost0.recommendCount;
        boolean z4 = (v4 & 16) == 0 ? z : latestPost0.didIRecommend;
        OcafeImage ocafeImage1 = (v4 & 0x20) == 0 ? ocafeImage0 : latestPost0.tableImage;
        String s8 = (v4 & 0x40) == 0 ? s1 : latestPost0.tableName;
        TableType tableType1 = (v4 & 0x80) == 0 ? tableType0 : latestPost0.tableType;
        String s9 = (v4 & 0x100) == 0 ? s2 : latestPost0.author;
        String s10 = (v4 & 0x200) == 0 ? s3 : latestPost0.authorId;
        OffsetDateTime offsetDateTime1 = (v4 & 0x400) == 0 ? offsetDateTime0 : latestPost0.date;
        boolean z5 = (v4 & 0x800) == 0 ? z1 : latestPost0.isNew;
        String s11 = (v4 & 0x1000) == 0 ? s4 : latestPost0.title;
        OcafePostThumbnail ocafePostThumbnail1 = (v4 & 0x2000) == 0 ? ocafePostThumbnail0 : latestPost0.postThumbnail;
        String s12 = (v4 & 0x4000) == 0 ? s5 : latestPost0.content;
        boolean z6 = (v4 & 0x8000) == 0 ? z2 : latestPost0.hasMoreContent;
        int v8 = (v4 & 0x10000) == 0 ? v3 : latestPost0.contentImageCount;
        boolean z7 = (v4 & 0x20000) == 0 ? z3 : latestPost0.isBlinded;
        String s13 = (v4 & 0x40000) == 0 ? s6 : latestPost0.latestCommentId;
        List list1 = (v4 & 0x80000) == 0 ? list0 : latestPost0.commentShortList;
        return (v4 & 0x100000) == 0 ? latestPost0.copy(s7, v5, v6, v7, z4, ocafeImage1, s8, tableType1, s9, s10, offsetDateTime1, z5, s11, ocafePostThumbnail1, s12, z6, v8, z7, s13, list1, a0) : latestPost0.copy(s7, v5, v6, v7, z4, ocafeImage1, s8, tableType1, s9, s10, offsetDateTime1, z5, s11, ocafePostThumbnail1, s12, z6, v8, z7, s13, list1, latestPost0._blockedProfile);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LatestPost)) {
            return false;
        }
        LatestPost latestPost0 = (LatestPost)object0;
        if(!A.areEqual(this.postId, latestPost0.postId)) {
            return false;
        }
        if(this.tableId != latestPost0.tableId) {
            return false;
        }
        if(this.commentCount != latestPost0.commentCount) {
            return false;
        }
        if(this.recommendCount != latestPost0.recommendCount) {
            return false;
        }
        if(this.didIRecommend != latestPost0.didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.tableImage, latestPost0.tableImage)) {
            return false;
        }
        if(!A.areEqual(this.tableName, latestPost0.tableName)) {
            return false;
        }
        if(this.tableType != latestPost0.tableType) {
            return false;
        }
        if(!A.areEqual(this.author, latestPost0.author)) {
            return false;
        }
        if(!A.areEqual(this.authorId, latestPost0.authorId)) {
            return false;
        }
        if(!A.areEqual(this.date, latestPost0.date)) {
            return false;
        }
        if(this.isNew != latestPost0.isNew) {
            return false;
        }
        if(!A.areEqual(this.title, latestPost0.title)) {
            return false;
        }
        if(!A.areEqual(this.postThumbnail, latestPost0.postThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.content, latestPost0.content)) {
            return false;
        }
        if(this.hasMoreContent != latestPost0.hasMoreContent) {
            return false;
        }
        if(this.contentImageCount != latestPost0.contentImageCount) {
            return false;
        }
        if(this.isBlinded != latestPost0.isBlinded) {
            return false;
        }
        if(!A.areEqual(this.latestCommentId, latestPost0.latestCommentId)) {
            return false;
        }
        return A.areEqual(this.commentShortList, latestPost0.commentShortList) ? A.areEqual(this._blockedProfile, latestPost0._blockedProfile) : false;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final List getCommentShortList() {
        return this.commentShortList;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getContentImageCount() {
        return this.contentImageCount;
    }

    public final OffsetDateTime getDate() {
        return this.date;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final boolean getHasMoreContent() {
        return this.hasMoreContent;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getLatestCommentId() {
        return this.latestCommentId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final OcafePostThumbnail getPostThumbnail() {
        return this.postThumbnail;
    }

    public final ReadUnreadCheckable getReadUnreadCheckable() {
        return ReadUnreadCheckable.Companion.createTableParam(this.tableId, this.postId);
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final OcafeImage getTableImage() {
        return this.tableImage;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.f(z.c(this.date, j0.e(j0.e((this.tableType.hashCode() + j0.e(z.d(this.tableImage, j0.f(j0.c(this.recommendCount, j0.c(this.commentCount, androidx.compose.ui.contentcapture.a.c(this.postId.hashCode() * 0x1F, 0x1F, this.tableId), 0x1F), 0x1F), 0x1F, this.didIRecommend), 0x1F), 0x1F, this.tableName)) * 0x1F, 0x1F, this.author), 0x1F, this.authorId), 0x1F), 0x1F, this.isNew), 0x1F, this.title);
        return this.postThumbnail == null ? this._blockedProfile.hashCode() + j0.i(this.commentShortList, j0.e(j0.f(j0.c(this.contentImageCount, j0.f(j0.e(v * 0x1F, 0x1F, this.content), 0x1F, this.hasMoreContent), 0x1F), 0x1F, this.isBlinded), 0x1F, this.latestCommentId), 0x1F) : this._blockedProfile.hashCode() + j0.i(this.commentShortList, j0.e(j0.f(j0.c(this.contentImageCount, j0.f(j0.e((v + this.postThumbnail.hashCode()) * 0x1F, 0x1F, this.content), 0x1F, this.hasMoreContent), 0x1F), 0x1F, this.isBlinded), 0x1F, this.latestCommentId), 0x1F);
    }

    public final boolean isBlinded() {
        return this.isBlinded;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.a
    public boolean isBlocked() {
        return this._blockedProfile.isBlocked();
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final void setBlinded(boolean z) {
        this.isBlinded = z;
    }

    public final void setCommentCount(int v) {
        this.commentCount = v;
    }

    public final void setDidIRecommend(boolean z) {
        this.didIRecommend = z;
    }

    public final void setIndex(Integer integer0) {
        this.index = integer0;
    }

    public final void setRecommendCount(int v) {
        this.recommendCount = v;
    }

    @Override
    public String toString() {
        int v = this.commentCount;
        int v1 = this.recommendCount;
        boolean z = this.didIRecommend;
        boolean z1 = this.isBlinded;
        StringBuilder stringBuilder0 = new StringBuilder("LatestPost(postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(v);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(v1);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(z);
        stringBuilder0.append(", tableImage=");
        stringBuilder0.append(this.tableImage);
        stringBuilder0.append(", tableName=");
        stringBuilder0.append(this.tableName);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        z.z(stringBuilder0, ", author=", this.author, ", authorId=", this.authorId);
        stringBuilder0.append(", date=");
        stringBuilder0.append(this.date);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", postThumbnail=");
        stringBuilder0.append(this.postThumbnail);
        stringBuilder0.append(", content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", hasMoreContent=");
        stringBuilder0.append(this.hasMoreContent);
        stringBuilder0.append(", contentImageCount=");
        stringBuilder0.append(this.contentImageCount);
        stringBuilder0.append(", isBlinded=");
        stringBuilder0.append(z1);
        stringBuilder0.append(", latestCommentId=");
        stringBuilder0.append(this.latestCommentId);
        stringBuilder0.append(", commentShortList=");
        stringBuilder0.append(this.commentShortList);
        stringBuilder0.append(", _blockedProfile=");
        stringBuilder0.append(this._blockedProfile);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

