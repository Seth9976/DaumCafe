package net.daum.android.cafe.activity.photo;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$FailPickPhotoException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", "<init>", "(I)V", "getCode", "()I", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PickPhotoProcessor.FailPickPhotoException extends Exception {
    public static final int $stable = 8;
    private final int code;

    public PickPhotoProcessor.FailPickPhotoException(int v) {
        this.code = v;
    }

    public final int getCode() {
        return this.code;
    }
}

