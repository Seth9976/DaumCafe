package com.kakao.sdk.partner.user.model;

import com.kakao.sdk.common.json.UnknownValue;
import com.kakao.sdk.common.model.Description;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000E\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/sdk/partner/user/model/AgeAuthErrorCause;", "", "status", "", "(Ljava/lang/String;II)V", "getStatus", "()I", "UNAUTHORIZED", "BAD_PARAMETERS", "NOT_AUTHORIZED_AGE", "LOWER_AGE_LIMIT", "ALREADY_AGE_AUTHORIZED", "EXCEED_AGE_CHECK_LIMIT", "AGE_AUTH_RESULT_MISMATCH", "CI_RESULT_MISMATCH", "ERROR", "UNKNOWN", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeAuthErrorCause extends Enum {
    private static final AgeAuthErrorCause[] $VALUES;
    @Description("does not match with the previously authenticated information(birthday). (replaced from BIRTHDAY_MISMATCH)")
    public static final enum AgeAuthErrorCause AGE_AUTH_RESULT_MISMATCH;
    @Description("age verification has already been completed. (Even after completing 2-step verification,  user attempts 1-step verification.")
    public static final enum AgeAuthErrorCause ALREADY_AGE_AUTHORIZED;
    @Description("client information is incompatible.")
    public static final enum AgeAuthErrorCause BAD_PARAMETERS;
    @Description("CI information does not match.")
    public static final enum AgeAuthErrorCause CI_RESULT_MISMATCH;
    @Description("failed to find user, birthday does not match with the birthday received from CA, or unexpected error occurs.")
    public static final enum AgeAuthErrorCause ERROR;
    @Description("user has exceeded the maximum number of failed attempts at age verification.")
    public static final enum AgeAuthErrorCause EXCEED_AGE_CHECK_LIMIT;
    @Description("user is younger than age limit specified in current app.")
    public static final enum AgeAuthErrorCause LOWER_AGE_LIMIT;
    @Description("age verification is required but not completed. (Normal situation to proceed age verification")
    public static final enum AgeAuthErrorCause NOT_AUTHORIZED_AGE;
    @Description("user is unauthenticated.")
    public static final enum AgeAuthErrorCause UNAUTHORIZED;
    @UnknownValue
    @Description("unknown error.")
    public static final enum AgeAuthErrorCause UNKNOWN;
    private final int status;

    private static final AgeAuthErrorCause[] $values() [...] // Inlined contents

    static {
        AgeAuthErrorCause.UNAUTHORIZED = new AgeAuthErrorCause("UNAUTHORIZED", 0, -401);
        AgeAuthErrorCause.BAD_PARAMETERS = new AgeAuthErrorCause("BAD_PARAMETERS", 1, -440);
        AgeAuthErrorCause.NOT_AUTHORIZED_AGE = new AgeAuthErrorCause("NOT_AUTHORIZED_AGE", 2, -450);
        AgeAuthErrorCause.LOWER_AGE_LIMIT = new AgeAuthErrorCause("LOWER_AGE_LIMIT", 3, -451);
        AgeAuthErrorCause.ALREADY_AGE_AUTHORIZED = new AgeAuthErrorCause("ALREADY_AGE_AUTHORIZED", 4, -452);
        AgeAuthErrorCause.EXCEED_AGE_CHECK_LIMIT = new AgeAuthErrorCause("EXCEED_AGE_CHECK_LIMIT", 5, -453);
        AgeAuthErrorCause.AGE_AUTH_RESULT_MISMATCH = new AgeAuthErrorCause("AGE_AUTH_RESULT_MISMATCH", 6, -480);
        AgeAuthErrorCause.CI_RESULT_MISMATCH = new AgeAuthErrorCause("CI_RESULT_MISMATCH", 7, -481);
        AgeAuthErrorCause.ERROR = new AgeAuthErrorCause("ERROR", 8, -500);
        AgeAuthErrorCause.UNKNOWN = new AgeAuthErrorCause("UNKNOWN", 9, 0xFFFFD8F1);
        AgeAuthErrorCause.$VALUES = new AgeAuthErrorCause[]{AgeAuthErrorCause.UNAUTHORIZED, AgeAuthErrorCause.BAD_PARAMETERS, AgeAuthErrorCause.NOT_AUTHORIZED_AGE, AgeAuthErrorCause.LOWER_AGE_LIMIT, AgeAuthErrorCause.ALREADY_AGE_AUTHORIZED, AgeAuthErrorCause.EXCEED_AGE_CHECK_LIMIT, AgeAuthErrorCause.AGE_AUTH_RESULT_MISMATCH, AgeAuthErrorCause.CI_RESULT_MISMATCH, AgeAuthErrorCause.ERROR, AgeAuthErrorCause.UNKNOWN};
    }

    private AgeAuthErrorCause(String s, int v, int v1) {
        super(s, v);
        this.status = v1;
    }

    public final int getStatus() {
        return this.status;
    }

    public static AgeAuthErrorCause valueOf(String s) {
        return (AgeAuthErrorCause)Enum.valueOf(AgeAuthErrorCause.class, s);
    }

    public static AgeAuthErrorCause[] values() {
        return (AgeAuthErrorCause[])AgeAuthErrorCause.$VALUES.clone();
    }
}

