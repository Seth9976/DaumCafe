package net.daum.android.cafe.activity.write.article.data.dto;

import kotlin.Metadata;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/PostDraftResult;", "Lnet/daum/android/cafe/model/RequestResult;", "id", "", "regdt", "", "<init>", "(JI)V", "getId", "()J", "getRegdt", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostDraftResult extends RequestResult {
    public static final int $stable = 8;
    private final long id;
    private final int regdt;

    public PostDraftResult(long v, int v1) {
        super();
        this.id = v;
        this.regdt = v1;
    }

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.regdt;
    }

    public final PostDraftResult copy(long v, int v1) {
        return new PostDraftResult(v, v1);
    }

    public static PostDraftResult copy$default(PostDraftResult postDraftResult0, long v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = postDraftResult0.id;
        }
        if((v2 & 2) != 0) {
            v1 = postDraftResult0.regdt;
        }
        return postDraftResult0.copy(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostDraftResult)) {
            return false;
        }
        return this.id == ((PostDraftResult)object0).id ? this.regdt == ((PostDraftResult)object0).regdt : false;
    }

    public final long getId() {
        return this.id;
    }

    public final int getRegdt() {
        return this.regdt;
    }

    @Override
    public int hashCode() {
        return this.regdt + Long.hashCode(this.id) * 0x1F;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "PostDraftResult(id=" + this.id + ", regdt=" + this.regdt + ")";
    }
}

