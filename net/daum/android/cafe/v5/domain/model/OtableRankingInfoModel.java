package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001A\u00020\tHÆ\u0003J1\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00052\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0007HÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "isHot", "", "ranking", "", "rankingChanged", "Lnet/daum/android/cafe/v5/domain/model/RankingChangedModel;", "<init>", "(JZILnet/daum/android/cafe/v5/domain/model/RankingChangedModel;)V", "getTableId", "()J", "()Z", "getRanking", "()I", "getRankingChanged", "()Lnet/daum/android/cafe/v5/domain/model/RankingChangedModel;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRankingInfoModel implements a {
    public static final int $stable;
    private final boolean isHot;
    private final int ranking;
    private final RankingChangedModel rankingChanged;
    private final long tableId;

    public OtableRankingInfoModel(long v, boolean z, int v1, RankingChangedModel rankingChangedModel0) {
        A.checkNotNullParameter(rankingChangedModel0, "rankingChanged");
        super();
        this.tableId = v;
        this.isHot = z;
        this.ranking = v1;
        this.rankingChanged = rankingChangedModel0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final boolean component2() {
        return this.isHot;
    }

    public final int component3() {
        return this.ranking;
    }

    public final RankingChangedModel component4() {
        return this.rankingChanged;
    }

    public final OtableRankingInfoModel copy(long v, boolean z, int v1, RankingChangedModel rankingChangedModel0) {
        A.checkNotNullParameter(rankingChangedModel0, "rankingChanged");
        return new OtableRankingInfoModel(v, z, v1, rankingChangedModel0);
    }

    public static OtableRankingInfoModel copy$default(OtableRankingInfoModel otableRankingInfoModel0, long v, boolean z, int v1, RankingChangedModel rankingChangedModel0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = otableRankingInfoModel0.tableId;
        }
        if((v2 & 2) != 0) {
            z = otableRankingInfoModel0.isHot;
        }
        if((v2 & 4) != 0) {
            v1 = otableRankingInfoModel0.ranking;
        }
        if((v2 & 8) != 0) {
            rankingChangedModel0 = otableRankingInfoModel0.rankingChanged;
        }
        return otableRankingInfoModel0.copy(v, z, v1, rankingChangedModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableRankingInfoModel)) {
            return false;
        }
        if(this.tableId != ((OtableRankingInfoModel)object0).tableId) {
            return false;
        }
        if(this.isHot != ((OtableRankingInfoModel)object0).isHot) {
            return false;
        }
        return this.ranking == ((OtableRankingInfoModel)object0).ranking ? this.rankingChanged == ((OtableRankingInfoModel)object0).rankingChanged : false;
    }

    public final int getRanking() {
        return this.ranking;
    }

    public final RankingChangedModel getRankingChanged() {
        return this.rankingChanged;
    }

    public final long getTableId() {
        return this.tableId;
    }

    @Override
    public int hashCode() {
        return this.rankingChanged.hashCode() + j0.c(this.ranking, j0.f(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.isHot), 0x1F);
    }

    public final boolean isHot() {
        return this.isHot;
    }

    @Override
    public String toString() {
        return "OtableRankingInfoModel(tableId=" + this.tableId + ", isHot=" + this.isHot + ", ranking=" + this.ranking + ", rankingChanged=" + this.rankingChanged + ")";
    }
}

