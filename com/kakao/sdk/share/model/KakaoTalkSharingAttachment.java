package com.kakao.sdk.share.model;

import com.google.gson.k;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001A\u00020\u0006¢\u0006\u0004\b\r\u0010\u000ER\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000F\u001A\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0005\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000F\u001A\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001A\u0004\b\u0017\u0010\u0016R\u0017\u0010\n\u001A\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001A\u0004\b\u0019\u0010\u001AR\u0019\u0010\u000B\u001A\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000B\u0010\u0014\u001A\u0004\b\u001B\u0010\u0016R\u0017\u0010\f\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0014\u001A\u0004\b\u001C\u0010\u0016¨\u0006\u001D"}, d2 = {"Lcom/kakao/sdk/share/model/KakaoTalkSharingAttachment;", "", "", "lv", "av", "ak", "Lcom/google/gson/k;", "P", "C", "", "ti", "ta", "extras", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/k;Lcom/google/gson/k;JLcom/google/gson/k;Lcom/google/gson/k;)V", "Ljava/lang/String;", "getLv", "()Ljava/lang/String;", "getAv", "getAk", "Lcom/google/gson/k;", "getP", "()Lcom/google/gson/k;", "getC", "J", "getTi", "()J", "getTa", "getExtras", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoTalkSharingAttachment {
    private final k C;
    private final k P;
    private final String ak;
    private final String av;
    private final k extras;
    private final String lv;
    private final k ta;
    private final long ti;

    public KakaoTalkSharingAttachment(String s, String s1, String s2, k k0, k k1, long v, k k2, k k3) {
        A.checkNotNullParameter(s, "lv");
        A.checkNotNullParameter(s1, "av");
        A.checkNotNullParameter(s2, "ak");
        A.checkNotNullParameter(k3, "extras");
        super();
        this.lv = s;
        this.av = s1;
        this.ak = s2;
        this.P = k0;
        this.C = k1;
        this.ti = v;
        this.ta = k2;
        this.extras = k3;
    }

    public KakaoTalkSharingAttachment(String s, String s1, String s2, k k0, k k1, long v, k k2, k k3, int v1, s s3) {
        this(((v1 & 1) == 0 ? s : "4.0"), ((v1 & 2) == 0 ? s1 : "4.0"), s2, ((v1 & 8) == 0 ? k0 : null), ((v1 & 16) == 0 ? k1 : null), v, ((v1 & 0x40) == 0 ? k2 : null), k3);
    }

    public final String getAk() {
        return this.ak;
    }

    public final String getAv() {
        return this.av;
    }

    public final k getC() {
        return this.C;
    }

    public final k getExtras() {
        return this.extras;
    }

    public final String getLv() {
        return this.lv;
    }

    public final k getP() {
        return this.P;
    }

    public final k getTa() {
        return this.ta;
    }

    public final long getTi() {
        return this.ti;
    }
}

