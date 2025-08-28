package net.daum.android.cafe.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/model/Advertising;", "Ljava/io/Serializable;", "adfitAds", "Lnet/daum/android/cafe/model/AdfitAds;", "<init>", "(Lnet/daum/android/cafe/model/AdfitAds;)V", "getAdfitAds", "()Lnet/daum/android/cafe/model/AdfitAds;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Advertising implements Serializable {
    public static final int $stable;
    private final AdfitAds adfitAds;

    public Advertising(AdfitAds adfitAds0) {
        A.checkNotNullParameter(adfitAds0, "adfitAds");
        super();
        this.adfitAds = adfitAds0;
    }

    public final AdfitAds component1() {
        return this.adfitAds;
    }

    public final Advertising copy(AdfitAds adfitAds0) {
        A.checkNotNullParameter(adfitAds0, "adfitAds");
        return new Advertising(adfitAds0);
    }

    public static Advertising copy$default(Advertising advertising0, AdfitAds adfitAds0, int v, Object object0) {
        if((v & 1) != 0) {
            adfitAds0 = advertising0.adfitAds;
        }
        return advertising0.copy(adfitAds0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Advertising ? A.areEqual(this.adfitAds, ((Advertising)object0).adfitAds) : false;
    }

    public final AdfitAds getAdfitAds() {
        return this.adfitAds;
    }

    @Override
    public int hashCode() {
        return this.adfitAds.hashCode();
    }

    @Override
    public String toString() {
        return "Advertising(adfitAds=" + this.adfitAds + ")";
    }
}

