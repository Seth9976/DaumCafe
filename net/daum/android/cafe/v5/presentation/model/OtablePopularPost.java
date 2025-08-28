package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.PostForListModel;
import net.daum.android.cafe.v5.domain.model.ProfileModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0001?B{\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\n\u0012\u0006\u0010\u0010\u001A\u00020\u0005\u0012\u0006\u0010\u0011\u001A\u00020\u0005\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001A\u00020\u0007\u0012\b\b\u0002\u0010\u0015\u001A\u00020\n\u00A2\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\t\u0010-\u001A\u00020\u0005H\u00C6\u0003J\t\u0010.\u001A\u00020\u0007H\u00C6\u0003J\t\u0010/\u001A\u00020\u0007H\u00C6\u0003J\t\u00100\u001A\u00020\nH\u00C6\u0003J\t\u00101\u001A\u00020\u0005H\u00C6\u0003J\t\u00102\u001A\u00020\u0005H\u00C6\u0003J\t\u00103\u001A\u00020\u000EH\u00C6\u0003J\t\u00104\u001A\u00020\nH\u00C6\u0003J\t\u00105\u001A\u00020\u0005H\u00C6\u0003J\t\u00106\u001A\u00020\u0005H\u00C6\u0003J\t\u00107\u001A\u00020\u0013H\u00C6\u0003J\t\u00108\u001A\u00020\u0007H\u00C6\u0003J\t\u00109\u001A\u00020\nH\u00C6\u0003J\u0095\u0001\u0010:\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010\f\u001A\u00020\u00052\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\n2\b\b\u0002\u0010\u0010\u001A\u00020\u00052\b\b\u0002\u0010\u0011\u001A\u00020\u00052\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00072\b\b\u0002\u0010\u0015\u001A\u00020\nH\u00C6\u0001J\u0013\u0010;\u001A\u00020\n2\b\u0010<\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010=\u001A\u00020\u0007H\u00D6\u0001J\t\u0010>\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001DR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001BR\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001BR\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u000F\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010 R\u0011\u0010\u0010\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001BR\u0011\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001BR\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0011\u0010\u0014\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u001DR\u001A\u0010\u0015\u001A\u00020\nX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010 \"\u0004\b*\u0010+\u00A8\u0006@"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPost;", "", "tableId", "", "postId", "", "commentCount", "", "recommendCount", "didIRecommend", "", "author", "authorId", "date", "Ljava/time/OffsetDateTime;", "isNew", "title", "summary", "representationImage", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "contentImageCount", "isBlinded", "<init>", "(JLjava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;ZLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;IZ)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getCommentCount", "()I", "getRecommendCount", "getDidIRecommend", "()Z", "getAuthor", "getAuthorId", "getDate", "()Ljava/time/OffsetDateTime;", "getTitle", "getSummary", "getRepresentationImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getContentImageCount", "setBlinded", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePopularPost {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPost$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPost;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((PostForListModel)a0));
        }

        public OtablePopularPost from(PostForListModel postForListModel0) {
            String s1;
            A.checkNotNullParameter(postForListModel0, "model");
            ProfileModel profileModel0 = postForListModel0.getWriter();
            if(profileModel0 == null) {
                s1 = "";
            }
            else {
                String s = profileModel0.getProfileId();
                s1 = s == null ? "" : s;
            }
            long v = postForListModel0.getTableId();
            String s2 = postForListModel0.getPostId();
            ProfileModel profileModel1 = postForListModel0.getWriter();
            if(profileModel1 != null) {
                String s3 = profileModel1.getNickname();
                return s3 == null ? new OtablePopularPost(v, s2, postForListModel0.getCommentCount(), postForListModel0.getRecommendCount(), postForListModel0.getDidIRecommend(), "", s1, postForListModel0.getCreatedAt(), postForListModel0.isNew(), postForListModel0.getTitle(), postForListModel0.getContentSummary().getContent(), new OcafeImage(postForListModel0.getContentSummary().representationImage()), postForListModel0.getContentSummary().getImageCount(), postForListModel0.isBlinded()) : new OtablePopularPost(v, s2, postForListModel0.getCommentCount(), postForListModel0.getRecommendCount(), postForListModel0.getDidIRecommend(), s3, s1, postForListModel0.getCreatedAt(), postForListModel0.isNew(), postForListModel0.getTitle(), postForListModel0.getContentSummary().getContent(), new OcafeImage(postForListModel0.getContentSummary().representationImage()), postForListModel0.getContentSummary().getImageCount(), postForListModel0.isBlinded());
            }
            return new OtablePopularPost(v, s2, postForListModel0.getCommentCount(), postForListModel0.getRecommendCount(), postForListModel0.getDidIRecommend(), "", s1, postForListModel0.getCreatedAt(), postForListModel0.isNew(), postForListModel0.getTitle(), postForListModel0.getContentSummary().getContent(), new OcafeImage(postForListModel0.getContentSummary().representationImage()), postForListModel0.getContentSummary().getImageCount(), postForListModel0.isBlinded());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String author;
    private final String authorId;
    private final int commentCount;
    private final int contentImageCount;
    private final OffsetDateTime date;
    private final boolean didIRecommend;
    private boolean isBlinded;
    private final boolean isNew;
    private final String postId;
    private final int recommendCount;
    private final OcafeImage representationImage;
    private final String summary;
    private final long tableId;
    private final String title;

    static {
        OtablePopularPost.Companion = new Companion(null);
        OtablePopularPost.$stable = 8;
    }

    public OtablePopularPost(long v, String s, int v1, int v2, boolean z, String s1, String s2, OffsetDateTime offsetDateTime0, boolean z1, String s3, String s4, OcafeImage ocafeImage0, int v3, boolean z2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "author");
        A.checkNotNullParameter(s2, "authorId");
        A.checkNotNullParameter(offsetDateTime0, "date");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "summary");
        A.checkNotNullParameter(ocafeImage0, "representationImage");
        super();
        this.tableId = v;
        this.postId = s;
        this.commentCount = v1;
        this.recommendCount = v2;
        this.didIRecommend = z;
        this.author = s1;
        this.authorId = s2;
        this.date = offsetDateTime0;
        this.isNew = z1;
        this.title = s3;
        this.summary = s4;
        this.representationImage = ocafeImage0;
        this.contentImageCount = v3;
        this.isBlinded = z2;
    }

    public OtablePopularPost(long v, String s, int v1, int v2, boolean z, String s1, String s2, OffsetDateTime offsetDateTime0, boolean z1, String s3, String s4, OcafeImage ocafeImage0, int v3, boolean z2, int v4, s s5) {
        this(v, s, v1, v2, z, s1, s2, offsetDateTime0, z1, s3, s4, ocafeImage0, ((v4 & 0x1000) == 0 ? v3 : 0), ((v4 & 0x2000) == 0 ? z2 : false));
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component10() {
        return this.title;
    }

    public final String component11() {
        return this.summary;
    }

    public final OcafeImage component12() {
        return this.representationImage;
    }

    public final int component13() {
        return this.contentImageCount;
    }

    public final boolean component14() {
        return this.isBlinded;
    }

    public final String component2() {
        return this.postId;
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

    public final String component6() {
        return this.author;
    }

    public final String component7() {
        return this.authorId;
    }

    public final OffsetDateTime component8() {
        return this.date;
    }

    public final boolean component9() {
        return this.isNew;
    }

    public final OtablePopularPost copy(long v, String s, int v1, int v2, boolean z, String s1, String s2, OffsetDateTime offsetDateTime0, boolean z1, String s3, String s4, OcafeImage ocafeImage0, int v3, boolean z2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "author");
        A.checkNotNullParameter(s2, "authorId");
        A.checkNotNullParameter(offsetDateTime0, "date");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "summary");
        A.checkNotNullParameter(ocafeImage0, "representationImage");
        return new OtablePopularPost(v, s, v1, v2, z, s1, s2, offsetDateTime0, z1, s3, s4, ocafeImage0, v3, z2);
    }

    public static OtablePopularPost copy$default(OtablePopularPost otablePopularPost0, long v, String s, int v1, int v2, boolean z, String s1, String s2, OffsetDateTime offsetDateTime0, boolean z1, String s3, String s4, OcafeImage ocafeImage0, int v3, boolean z2, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otablePopularPost0.tableId;
        String s5 = (v4 & 2) == 0 ? s : otablePopularPost0.postId;
        int v6 = (v4 & 4) == 0 ? v1 : otablePopularPost0.commentCount;
        int v7 = (v4 & 8) == 0 ? v2 : otablePopularPost0.recommendCount;
        boolean z3 = (v4 & 16) == 0 ? z : otablePopularPost0.didIRecommend;
        String s6 = (v4 & 0x20) == 0 ? s1 : otablePopularPost0.author;
        String s7 = (v4 & 0x40) == 0 ? s2 : otablePopularPost0.authorId;
        OffsetDateTime offsetDateTime1 = (v4 & 0x80) == 0 ? offsetDateTime0 : otablePopularPost0.date;
        boolean z4 = (v4 & 0x100) == 0 ? z1 : otablePopularPost0.isNew;
        String s8 = (v4 & 0x200) == 0 ? s3 : otablePopularPost0.title;
        String s9 = (v4 & 0x400) == 0 ? s4 : otablePopularPost0.summary;
        OcafeImage ocafeImage1 = (v4 & 0x800) == 0 ? ocafeImage0 : otablePopularPost0.representationImage;
        int v8 = (v4 & 0x1000) == 0 ? v3 : otablePopularPost0.contentImageCount;
        return (v4 & 0x2000) == 0 ? otablePopularPost0.copy(v5, s5, v6, v7, z3, s6, s7, offsetDateTime1, z4, s8, s9, ocafeImage1, v8, z2) : otablePopularPost0.copy(v5, s5, v6, v7, z3, s6, s7, offsetDateTime1, z4, s8, s9, ocafeImage1, v8, otablePopularPost0.isBlinded);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePopularPost)) {
            return false;
        }
        if(this.tableId != ((OtablePopularPost)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((OtablePopularPost)object0).postId)) {
            return false;
        }
        if(this.commentCount != ((OtablePopularPost)object0).commentCount) {
            return false;
        }
        if(this.recommendCount != ((OtablePopularPost)object0).recommendCount) {
            return false;
        }
        if(this.didIRecommend != ((OtablePopularPost)object0).didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.author, ((OtablePopularPost)object0).author)) {
            return false;
        }
        if(!A.areEqual(this.authorId, ((OtablePopularPost)object0).authorId)) {
            return false;
        }
        if(!A.areEqual(this.date, ((OtablePopularPost)object0).date)) {
            return false;
        }
        if(this.isNew != ((OtablePopularPost)object0).isNew) {
            return false;
        }
        if(!A.areEqual(this.title, ((OtablePopularPost)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.summary, ((OtablePopularPost)object0).summary)) {
            return false;
        }
        if(!A.areEqual(this.representationImage, ((OtablePopularPost)object0).representationImage)) {
            return false;
        }
        return this.contentImageCount == ((OtablePopularPost)object0).contentImageCount ? this.isBlinded == ((OtablePopularPost)object0).isBlinded : false;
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

    public final int getContentImageCount() {
        return this.contentImageCount;
    }

    public final OffsetDateTime getDate() {
        return this.date;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final OcafeImage getRepresentationImage() {
        return this.representationImage;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isBlinded) + j0.c(this.contentImageCount, z.d(this.representationImage, j0.e(j0.e(j0.f(z.c(this.date, j0.e(j0.e(j0.f(j0.c(this.recommendCount, j0.c(this.commentCount, j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F), 0x1F), 0x1F, this.didIRecommend), 0x1F, this.author), 0x1F, this.authorId), 0x1F), 0x1F, this.isNew), 0x1F, this.title), 0x1F, this.summary), 0x1F), 0x1F);
    }

    public final boolean isBlinded() {
        return this.isBlinded;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final void setBlinded(boolean z) {
        this.isBlinded = z;
    }

    @Override
    public String toString() {
        boolean z = this.isBlinded;
        StringBuilder stringBuilder0 = z.n("OtablePopularPost(tableId=", this.tableId, ", postId=", this.postId);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", author=");
        stringBuilder0.append(this.author);
        stringBuilder0.append(", authorId=");
        stringBuilder0.append(this.authorId);
        stringBuilder0.append(", date=");
        stringBuilder0.append(this.date);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", summary=");
        stringBuilder0.append(this.summary);
        stringBuilder0.append(", representationImage=");
        stringBuilder0.append(this.representationImage);
        stringBuilder0.append(", contentImageCount=");
        stringBuilder0.append(this.contentImageCount);
        stringBuilder0.append(", isBlinded=");
        stringBuilder0.append(z);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

