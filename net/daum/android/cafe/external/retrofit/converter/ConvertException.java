package net.daum.android.cafe.external.retrofit.converter;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001A\u00020\u0006R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/external/retrofit/converter/ConvertException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "cause", "", "recordedResponseBody", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "getRecordedResponseBody", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ConvertException extends RuntimeException {
    public static final int $stable = 8;
    private final String recordedResponseBody;

    public ConvertException(Throwable throwable0, String s) {
        A.checkNotNullParameter(s, "recordedResponseBody");
        super(throwable0);
        this.recordedResponseBody = s;
    }

    public final String getRecordedResponseBody() {
        return this.recordedResponseBody;
    }
}

