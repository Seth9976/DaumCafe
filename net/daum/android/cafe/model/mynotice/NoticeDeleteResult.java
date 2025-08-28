package net.daum.android.cafe.model.mynotice;

import kotlin.Metadata;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeDeleteResult;", "Lnet/daum/android/cafe/model/RequestResult;", "delActivityCnt", "", "<init>", "(I)V", "getDelActivityCnt", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeDeleteResult extends RequestResult {
    public static final int $stable = 8;
    private final int delActivityCnt;

    public NoticeDeleteResult(int v) {
        super();
        this.delActivityCnt = v;
    }

    public final int component1() {
        return this.delActivityCnt;
    }

    public final NoticeDeleteResult copy(int v) {
        return new NoticeDeleteResult(v);
    }

    public static NoticeDeleteResult copy$default(NoticeDeleteResult noticeDeleteResult0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = noticeDeleteResult0.delActivityCnt;
        }
        return noticeDeleteResult0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof NoticeDeleteResult ? this.delActivityCnt == ((NoticeDeleteResult)object0).delActivityCnt : false;
    }

    public final int getDelActivityCnt() {
        return this.delActivityCnt;
    }

    @Override
    public int hashCode() {
        return this.delActivityCnt;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "NoticeDeleteResult(delActivityCnt=" + this.delActivityCnt + ")";
    }
}

