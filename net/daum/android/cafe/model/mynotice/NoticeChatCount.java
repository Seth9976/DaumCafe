package net.daum.android.cafe.model.mynotice;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeChatCount;", "Lnet/daum/android/cafe/model/RequestResult;", "personalCount", "", "groupCount", "totalCount", "<init>", "(III)V", "getPersonalCount", "()I", "getGroupCount", "getTotalCount", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeChatCount extends RequestResult {
    public static final int $stable = 8;
    private final int groupCount;
    private final int personalCount;
    private final int totalCount;

    public NoticeChatCount(int v, int v1, int v2) {
        super();
        this.personalCount = v;
        this.groupCount = v1;
        this.totalCount = v2;
    }

    public final int component1() {
        return this.personalCount;
    }

    public final int component2() {
        return this.groupCount;
    }

    public final int component3() {
        return this.totalCount;
    }

    public final NoticeChatCount copy(int v, int v1, int v2) {
        return new NoticeChatCount(v, v1, v2);
    }

    public static NoticeChatCount copy$default(NoticeChatCount noticeChatCount0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = noticeChatCount0.personalCount;
        }
        if((v3 & 2) != 0) {
            v1 = noticeChatCount0.groupCount;
        }
        if((v3 & 4) != 0) {
            v2 = noticeChatCount0.totalCount;
        }
        return noticeChatCount0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NoticeChatCount)) {
            return false;
        }
        if(this.personalCount != ((NoticeChatCount)object0).personalCount) {
            return false;
        }
        return this.groupCount == ((NoticeChatCount)object0).groupCount ? this.totalCount == ((NoticeChatCount)object0).totalCount : false;
    }

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final int getPersonalCount() {
        return this.personalCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.totalCount + j0.c(this.groupCount, this.personalCount * 0x1F, 0x1F);
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = e.t(this.personalCount, this.groupCount, "NoticeChatCount(personalCount=", ", groupCount=", ", totalCount=");
        return e.l(this.totalCount, ")", stringBuilder0);
    }
}

