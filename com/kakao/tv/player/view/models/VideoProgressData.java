package com.kakao.tv.player.view.models;

import B.e;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/player/view/models/VideoProgressData;", "", "currentPosition", "", "bufferedPosition", "duration", "(JJJ)V", "getBufferedPosition", "()J", "getCurrentPosition", "getDuration", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoProgressData {
    private final long bufferedPosition;
    private final long currentPosition;
    private final long duration;

    public VideoProgressData(long v, long v1, long v2) {
        super();
        this.currentPosition = v;
        this.bufferedPosition = v1;
        this.duration = v2;
    }

    public final long component1() {
        return this.currentPosition;
    }

    public final long component2() {
        return this.bufferedPosition;
    }

    public final long component3() {
        return this.duration;
    }

    public final VideoProgressData copy(long v, long v1, long v2) {
        return new VideoProgressData(v, v1, v2);
    }

    public static VideoProgressData copy$default(VideoProgressData videoProgressData0, long v, long v1, long v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = videoProgressData0.currentPosition;
        }
        if((v3 & 2) != 0) {
            v1 = videoProgressData0.bufferedPosition;
        }
        if((v3 & 4) != 0) {
            v2 = videoProgressData0.duration;
        }
        return videoProgressData0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof VideoProgressData && this.currentPosition == ((VideoProgressData)object0).currentPosition && this.bufferedPosition == ((VideoProgressData)object0).bufferedPosition && this.duration == ((VideoProgressData)object0).duration;
    }

    public final long getBufferedPosition() {
        return this.bufferedPosition;
    }

    public final long getCurrentPosition() {
        return this.currentPosition;
    }

    public final long getDuration() {
        return this.duration;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.duration) + a.c(Long.hashCode(this.currentPosition) * 0x1F, 0x1F, this.bufferedPosition);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VideoProgressData(currentPosition=");
        stringBuilder0.append(this.currentPosition);
        stringBuilder0.append(", bufferedPosition=");
        stringBuilder0.append(this.bufferedPosition);
        stringBuilder0.append(", duration=");
        return e.n(this.duration, ")", stringBuilder0);
    }
}

