package com.kakao.tv.ad.model;

import androidx.compose.animation.j0;
import com.kakao.tv.ad.util.KotlinUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001A\u00020\nH\u0016R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\r\u001A\u00020\u000E8F¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0010R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/ad/model/Tracking;", "", "builder", "Lcom/kakao/tv/ad/model/Tracking$Builder;", "(Lcom/kakao/tv/ad/model/Tracking$Builder;)V", "event", "Lcom/kakao/tv/ad/model/TrackingEventType;", "getEvent", "()Lcom/kakao/tv/ad/model/TrackingEventType;", "offset", "", "getOffset", "()Ljava/lang/String;", "offsetTime", "", "getOffsetTime", "()I", "url", "getUrl", "toString", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class Tracking {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001A\u00020\u0013J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u0014\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\t\u001A\u00020\u00002\b\u0010\u0014\u001A\u0004\u0018\u00010\nJ\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010\u0014\u001A\u0004\u0018\u00010\nR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000E¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/ad/model/Tracking$Builder;", "", "()V", "event", "Lcom/kakao/tv/ad/model/TrackingEventType;", "getEvent", "()Lcom/kakao/tv/ad/model/TrackingEventType;", "setEvent", "(Lcom/kakao/tv/ad/model/TrackingEventType;)V", "offset", "", "getOffset", "()Ljava/lang/String;", "setOffset", "(Ljava/lang/String;)V", "url", "getUrl", "setUrl", "build", "Lcom/kakao/tv/ad/model/Tracking;", "value", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private TrackingEventType event;
        private String offset;
        private String url;

        public Builder() {
            super();
        }

        public final Tracking build() {
            return new Tracking(this);
        }

        public final Builder event(TrackingEventType trackingEventType0) {
            this.event = trackingEventType0;
            return this;
        }

        public final TrackingEventType getEvent() {
            return this.event;
        }

        public final String getOffset() {
            return this.offset;
        }

        public final String getUrl() {
            return this.url;
        }

        public final Builder offset(String s) {
            this.offset = s;
            return this;
        }

        public final void setEvent(TrackingEventType trackingEventType0) {
            this.event = trackingEventType0;
        }

        public final void setOffset(String s) {
            this.offset = s;
        }

        public final void setUrl(String s) {
            this.url = s;
        }

        public final Builder url(String s) {
            this.url = s;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/Tracking$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/Tracking$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private final TrackingEventType event;
    private final String offset;
    private final String url;

    static {
        Tracking.Companion = new Companion(null);
    }

    public Tracking(Builder tracking$Builder0) {
        A.checkNotNullParameter(tracking$Builder0, "builder");
        super();
        this.url = tracking$Builder0.getUrl();
        this.event = tracking$Builder0.getEvent();
        this.offset = tracking$Builder0.getOffset();
    }

    public static final Builder builder() {
        return Tracking.Companion.builder();
    }

    public final TrackingEventType getEvent() {
        return this.event;
    }

    public final String getOffset() {
        return this.offset;
    }

    public final int getOffsetTime() {
        return KotlinUtilsKt.toSeconds(this.offset);
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Tracking [event=");
        stringBuilder0.append(this.event);
        stringBuilder0.append(", value=");
        stringBuilder0.append(this.url);
        stringBuilder0.append(", offset=");
        return j0.q(stringBuilder0, this.offset, ']');
    }
}

