package net.daum.android.cafe.model.mynotice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001A\u00020\nJ\u000F\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\nHÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeNewCommentResult;", "Lnet/daum/android/cafe/model/RequestResult;", "newsFeedList", "", "Lnet/daum/android/cafe/model/mynotice/NoticeNewComment;", "<init>", "(Ljava/util/List;)V", "getNewsFeedList", "()Ljava/util/List;", "count", "", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeNewCommentResult extends RequestResult {
    public static final int $stable = 8;
    private final List newsFeedList;

    public NoticeNewCommentResult(List list0) {
        A.checkNotNullParameter(list0, "newsFeedList");
        super();
        this.newsFeedList = list0;
    }

    public final List component1() {
        return this.newsFeedList;
    }

    public final NoticeNewCommentResult copy(List list0) {
        A.checkNotNullParameter(list0, "newsFeedList");
        return new NoticeNewCommentResult(list0);
    }

    public static NoticeNewCommentResult copy$default(NoticeNewCommentResult noticeNewCommentResult0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = noticeNewCommentResult0.newsFeedList;
        }
        return noticeNewCommentResult0.copy(list0);
    }

    public final int count() {
        return this.newsFeedList.size();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof NoticeNewCommentResult ? A.areEqual(this.newsFeedList, ((NoticeNewCommentResult)object0).newsFeedList) : false;
    }

    public final List getNewsFeedList() {
        return this.newsFeedList;
    }

    @Override
    public int hashCode() {
        return this.newsFeedList.hashCode();
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "NoticeNewCommentResult(newsFeedList=" + this.newsFeedList + ")";
    }
}

