package com.kakao.tv.player.models;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\t\u0018\u0000 \u000E2\u00020\u0001:\u0002\r\u000EB\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bR\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\b¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/models/ErrorModel;", "", "builder", "Lcom/kakao/tv/player/models/ErrorModel$Builder;", "(Lcom/kakao/tv/player/models/ErrorModel$Builder;)V", "errorCode", "", "getErrorCode", "()Ljava/lang/String;", "httpStatus", "getHttpStatus", "message", "getMessage", "Builder", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ErrorModel {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000F\u001A\u00020\u0010J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\t\u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\f\u001A\u00020\u00002\b\u0010\f\u001A\u0004\u0018\u00010\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0006\"\u0004\b\u000B\u0010\bR\u001C\u0010\f\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u0006\"\u0004\b\u000E\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/player/models/ErrorModel$Builder;", "", "()V", "errorCode", "", "getErrorCode", "()Ljava/lang/String;", "setErrorCode", "(Ljava/lang/String;)V", "httpStatus", "getHttpStatus", "setHttpStatus", "message", "getMessage", "setMessage", "build", "Lcom/kakao/tv/player/models/ErrorModel;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String errorCode;
        private String httpStatus;
        private String message;

        public Builder() {
            super();
        }

        public final ErrorModel build() {
            return new ErrorModel(this);
        }

        public final Builder errorCode(String s) {
            this.errorCode = s;
            return this;
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getHttpStatus() {
            return this.httpStatus;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Builder httpStatus(String s) {
            this.httpStatus = s;
            return this;
        }

        public final Builder message(String s) {
            this.message = s;
            return this;
        }

        public final void setErrorCode(String s) {
            this.errorCode = s;
        }

        public final void setHttpStatus(String s) {
            this.httpStatus = s;
        }

        public final void setMessage(String s) {
            this.message = s;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/models/ErrorModel$Companion;", "", "()V", "builder", "Lcom/kakao/tv/player/models/ErrorModel$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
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
    private final String errorCode;
    private final String httpStatus;
    private final String message;

    static {
        ErrorModel.Companion = new Companion(null);
    }

    public ErrorModel(Builder errorModel$Builder0) {
        A.checkNotNullParameter(errorModel$Builder0, "builder");
        super();
        this.httpStatus = errorModel$Builder0.getHttpStatus();
        this.message = errorModel$Builder0.getMessage();
        this.errorCode = errorModel$Builder0.getErrorCode();
    }

    public static final Builder builder() {
        return ErrorModel.Companion.builder();
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getHttpStatus() {
        return this.httpStatus;
    }

    public final String getMessage() {
        return this.message;
    }
}

