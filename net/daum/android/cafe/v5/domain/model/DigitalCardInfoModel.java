package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/DigitalCardInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "universityDigitalCards", "", "Lnet/daum/android/cafe/v5/domain/model/UniversityDigitalCardModel;", "<init>", "(Ljava/util/List;)V", "getUniversityDigitalCards", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DigitalCardInfoModel implements a {
    public static final int $stable = 8;
    private final List universityDigitalCards;

    public DigitalCardInfoModel(List list0) {
        A.checkNotNullParameter(list0, "universityDigitalCards");
        super();
        this.universityDigitalCards = list0;
    }

    public final List component1() {
        return this.universityDigitalCards;
    }

    public final DigitalCardInfoModel copy(List list0) {
        A.checkNotNullParameter(list0, "universityDigitalCards");
        return new DigitalCardInfoModel(list0);
    }

    public static DigitalCardInfoModel copy$default(DigitalCardInfoModel digitalCardInfoModel0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = digitalCardInfoModel0.universityDigitalCards;
        }
        return digitalCardInfoModel0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof DigitalCardInfoModel ? A.areEqual(this.universityDigitalCards, ((DigitalCardInfoModel)object0).universityDigitalCards) : false;
    }

    public final List getUniversityDigitalCards() {
        return this.universityDigitalCards;
    }

    @Override
    public int hashCode() {
        return this.universityDigitalCards.hashCode();
    }

    @Override
    public String toString() {
        return "DigitalCardInfoModel(universityDigitalCards=" + this.universityDigitalCards + ")";
    }
}

