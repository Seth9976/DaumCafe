package net.daum.android.cafe.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/model/AndroidApp;", "Ljava/io/Serializable;", "unitId", "", "<init>", "(Ljava/lang/String;)V", "getUnitId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AndroidApp implements Serializable {
    public static final int $stable;
    private final String unitId;

    public AndroidApp(String s) {
        A.checkNotNullParameter(s, "unitId");
        super();
        this.unitId = s;
    }

    public final String component1() {
        return this.unitId;
    }

    public final AndroidApp copy(String s) {
        A.checkNotNullParameter(s, "unitId");
        return new AndroidApp(s);
    }

    public static AndroidApp copy$default(AndroidApp androidApp0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = androidApp0.unitId;
        }
        return androidApp0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof AndroidApp ? A.areEqual(this.unitId, ((AndroidApp)object0).unitId) : false;
    }

    public final String getUnitId() {
        return this.unitId;
    }

    @Override
    public int hashCode() {
        return this.unitId.hashCode();
    }

    @Override
    public String toString() {
        return "AndroidApp(unitId=" + this.unitId + ")";
    }
}

