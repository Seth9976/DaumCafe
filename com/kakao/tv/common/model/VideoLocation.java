package com.kakao.tv.common.model;

import androidx.annotation.Keep;
import com.kakao.tv.common.model.katz.VideoMeta;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\'\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0016\u0010\r\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0003H\u0002J\u0012\u0010\u0010\u001A\u00020\u00112\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0003R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000B¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/common/model/VideoLocation;", "Ljava/io/Serializable;", "url", "", "profile", "Lcom/kakao/tv/common/model/VideoProfile;", "token", "(Ljava/lang/String;Lcom/kakao/tv/common/model/VideoProfile;Ljava/lang/String;)V", "getProfile", "()Lcom/kakao/tv/common/model/VideoProfile;", "getToken", "()Ljava/lang/String;", "getUrl", "getDrmInfo", "Lcom/kakao/tv/common/model/DrmInfo;", "licenseUrl", "toVideoMeta", "Lcom/kakao/tv/common/model/katz/VideoMeta;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public class VideoLocation implements Serializable {
    private final VideoProfile profile;
    private final String token;
    private final String url;

    public VideoLocation(String s, VideoProfile videoProfile0, String s1) {
        super();
        this.url = s;
        this.profile = videoProfile0;
        this.token = s1;
    }

    public VideoLocation(String s, VideoProfile videoProfile0, String s1, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            videoProfile0 = null;
        }
        this(s, videoProfile0, s1);
    }

    private final DrmInfo getDrmInfo(String s) {
        return this.token == null ? null : new DrmInfo(this.token, s, null, 4, null);
    }

    public static DrmInfo getDrmInfo$default(VideoLocation videoLocation0, String s, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDrmInfo");
        }
        if((v & 1) != 0) {
            s = null;
        }
        return videoLocation0.getDrmInfo(s);
    }

    public final VideoProfile getProfile() {
        return this.profile;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUrl() {
        return this.url;
    }

    public final VideoMeta toVideoMeta(String s) {
        DrmInfo drmInfo0 = this.getDrmInfo(s);
        return new VideoMeta(this.url, drmInfo0);
    }

    public static VideoMeta toVideoMeta$default(VideoLocation videoLocation0, String s, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toVideoMeta");
        }
        if((v & 1) != 0) {
            s = null;
        }
        return videoLocation0.toVideoMeta(s);
    }
}

