package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchPostModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0001EB\u0087\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\u0007\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u000E\u0012\u0006\u0010\u0010\u001A\u00020\f\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00070\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0007\u0012\u0006\u0010\u0018\u001A\u00020\f\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0005H\u00C6\u0003J\t\u00103\u001A\u00020\u0007H\u00C6\u0003J\t\u00104\u001A\u00020\u0007H\u00C6\u0003J\t\u00105\u001A\u00020\u0007H\u00C6\u0003J\t\u00106\u001A\u00020\u0007H\u00C6\u0003J\t\u00107\u001A\u00020\fH\u00C6\u0003J\t\u00108\u001A\u00020\u000EH\u00C6\u0003J\t\u00109\u001A\u00020\u000EH\u00C6\u0003J\t\u0010:\u001A\u00020\fH\u00C6\u0003J\u000B\u0010;\u001A\u0004\u0018\u00010\u0012H\u00C6\u0003J\u000F\u0010<\u001A\b\u0012\u0004\u0012\u00020\u00070\u0014H\u00C6\u0003J\t\u0010=\u001A\u00020\u0016H\u00C6\u0003J\t\u0010>\u001A\u00020\u0007H\u00C6\u0003J\t\u0010?\u001A\u00020\fH\u00C6\u0003J\u00A7\u0001\u0010@\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\u00072\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0010\u001A\u00020\f2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00122\u000E\b\u0002\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00070\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u00162\b\b\u0002\u0010\u0017\u001A\u00020\u00072\b\b\u0002\u0010\u0018\u001A\u00020\fH\u00C6\u0001J\u0013\u0010A\u001A\u00020\f2\b\u0010B\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010C\u001A\u00020\u000EH\u00D6\u0001J\t\u0010D\u001A\u00020\u0007H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010 R\u0011\u0010\t\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010 R\u0011\u0010\n\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010 R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\'R\u0011\u0010\u0010\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010%R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00070\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u0017\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010 R\u0011\u0010\u0018\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010%\u00A8\u0006F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost;", "", "tableId", "", "tableImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableName", "", "nickname", "title", "content", "hasMoreContent", "", "recommendCount", "", "commentCount", "didIRecommend", "postThumbnail", "Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "shots", "", "createdAt", "Ljava/time/OffsetDateTime;", "postId", "isNew", "<init>", "(JLnet/daum/android/cafe/v5/presentation/model/OcafeImage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIIZLnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)V", "getTableId", "()J", "getTableImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTableName", "()Ljava/lang/String;", "getNickname", "getTitle", "getContent", "getHasMoreContent", "()Z", "getRecommendCount", "()I", "getCommentCount", "getDidIRecommend", "getPostThumbnail", "()Lnet/daum/android/cafe/v5/presentation/model/OcafePostThumbnail;", "getShots", "()Ljava/util/List;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getPostId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeShotSearchPost {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchPostModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OcafeShotSearchPostModel)a0));
        }

        public OcafeShotSearchPost from(OcafeShotSearchPostModel ocafeShotSearchPostModel0) {
            A.checkNotNullParameter(ocafeShotSearchPostModel0, "model");
            long v = ocafeShotSearchPostModel0.getTableId();
            OcafeImage ocafeImage0 = new OcafeImage(ocafeShotSearchPostModel0.getTableImageUrl());
            String s = ocafeShotSearchPostModel0.getTableName();
            String s1 = ocafeShotSearchPostModel0.getNickname();
            String s2 = ocafeShotSearchPostModel0.getTitle();
            String s3 = ocafeShotSearchPostModel0.getContent();
            boolean z = ocafeShotSearchPostModel0.getHasMoreContent();
            int v1 = ocafeShotSearchPostModel0.getRecommendCount();
            int v2 = ocafeShotSearchPostModel0.getCommentCount();
            boolean z1 = ocafeShotSearchPostModel0.getDidIRecommend();
            OcafePostThumbnailModel ocafePostThumbnailModel0 = ocafeShotSearchPostModel0.getPostThumbnail();
            if(ocafePostThumbnailModel0 != null) {
                OcafePostThumbnail ocafePostThumbnail0 = OcafePostThumbnail.Companion.from(ocafePostThumbnailModel0);
                return ocafePostThumbnail0 == null ? new OcafeShotSearchPost(v, ocafeImage0, s, s1, s2, s3, z, v1, v2, z1, net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Companion.from$default(OcafePostThumbnail.Companion, ocafeShotSearchPostModel0.getPostImageUrl(), 0, false, 6, null), ocafeShotSearchPostModel0.getShots(), ocafeShotSearchPostModel0.getCreatedAt(), ocafeShotSearchPostModel0.getPostId(), ocafeShotSearchPostModel0.isNew()) : new OcafeShotSearchPost(v, ocafeImage0, s, s1, s2, s3, z, v1, v2, z1, ocafePostThumbnail0, ocafeShotSearchPostModel0.getShots(), ocafeShotSearchPostModel0.getCreatedAt(), ocafeShotSearchPostModel0.getPostId(), ocafeShotSearchPostModel0.isNew());
            }
            return new OcafeShotSearchPost(v, ocafeImage0, s, s1, s2, s3, z, v1, v2, z1, net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Companion.from$default(OcafePostThumbnail.Companion, ocafeShotSearchPostModel0.getPostImageUrl(), 0, false, 6, null), ocafeShotSearchPostModel0.getShots(), ocafeShotSearchPostModel0.getCreatedAt(), ocafeShotSearchPostModel0.getPostId(), ocafeShotSearchPostModel0.isNew());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final int commentCount;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean hasMoreContent;
    private final boolean isNew;
    private final String nickname;
    private final String postId;
    private final OcafePostThumbnail postThumbnail;
    private final int recommendCount;
    private final List shots;
    private final long tableId;
    private final OcafeImage tableImage;
    private final String tableName;
    private final String title;

    static {
        OcafeShotSearchPost.Companion = new Companion(null);
        OcafeShotSearchPost.$stable = 8;
    }

    public OcafeShotSearchPost(long v, OcafeImage ocafeImage0, String s, String s1, String s2, String s3, boolean z, int v1, int v2, boolean z1, OcafePostThumbnail ocafePostThumbnail0, List list0, OffsetDateTime offsetDateTime0, String s4, boolean z2) {
        A.checkNotNullParameter(ocafeImage0, "tableImage");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s4, "postId");
        super();
        this.tableId = v;
        this.tableImage = ocafeImage0;
        this.tableName = s;
        this.nickname = s1;
        this.title = s2;
        this.content = s3;
        this.hasMoreContent = z;
        this.recommendCount = v1;
        this.commentCount = v2;
        this.didIRecommend = z1;
        this.postThumbnail = ocafePostThumbnail0;
        this.shots = list0;
        this.createdAt = offsetDateTime0;
        this.postId = s4;
        this.isNew = z2;
    }

    public final long component1() {
        return this.tableId;
    }

    public final boolean component10() {
        return this.didIRecommend;
    }

    public final OcafePostThumbnail component11() {
        return this.postThumbnail;
    }

    public final List component12() {
        return this.shots;
    }

    public final OffsetDateTime component13() {
        return this.createdAt;
    }

    public final String component14() {
        return this.postId;
    }

    public final boolean component15() {
        return this.isNew;
    }

    public final OcafeImage component2() {
        return this.tableImage;
    }

    public final String component3() {
        return this.tableName;
    }

    public final String component4() {
        return this.nickname;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.content;
    }

    public final boolean component7() {
        return this.hasMoreContent;
    }

    public final int component8() {
        return this.recommendCount;
    }

    public final int component9() {
        return this.commentCount;
    }

    public final OcafeShotSearchPost copy(long v, OcafeImage ocafeImage0, String s, String s1, String s2, String s3, boolean z, int v1, int v2, boolean z1, OcafePostThumbnail ocafePostThumbnail0, List list0, OffsetDateTime offsetDateTime0, String s4, boolean z2) {
        A.checkNotNullParameter(ocafeImage0, "tableImage");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s4, "postId");
        return new OcafeShotSearchPost(v, ocafeImage0, s, s1, s2, s3, z, v1, v2, z1, ocafePostThumbnail0, list0, offsetDateTime0, s4, z2);
    }

    public static OcafeShotSearchPost copy$default(OcafeShotSearchPost ocafeShotSearchPost0, long v, OcafeImage ocafeImage0, String s, String s1, String s2, String s3, boolean z, int v1, int v2, boolean z1, OcafePostThumbnail ocafePostThumbnail0, List list0, OffsetDateTime offsetDateTime0, String s4, boolean z2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : ocafeShotSearchPost0.tableId;
        OcafeImage ocafeImage1 = (v3 & 2) == 0 ? ocafeImage0 : ocafeShotSearchPost0.tableImage;
        String s5 = (v3 & 4) == 0 ? s : ocafeShotSearchPost0.tableName;
        String s6 = (v3 & 8) == 0 ? s1 : ocafeShotSearchPost0.nickname;
        String s7 = (v3 & 16) == 0 ? s2 : ocafeShotSearchPost0.title;
        String s8 = (v3 & 0x20) == 0 ? s3 : ocafeShotSearchPost0.content;
        boolean z3 = (v3 & 0x40) == 0 ? z : ocafeShotSearchPost0.hasMoreContent;
        int v5 = (v3 & 0x80) == 0 ? v1 : ocafeShotSearchPost0.recommendCount;
        int v6 = (v3 & 0x100) == 0 ? v2 : ocafeShotSearchPost0.commentCount;
        boolean z4 = (v3 & 0x200) == 0 ? z1 : ocafeShotSearchPost0.didIRecommend;
        OcafePostThumbnail ocafePostThumbnail1 = (v3 & 0x400) == 0 ? ocafePostThumbnail0 : ocafeShotSearchPost0.postThumbnail;
        List list1 = (v3 & 0x800) == 0 ? list0 : ocafeShotSearchPost0.shots;
        OffsetDateTime offsetDateTime1 = (v3 & 0x1000) == 0 ? offsetDateTime0 : ocafeShotSearchPost0.createdAt;
        String s9 = (v3 & 0x2000) == 0 ? s4 : ocafeShotSearchPost0.postId;
        return (v3 & 0x4000) == 0 ? ocafeShotSearchPost0.copy(v4, ocafeImage1, s5, s6, s7, s8, z3, v5, v6, z4, ocafePostThumbnail1, list1, offsetDateTime1, s9, z2) : ocafeShotSearchPost0.copy(v4, ocafeImage1, s5, s6, s7, s8, z3, v5, v6, z4, ocafePostThumbnail1, list1, offsetDateTime1, s9, ocafeShotSearchPost0.isNew);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeShotSearchPost)) {
            return false;
        }
        if(this.tableId != ((OcafeShotSearchPost)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableImage, ((OcafeShotSearchPost)object0).tableImage)) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OcafeShotSearchPost)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeShotSearchPost)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.title, ((OcafeShotSearchPost)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((OcafeShotSearchPost)object0).content)) {
            return false;
        }
        if(this.hasMoreContent != ((OcafeShotSearchPost)object0).hasMoreContent) {
            return false;
        }
        if(this.recommendCount != ((OcafeShotSearchPost)object0).recommendCount) {
            return false;
        }
        if(this.commentCount != ((OcafeShotSearchPost)object0).commentCount) {
            return false;
        }
        if(this.didIRecommend != ((OcafeShotSearchPost)object0).didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.postThumbnail, ((OcafeShotSearchPost)object0).postThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.shots, ((OcafeShotSearchPost)object0).shots)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OcafeShotSearchPost)object0).createdAt)) {
            return false;
        }
        return A.areEqual(this.postId, ((OcafeShotSearchPost)object0).postId) ? this.isNew == ((OcafeShotSearchPost)object0).isNew : false;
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

    public final OcafePostThumbnail getPostThumbnail() {
        return this.postThumbnail;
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

    public final OcafeImage getTableImage() {
        return this.tableImage;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.c(this.commentCount, j0.c(this.recommendCount, j0.f(j0.e(j0.e(j0.e(j0.e(z.d(this.tableImage, Long.hashCode(this.tableId) * 0x1F, 0x1F), 0x1F, this.tableName), 0x1F, this.nickname), 0x1F, this.title), 0x1F, this.content), 0x1F, this.hasMoreContent), 0x1F), 0x1F), 0x1F, this.didIRecommend);
        return this.postThumbnail == null ? Boolean.hashCode(this.isNew) + j0.e(z.c(this.createdAt, j0.i(this.shots, v * 0x1F, 0x1F), 0x1F), 0x1F, this.postId) : Boolean.hashCode(this.isNew) + j0.e(z.c(this.createdAt, j0.i(this.shots, (v + this.postThumbnail.hashCode()) * 0x1F, 0x1F), 0x1F), 0x1F, this.postId);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OcafeShotSearchPost(tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", tableImage=");
        stringBuilder0.append(this.tableImage);
        z.z(stringBuilder0, ", tableName=", this.tableName, ", nickname=", this.nickname);
        z.z(stringBuilder0, ", title=", this.title, ", content=", this.content);
        stringBuilder0.append(", hasMoreContent=");
        stringBuilder0.append(this.hasMoreContent);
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

