package com.kakao.tv.player.utils;

import com.kakao.tv.player.network.exception.KatzException;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0000\u001A\f\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"isNotTalkUser", "", "Lcom/kakao/tv/player/network/exception/KatzException;", "kakaotv-player-release"}, k = 2, mv = {1, 4, 1})
public final class ExceptionUtilsKt {
    public static final boolean isNotTalkUser(KatzException katzException0) {
        A.checkNotNullParameter(katzException0, "$this$isNotTalkUser");
        return A.areEqual(katzException0.getData().getCode(), "NotExistTalkUser");
    }
}

