package com.kakao.tv.player.listener;

import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.models.enums.VideoType;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u000FJ/\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH&¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\r\u001A\u00020\n2\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u0010"}, d2 = {"Lcom/kakao/tv/player/listener/LogListener;", "", "Lcom/kakao/tv/player/listener/LogListener$ActionCode;", "actionCode", "Lcom/kakao/tv/player/models/enums/VideoType;", "type", "", "playTimeMs", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "Lkotlin/L;", "logVideoPlayTime", "(Lcom/kakao/tv/player/listener/LogListener$ActionCode;Lcom/kakao/tv/player/models/enums/VideoType;JLcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "logAction", "(Lcom/kakao/tv/player/listener/LogListener$ActionCode;)V", "ActionCode", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface LogListener {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/listener/LogListener$ActionCode;", "", "(Ljava/lang/String;I)V", "PLAY_TIME", "PLAY_START", "CLICK_RELATED_CLIP", "CLICK_REPLAY", "CLICK_TITLE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class ActionCode extends Enum {
        private static final ActionCode[] $VALUES;
        public static final enum ActionCode CLICK_RELATED_CLIP;
        public static final enum ActionCode CLICK_REPLAY;
        public static final enum ActionCode CLICK_TITLE;
        public static final enum ActionCode PLAY_START;
        public static final enum ActionCode PLAY_TIME;

        static {
            ActionCode.PLAY_TIME = new ActionCode("PLAY_TIME", 0);
            ActionCode.PLAY_START = new ActionCode("PLAY_START", 1);
            ActionCode.CLICK_RELATED_CLIP = new ActionCode("CLICK_RELATED_CLIP", 2);
            ActionCode.CLICK_REPLAY = new ActionCode("CLICK_REPLAY", 3);
            ActionCode.CLICK_TITLE = new ActionCode("CLICK_TITLE", 4);
            ActionCode.$VALUES = new ActionCode[]{ActionCode.PLAY_TIME, ActionCode.PLAY_START, ActionCode.CLICK_RELATED_CLIP, ActionCode.CLICK_REPLAY, ActionCode.CLICK_TITLE};
        }

        private ActionCode(String s, int v) {
            super(s, v);
        }

        public static ActionCode valueOf(String s) {
            return (ActionCode)Enum.valueOf(ActionCode.class, s);
        }

        public static ActionCode[] values() {
            return (ActionCode[])ActionCode.$VALUES.clone();
        }
    }

    void logAction(ActionCode arg1);

    void logVideoPlayTime(ActionCode arg1, VideoType arg2, long arg3, ScreenMode arg4);
}

