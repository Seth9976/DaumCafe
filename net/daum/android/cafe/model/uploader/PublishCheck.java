package net.daum.android.cafe.model.uploader;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/model/uploader/PublishCheck;", "Lnet/daum/android/cafe/model/RequestResult;", "check", "Lnet/daum/android/cafe/model/uploader/Check;", "<init>", "(Lnet/daum/android/cafe/model/uploader/Check;)V", "getCheck", "()Lnet/daum/android/cafe/model/uploader/Check;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PublishCheck extends RequestResult {
    public static final int $stable = 8;
    private final Check check;

    public PublishCheck(Check check0) {
        A.checkNotNullParameter(check0, "check");
        super();
        this.check = check0;
    }

    public final Check component1() {
        return this.check;
    }

    public final PublishCheck copy(Check check0) {
        A.checkNotNullParameter(check0, "check");
        return new PublishCheck(check0);
    }

    public static PublishCheck copy$default(PublishCheck publishCheck0, Check check0, int v, Object object0) {
        if((v & 1) != 0) {
            check0 = publishCheck0.check;
        }
        return publishCheck0.copy(check0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof PublishCheck ? A.areEqual(this.check, ((PublishCheck)object0).check) : false;
    }

    public final Check getCheck() {
        return this.check;
    }

    @Override
    public int hashCode() {
        return this.check.hashCode();
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "PublishCheck(check=" + this.check + ")";
    }
}

