package net.daum.mf.login.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginErrorCode;", "", "(Ljava/lang/String;I)V", "FAILED", "INCORRECT_ACCOUNT", "NETWORK_ERROR", "INVALID_COOKIE", "daum-login-sdk-core_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginErrorCode extends Enum {
    private static final a $ENTRIES;
    private static final DaumLoginErrorCode[] $VALUES;
    public static final enum DaumLoginErrorCode FAILED;
    public static final enum DaumLoginErrorCode INCORRECT_ACCOUNT;
    public static final enum DaumLoginErrorCode INVALID_COOKIE;
    public static final enum DaumLoginErrorCode NETWORK_ERROR;

    private static final DaumLoginErrorCode[] $values() [...] // Inlined contents

    static {
        DaumLoginErrorCode.FAILED = new DaumLoginErrorCode("FAILED", 0);
        DaumLoginErrorCode.INCORRECT_ACCOUNT = new DaumLoginErrorCode("INCORRECT_ACCOUNT", 1);
        DaumLoginErrorCode.NETWORK_ERROR = new DaumLoginErrorCode("NETWORK_ERROR", 2);
        DaumLoginErrorCode.INVALID_COOKIE = new DaumLoginErrorCode("INVALID_COOKIE", 3);
        DaumLoginErrorCode[] arr_daumLoginErrorCode = {DaumLoginErrorCode.FAILED, DaumLoginErrorCode.INCORRECT_ACCOUNT, DaumLoginErrorCode.NETWORK_ERROR, DaumLoginErrorCode.INVALID_COOKIE};
        DaumLoginErrorCode.$VALUES = arr_daumLoginErrorCode;
        A.checkNotNullParameter(arr_daumLoginErrorCode, "entries");
        DaumLoginErrorCode.$ENTRIES = new EnumEntriesList(arr_daumLoginErrorCode);
    }

    private DaumLoginErrorCode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DaumLoginErrorCode.$ENTRIES;
    }

    public static DaumLoginErrorCode valueOf(String s) {
        return (DaumLoginErrorCode)Enum.valueOf(DaumLoginErrorCode.class, s);
    }

    public static DaumLoginErrorCode[] values() {
        return (DaumLoginErrorCode[])DaumLoginErrorCode.$VALUES.clone();
    }
}

