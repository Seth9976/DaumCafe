package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00052\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePostRecommendResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "recommendCount", "", "didIRecommend", "", "<init>", "(IZ)V", "getRecommendCount", "()I", "getDidIRecommend", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostRecommendResultModel implements a {
    public static final int $stable;
    private final boolean didIRecommend;
    private final int recommendCount;

    public OtablePostRecommendResultModel(int v, boolean z) {
        super();
        this.recommendCount = v;
        this.didIRecommend = z;
    }

    public final int component1() {
        return this.recommendCount;
    }

    public final boolean component2() {
        return this.didIRecommend;
    }

    public final OtablePostRecommendResultModel copy(int v, boolean z) {
        return new OtablePostRecommendResultModel(v, z);
    }

    public static OtablePostRecommendResultModel copy$default(OtablePostRecommendResultModel otablePostRecommendResultModel0, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otablePostRecommendResultModel0.recommendCount;
        }
        if((v1 & 2) != 0) {
            z = otablePostRecommendResultModel0.didIRecommend;
        }
        return otablePostRecommendResultModel0.copy(v, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePostRecommendResultModel)) {
            return false;
        }
        return this.recommendCount == ((OtablePostRecommendResultModel)object0).recommendCount ? this.didIRecommend == ((OtablePostRecommendResultModel)object0).didIRecommend : false;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.didIRecommend) + this.recommendCount * 0x1F;
    }

    @Override
    public String toString() {
        return "OtablePostRecommendResultModel(recommendCount=" + this.recommendCount + ", didIRecommend=" + this.didIRecommend + ")";
    }
}

