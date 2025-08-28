package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/NoticePost;", "", "tableId", "", "postId", "", "title", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticePost {
    public static final int $stable;
    private final String postId;
    private final long tableId;
    private final String title;

    public NoticePost(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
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

    public final NoticePost copy(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        return new NoticePost(v, s, s1);
    }

    public static NoticePost copy$default(NoticePost noticePost0, long v, String s, String s1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = noticePost0.tableId;
        }
        if((v1 & 2) != 0) {
            s = noticePost0.postId;
        }
        if((v1 & 4) != 0) {
            s1 = noticePost0.title;
        }
        return noticePost0.copy(v, s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NoticePost)) {
            return false;
        }
        if(this.tableId != ((NoticePost)object0).tableId) {
            return false;
        }
        return A.areEqual(this.postId, ((NoticePost)object0).postId) ? A.areEqual(this.title, ((NoticePost)object0).title) : false;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.title.hashCode() + j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId);
    }

    @Override
    public String toString() {
        return a.s(z.n("NoticePost(tableId=", this.tableId, ", postId=", this.postId), ", title=", this.title, ")");
    }
}

