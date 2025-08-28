package com.kakao.tv.player.develop;

import android.os.SystemClock;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001A\u00020\u00068F¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bR\u0011\u0010\u000B\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\bR\u0013\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/player/develop/LoggerData;", "", "builder", "Lcom/kakao/tv/player/develop/LoggerData$Builder;", "(Lcom/kakao/tv/player/develop/LoggerData$Builder;)V", "id", "", "getId", "()Ljava/lang/String;", "msg", "getMsg", "tag", "getTag", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "timestamp", "", "getTimestamp", "()J", "type", "getType", "Builder", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LoggerData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001E\u001A\u00020\u001FJ\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010 \u001A\u0004\u0018\u00010\u0004J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010 \u001A\u00020\u0004J\u000E\u0010\f\u001A\u00020\u00002\u0006\u0010 \u001A\u00020\u0004J\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010 \u001A\u0004\u0018\u00010\u0010J\u000E\u0010\u001B\u001A\u00020\u00002\u0006\u0010 \u001A\u00020\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\bR\u001A\u0010\f\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u0006\"\u0004\b\u000E\u0010\bR\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0015\u001A\u00020\u0016X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u001A\u0010\u001B\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u0006\"\u0004\b\u001D\u0010\b¨\u0006!"}, d2 = {"Lcom/kakao/tv/player/develop/LoggerData$Builder;", "", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "msg", "getMsg", "setMsg", "tag", "getTag", "setTag", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "timestamp", "", "getTimestamp", "()J", "setTimestamp", "(J)V", "type", "getType", "setType", "build", "Lcom/kakao/tv/player/develop/LoggerData;", "value", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String id;
        private String msg;
        private String tag;
        private Throwable throwable;
        private long timestamp;
        private String type;

        public Builder() {
            super();
            this.type = "";
            this.msg = "";
            this.tag = "";
            this.timestamp = SystemClock.elapsedRealtime();
        }

        public final LoggerData build() {
            return new LoggerData(this);
        }

        public final String getId() {
            return this.id;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final String getTag() {
            return this.tag;
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getType() {
            return this.type;
        }

        public final Builder id(String s) {
            this.id = s;
            return this;
        }

        public final Builder msg(String s) {
            A.checkNotNullParameter(s, "value");
            this.msg = s;
            return this;
        }

        public final void setId(String s) {
            this.id = s;
        }

        public final void setMsg(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.msg = s;
        }

        public final void setTag(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.tag = s;
        }

        public final void setThrowable(Throwable throwable0) {
            this.throwable = throwable0;
        }

        public final void setTimestamp(long v) {
            this.timestamp = v;
        }

        public final void setType(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.type = s;
        }

        public final Builder tag(String s) {
            A.checkNotNullParameter(s, "value");
            this.tag = s;
            return this;
        }

        public final Builder throwable(Throwable throwable0) {
            this.throwable = throwable0;
            return this;
        }

        public final Builder type(String s) {
            A.checkNotNullParameter(s, "value");
            this.type = s;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001A\u00020\u0006H\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/develop/LoggerData$Companion;", "", "()V", "MSG_LOGGER", "", "builder", "Lcom/kakao/tv/player/develop/LoggerData$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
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
    public static final int MSG_LOGGER;
    private final String id;
    private final String msg;
    private final String tag;
    private final Throwable throwable;
    private final long timestamp;
    private final String type;

    static {
        LoggerData.Companion = new Companion(null);
    }

    public LoggerData(Builder loggerData$Builder0) {
        A.checkNotNullParameter(loggerData$Builder0, "builder");
        super();
        this.type = loggerData$Builder0.getType();
        this.msg = loggerData$Builder0.getMsg();
        this.tag = loggerData$Builder0.getTag();
        this.throwable = loggerData$Builder0.getThrowable();
        this.id = loggerData$Builder0.getId();
        this.timestamp = loggerData$Builder0.getTimestamp();
    }

    public static final Builder builder() {
        return LoggerData.Companion.builder();
    }

    public final String getId() {
        return this.id;
    }

    public final String getMsg() {
        String s = URLDecoder.decode(this.msg, "UTF-8");
        A.checkNotNullExpressionValue(s, "URLDecoder.decode(field, \"UTF-8\")");
        return s;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getType() {
        return this.type;
    }
}

