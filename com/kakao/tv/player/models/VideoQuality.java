package com.kakao.tv.player.models;

import com.kakao.tv.common.model.VideoProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\nR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/models/VideoQuality;", "", "name", "", "isSelected", "", "isPlaying", "videoProfile", "Lcom/kakao/tv/common/model/VideoProfile;", "(Ljava/lang/String;ZZLcom/kakao/tv/common/model/VideoProfile;)V", "()Z", "getName", "()Ljava/lang/String;", "getVideoProfile", "()Lcom/kakao/tv/common/model/VideoProfile;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoQuality {
    private final boolean isPlaying;
    private final boolean isSelected;
    private final String name;
    private final VideoProfile videoProfile;

    public VideoQuality(String s, boolean z, boolean z1, VideoProfile videoProfile0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(videoProfile0, "videoProfile");
        super();
        this.name = s;
        this.isSelected = z;
        this.isPlaying = z1;
        this.videoProfile = videoProfile0;
    }

    public final String getName() {
        return this.name;
    }

    public final VideoProfile getVideoProfile() {
        return this.videoProfile;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }
}

