package com.kakao.tv.common.model;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/common/model/KakaoTVEnums;", "", "()V", "CompletionMode", "PlayerType", "ScreenMode", "VideoOrientationType", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVEnums {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/common/model/KakaoTVEnums$CompletionMode;", "", "(Ljava/lang/String;I)V", "NORMAL", "REPLAY_WITHOUT_LIST", "CLEAR", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class CompletionMode extends Enum {
        private static final CompletionMode[] $VALUES;
        public static final enum CompletionMode CLEAR;
        public static final enum CompletionMode NORMAL;
        public static final enum CompletionMode REPLAY_WITHOUT_LIST;

        static {
            CompletionMode.NORMAL = new CompletionMode("NORMAL", 0);
            CompletionMode.REPLAY_WITHOUT_LIST = new CompletionMode("REPLAY_WITHOUT_LIST", 1);
            CompletionMode.CLEAR = new CompletionMode("CLEAR", 2);
            CompletionMode.$VALUES = new CompletionMode[]{CompletionMode.NORMAL, CompletionMode.REPLAY_WITHOUT_LIST, CompletionMode.CLEAR};
        }

        private CompletionMode(String s, int v) {
            super(s, v);
        }

        public static CompletionMode valueOf(String s) {
            return (CompletionMode)Enum.valueOf(CompletionMode.class, s);
        }

        public static CompletionMode[] values() {
            return (CompletionMode[])CompletionMode.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/common/model/KakaoTVEnums$PlayerType;", "", "code", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "NORMAL", "FEED", "CHANNEL_TOP", "CUSTOM", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class PlayerType extends Enum {
        private static final PlayerType[] $VALUES;
        public static final enum PlayerType CHANNEL_TOP;
        public static final enum PlayerType CUSTOM;
        public static final enum PlayerType FEED;
        public static final enum PlayerType NORMAL;
        private final String code;

        static {
            PlayerType.NORMAL = new PlayerType("NORMAL", 0, "NORMAL");
            PlayerType.FEED = new PlayerType("FEED", 1, "FEED");
            PlayerType.CHANNEL_TOP = new PlayerType("CHANNEL_TOP", 2, "CHANNEL_TOP");
            PlayerType.CUSTOM = new PlayerType("CUSTOM", 3, "CUSTOM");
            PlayerType.$VALUES = new PlayerType[]{PlayerType.NORMAL, PlayerType.FEED, PlayerType.CHANNEL_TOP, PlayerType.CUSTOM};
        }

        private PlayerType(String s, int v, String s1) {
            super(s, v);
            this.code = s1;
        }

        public final String getCode() {
            return this.code;
        }

        public static PlayerType valueOf(String s) {
            return (PlayerType)Enum.valueOf(PlayerType.class, s);
        }

        public static PlayerType[] values() {
            return (PlayerType[])PlayerType.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "", "(Ljava/lang/String;I)V", "MINI", "NORMAL", "FULL", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class ScreenMode extends Enum {
        private static final ScreenMode[] $VALUES;
        public static final enum ScreenMode FULL;
        public static final enum ScreenMode MINI;
        public static final enum ScreenMode NORMAL;

        static {
            ScreenMode.MINI = new ScreenMode("MINI", 0);
            ScreenMode.NORMAL = new ScreenMode("NORMAL", 1);
            ScreenMode.FULL = new ScreenMode("FULL", 2);
            ScreenMode.$VALUES = new ScreenMode[]{ScreenMode.MINI, ScreenMode.NORMAL, ScreenMode.FULL};
        }

        private ScreenMode(String s, int v) {
            super(s, v);
        }

        public static ScreenMode valueOf(String s) {
            return (ScreenMode)Enum.valueOf(ScreenMode.class, s);
        }

        public static ScreenMode[] values() {
            return (ScreenMode[])ScreenMode.$VALUES.clone();
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/common/model/KakaoTVEnums$VideoOrientationType;", "", "(Ljava/lang/String;I)V", "PORTRAIT", "LANDSCAPE", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
    public static final class VideoOrientationType extends Enum {
        private static final VideoOrientationType[] $VALUES;
        public static final enum VideoOrientationType LANDSCAPE;
        public static final enum VideoOrientationType PORTRAIT;

        static {
            VideoOrientationType.PORTRAIT = new VideoOrientationType("PORTRAIT", 0);
            VideoOrientationType.LANDSCAPE = new VideoOrientationType("LANDSCAPE", 1);
            VideoOrientationType.$VALUES = new VideoOrientationType[]{VideoOrientationType.PORTRAIT, VideoOrientationType.LANDSCAPE};
        }

        private VideoOrientationType(String s, int v) {
            super(s, v);
        }

        public static VideoOrientationType valueOf(String s) {
            return (VideoOrientationType)Enum.valueOf(VideoOrientationType.class, s);
        }

        public static VideoOrientationType[] values() {
            return (VideoOrientationType[])VideoOrientationType.$VALUES.clone();
        }
    }

    public KakaoTVEnums() {
        super();
    }
}

