package net.daum.mf.login.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginPhase;", "", "(Ljava/lang/String;I)V", "DEV", "OMEGA", "SANDBOX", "CBT", "PRODUCTION", "Companion", "daum-login-sdk-core_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginPhase extends Enum {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginPhase$Companion;", "", "", "name", "Lnet/daum/mf/login/model/DaumLoginPhase;", "fromName", "(Ljava/lang/String;)Lnet/daum/mf/login/model/DaumLoginPhase;", "daum-login-sdk-core_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        public Companion(s s0) {
            super();
        }

        public final DaumLoginPhase fromName(String s) {
            A.checkNotNullParameter(s, "name");
            for(Object object0: DaumLoginPhase.getEntries()) {
                if(N.equals(((DaumLoginPhase)object0).name(), s, true)) {
                    return ((DaumLoginPhase)object0) == null ? DaumLoginPhase.PRODUCTION : ((DaumLoginPhase)object0);
                }
                if(false) {
                    break;
                }
            }
            return DaumLoginPhase.PRODUCTION;
        }
    }

    private static final a $ENTRIES;
    private static final DaumLoginPhase[] $VALUES;
    public static final enum DaumLoginPhase CBT;
    public static final Companion Companion;
    public static final enum DaumLoginPhase DEV;
    public static final enum DaumLoginPhase OMEGA;
    public static final enum DaumLoginPhase PRODUCTION;
    public static final enum DaumLoginPhase SANDBOX;

    private static final DaumLoginPhase[] $values() [...] // Inlined contents

    static {
        DaumLoginPhase.DEV = new DaumLoginPhase("DEV", 0);
        DaumLoginPhase.OMEGA = new DaumLoginPhase("OMEGA", 1);
        DaumLoginPhase.SANDBOX = new DaumLoginPhase("SANDBOX", 2);
        DaumLoginPhase.CBT = new DaumLoginPhase("CBT", 3);
        DaumLoginPhase.PRODUCTION = new DaumLoginPhase("PRODUCTION", 4);
        DaumLoginPhase[] arr_daumLoginPhase = {DaumLoginPhase.DEV, DaumLoginPhase.OMEGA, DaumLoginPhase.SANDBOX, DaumLoginPhase.CBT, DaumLoginPhase.PRODUCTION};
        DaumLoginPhase.$VALUES = arr_daumLoginPhase;
        A.checkNotNullParameter(arr_daumLoginPhase, "entries");
        DaumLoginPhase.$ENTRIES = new EnumEntriesList(arr_daumLoginPhase);
        DaumLoginPhase.Companion = new Companion(null);
    }

    private DaumLoginPhase(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DaumLoginPhase.$ENTRIES;
    }

    public static DaumLoginPhase valueOf(String s) {
        return (DaumLoginPhase)Enum.valueOf(DaumLoginPhase.class, s);
    }

    public static DaumLoginPhase[] values() {
        return (DaumLoginPhase[])DaumLoginPhase.$VALUES.clone();
    }
}

