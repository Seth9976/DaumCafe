package com.kakao.tv.ad.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \'2\u00020\u0001:\u0002&\'B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00060\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001C\u0010\u0011\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR \u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u000E\"\u0004\b\u0017\u0010\u0010R \u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00190\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\u000E\"\u0004\b\u001B\u0010\u0010R\u001C\u0010\u001C\u001A\u0004\u0018\u00010\u001DX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R \u0010\"\u001A\b\u0012\u0004\u0012\u00020#0\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b$\u0010\u000E\"\u0004\b%\u0010\u0010¨\u0006("}, d2 = {"Lcom/kakao/tv/ad/model/Linear;", "", "builder", "Lcom/kakao/tv/ad/model/Linear$Builder;", "(Lcom/kakao/tv/ad/model/Linear$Builder;)V", "clickThroughUrl", "", "getClickThroughUrl", "()Ljava/lang/String;", "setClickThroughUrl", "(Ljava/lang/String;)V", "clickTrackingUrls", "", "getClickTrackingUrls", "()Ljava/util/List;", "setClickTrackingUrls", "(Ljava/util/List;)V", "duration", "getDuration", "setDuration", "icons", "Lcom/kakao/tv/ad/model/Icon;", "getIcons", "setIcons", "mediaFiles", "Lcom/kakao/tv/ad/model/VastMediaFile;", "getMediaFiles", "setMediaFiles", "skipOffset", "Lcom/kakao/tv/ad/model/SkipOffset;", "getSkipOffset", "()Lcom/kakao/tv/ad/model/SkipOffset;", "setSkipOffset", "(Lcom/kakao/tv/ad/model/SkipOffset;)V", "trackings", "Lcom/kakao/tv/ad/model/Tracking;", "getTrackings", "setTrackings", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class Linear {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010$\u001A\u00020\u00002\f\u0010%\u001A\b\u0012\u0004\u0012\u00020!0&J\u0006\u0010\'\u001A\u00020(J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010%\u001A\u0004\u0018\u00010\u0004J\u0014\u0010\t\u001A\u00020\u00002\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00040\nJ\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010%\u001A\u0004\u0018\u00010\u0004J\u0014\u0010\u0012\u001A\u00020\u00002\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00130&J\u0014\u0010\u0016\u001A\u00020\u00002\f\u0010%\u001A\b\u0012\u0004\u0012\u00020\u00170&J\u0010\u0010\u001A\u001A\u00020\u00002\b\u0010%\u001A\u0004\u0018\u00010\u001BR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000ER \u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00170\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000ER\u001C\u0010\u001A\u001A\u0004\u0018\u00010\u001BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001FR \u0010 \u001A\b\u0012\u0004\u0012\u00020!0\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000E¨\u0006)"}, d2 = {"Lcom/kakao/tv/ad/model/Linear$Builder;", "", "()V", "clickThroughUrl", "", "getClickThroughUrl", "()Ljava/lang/String;", "setClickThroughUrl", "(Ljava/lang/String;)V", "clickTrackingUrls", "", "getClickTrackingUrls", "()Ljava/util/List;", "setClickTrackingUrls", "(Ljava/util/List;)V", "duration", "getDuration", "setDuration", "icons", "Lcom/kakao/tv/ad/model/Icon;", "getIcons", "setIcons", "mediaFiles", "Lcom/kakao/tv/ad/model/VastMediaFile;", "getMediaFiles", "setMediaFiles", "skipOffset", "Lcom/kakao/tv/ad/model/SkipOffset;", "getSkipOffset", "()Lcom/kakao/tv/ad/model/SkipOffset;", "setSkipOffset", "(Lcom/kakao/tv/ad/model/SkipOffset;)V", "trackings", "Lcom/kakao/tv/ad/model/Tracking;", "getTrackings", "setTrackings", "addTrackingList", "value", "", "build", "Lcom/kakao/tv/ad/model/Linear;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String clickThroughUrl;
        private List clickTrackingUrls;
        private String duration;
        private List icons;
        private List mediaFiles;
        private SkipOffset skipOffset;
        private List trackings;

        public Builder() {
            super();
            this.trackings = new ArrayList();
            this.clickTrackingUrls = new ArrayList();
            this.mediaFiles = new ArrayList();
            this.icons = new ArrayList();
        }

        public final Builder addTrackingList(List list0) {
            A.checkNotNullParameter(list0, "value");
            this.trackings.addAll(list0);
            return this;
        }

        public final Linear build() {
            return new Linear(this);
        }

        public final Builder clickThroughUrl(String s) {
            this.clickThroughUrl = s;
            return this;
        }

        public final Builder clickTrackingUrls(List list0) {
            A.checkNotNullParameter(list0, "value");
            this.clickTrackingUrls = list0;
            return this;
        }

        public final Builder duration(String s) {
            this.duration = s;
            return this;
        }

        public final String getClickThroughUrl() {
            return this.clickThroughUrl;
        }

        public final List getClickTrackingUrls() {
            return this.clickTrackingUrls;
        }

        public final String getDuration() {
            return this.duration;
        }

        public final List getIcons() {
            return this.icons;
        }

        public final List getMediaFiles() {
            return this.mediaFiles;
        }

        public final SkipOffset getSkipOffset() {
            return this.skipOffset;
        }

        public final List getTrackings() {
            return this.trackings;
        }

        public final Builder icons(List list0) {
            A.checkNotNullParameter(list0, "value");
            this.icons.addAll(list0);
            return this;
        }

        public final Builder mediaFiles(List list0) {
            A.checkNotNullParameter(list0, "value");
            this.mediaFiles.addAll(list0);
            return this;
        }

        public final void setClickThroughUrl(String s) {
            this.clickThroughUrl = s;
        }

        public final void setClickTrackingUrls(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.clickTrackingUrls = list0;
        }

        public final void setDuration(String s) {
            this.duration = s;
        }

        public final void setIcons(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.icons = list0;
        }

        public final void setMediaFiles(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.mediaFiles = list0;
        }

        public final void setSkipOffset(SkipOffset skipOffset0) {
            this.skipOffset = skipOffset0;
        }

        public final void setTrackings(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.trackings = list0;
        }

        public final Builder skipOffset(SkipOffset skipOffset0) {
            this.skipOffset = skipOffset0;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/Linear$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/Linear$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private String clickThroughUrl;
    private List clickTrackingUrls;
    private String duration;
    private List icons;
    private List mediaFiles;
    private SkipOffset skipOffset;
    private List trackings;

    static {
        Linear.Companion = new Companion(null);
    }

    public Linear(Builder linear$Builder0) {
        A.checkNotNullParameter(linear$Builder0, "builder");
        super();
        this.skipOffset = linear$Builder0.getSkipOffset();
        this.duration = linear$Builder0.getDuration();
        this.trackings = linear$Builder0.getTrackings();
        this.clickThroughUrl = linear$Builder0.getClickThroughUrl();
        this.clickTrackingUrls = linear$Builder0.getClickTrackingUrls();
        this.mediaFiles = linear$Builder0.getMediaFiles();
        this.icons = linear$Builder0.getIcons();
    }

    public static final Builder builder() {
        return Linear.Companion.builder();
    }

    public final String getClickThroughUrl() {
        return this.clickThroughUrl;
    }

    public final List getClickTrackingUrls() {
        return this.clickTrackingUrls;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final List getIcons() {
        return this.icons;
    }

    public final List getMediaFiles() {
        return this.mediaFiles;
    }

    public final SkipOffset getSkipOffset() {
        return this.skipOffset;
    }

    public final List getTrackings() {
        return this.trackings;
    }

    public final void setClickThroughUrl(String s) {
        this.clickThroughUrl = s;
    }

    public final void setClickTrackingUrls(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.clickTrackingUrls = list0;
    }

    public final void setDuration(String s) {
        this.duration = s;
    }

    public final void setIcons(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.icons = list0;
    }

    public final void setMediaFiles(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.mediaFiles = list0;
    }

    public final void setSkipOffset(SkipOffset skipOffset0) {
        this.skipOffset = skipOffset0;
    }

    public final void setTrackings(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.trackings = list0;
    }
}

