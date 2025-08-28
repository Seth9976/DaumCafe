package com.kakao.tv.ad.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u0012\u0013B\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001A\u00020\fH\u0016R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bR\u0013\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u000F\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/kakao/tv/ad/model/VastMediaFile;", "", "builder", "Lcom/kakao/tv/ad/model/VastMediaFile$Builder;", "(Lcom/kakao/tv/ad/model/VastMediaFile$Builder;)V", "bitrate", "", "getBitrate", "()I", "height", "getHeight", "url", "", "getUrl", "()Ljava/lang/String;", "width", "getWidth", "toString", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VastMediaFile {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u0015\u001A\u00020\u0004J\u0006\u0010\u0016\u001A\u00020\u0017J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\u0015\u001A\u00020\u0004J\u0010\u0010\f\u001A\u00020\u00002\b\u0010\u0015\u001A\u0004\u0018\u00010\rJ\u000E\u0010\u0012\u001A\u00020\u00002\u0006\u0010\u0015\u001A\u00020\u0004R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\bR\u001C\u0010\f\u001A\u0004\u0018\u00010\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u001A\u0010\u0012\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/ad/model/VastMediaFile$Builder;", "", "()V", "bitrate", "", "getBitrate", "()I", "setBitrate", "(I)V", "height", "getHeight", "setHeight", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "width", "getWidth", "setWidth", "value", "build", "Lcom/kakao/tv/ad/model/VastMediaFile;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private int bitrate;
        private int height;
        private String url;
        private int width;

        public Builder() {
            super();
        }

        public final Builder bitrate(int v) {
            this.bitrate = v;
            return this;
        }

        public final VastMediaFile build() {
            return new VastMediaFile(this);
        }

        public final int getBitrate() {
            return this.bitrate;
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getWidth() {
            return this.width;
        }

        public final Builder height(int v) {
            this.height = v;
            return this;
        }

        public final void setBitrate(int v) {
            this.bitrate = v;
        }

        public final void setHeight(int v) {
            this.height = v;
        }

        public final void setUrl(String s) {
            this.url = s;
        }

        public final void setWidth(int v) {
            this.width = v;
        }

        public final Builder url(String s) {
            this.url = s;
            return this;
        }

        public final Builder width(int v) {
            this.width = v;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/VastMediaFile$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/VastMediaFile$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    public static final Companion Companion;
    private final int bitrate;
    private final int height;
    private final String url;
    private final int width;

    static {
        VastMediaFile.Companion = new Companion(null);
    }

    public VastMediaFile(Builder vastMediaFile$Builder0) {
        A.checkNotNullParameter(vastMediaFile$Builder0, "builder");
        super();
        this.bitrate = vastMediaFile$Builder0.getBitrate();
        this.width = vastMediaFile$Builder0.getWidth();
        this.height = vastMediaFile$Builder0.getHeight();
        this.url = vastMediaFile$Builder0.getUrl();
    }

    public static final Builder builder() {
        return VastMediaFile.Companion.builder();
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VastMediaFile [britrate=");
        stringBuilder0.append(this.bitrate);
        stringBuilder0.append(", width=");
        stringBuilder0.append(this.width);
        stringBuilder0.append(", height=");
        stringBuilder0.append(this.height);
        stringBuilder0.append(",url=");
        return j0.q(stringBuilder0, this.url, ']');
    }
}

