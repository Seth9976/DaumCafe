package net.daum.android.cafe.v5.domain.model.request;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\u00032\b\u0010\n\u001A\u0004\u0018\u00010\u000BHÖ\u0003J\t\u0010\f\u001A\u00020\rHÖ\u0001J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/WriteConditionRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "isPersonal", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteConditionRequestModel implements b {
    public static final int $stable;
    private final boolean isPersonal;

    public WriteConditionRequestModel(boolean z) {
        super();
        this.isPersonal = z;
    }

    public final boolean component1() {
        return this.isPersonal;
    }

    public final WriteConditionRequestModel copy(boolean z) {
        return new WriteConditionRequestModel(z);
    }

    public static WriteConditionRequestModel copy$default(WriteConditionRequestModel writeConditionRequestModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = writeConditionRequestModel0.isPersonal;
        }
        return writeConditionRequestModel0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof WriteConditionRequestModel ? this.isPersonal == ((WriteConditionRequestModel)object0).isPersonal : false;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isPersonal);
    }

    public final boolean isPersonal() {
        return this.isPersonal;
    }

    @Override
    public String toString() {
        return "WriteConditionRequestModel(isPersonal=" + this.isPersonal + ")";
    }
}

