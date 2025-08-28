package com.kakao.tv.player.models.enums;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/models/enums/VideoType;", "", "(Ljava/lang/String;I)V", "VOD", "LIVE", "INVALID", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoType extends Enum {
    private static final VideoType[] $VALUES;
    public static final enum VideoType INVALID;
    public static final enum VideoType LIVE;
    public static final enum VideoType VOD;

    static {
        VideoType.VOD = new VideoType("VOD", 0);
        VideoType.LIVE = new VideoType("LIVE", 1);
        VideoType.INVALID = new VideoType("INVALID", 2);
        VideoType.$VALUES = new VideoType[]{VideoType.VOD, VideoType.LIVE, VideoType.INVALID};
    }

    private VideoType(String s, int v) {
        super(s, v);
    }

    public static VideoType valueOf(String s) {
        return (VideoType)Enum.valueOf(VideoType.class, s);
    }

    public static VideoType[] values() {
        return (VideoType[])VideoType.$VALUES.clone();
    }
}

