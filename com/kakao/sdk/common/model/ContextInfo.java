package com.kakao.sdk.common.model;

import com.google.gson.k;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001A\u00020\u00028&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001A\u00020\u00028&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0004R\u0014\u0010\u000B\u001A\u00020\b8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\t\u0010\nR\u0014\u0010\r\u001A\u00020\u00028&X¦\u0004¢\u0006\u0006\u001A\u0004\b\f\u0010\u0004R\u0014\u0010\u0011\u001A\u00020\u000E8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/sdk/common/model/ContextInfo;", "", "", "getKaHeader", "()Ljava/lang/String;", "kaHeader", "getSigningKeyHash", "signingKeyHash", "Lcom/google/gson/k;", "getExtras", "()Lcom/google/gson/k;", "extras", "getAppVer", "appVer", "", "getSalt", "()[B", "salt", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public interface ContextInfo {
    String getAppVer();

    k getExtras();

    String getKaHeader();

    byte[] getSalt();

    String getSigningKeyHash();
}

