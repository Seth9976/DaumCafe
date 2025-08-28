package net.daum.android.cafe.v5.data.repository;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/repository/RescoreFailedException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RescoreFailedException extends RuntimeException {
    public static final int $stable = 8;

    public RescoreFailedException(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "cause");
        super(throwable0);
    }
}

