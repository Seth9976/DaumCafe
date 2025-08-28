package net.daum.android.cafe.v5.domain.usecase.compat;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/usecase/compat/CafeErrorCompatException;", "Ljava/io/IOException;", "throwable", "", "isSendRequired", "", "<init>", "(Ljava/lang/Throwable;Z)V", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "()Z", "setSendRequired", "(Z)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeErrorCompatException extends IOException {
    public static final int $stable = 8;
    private boolean isSendRequired;
    private Throwable throwable;

    public CafeErrorCompatException(Throwable throwable0, boolean z) {
        A.checkNotNullParameter(throwable0, "throwable");
        super();
        this.throwable = throwable0;
        this.isSendRequired = z;
    }

    public CafeErrorCompatException(Throwable throwable0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(throwable0, z);
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final boolean isSendRequired() {
        return this.isSendRequired;
    }

    public final void setSendRequired(boolean z) {
        this.isSendRequired = z;
    }

    public final void setThrowable(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<set-?>");
        this.throwable = throwable0;
    }
}

