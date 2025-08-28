package com.kakao.tv.player.common.constants;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/common/constants/PlayerErrorCode;", "Lcom/kakao/tv/player/common/constants/KatzErrorCode;", "()V", "CanNotPlayLinear", "", "DeletedClip", "NoError", "ErrorCode", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerErrorCode extends KatzErrorCode {
    @Retention(RetentionPolicy.SOURCE)
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/kakao/tv/player/common/constants/PlayerErrorCode$ErrorCode;", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public @interface ErrorCode {
    }

    public static final String CanNotPlayLinear = "CanNotPlayLinear";
    public static final String DeletedClip = "DeletedClip";
    public static final PlayerErrorCode INSTANCE = null;
    public static final String NoError = "NoError";

    static {
        PlayerErrorCode.INSTANCE = new PlayerErrorCode();
    }

    private PlayerErrorCode() {
        super();
    }
}

