package net.daum.android.cafe.v5.presentation.model;

import Tc.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.v5.domain.model.OtableCategoryModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.w;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.x;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0017\u0012\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003J\u0019\u0010\f\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCategoryList;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafeItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreViewModel$Tab;", "list", "", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "items", "getItems", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCategoryList implements c {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001A\u00020\u00052\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableCategoryList$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/OtableCategoryList;", "list", "", "Lnet/daum/android/cafe/v5/domain/model/OtableCategoryModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OtableCategoryList from(List list0) {
            A.checkNotNullParameter(list0, "list");
            List list1 = f0.listOf(x.INSTANCE);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(new w(((OtableCategoryModel)object0)));
            }
            return new OtableCategoryList(B.join(list1, arrayList0));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List list;

    static {
        OtableCategoryList.Companion = new Companion(null);
        OtableCategoryList.$stable = 8;
    }

    public OtableCategoryList() {
        this(null, 1, null);
    }

    public OtableCategoryList(List list0) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.list = list0;
    }

    public OtableCategoryList(List list0, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        this(list0);
    }

    public final List component1() {
        return this.list;
    }

    public final OtableCategoryList copy(List list0) {
        A.checkNotNullParameter(list0, "list");
        return new OtableCategoryList(list0);
    }

    public static OtableCategoryList copy$default(OtableCategoryList otableCategoryList0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = otableCategoryList0.list;
        }
        return otableCategoryList0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OtableCategoryList ? A.areEqual(this.list, ((OtableCategoryList)object0).list) : false;
    }

    @Override  // Tc.c
    public List getItems() {
        return this.list;
    }

    public final List getList() {
        return this.list;
    }

    @Override
    public int hashCode() {
        return this.list.hashCode();
    }

    @Override
    public String toString() {
        return "OtableCategoryList(list=" + this.list + ")";
    }
}

