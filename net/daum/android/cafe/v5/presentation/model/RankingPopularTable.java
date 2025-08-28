package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.runtime.S1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.PopularTableModel;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.domain.model.RankingChangedModel;
import net.daum.android.cafe.v5.domain.model.TableExploreNewPostItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001F\u0010\u000E\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/RankingPopularTable;", "", "rankingInfo", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "table", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;)V", "getRankingInfo", "()Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RankingPopularTable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/RankingPopularTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$PopularTableModel;", "Lnet/daum/android/cafe/v5/presentation/model/RankingPopularTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((PopularTableModel)a0));
        }

        public RankingPopularTable from(PopularTableModel ocafeMainHomeItemModel$PopularTableModel0) {
            A.checkNotNullParameter(ocafeMainHomeItemModel$PopularTableModel0, "model");
            OtableRankingInfoModel otableRankingInfoModel0 = (ocafeMainHomeItemModel$PopularTableModel0.isCategoryType() ? null : ocafeMainHomeItemModel$PopularTableModel0) == null ? null : new OtableRankingInfoModel(ocafeMainHomeItemModel$PopularTableModel0.getTableId(), ocafeMainHomeItemModel$PopularTableModel0.isHot(), ocafeMainHomeItemModel$PopularTableModel0.getRank(), RankingChangedModel.Companion.get(ocafeMainHomeItemModel$PopularTableModel0.getPreviousRank(), ocafeMainHomeItemModel$PopularTableModel0.getRank()));
            long v = ocafeMainHomeItemModel$PopularTableModel0.getTableId();
            String s = ocafeMainHomeItemModel$PopularTableModel0.getName();
            String s1 = ocafeMainHomeItemModel$PopularTableModel0.getDescription();
            OcafeImage ocafeImage0 = new OcafeImage(ocafeMainHomeItemModel$PopularTableModel0.getImageUrl());
            TableType tableType0 = TableType.Companion.from(ocafeMainHomeItemModel$PopularTableModel0.getTableType());
            Iterable iterable0 = ocafeMainHomeItemModel$PopularTableModel0.getPosts();
            net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem.Companion otableExploreNewPostItem$Companion0 = OtableExploreNewPostItem.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(otableExploreNewPostItem$Companion0.from(((TableExploreNewPostItemModel)object0)));
            }
            return new RankingPopularTable(otableRankingInfoModel0, new OtableExploreItem(v, s, s1, ocafeImage0, tableType0, arrayList0, S1.mutableStateOf$default(ocafeMainHomeItemModel$PopularTableModel0.getFavoriteState(), null, 2, null), ocafeMainHomeItemModel$PopularTableModel0.getGuestCount(), ocafeMainHomeItemModel$PopularTableModel0.getFavoriteCount(), ocafeMainHomeItemModel$PopularTableModel0.getPostCount()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OtableRankingInfoModel rankingInfo;
    private final OtableExploreItem table;

    static {
        RankingPopularTable.Companion = new Companion(null);
        RankingPopularTable.$stable = 8;
    }

    public RankingPopularTable(OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0) {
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

    public final RankingPopularTable copy(OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0) {
        A.checkNotNullParameter(otableExploreItem0, "table");
        return new RankingPopularTable(otableRankingInfoModel0, otableExploreItem0);
    }

    public static RankingPopularTable copy$default(RankingPopularTable rankingPopularTable0, OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0, int v, Object object0) {
        if((v & 1) != 0) {
            otableRankingInfoModel0 = rankingPopularTable0.rankingInfo;
        }
        if((v & 2) != 0) {
            otableExploreItem0 = rankingPopularTable0.table;
        }
        return rankingPopularTable0.copy(otableRankingInfoModel0, otableExploreItem0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RankingPopularTable)) {
            return false;
        }
        return A.areEqual(this.rankingInfo, ((RankingPopularTable)object0).rankingInfo) ? A.areEqual(this.table, ((RankingPopularTable)object0).table) : false;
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
        return "RankingPopularTable(rankingInfo=" + this.rankingInfo + ", table=" + this.table + ")";
    }
}

