package net.daum.android.cafe.external.retrofit;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/external/retrofit/LoginStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NEED_LOGIN", "NOT_NEED_LOGIN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoginStatus extends Enum {
    private static final a $ENTRIES;
    private static final LoginStatus[] $VALUES;
    public static final j Companion;
    public static final enum LoginStatus NEED_LOGIN;
    public static final enum LoginStatus NOT_NEED_LOGIN;

    private static final LoginStatus[] $values() [...] // Inlined contents

    static {
        LoginStatus.NEED_LOGIN = new LoginStatus("NEED_LOGIN", 0);
        LoginStatus.NOT_NEED_LOGIN = new LoginStatus("NOT_NEED_LOGIN", 1);
        LoginStatus[] arr_loginStatus = {LoginStatus.NEED_LOGIN, LoginStatus.NOT_NEED_LOGIN};
        LoginStatus.$VALUES = arr_loginStatus;
        A.checkNotNullParameter(arr_loginStatus, "entries");
        LoginStatus.$ENTRIES = new EnumEntriesList(arr_loginStatus);
        LoginStatus.Companion = new j(null);
    }

    private LoginStatus(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return LoginStatus.$ENTRIES;
    }

    public static LoginStatus valueOf(String s) {
        return (LoginStatus)Enum.valueOf(LoginStatus.class, s);
    }

    public static LoginStatus[] values() {
        return (LoginStatus[])LoginStatus.$VALUES.clone();
    }
}

