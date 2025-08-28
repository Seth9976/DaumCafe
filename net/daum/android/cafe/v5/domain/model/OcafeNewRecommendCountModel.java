package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeNewRecommendCountModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "postRecommendCount", "", "commentRecommendCount", "totalRecommendCount", "<init>", "(III)V", "getPostRecommendCount", "()I", "getCommentRecommendCount", "getTotalRecommendCount", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeNewRecommendCountModel implements a {
    public static final int $stable;
    private final int commentRecommendCount;
    private final int postRecommendCount;
    private final int totalRecommendCount;

    public OcafeNewRecommendCountModel(int v, int v1, int v2) {
        super();
        this.postRecommendCount = v;
        this.commentRecommendCount = v1;
        this.totalRecommendCount = v2;
    }

    public final int getCommentRecommendCount() {
        return this.commentRecommendCount;
    }

    public final int getPostRecommendCount() {
        return this.postRecommendCount;
    }

    public final int getTotalRecommendCount() {
        return this.totalRecommendCount;
    }
}

