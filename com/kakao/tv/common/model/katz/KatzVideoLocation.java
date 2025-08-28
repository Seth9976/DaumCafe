package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import com.kakao.tv.common.model.VideoLocation;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzVideoLocation;", "", "videoLocation", "Lcom/kakao/tv/common/model/VideoLocation;", "(Lcom/kakao/tv/common/model/VideoLocation;)V", "getVideoLocation", "()Lcom/kakao/tv/common/model/VideoLocation;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzVideoLocation {
    private final VideoLocation videoLocation;

    public KatzVideoLocation(VideoLocation videoLocation0) {
        A.checkNotNullParameter(videoLocation0, "videoLocation");
        super();
        this.videoLocation = videoLocation0;
    }

    public final VideoLocation getVideoLocation() {
        return this.videoLocation;
    }
}

