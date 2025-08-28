package com.kakao.tv.player.models;

import B.e;
import com.kakao.tv.player.listener.LogListener.ActionCode;
import com.kakao.tv.player.models.enums.VideoType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0002\u0010\bJ\u000B\u0010\u0015\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J)\u0010\u0018\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001A\u0010\u0006\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/kakao/tv/player/models/ServerLog;", "", "actionCode", "Lcom/kakao/tv/player/listener/LogListener$ActionCode;", "videoType", "Lcom/kakao/tv/player/models/enums/VideoType;", "playTimeMs", "", "(Lcom/kakao/tv/player/listener/LogListener$ActionCode;Lcom/kakao/tv/player/models/enums/VideoType;J)V", "getActionCode", "()Lcom/kakao/tv/player/listener/LogListener$ActionCode;", "setActionCode", "(Lcom/kakao/tv/player/listener/LogListener$ActionCode;)V", "getPlayTimeMs", "()J", "setPlayTimeMs", "(J)V", "getVideoType", "()Lcom/kakao/tv/player/models/enums/VideoType;", "setVideoType", "(Lcom/kakao/tv/player/models/enums/VideoType;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class ServerLog {
    private ActionCode actionCode;
    private long playTimeMs;
    private VideoType videoType;

    public ServerLog() {
        this(null, null, 0L, 7, null);
    }

    public ServerLog(ActionCode logListener$ActionCode0) {
        this(logListener$ActionCode0, null, 0L, 6, null);
    }

    public ServerLog(ActionCode logListener$ActionCode0, VideoType videoType0) {
        this(logListener$ActionCode0, videoType0, 0L, 4, null);
    }

    public ServerLog(ActionCode logListener$ActionCode0, VideoType videoType0, long v) {
        A.checkNotNullParameter(videoType0, "videoType");
        super();
        this.actionCode = logListener$ActionCode0;
        this.videoType = videoType0;
        this.playTimeMs = v;
    }

    public ServerLog(ActionCode logListener$ActionCode0, VideoType videoType0, long v, int v1, s s0) {
        if((v1 & 1) != 0) {
            logListener$ActionCode0 = null;
        }
        if((v1 & 2) != 0) {
            videoType0 = VideoType.INVALID;
        }
        if((v1 & 4) != 0) {
            v = 0L;
        }
        this(logListener$ActionCode0, videoType0, v);
    }

    public final ActionCode component1() {
        return this.actionCode;
    }

    public final VideoType component2() {
        return this.videoType;
    }

    public final long component3() {
        return this.playTimeMs;
    }

    public final ServerLog copy(ActionCode logListener$ActionCode0, VideoType videoType0, long v) {
        A.checkNotNullParameter(videoType0, "videoType");
        return new ServerLog(logListener$ActionCode0, videoType0, v);
    }

    public static ServerLog copy$default(ServerLog serverLog0, ActionCode logListener$ActionCode0, VideoType videoType0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            logListener$ActionCode0 = serverLog0.actionCode;
        }
        if((v1 & 2) != 0) {
            videoType0 = serverLog0.videoType;
        }
        if((v1 & 4) != 0) {
            v = serverLog0.playTimeMs;
        }
        return serverLog0.copy(logListener$ActionCode0, videoType0, v);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof ServerLog && A.areEqual(this.actionCode, ((ServerLog)object0).actionCode) && A.areEqual(this.videoType, ((ServerLog)object0).videoType) && this.playTimeMs == ((ServerLog)object0).playTimeMs;
    }

    public final ActionCode getActionCode() {
        return this.actionCode;
    }

    public final long getPlayTimeMs() {
        return this.playTimeMs;
    }

    public final VideoType getVideoType() {
        return this.videoType;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.actionCode == null ? 0 : this.actionCode.hashCode();
        VideoType videoType0 = this.videoType;
        if(videoType0 != null) {
            v = videoType0.hashCode();
        }
        return Long.hashCode(this.playTimeMs) + (v1 * 0x1F + v) * 0x1F;
    }

    public final void setActionCode(ActionCode logListener$ActionCode0) {
        this.actionCode = logListener$ActionCode0;
    }

    public final void setPlayTimeMs(long v) {
        this.playTimeMs = v;
    }

    public final void setVideoType(VideoType videoType0) {
        A.checkNotNullParameter(videoType0, "<set-?>");
        this.videoType = videoType0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ServerLog(actionCode=");
        stringBuilder0.append(this.actionCode);
        stringBuilder0.append(", videoType=");
        stringBuilder0.append(this.videoType);
        stringBuilder0.append(", playTimeMs=");
        return e.n(this.playTimeMs, ")", stringBuilder0);
    }
}

