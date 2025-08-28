package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001F\u0010\u000E\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankingItem;", "", "rankingInfo", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "table", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;)V", "getRankingInfo", "()Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableExploreRankingItem {
    public static final int $stable = 8;
    private final OtableRankingInfoModel rankingInfo;
    private final OtableExploreItem table;

    public OtableExploreRankingItem(OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0) {
        A.checkNotNullParameter(otableExploreItem0, "table");
        super();
        this.rankingInfo = otableRankingInfoModel0;
        this.table = otableExploreItem0;
    }

    public final OtableRankingInfoModel component1() {
        return this.rankingInfo;
    }

    public final OtableExploreItem component2() {
        return this.table;
    }

    public final OtableExploreRankingItem copy(OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0) {
        A.checkNotNullParameter(otableExploreItem0, "table");
        return new OtableExploreRankingItem(otableRankingInfoModel0, otableExploreItem0);
    }

    public static OtableExploreRankingItem copy$default(OtableExploreRankingItem otableExploreRankingItem0, OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0, int v, Object object0) {
        if((v & 1) != 0) {
            otableRankingInfoModel0 = otableExploreRankingItem0.rankingInfo;
        }
        if((v & 2) != 0) {
            otableExploreItem0 = otableExploreRankingItem0.table;
        }
        return otableExploreRankingItem0.copy(otableRankingInfoModel0, otableExploreItem0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableExploreRankingItem)) {
            return false;
        }
        return A.areEqual(this.rankingInfo, ((OtableExploreRankingItem)object0).rankingInfo) ? A.areEqual(this.table, ((OtableExploreRankingItem)object0).table) : false;
    }

    public final OtableRankingInfoModel getRankingInfo() {
        return this.rankingInfo;
    }

    public final OtableExploreItem getTable() {
        return this.table;
    }

    @Override
    public int hashCode() {
        return this.rankingInfo == null ? this.table.hashCode() : this.table.hashCode() + this.rankingInfo.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableExploreRankingItem(rankingInfo=" + this.rankingInfo + ", table=" + this.table + ")";
    }
}

