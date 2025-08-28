package com.kakao.sdk.partner.model;

import com.kakao.sdk.common.model.ServerHosts.Companion;
import com.kakao.sdk.common.model.ServerHosts;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001A\u0012\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0004¨\u0006\u0005"}, d2 = {"withPhase", "Lcom/kakao/sdk/common/model/ServerHosts;", "Lcom/kakao/sdk/common/model/ServerHosts$Companion;", "phase", "Lcom/kakao/sdk/partner/model/KakaoPhase;", "partner-common_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class ServerHostsKt {
    public static final ServerHosts withPhase(Companion serverHosts$Companion0, KakaoPhase kakaoPhase0) {
        A.checkNotNullParameter(serverHosts$Companion0, "<this>");
        A.checkNotNullParameter(kakaoPhase0, "phase");
        return new PhasedServerHosts(kakaoPhase0);
    }
}

