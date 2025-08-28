package net.daum.android.cafe.v5.presentation.model;

import Tc.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.ExploreOtableModel;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.domain.model.OtableRankingResultModel;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001D\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J#\u0010\u0011\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00062\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001R\u001A\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\r\u001A\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\f¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankings;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafePagingItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankingItem;", "items", "", "hasMore", "", "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "getHasMore", "()Z", "canPaginate", "getCanPaginate", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableExploreRankings implements q {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000B¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankings$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreRankings;", "currentTotalCount", "", "model", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingResultModel;", "allRankings", "", "", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OtableExploreRankings from(int v, OtableRankingResultModel otableRankingResultModel0, Map map0) {
            A.checkNotNullParameter(otableRankingResultModel0, "model");
            A.checkNotNullParameter(map0, "allRankings");
            Iterable iterable0 = otableRankingResultModel0.getTables();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(new OtableExploreRankingItem(((OtableRankingInfoModel)map0.get(((ExploreOtableModel)object0).getTableId())), OtableExploreItem.Companion.from(((ExploreOtableModel)object0))));
            }
            return map0.size() <= otableRankingResultModel0.getTables().size() + v ? new OtableExploreRankings(arrayList0, false) : new OtableExploreRankings(arrayList0, true);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean hasMore;
    private final List items;

    static {
        OtableExploreRankings.Companion = new Companion(null);
        OtableExploreRankings.$stable = 8;
    }

    public OtableExploreRankings(List list0, boolean z) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.items = list0;
        this.hasMore = z;
    }

    public final List component1() {
        return this.items;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final OtableExploreRankings copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "items");
        return new OtableExploreRankings(list0, z);
    }

    public static OtableExploreRankings copy$default(OtableExploreRankings otableExploreRankings0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = otableExploreRankings0.items;
        }
        if((v & 2) != 0) {
            z = otableExploreRankings0.hasMore;
        }
        return otableExploreRankings0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableExploreRankings)) {
            return false;
        }
        return A.areEqual(this.items, ((OtableExploreRankings)object0).items) ? this.hasMore == ((OtableExploreRankings)object0).hasMore : false;
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.hasMore;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.items;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.hasMore) + this.items.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableExploreRankings(items=" + this.items + ", hasMore=" + this.hasMore + ")";
    }
}

