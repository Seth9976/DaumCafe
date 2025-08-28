package net.daum.android.cafe.v5.domain.model.request;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.b;
import net.daum.android.cafe.v5.presentation.model.Shot.Normal;
import net.daum.android.cafe.v5.presentation.model.Shot.User;
import net.daum.android.cafe.v5.presentation.model.Shots;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/ShotsRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "shots", "", "", "userShots", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getShots", "()Ljava/util/List;", "getUserShots", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShotsRequestModel implements b {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/ShotsRequestModel$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/domain/model/request/ShotsRequestModel;", "shotList", "Lnet/daum/android/cafe/v5/presentation/model/Shots;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ShotsRequestModel from(Shots shots0) {
            A.checkNotNullParameter(shots0, "shotList");
            Iterable iterable0 = shots0.getShots();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(((Normal)object0).getName());
            }
            Iterable iterable1 = shots0.getUserShots();
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                arrayList1.add(((User)object1).getName());
            }
            return new ShotsRequestModel(arrayList0, arrayList1);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List shots;
    private final List userShots;

    static {
        ShotsRequestModel.Companion = new Companion(null);
        ShotsRequestModel.$stable = 8;
    }

    public ShotsRequestModel(List list0, List list1) {
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(list1, "userShots");
        super();
        this.shots = list0;
        this.userShots = list1;
    }

    public final List component1() {
        return this.shots;
    }

    public final List component2() {
        return this.userShots;
    }

    public final ShotsRequestModel copy(List list0, List list1) {
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(list1, "userShots");
        return new ShotsRequestModel(list0, list1);
    }

    public static ShotsRequestModel copy$default(ShotsRequestModel shotsRequestModel0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = shotsRequestModel0.shots;
        }
        if((v & 2) != 0) {
            list1 = shotsRequestModel0.userShots;
        }
        return shotsRequestModel0.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ShotsRequestModel)) {
            return false;
        }
        return A.areEqual(this.shots, ((ShotsRequestModel)object0).shots) ? A.areEqual(this.userShots, ((ShotsRequestModel)object0).userShots) : false;
    }

    public final List getShots() {
        return this.shots;
    }

    public final List getUserShots() {
        return this.userShots;
    }

    @Override
    public int hashCode() {
        return this.userShots.hashCode() + this.shots.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ShotsRequestModel(shots=" + this.shots + ", userShots=" + this.userShots + ")";
    }
}

