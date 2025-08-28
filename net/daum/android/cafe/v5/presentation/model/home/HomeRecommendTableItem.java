package net.daum.android.cafe.v5.presentation.model.home;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTableItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTableModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTableItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "tables", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTable;", "<init>", "(Ljava/util/List;)V", "getTables", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendTableItem implements HomeItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTableItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTableItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTableItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeRecommendTableItemModel)a0));
        }

        public HomeRecommendTableItem from(HomeRecommendTableItemModel homeRecommendTableItemModel0) {
            A.checkNotNullParameter(homeRecommendTableItemModel0, "model");
            Iterable iterable0 = homeRecommendTableItemModel0.getTables();
            net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTable.Companion homeRecommendTable$Companion0 = HomeRecommendTable.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeRecommendTable$Companion0.from(((HomeRecommendTableModel)object0)));
            }
            return new HomeRecommendTableItem(f0.shuffled(arrayList0));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List tables;

    static {
        HomeRecommendTableItem.Companion = new Companion(null);
        HomeRecommendTableItem.$stable = 8;
    }

    public HomeRecommendTableItem(List list0) {
        A.checkNotNullParameter(list0, "tables");
        super();
        this.tables = list0;
    }

    public final List component1() {
        return this.tables;
    }

    public final HomeRecommendTableItem copy(List list0) {
        A.checkNotNullParameter(list0, "tables");
        return new HomeRecommendTableItem(list0);
    }

    public static HomeRecommendTableItem copy$default(HomeRecommendTableItem homeRecommendTableItem0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeRecommendTableItem0.tables;
        }
        return homeRecommendTableItem0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeRecommendTableItem ? A.areEqual(this.tables, ((HomeRecommendTableItem)object0).tables) : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final List getTables() {
        return this.tables;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.tables.hashCode();
    }

    @Override
    public String toString() {
        return "HomeRecommendTableItem(tables=" + this.tables + ")";
    }
}

