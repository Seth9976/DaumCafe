package net.daum.android.cafe.v5.presentation.model.home;

import Tc.q;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeItemsModel;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafePagingItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "<init>", "()V", "Refresh", "Page", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Page;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Refresh;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class HomeItems implements q {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\tJ\u000E\u0010\u0004\u001A\u00020\n2\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Refresh;", "model", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemsModel;", "isLoggedIn", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Page;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Page from(HomeItemsModel homeItemsModel0) {
            A.checkNotNullParameter(homeItemsModel0, "model");
            Iterable iterable0 = homeItemsModel0.getItems();
            net.daum.android.cafe.v5.presentation.model.home.HomeItem.Companion homeItem$Companion0 = HomeItem.Companion;
            List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                list0.add(homeItem$Companion0.from(((HomeItemModel)object0)));
            }
            if(!homeItemsModel0.getCanPaginate()) {
                list0 = s0.plus(list0, new HomeFooterItem(null, 1, null));
            }
            return new Page(list0, homeItemsModel0.getCanPaginate());
        }

        public final Refresh from(HomeItemsModel homeItemsModel0, boolean z) {
            HomeTopItem homeTopItem0;
            A.checkNotNullParameter(homeItemsModel0, "model");
            Iterable iterable0 = homeItemsModel0.getItems();
            net.daum.android.cafe.v5.presentation.model.home.HomeItem.Companion homeItem$Companion0 = HomeItem.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeItem$Companion0.from(((HomeItemModel)object0)));
            }
            if(z) {
                ArrayList arrayList1 = new ArrayList();
                for(Object object1: arrayList0) {
                    if(object1 instanceof HomeTopItem) {
                        arrayList1.add(object1);
                    }
                }
                homeTopItem0 = (HomeTopItem)s0.firstOrNull(arrayList1);
                if(homeTopItem0 == null) {
                    homeTopItem0 = Unknown.INSTANCE;
                }
            }
            else {
                homeTopItem0 = LoggedOut.INSTANCE;
            }
            ArrayList arrayList2 = new ArrayList();
            for(Object object2: arrayList0) {
                if(object2 instanceof HomeHeaderItem) {
                    arrayList2.add(object2);
                }
            }
            List list0 = f0.createListBuilder();
            list0.add(new HomeHeaderItems(arrayList2));
            ArrayList arrayList3 = new ArrayList();
            for(Object object3: arrayList0) {
                if(!(((HomeItem)object3) instanceof HomeTopItem) && !(((HomeItem)object3) instanceof HomeHeaderItem)) {
                    arrayList3.add(object3);
                }
            }
            list0.addAll(arrayList3);
            return new Refresh(f0.build(list0), homeItemsModel0.getCanPaginate(), homeTopItem0);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0006HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00062\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u001A\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Page;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems;", "items", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "canPaginate", "", "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "getCanPaginate", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Page extends HomeItems {
        public static final int $stable = 8;
        private final boolean canPaginate;
        private final List items;

        public Page(List list0, boolean z) {
            A.checkNotNullParameter(list0, "items");
            super(null);
            this.items = list0;
            this.canPaginate = z;
        }

        public final List component1() {
            return this.items;
        }

        public final boolean component2() {
            return this.canPaginate;
        }

        public final Page copy(List list0, boolean z) {
            A.checkNotNullParameter(list0, "items");
            return new Page(list0, z);
        }

        public static Page copy$default(Page homeItems$Page0, List list0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeItems$Page0.items;
            }
            if((v & 2) != 0) {
                z = homeItems$Page0.canPaginate;
            }
            return homeItems$Page0.copy(list0, z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Page)) {
                return false;
            }
            return A.areEqual(this.items, ((Page)object0).items) ? this.canPaginate == ((Page)object0).canPaginate : false;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItems
        public boolean getCanPaginate() {
            return this.canPaginate;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItems
        public List getItems() {
            return this.items;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.canPaginate) + this.items.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "Page(items=" + this.items + ", canPaginate=" + this.canPaginate + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001A\u00020\bHÆ\u0003J-\u0010\u0014\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001R\u001A\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Refresh;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems;", "items", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "canPaginate", "", "topItem", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "<init>", "(Ljava/util/List;ZLnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;)V", "getItems", "()Ljava/util/List;", "getCanPaginate", "()Z", "getTopItem", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeTopItem;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Refresh extends HomeItems {
        public static final int $stable = 8;
        private final boolean canPaginate;
        private final List items;
        private final HomeTopItem topItem;

        public Refresh(List list0, boolean z, HomeTopItem homeTopItem0) {
            A.checkNotNullParameter(list0, "items");
            A.checkNotNullParameter(homeTopItem0, "topItem");
            super(null);
            this.items = list0;
            this.canPaginate = z;
            this.topItem = homeTopItem0;
        }

        public final List component1() {
            return this.items;
        }

        public final boolean component2() {
            return this.canPaginate;
        }

        public final HomeTopItem component3() {
            return this.topItem;
        }

        public final Refresh copy(List list0, boolean z, HomeTopItem homeTopItem0) {
            A.checkNotNullParameter(list0, "items");
            A.checkNotNullParameter(homeTopItem0, "topItem");
            return new Refresh(list0, z, homeTopItem0);
        }

        public static Refresh copy$default(Refresh homeItems$Refresh0, List list0, boolean z, HomeTopItem homeTopItem0, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeItems$Refresh0.items;
            }
            if((v & 2) != 0) {
                z = homeItems$Refresh0.canPaginate;
            }
            if((v & 4) != 0) {
                homeTopItem0 = homeItems$Refresh0.topItem;
            }
            return homeItems$Refresh0.copy(list0, z, homeTopItem0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Refresh)) {
                return false;
            }
            if(!A.areEqual(this.items, ((Refresh)object0).items)) {
                return false;
            }
            return this.canPaginate == ((Refresh)object0).canPaginate ? A.areEqual(this.topItem, ((Refresh)object0).topItem) : false;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItems
        public boolean getCanPaginate() {
            return this.canPaginate;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItems
        public List getItems() {
            return this.items;
        }

        public final HomeTopItem getTopItem() {
            return this.topItem;
        }

        @Override
        public int hashCode() {
            return this.topItem.hashCode() + j0.f(this.items.hashCode() * 0x1F, 0x1F, this.canPaginate);
        }

        @Override
        public String toString() {
            return "Refresh(items=" + this.items + ", canPaginate=" + this.canPaginate + ", topItem=" + this.topItem + ")";
        }
    }

    public static final int $stable;
    public static final Companion Companion;

    static {
        HomeItems.Companion = new Companion(null);
    }

    private HomeItems() {
        super();
    }

    public HomeItems(s s0) {
        this();
    }

    @Override  // Tc.q
    public abstract boolean getCanPaginate();

    @Override  // Tc.q
    public abstract List getItems();
}

