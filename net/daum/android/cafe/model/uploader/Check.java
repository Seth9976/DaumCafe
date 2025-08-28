package net.daum.android.cafe.model.uploader;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/model/uploader/Check;", "", "result", "", "recheck", "Lnet/daum/android/cafe/model/uploader/Recheck;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/uploader/Recheck;)V", "getResult", "()Ljava/lang/String;", "getRecheck", "()Lnet/daum/android/cafe/model/uploader/Recheck;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Check {
    public static final int $stable;
    private final Recheck recheck;
    private final String result;

    public Check(String s, Recheck recheck0) {
        A.checkNotNullParameter(s, "result");
        A.checkNotNullParameter(recheck0, "recheck");
        super();
        this.result = s;
        this.recheck = recheck0;
    }

    public final String component1() {
        return this.result;
    }

    public final Recheck component2() {
        return this.recheck;
    }

    public final Check copy(String s, Recheck recheck0) {
        A.checkNotNullParameter(s, "result");
        A.checkNotNullParameter(recheck0, "recheck");
        return new Check(s, recheck0);
    }

    public static Check copy$default(Check check0, String s, Recheck recheck0, int v, Object object0) {
        if((v & 1) != 0) {
            s = check0.result;
        }
        if((v & 2) != 0) {
            recheck0 = check0.recheck;
        }
        return check0.copy(s, recheck0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Check)) {
            return false;
        }
        return A.areEqual(this.result, ((Check)object0).result) ? A.areEqual(this.recheck, ((Check)object0).recheck) : false;
    }

    public final Recheck getRecheck() {
        return this.recheck;
    }

    public final String getResult() {
        return this.result;
    }

    @Override
    public int hashCode() {
        return this.recheck.hashCode() + this.result.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Check(result=" + this.result + ", recheck=" + this.recheck + ")";
    }
}

