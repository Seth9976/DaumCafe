package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.RecommendTablePostModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001.B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\f\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000E\u0010\u0007\u001A\u00020\u00052\u0006\u0010\u001E\u001A\u00020\u001FJ\t\u0010 \u001A\u00020\u0003H\u00C6\u0003J\t\u0010!\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0005H\u00C6\u0003J\t\u0010#\u001A\u00020\u0005H\u00C6\u0003J\t\u0010$\u001A\u00020\tH\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\fH\u00C6\u0003JO\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\fH\u00C6\u0001J\u0013\u0010(\u001A\u00020)2\b\u0010*\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010+\u001A\u00020,H\u00D6\u0001J\t\u0010-\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u001A\u0010\u001A\u001A\u00020\u0005X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u0012\"\u0004\b\u001C\u0010\u001D\u00A8\u0006/"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/RecommendTablePost;", "", "tableId", "", "postId", "", "title", "content", "createdAt", "Ljava/time/OffsetDateTime;", "writerNickname", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getContent", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getWriterNickname", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableName", "getTableName", "setTableName", "(Ljava/lang/String;)V", "context", "Landroid/content/Context;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RecommendTablePost {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/RecommendTablePost$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/RecommendTablePostModel;", "Lnet/daum/android/cafe/v5/presentation/model/RecommendTablePost;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((RecommendTablePostModel)a0));
        }

        public RecommendTablePost from(RecommendTablePostModel recommendTablePostModel0) {
            A.checkNotNullParameter(recommendTablePostModel0, "model");
            return new RecommendTablePost(recommendTablePostModel0.getTableId(), recommendTablePostModel0.getPostId(), recommendTablePostModel0.getTitle(), recommendTablePostModel0.getContentSummary().getContent(), recommendTablePostModel0.getCreatedAt(), recommendTablePostModel0.getWriterNickname(), new OcafeImage(recommendTablePostModel0.getContentSummary().representationImage()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String content;
    private final OffsetDateTime createdAt;
    private final OcafeImage image;
    private final String postId;
    private final long tableId;
    public String tableName;
    private final String title;
    private final String writerNickname;

    static {
        RecommendTablePost.Companion = new Companion(null);
        RecommendTablePost.$stable = 8;
    }

    public RecommendTablePost(long v, String s, String s1, String s2, OffsetDateTime offsetDateTime0, String s3, OcafeImage ocafeImage0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s3, "writerNickname");
        A.checkNotNullParameter(ocafeImage0, "image");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.content = s2;
        this.createdAt = offsetDateTime0;
        this.writerNickname = s3;
        this.image = ocafeImage0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.content;
    }

    public final OffsetDateTime component5() {
        return this.createdAt;
    }

    public final String component6() {
        return this.writerNickname;
    }

    public final OcafeImage component7() {
        return this.image;
    }

    public final String content(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = this.content;
        if(T.isBlank(s)) {
            s = context0.getString(Z0.subscribe_content_default);
            A.checkNotNullExpressionValue(s, "getString(...)");
        }
        return T.trim(s).toString();
    }

    public final RecommendTablePost copy(long v, String s, String s1, String s2, OffsetDateTime offsetDateTime0, String s3, OcafeImage ocafeImage0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s3, "writerNickname");
        A.checkNotNullParameter(ocafeImage0, "image");
        return new RecommendTablePost(v, s, s1, s2, offsetDateTime0, s3, ocafeImage0);
    }

    public static RecommendTablePost copy$default(RecommendTablePost recommendTablePost0, long v, String s, String s1, String s2, OffsetDateTime offsetDateTime0, String s3, OcafeImage ocafeImage0, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : recommendTablePost0.tableId;
        String s4 = (v1 & 2) == 0 ? s : recommendTablePost0.postId;
        String s5 = (v1 & 4) == 0 ? s1 : recommendTablePost0.title;
        String s6 = (v1 & 8) == 0 ? s2 : recommendTablePost0.content;
        OffsetDateTime offsetDateTime1 = (v1 & 16) == 0 ? offsetDateTime0 : recommendTablePost0.createdAt;
        String s7 = (v1 & 0x20) == 0 ? s3 : recommendTablePost0.writerNickname;
        return (v1 & 0x40) == 0 ? recommendTablePost0.copy(v2, s4, s5, s6, offsetDateTime1, s7, ocafeImage0) : recommendTablePost0.copy(v2, s4, s5, s6, offsetDateTime1, s7, recommendTablePost0.image);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RecommendTablePost)) {
            return false;
        }
        if(this.tableId != ((RecommendTablePost)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((RecommendTablePost)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((RecommendTablePost)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((RecommendTablePost)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((RecommendTablePost)object0).createdAt)) {
            return false;
        }
        return A.areEqual(this.writerNickname, ((RecommendTablePost)object0).writerNickname) ? A.areEqual(this.image, ((RecommendTablePost)object0).image) : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableName() {
        String s = this.tableName;
        if(s != null) {
            return s;
        }
        A.throwUninitializedPropertyAccessException("tableName");
        return null;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterNickname() {
        return this.writerNickname;
    }

    @Override
    public int hashCode() {
        return this.image.hashCode() + j0.e(z.c(this.createdAt, j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title), 0x1F, this.content), 0x1F), 0x1F, this.writerNickname);
    }

    public final void setTableName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.tableName = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("RecommendTablePost(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", title=", this.title, ", content=", this.content);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", writerNickname=");
        stringBuilder0.append(this.writerNickname);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

