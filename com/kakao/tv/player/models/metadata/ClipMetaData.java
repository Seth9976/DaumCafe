package com.kakao.tv.player.models.metadata;

import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u001C\u0018\u0000 \'2\u00020\u0001:\u0002&\'B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001C\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001A\u0010\u0011\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001A\u0010\u0014\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001A\u0010\u0017\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001C\u0010\u001A\u001A\u0004\u0018\u00010\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u000E\"\u0004\b\u001C\u0010\u0010R\u001C\u0010\u001D\u001A\u0004\u0018\u00010\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\u000E\"\u0004\b\u001F\u0010\u0010R\u001A\u0010 \u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001C\u0010#\u001A\u0004\u0018\u00010\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b$\u0010\u000E\"\u0004\b%\u0010\u0010¨\u0006("}, d2 = {"Lcom/kakao/tv/player/models/metadata/ClipMetaData;", "", "builder", "Lcom/kakao/tv/player/models/metadata/ClipMetaData$Builder;", "(Lcom/kakao/tv/player/models/metadata/ClipMetaData$Builder;)V", "channelId", "", "getChannelId", "()J", "setChannelId", "(J)V", "channelName", "", "getChannelName", "()Ljava/lang/String;", "setChannelName", "(Ljava/lang/String;)V", "clipId", "getClipId", "setClipId", "clipLinkId", "getClipLinkId", "setClipLinkId", "commentCount", "getCommentCount", "setCommentCount", "coverImageUrl", "getCoverImageUrl", "setCoverImageUrl", "createTime", "getCreateTime", "setCreateTime", "playCount", "getPlayCount", "setPlayCount", "title", "getTitle", "setTitle", "Builder", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ClipMetaData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u001A\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001A\u00020%J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0004J\u0010\u0010\t\u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\nJ\u000E\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u000F\u001A\u00020\u0004J\u000E\u0010\u0012\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u0004J\u000E\u0010\u0015\u001A\u00020\u00002\u0006\u0010\u0015\u001A\u00020\u0004J\u0010\u0010\u0018\u001A\u00020\u00002\b\u0010\u0018\u001A\u0004\u0018\u00010\nJ\u0010\u0010\u001B\u001A\u00020\u00002\b\u0010\u001B\u001A\u0004\u0018\u00010\nJ\u000E\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u0004J\u0010\u0010!\u001A\u00020\u00002\b\u0010!\u001A\u0004\u0018\u00010\nR\u001A\u0010\u0003\u001A\u00020\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\nX\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001A\u0010\u000F\u001A\u00020\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001A\u0010\u0012\u001A\u00020\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001A\u0010\u0015\u001A\u00020\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001C\u0010\u0018\u001A\u0004\u0018\u00010\nX\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\f\"\u0004\b\u001A\u0010\u000ER\u001C\u0010\u001B\u001A\u0004\u0018\u00010\nX\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\f\"\u0004\b\u001D\u0010\u000ER\u001A\u0010\u001E\u001A\u00020\u0004X\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010\u0006\"\u0004\b \u0010\bR\u001C\u0010!\u001A\u0004\u0018\u00010\nX\u0080\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000E¨\u0006&"}, d2 = {"Lcom/kakao/tv/player/models/metadata/ClipMetaData$Builder;", "", "()V", "channelId", "", "getChannelId$kakaotv_player_release", "()J", "setChannelId$kakaotv_player_release", "(J)V", "channelName", "", "getChannelName$kakaotv_player_release", "()Ljava/lang/String;", "setChannelName$kakaotv_player_release", "(Ljava/lang/String;)V", "clipId", "getClipId$kakaotv_player_release", "setClipId$kakaotv_player_release", "clipLinkId", "getClipLinkId$kakaotv_player_release", "setClipLinkId$kakaotv_player_release", "commentCount", "getCommentCount$kakaotv_player_release", "setCommentCount$kakaotv_player_release", "coverImageUrl", "getCoverImageUrl$kakaotv_player_release", "setCoverImageUrl$kakaotv_player_release", "createTime", "getCreateTime$kakaotv_player_release", "setCreateTime$kakaotv_player_release", "playCount", "getPlayCount$kakaotv_player_release", "setPlayCount$kakaotv_player_release", "title", "getTitle$kakaotv_player_release", "setTitle$kakaotv_player_release", "build", "Lcom/kakao/tv/player/models/metadata/ClipMetaData;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private long channelId;
        private String channelName;
        private long clipId;
        private long clipLinkId;
        private long commentCount;
        private String coverImageUrl;
        private String createTime;
        private long playCount;
        private String title;

        public Builder() {
            super();
        }

        public final ClipMetaData build() {
            return new ClipMetaData(this, null);
        }

        public final Builder channelId(long v) {
            this.channelId = v;
            return this;
        }

        public final Builder channelName(String s) {
            this.channelName = s;
            return this;
        }

        public final Builder clipId(long v) {
            this.clipId = v;
            return this;
        }

        public final Builder clipLinkId(long v) {
            this.clipLinkId = v;
            return this;
        }

        public final Builder commentCount(long v) {
            this.commentCount = v;
            return this;
        }

        public final Builder coverImageUrl(String s) {
            this.coverImageUrl = s;
            return this;
        }

        public final Builder createTime(String s) {
            this.createTime = s;
            return this;
        }

        public final long getChannelId$kakaotv_player_release() {
            return this.channelId;
        }

        public final String getChannelName$kakaotv_player_release() {
            return this.channelName;
        }

        public final long getClipId$kakaotv_player_release() {
            return this.clipId;
        }

        public final long getClipLinkId$kakaotv_player_release() {
            return this.clipLinkId;
        }

        public final long getCommentCount$kakaotv_player_release() {
            return this.commentCount;
        }

        public final String getCoverImageUrl$kakaotv_player_release() {
            return this.coverImageUrl;
        }

        public final String getCreateTime$kakaotv_player_release() {
            return this.createTime;
        }

        public final long getPlayCount$kakaotv_player_release() {
            return this.playCount;
        }

        public final String getTitle$kakaotv_player_release() {
            return this.title;
        }

        public final Builder playCount(long v) {
            this.playCount = v;
            return this;
        }

        public final void setChannelId$kakaotv_player_release(long v) {
            this.channelId = v;
        }

        public final void setChannelName$kakaotv_player_release(String s) {
            this.channelName = s;
        }

        public final void setClipId$kakaotv_player_release(long v) {
            this.clipId = v;
        }

        public final void setClipLinkId$kakaotv_player_release(long v) {
            this.clipLinkId = v;
        }

        public final void setCommentCount$kakaotv_player_release(long v) {
            this.commentCount = v;
        }

        public final void setCoverImageUrl$kakaotv_player_release(String s) {
            this.coverImageUrl = s;
        }

        public final void setCreateTime$kakaotv_player_release(String s) {
            this.createTime = s;
        }

        public final void setPlayCount$kakaotv_player_release(long v) {
            this.playCount = v;
        }

        public final void setTitle$kakaotv_player_release(String s) {
            this.title = s;
        }

        public final Builder title(String s) {
            this.title = s;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/models/metadata/ClipMetaData$Companion;", "", "()V", "builder", "Lcom/kakao/tv/player/models/metadata/ClipMetaData$Builder;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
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
    private long channelId;
    private String channelName;
    private long clipId;
    private long clipLinkId;
    private long commentCount;
    private String coverImageUrl;
    private String createTime;
    private long playCount;
    private String title;

    static {
        ClipMetaData.Companion = new Companion(null);
    }

    private ClipMetaData(Builder clipMetaData$Builder0) {
        super();
        this.clipId = clipMetaData$Builder0.getClipId$kakaotv_player_release();
        this.clipLinkId = clipMetaData$Builder0.getClipLinkId$kakaotv_player_release();
        this.coverImageUrl = clipMetaData$Builder0.getCoverImageUrl$kakaotv_player_release();
        this.title = clipMetaData$Builder0.getTitle$kakaotv_player_release();
        this.playCount = clipMetaData$Builder0.getPlayCount$kakaotv_player_release();
        this.commentCount = clipMetaData$Builder0.getCommentCount$kakaotv_player_release();
        this.channelId = clipMetaData$Builder0.getChannelId$kakaotv_player_release();
        this.channelName = clipMetaData$Builder0.getChannelName$kakaotv_player_release();
        this.createTime = clipMetaData$Builder0.getCreateTime$kakaotv_player_release();
    }

    public ClipMetaData(Builder clipMetaData$Builder0, s s0) {
        this(clipMetaData$Builder0);
    }

    public static final Builder builder() {
        return ClipMetaData.Companion.builder();
    }

    public final long getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final long getClipId() {
        return this.clipId;
    }

    public final long getClipLinkId() {
        return this.clipLinkId;
    }

    public final long getCommentCount() {
        return this.commentCount;
    }

    public final String getCoverImageUrl() {
        return this.coverImageUrl;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setChannelId(long v) {
        this.channelId = v;
    }

    public final void setChannelName(String s) {
        this.channelName = s;
    }

    public final void setClipId(long v) {
        this.clipId = v;
    }

    public final void setClipLinkId(long v) {
        this.clipLinkId = v;
    }

    public final void setCommentCount(long v) {
        this.commentCount = v;
    }

    public final void setCoverImageUrl(String s) {
        this.coverImageUrl = s;
    }

    public final void setCreateTime(String s) {
        this.createTime = s;
    }

    public final void setPlayCount(long v) {
        this.playCount = v;
    }

    public final void setTitle(String s) {
        this.title = s;
    }
}

