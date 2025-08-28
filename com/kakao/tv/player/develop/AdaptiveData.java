package com.kakao.tv.player.develop;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0003\u000B\f\rB\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/develop/AdaptiveData;", "", "builder", "Lcom/kakao/tv/player/develop/AdaptiveData$Builder;", "(Lcom/kakao/tv/player/develop/AdaptiveData$Builder;)V", "bitrate", "", "getBitrate", "()I", "sampleRate", "getSampleRate", "AdaptiveMessageType", "Builder", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class AdaptiveData {
    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/kakao/tv/player/develop/AdaptiveData$AdaptiveMessageType;", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public @interface AdaptiveMessageType {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\u0004J\u0006\u0010\r\u001A\u00020\u000EJ\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\u0004R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\b¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/develop/AdaptiveData$Builder;", "", "()V", "bitrate", "", "getBitrate", "()I", "setBitrate", "(I)V", "sampleRate", "getSampleRate", "setSampleRate", "value", "build", "Lcom/kakao/tv/player/develop/AdaptiveData;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private int bitrate;
        private int sampleRate;

        public Builder() {
            super();
            this.bitrate = -1;
            this.sampleRate = -1;
        }

        public final Builder bitrate(int v) {
            this.bitrate = v;
            return this;
        }

        public final AdaptiveData build() {
            return new AdaptiveData(this);
        }

        public final int getBitrate() {
            return this.bitrate;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public final Builder sampleRate(int v) {
            this.sampleRate = v;
            return this;
        }

        public final void setBitrate(int v) {
            this.bitrate = v;
        }

        public final void setSampleRate(int v) {
            this.sampleRate = v;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001A\u00020\u0007H\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/develop/AdaptiveData$Companion;", "", "()V", "MSG_ADAPTIVE_AUDIO", "", "MSG_ADAPTIVE_VIDEO", "builder", "Lcom/kakao/tv/player/develop/AdaptiveData$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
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

    public static final Companion Companion = null;
    public static final int MSG_ADAPTIVE_AUDIO = 1;
    public static final int MSG_ADAPTIVE_VIDEO;
    private final int bitrate;
    private final int sampleRate;

    static {
        AdaptiveData.Companion = new Companion(null);
    }

    public AdaptiveData(Builder adaptiveData$Builder0) {
        A.checkNotNullParameter(adaptiveData$Builder0, "builder");
        super();
        this.bitrate = adaptiveData$Builder0.getBitrate();
        this.sampleRate = adaptiveData$Builder0.getSampleRate();
    }

    public static final Builder builder() {
        return AdaptiveData.Companion.builder();
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }
}

