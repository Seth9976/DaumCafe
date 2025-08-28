package com.kakao.tv.common.model.katz;

import com.kakao.tv.common.model.DrmInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/common/model/katz/VideoMeta;", "", "url", "", "drmInfo", "Lcom/kakao/tv/common/model/DrmInfo;", "(Ljava/lang/String;Lcom/kakao/tv/common/model/DrmInfo;)V", "getDrmInfo", "()Lcom/kakao/tv/common/model/DrmInfo;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class VideoMeta {
    private final DrmInfo drmInfo;
    private final String url;

    public VideoMeta(String s, DrmInfo drmInfo0) {
        super();
        this.url = s;
        this.drmInfo = drmInfo0;
    }

    public final String component1() {
        return this.url;
    }

    public final DrmInfo component2() {
        return this.drmInfo;
    }

    public final VideoMeta copy(String s, DrmInfo drmInfo0) {
        return new VideoMeta(s, drmInfo0);
    }

    public static VideoMeta copy$default(VideoMeta videoMeta0, String s, DrmInfo drmInfo0, int v, Object object0) {
        if((v & 1) != 0) {
            s = videoMeta0.url;
        }
        if((v & 2) != 0) {
            drmInfo0 = videoMeta0.drmInfo;
        }
        return videoMeta0.copy(s, drmInfo0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof VideoMeta && A.areEqual(this.url, ((VideoMeta)object0).url) && A.areEqual(this.drmInfo, ((VideoMeta)object0).drmInfo);
    }

    public final DrmInfo getDrmInfo() {
        return this.drmInfo;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.url == null ? 0 : this.url.hashCode();
        DrmInfo drmInfo0 = this.drmInfo;
        if(drmInfo0 != null) {
            v = drmInfo0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return "VideoMeta(url=" + this.url + ", drmInfo=" + this.drmInfo + ")";
    }
}

