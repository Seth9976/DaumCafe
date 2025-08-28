package com.kakao.tv.player.models.metadata;

import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0016\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001A\u0010\u000B\u001A\u00020\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001C\u0010\u0011\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001C\u0010\u0014\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001C\u0010\u0017\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001C\u0010\u001A\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\b\"\u0004\b\u001C\u0010\nR\u001C\u0010\u001D\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\b\"\u0004\b\u001F\u0010\n¨\u0006\""}, d2 = {"Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "", "builder", "Lcom/kakao/tv/player/models/metadata/LiveMetaData$Builder;", "(Lcom/kakao/tv/player/models/metadata/LiveMetaData$Builder;)V", "ccuCount", "", "getCcuCount", "()Ljava/lang/String;", "setCcuCount", "(Ljava/lang/String;)V", "channelId", "", "getChannelId", "()J", "setChannelId", "(J)V", "channelImage", "getChannelImage", "setChannelImage", "channelName", "getChannelName", "setChannelName", "coverImageUrl", "getCoverImageUrl", "setCoverImageUrl", "liveLinkId", "getLiveLinkId", "setLiveLinkId", "title", "getTitle", "setTitle", "Builder", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LiveMetaData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001E\u001A\u00020\u001FJ\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\t\u001A\u00020\nJ\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010\u000F\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\u0012\u001A\u00020\u00002\b\u0010\u0012\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\u0015\u001A\u00020\u00002\b\u0010\u0015\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\u0018\u001A\u00020\u00002\b\u0010\u0018\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\u001B\u001A\u00020\u00002\b\u0010\u001B\u001A\u0004\u0018\u00010\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\nX\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001C\u0010\u0012\u001A\u0004\u0018\u00010\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001C\u0010\u0015\u001A\u0004\u0018\u00010\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001C\u0010\u0018\u001A\u0004\u0018\u00010\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u0006\"\u0004\b\u001A\u0010\bR\u001C\u0010\u001B\u001A\u0004\u0018\u00010\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u0006\"\u0004\b\u001D\u0010\b¨\u0006 "}, d2 = {"Lcom/kakao/tv/player/models/metadata/LiveMetaData$Builder;", "", "()V", "ccuCount", "", "getCcuCount$kakaotv_player_release", "()Ljava/lang/String;", "setCcuCount$kakaotv_player_release", "(Ljava/lang/String;)V", "channelId", "", "getChannelId$kakaotv_player_release", "()J", "setChannelId$kakaotv_player_release", "(J)V", "channelImage", "getChannelImage$kakaotv_player_release", "setChannelImage$kakaotv_player_release", "channelName", "getChannelName$kakaotv_player_release", "setChannelName$kakaotv_player_release", "coverImageUrl", "getCoverImageUrl$kakaotv_player_release", "setCoverImageUrl$kakaotv_player_release", "liveLinkId", "getLiveLinkId$kakaotv_player_release", "setLiveLinkId$kakaotv_player_release", "title", "getTitle$kakaotv_player_release", "setTitle$kakaotv_player_release", "build", "Lcom/kakao/tv/player/models/metadata/LiveMetaData;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String ccuCount;
        private long channelId;
        private String channelImage;
        private String channelName;
        private String coverImageUrl;
        private String liveLinkId;
        private String title;

        public Builder() {
            super();
        }

        public final LiveMetaData build() {
            return new LiveMetaData(this, null);
        }

        public final Builder ccuCount(String s) {
            this.ccuCount = s;
            return this;
        }

        public final Builder channelId(long v) {
            this.channelId = v;
            return this;
        }

        public final Builder channelImage(String s) {
            this.channelImage = s;
            return this;
        }

        public final Builder channelName(String s) {
            this.channelName = s;
            return this;
        }

        public final Builder coverImageUrl(String s) {
            this.coverImageUrl = s;
            return this;
        }

        public final String getCcuCount$kakaotv_player_release() {
            return this.ccuCount;
        }

        public final long getChannelId$kakaotv_player_release() {
            return this.channelId;
        }

        public final String getChannelImage$kakaotv_player_release() {
            return this.channelImage;
        }

        public final String getChannelName$kakaotv_player_release() {
            return this.channelName;
        }

        public final String getCoverImageUrl$kakaotv_player_release() {
            return this.coverImageUrl;
        }

        public final String getLiveLinkId$kakaotv_player_release() {
            return this.liveLinkId;
        }

        public final String getTitle$kakaotv_player_release() {
            return this.title;
        }

        public final Builder liveLinkId(String s) {
            this.liveLinkId = s;
            return this;
        }

        public final void setCcuCount$kakaotv_player_release(String s) {
            this.ccuCount = s;
        }

        public final void setChannelId$kakaotv_player_release(long v) {
            this.channelId = v;
        }

        public final void setChannelImage$kakaotv_player_release(String s) {
            this.channelImage = s;
        }

        public final void setChannelName$kakaotv_player_release(String s) {
            this.channelName = s;
        }

        public final void setCoverImageUrl$kakaotv_player_release(String s) {
            this.coverImageUrl = s;
        }

        public final void setLiveLinkId$kakaotv_player_release(String s) {
            this.liveLinkId = s;
        }

        public final void setTitle$kakaotv_player_release(String s) {
            this.title = s;
        }

        public final Builder title(String s) {
            this.title = s;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/models/metadata/LiveMetaData$Companion;", "", "()V", "builder", "Lcom/kakao/tv/player/models/metadata/LiveMetaData$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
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
    private String ccuCount;
    private long channelId;
    private String channelImage;
    private String channelName;
    private String coverImageUrl;
    private String liveLinkId;
    private String title;

    static {
        LiveMetaData.Companion = new Companion(null);
    }

    private LiveMetaData(Builder liveMetaData$Builder0) {
        super();
        this.liveLinkId = liveMetaData$Builder0.getLiveLinkId$kakaotv_player_release();
        this.coverImageUrl = liveMetaData$Builder0.getCoverImageUrl$kakaotv_player_release();
        this.title = liveMetaData$Builder0.getTitle$kakaotv_player_release();
        this.channelId = liveMetaData$Builder0.getChannelId$kakaotv_player_release();
        this.channelImage = liveMetaData$Builder0.getChannelImage$kakaotv_player_release();
        this.channelName = liveMetaData$Builder0.getChannelName$kakaotv_player_release();
        this.ccuCount = liveMetaData$Builder0.getCcuCount$kakaotv_player_release();
    }

    public LiveMetaData(Builder liveMetaData$Builder0, s s0) {
        this(liveMetaData$Builder0);
    }

    public static final Builder builder() {
        return LiveMetaData.Companion.builder();
    }

    public final String getCcuCount() {
        return this.ccuCount;
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final String getChannelImage() {
        return this.channelImage;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getCoverImageUrl() {
        return this.coverImageUrl;
    }

    public final String getLiveLinkId() {
        return this.liveLinkId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCcuCount(String s) {
        this.ccuCount = s;
    }

    public final void setChannelId(long v) {
        this.channelId = v;
    }

    public final void setChannelImage(String s) {
        this.channelImage = s;
    }

    public final void setChannelName(String s) {
        this.channelName = s;
    }

    public final void setCoverImageUrl(String s) {
        this.coverImageUrl = s;
    }

    public final void setLiveLinkId(String s) {
        this.liveLinkId = s;
    }

    public final void setTitle(String s) {
        this.title = s;
    }
}

