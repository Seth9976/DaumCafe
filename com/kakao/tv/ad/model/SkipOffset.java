package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0006\u0018\u0000 \u000F2\u00020\u0001:\u0002\u000E\u000FB\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001A\u00020\nH\u0016R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/ad/model/SkipOffset;", "", "builder", "Lcom/kakao/tv/ad/model/SkipOffset$Builder;", "(Lcom/kakao/tv/ad/model/SkipOffset$Builder;)V", "format", "", "getFormat", "()I", "offset", "", "getOffset", "()Ljava/lang/String;", "toString", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class SkipOffset {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000F\u001A\u00020\u0010J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u0011\u001A\u00020\u0004J\u0010\u0010\t\u001A\u00020\u00002\b\u0010\u0011\u001A\u0004\u0018\u00010\nR\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000E¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/ad/model/SkipOffset$Builder;", "", "()V", "format", "", "getFormat", "()I", "setFormat", "(I)V", "offset", "", "getOffset", "()Ljava/lang/String;", "setOffset", "(Ljava/lang/String;)V", "build", "Lcom/kakao/tv/ad/model/SkipOffset;", "value", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private int format;
        private String offset;

        public Builder() {
            super();
        }

        public final SkipOffset build() {
            return new SkipOffset(this);
        }

        public final Builder format(int v) {
            this.format = v;
            return this;
        }

        public final int getFormat() {
            return this.format;
        }

        public final String getOffset() {
            return this.offset;
        }

        public final Builder offset(String s) {
            this.offset = s;
            return this;
        }

        public final void setFormat(int v) {
            this.format = v;
        }

        public final void setOffset(String s) {
            this.offset = s;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001A\u00020\u0007H\u0007R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/tv/ad/model/SkipOffset$Companion;", "", "()V", "FORMAT_PERCENTAGE", "", "FORMAT_TIME", "builder", "Lcom/kakao/tv/ad/model/SkipOffset$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    public static final int FORMAT_PERCENTAGE = 0;
    public static final int FORMAT_TIME = 1;
    private final int format;
    private final String offset;

    static {
        SkipOffset.Companion = new Companion(null);
    }

    public SkipOffset(Builder skipOffset$Builder0) {
        A.checkNotNullParameter(skipOffset$Builder0, "builder");
        super();
        this.format = skipOffset$Builder0.getFormat();
        this.offset = skipOffset$Builder0.getOffset();
    }

    public static final Builder builder() {
        return SkipOffset.Companion.builder();
    }

    public final int getFormat() {
        return this.format;
    }

    public final String getOffset() {
        return this.offset;
    }

    @Override
    public String toString() {
        return this.format == 0 ? "SkipOffset [offset =" + this.offset + "%" + ']' : "SkipOffset [offset =" + this.offset + "" + ']';
    }
}

