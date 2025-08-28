package net.daum.android.cafe.model.bookmark;

import kotlin.Metadata;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/bookmark/DeletedRequestResult;", "Lnet/daum/android/cafe/model/RequestResult;", "<init>", "()V", "deleteCount", "", "getDeleteCount", "()I", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DeletedRequestResult extends RequestResult {
    public static final int $stable = 8;
    private final int deleteCount;

    public DeletedRequestResult() {
        super();
    }

    public final int getDeleteCount() {
        return this.deleteCount;
    }
}

