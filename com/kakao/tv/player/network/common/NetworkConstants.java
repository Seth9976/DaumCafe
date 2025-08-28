package com.kakao.tv.player.network.common;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/tv/player/network/common/NetworkConstants;", "", "()V", "BODY_CONTENT_TYPE", "", "CONNECTION_TIME_OUT_MS", "", "DEFAULT_CHAR_SET", "READ_TIME_OUT_MS", "RESPONSE_READ_BUFFER_SIZE", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class NetworkConstants {
    public static final String BODY_CONTENT_TYPE = "application/json;charset=utf-8";
    public static final int CONNECTION_TIME_OUT_MS = 5000;
    public static final String DEFAULT_CHAR_SET = "UTF-8";
    public static final NetworkConstants INSTANCE = null;
    public static final int READ_TIME_OUT_MS = 5000;
    public static final int RESPONSE_READ_BUFFER_SIZE = 0x400;

    static {
        NetworkConstants.INSTANCE = new NetworkConstants();
    }

    private NetworkConstants() {
        super();
    }
}

