package net.daum.android.cafe.v5.domain.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;
import net.daum.android.cafe.v5.presentation.model.OtableBlackType;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/OtableBlackRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "type", "Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;)V", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableBlackRequestModel implements b {
    public static final int $stable;
    private final OtableBlackType type;

    public OtableBlackRequestModel(OtableBlackType otableBlackType0) {
        A.checkNotNullParameter(otableBlackType0, "type");
        super();
        this.type = otableBlackType0;
    }

    public final OtableBlackType component1() {
        return this.type;
    }

    public final OtableBlackRequestModel copy(OtableBlackType otableBlackType0) {
        A.checkNotNullParameter(otableBlackType0, "type");
        return new OtableBlackRequestModel(otableBlackType0);
    }

    public static OtableBlackRequestModel copy$default(OtableBlackRequestModel otableBlackRequestModel0, OtableBlackType otableBlackType0, int v, Object object0) {
        if((v & 1) != 0) {
            otableBlackType0 = otableBlackRequestModel0.type;
        }
        return otableBlackRequestModel0.copy(otableBlackType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OtableBlackRequestModel ? this.type == ((OtableBlackRequestModel)object0).type : false;
    }

    public final OtableBlackType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode();
    }

    @Override
    public String toString() {
        return "OtableBlackRequestModel(type=" + this.type + ")";
    }
}

