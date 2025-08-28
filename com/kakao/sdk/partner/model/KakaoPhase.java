package com.kakao.sdk.partner.model;

import com.kakao.sdk.common.util.KakaoJson;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\r"}, d2 = {"Lcom/kakao/sdk/partner/model/KakaoPhase;", "", "phaseName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPhaseName", "()Ljava/lang/String;", "DEV", "OMEGA", "SANDBOX", "CBT", "PRODUCTION", "Companion", "partner-common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoPhase extends Enum {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/sdk/partner/model/KakaoPhase$Companion;", "", "()V", "fromName", "Lcom/kakao/sdk/partner/model/KakaoPhase;", "value", "", "partner-common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final KakaoPhase fromName(String s) {
            A.checkNotNullParameter(s, "value");
            return (KakaoPhase)KakaoJson.INSTANCE.fromJson(s, KakaoPhase.class);
        }
    }

    private static final KakaoPhase[] $VALUES;
    @c("cbt")
    public static final enum KakaoPhase CBT;
    public static final Companion Companion;
    @c("dev")
    public static final enum KakaoPhase DEV;
    @c("omega")
    public static final enum KakaoPhase OMEGA;
    @c("production")
    public static final enum KakaoPhase PRODUCTION;
    @c("sandbox")
    public static final enum KakaoPhase SANDBOX;
    private final String phaseName;

    private static final KakaoPhase[] $values() [...] // Inlined contents

    static {
        KakaoPhase.DEV = new KakaoPhase("DEV", 0, "dev");
        KakaoPhase.OMEGA = new KakaoPhase("OMEGA", 1, "omega");
        KakaoPhase.SANDBOX = new KakaoPhase("SANDBOX", 2, "sandbox");
        KakaoPhase.CBT = new KakaoPhase("CBT", 3, "cbt");
        KakaoPhase.PRODUCTION = new KakaoPhase("PRODUCTION", 4, "production");
        KakaoPhase.$VALUES = new KakaoPhase[]{KakaoPhase.DEV, KakaoPhase.OMEGA, KakaoPhase.SANDBOX, KakaoPhase.CBT, KakaoPhase.PRODUCTION};
        KakaoPhase.Companion = new Companion(null);
    }

    private KakaoPhase(String s, int v, String s1) {
        super(s, v);
        this.phaseName = s1;
    }

    public final String getPhaseName() {
        return this.phaseName;
    }

    public static KakaoPhase valueOf(String s) {
        return (KakaoPhase)Enum.valueOf(KakaoPhase.class, s);
    }

    public static KakaoPhase[] values() {
        return (KakaoPhase[])KakaoPhase.$VALUES.clone();
    }
}

