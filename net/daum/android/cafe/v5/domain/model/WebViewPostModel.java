package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u0007\u0012\u0006\u0010\r\u001A\u00020\u0003¢\u0006\u0004\b\u000E\u0010\u000FJ\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001E\u001A\u00020\tHÆ\u0003J\t\u0010\u001F\u001A\u00020\u000BHÆ\u0003J\t\u0010 \u001A\u00020\u0007HÆ\u0003J\t\u0010!\u001A\u00020\u0003HÆ\u0003JO\u0010\"\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u00072\b\b\u0002\u0010\r\u001A\u00020\u0003HÆ\u0001J\u0013\u0010#\u001A\u00020\u00072\b\u0010$\u001A\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001A\u00020\'HÖ\u0001J\t\u0010(\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u0015R\u0011\u0010\r\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0011¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/WebViewPostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "contentHtml", "", "post", "Lnet/daum/android/cafe/v5/domain/model/PostModel;", "didIRecommend", "", "table", "Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "writer", "Lnet/daum/android/cafe/v5/domain/model/ProfileModel;", "isPostWriter", "latestCommentId", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/PostModel;ZLnet/daum/android/cafe/v5/domain/model/TableSummaryModel;Lnet/daum/android/cafe/v5/domain/model/ProfileModel;ZLjava/lang/String;)V", "getContentHtml", "()Ljava/lang/String;", "getPost", "()Lnet/daum/android/cafe/v5/domain/model/PostModel;", "getDidIRecommend", "()Z", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "getWriter", "()Lnet/daum/android/cafe/v5/domain/model/ProfileModel;", "getLatestCommentId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WebViewPostModel implements a {
    public static final int $stable = 8;
    private final String contentHtml;
    private final boolean didIRecommend;
    private final boolean isPostWriter;
    private final String latestCommentId;
    private final PostModel post;
    private final TableSummaryModel table;
    private final ProfileModel writer;

    public WebViewPostModel(String s, PostModel postModel0, boolean z, TableSummaryModel tableSummaryModel0, ProfileModel profileModel0, boolean z1, String s1) {
        A.checkNotNullParameter(s, "contentHtml");
        A.checkNotNullParameter(postModel0, "post");
        A.checkNotNullParameter(tableSummaryModel0, "table");
        A.checkNotNullParameter(profileModel0, "writer");
        A.checkNotNullParameter(s1, "latestCommentId");
        super();
        this.contentHtml = s;
        this.post = postModel0;
        this.didIRecommend = z;
        this.table = tableSummaryModel0;
        this.writer = profileModel0;
        this.isPostWriter = z1;
        this.latestCommentId = s1;
    }

    public final String component1() {
        return this.contentHtml;
    }

    public final PostModel component2() {
        return this.post;
    }

    public final boolean component3() {
        return this.didIRecommend;
    }

    public final TableSummaryModel component4() {
        return this.table;
    }

    public final ProfileModel component5() {
        return this.writer;
    }

    public final boolean component6() {
        return this.isPostWriter;
    }

    public final String component7() {
        return this.latestCommentId;
    }

    public final WebViewPostModel copy(String s, PostModel postModel0, boolean z, TableSummaryModel tableSummaryModel0, ProfileModel profileModel0, boolean z1, String s1) {
        A.checkNotNullParameter(s, "contentHtml");
        A.checkNotNullParameter(postModel0, "post");
        A.checkNotNullParameter(tableSummaryModel0, "table");
        A.checkNotNullParameter(profileModel0, "writer");
        A.checkNotNullParameter(s1, "latestCommentId");
        return new WebViewPostModel(s, postModel0, z, tableSummaryModel0, profileModel0, z1, s1);
    }

    public static WebViewPostModel copy$default(WebViewPostModel webViewPostModel0, String s, PostModel postModel0, boolean z, TableSummaryModel tableSummaryModel0, ProfileModel profileModel0, boolean z1, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = webViewPostModel0.contentHtml;
        }
        if((v & 2) != 0) {
            postModel0 = webViewPostModel0.post;
        }
        if((v & 4) != 0) {
            z = webViewPostModel0.didIRecommend;
        }
        if((v & 8) != 0) {
            tableSummaryModel0 = webViewPostModel0.table;
        }
        if((v & 16) != 0) {
            profileModel0 = webViewPostModel0.writer;
        }
        if((v & 0x20) != 0) {
            z1 = webViewPostModel0.isPostWriter;
        }
        if((v & 0x40) != 0) {
            s1 = webViewPostModel0.latestCommentId;
        }
        return webViewPostModel0.copy(s, postModel0, z, tableSummaryModel0, profileModel0, z1, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WebViewPostModel)) {
            return false;
        }
        if(!A.areEqual(this.contentHtml, ((WebViewPostModel)object0).contentHtml)) {
            return false;
        }
        if(!A.areEqual(this.post, ((WebViewPostModel)object0).post)) {
            return false;
        }
        if(this.didIRecommend != ((WebViewPostModel)object0).didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.table, ((WebViewPostModel)object0).table)) {
            return false;
        }
        if(!A.areEqual(this.writer, ((WebViewPostModel)object0).writer)) {
            return false;
        }
        return this.isPostWriter == ((WebViewPostModel)object0).isPostWriter ? A.areEqual(this.latestCommentId, ((WebViewPostModel)object0).latestCommentId) : false;
    }

    public final String getContentHtml() {
        return this.contentHtml;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final String getLatestCommentId() {
        return this.latestCommentId;
    }

    public final PostModel getPost() {
        return this.post;
    }

    public final TableSummaryModel getTable() {
        return this.table;
    }

    public final ProfileModel getWriter() {
        return this.writer;
    }

    @Override
    public int hashCode() {
        return this.latestCommentId.hashCode() + j0.f((this.writer.hashCode() + (this.table.hashCode() + j0.f((this.post.hashCode() + this.contentHtml.hashCode() * 0x1F) * 0x1F, 0x1F, this.didIRecommend)) * 0x1F) * 0x1F, 0x1F, this.isPostWriter);
    }

    public final boolean isPostWriter() {
        return this.isPostWriter;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WebViewPostModel(contentHtml=");
        stringBuilder0.append(this.contentHtml);
        stringBuilder0.append(", post=");
        stringBuilder0.append(this.post);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", table=");
        stringBuilder0.append(this.table);
        stringBuilder0.append(", writer=");
        stringBuilder0.append(this.writer);
        stringBuilder0.append(", isPostWriter=");
        stringBuilder0.append(this.isPostWriter);
        stringBuilder0.append(", latestCommentId=");
        return j0.r(stringBuilder0, this.latestCommentId, ")");
    }
}

