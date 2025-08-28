package net.daum.android.cafe.model.uploader;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/uploader/ReservedVideoRequest;", "", "vid", "", "<init>", "(Ljava/lang/String;)V", "reservedVideo", "Lnet/daum/android/cafe/model/uploader/ReservedVideo;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ReservedVideoRequest {
    public static final int $stable;
    private final ReservedVideo reservedVideo;

    public ReservedVideoRequest(String s) {
        A.checkNotNullParameter(s, "vid");
        super();
        this.reservedVideo = new ReservedVideo(s);
    }
}

