package net.daum.android.cafe.exception;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/exception/AdLoadError;", "Ljava/lang/RuntimeException;", "errorCode", "", "<init>", "(I)V", "getErrorCode", "()I", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AdLoadError extends RuntimeException {
    public static final int $stable = 8;
    private final int errorCode;

    public AdLoadError(int v) {
        this.errorCode = v;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}

