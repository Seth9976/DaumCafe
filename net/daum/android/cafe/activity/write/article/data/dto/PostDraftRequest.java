package net.daum.android.cafe.activity.write.article.data.dto;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00052\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/PostDraftRequest;", "", "content", "Lnet/daum/android/cafe/activity/write/article/data/dto/Content;", "reUpload", "", "title", "", "<init>", "(Lnet/daum/android/cafe/activity/write/article/data/dto/Content;ZLjava/lang/String;)V", "getContent", "()Lnet/daum/android/cafe/activity/write/article/data/dto/Content;", "getReUpload", "()Z", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostDraftRequest {
    public static final int $stable;
    private final Content content;
    private final boolean reUpload;
    private final String title;

    public PostDraftRequest(Content content0, boolean z, String s) {
        A.checkNotNullParameter(content0, "content");
        A.checkNotNullParameter(s, "title");
        super();
        this.content = content0;
        this.reUpload = z;
        this.title = s;
    }

    public final Content component1() {
        return this.content;
    }

    public final boolean component2() {
        return this.reUpload;
    }

    public final String component3() {
        return this.title;
    }

    public final PostDraftRequest copy(Content content0, boolean z, String s) {
        A.checkNotNullParameter(content0, "content");
        A.checkNotNullParameter(s, "title");
        return new PostDraftRequest(content0, z, s);
    }

    public static PostDraftRequest copy$default(PostDraftRequest postDraftRequest0, Content content0, boolean z, String s, int v, Object object0) {
        if((v & 1) != 0) {
            content0 = postDraftRequest0.content;
        }
        if((v & 2) != 0) {
            z = postDraftRequest0.reUpload;
        }
        if((v & 4) != 0) {
            s = postDraftRequest0.title;
        }
        return postDraftRequest0.copy(content0, z, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostDraftRequest)) {
            return false;
        }
        if(!A.areEqual(this.content, ((PostDraftRequest)object0).content)) {
            return false;
        }
        return this.reUpload == ((PostDraftRequest)object0).reUpload ? A.areEqual(this.title, ((PostDraftRequest)object0).title) : false;
    }

    public final Content getContent() {
        return this.content;
    }

    public final boolean getReUpload() {
        return this.reUpload;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.title.hashCode() + j0.f(this.content.hashCode() * 0x1F, 0x1F, this.reUpload);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PostDraftRequest(content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", reUpload=");
        stringBuilder0.append(this.reUpload);
        stringBuilder0.append(", title=");
        return j0.r(stringBuilder0, this.title, ")");
    }
}

