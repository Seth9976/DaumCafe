package com.kakao.sdk.common.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/sdk/common/model/AppsErrorCause;", "", "(Ljava/lang/String;I)V", "InternalServerError", "InvalidRequest", "InvalidParameter", "TimeExpired", "InvalidChannel", "IllegalStateChannel", "AppTypeError", "AppScopeError", "PermissionError", "AppKeyTypeError", "AppChannelNotConnected", "AuthError", "NotRegisteredUser", "InvalidScope", "AccountTermsError", "LoginRequired", "InvalidShippingAddressId", "Unknown", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AppsErrorCause extends Enum {
    private static final AppsErrorCause[] $VALUES;
    @c("KAE204")
    public static final enum AppsErrorCause AccountTermsError;
    @c("KAE105")
    public static final enum AppsErrorCause AppChannelNotConnected;
    @c("KAE104")
    public static final enum AppsErrorCause AppKeyTypeError;
    @c("KAE102")
    public static final enum AppsErrorCause AppScopeError;
    @c("KAE101")
    public static final enum AppsErrorCause AppTypeError;
    @c("KAE201")
    public static final enum AppsErrorCause AuthError;
    @c("KAE006")
    public static final enum AppsErrorCause IllegalStateChannel;
    @c("KAE001")
    public static final enum AppsErrorCause InternalServerError;
    @c("KAE005")
    public static final enum AppsErrorCause InvalidChannel;
    @c("KAE003")
    public static final enum AppsErrorCause InvalidParameter;
    @c("KAE002")
    public static final enum AppsErrorCause InvalidRequest;
    @c("KAE203")
    public static final enum AppsErrorCause InvalidScope;
    @c("KAE206")
    public static final enum AppsErrorCause InvalidShippingAddressId;
    @c("KAE205")
    public static final enum AppsErrorCause LoginRequired;
    @c("KAE202")
    public static final enum AppsErrorCause NotRegisteredUser;
    @c("KAE103")
    public static final enum AppsErrorCause PermissionError;
    @c("KAE004")
    public static final enum AppsErrorCause TimeExpired;
    @UnknownValue
    public static final enum AppsErrorCause Unknown;

    private static final AppsErrorCause[] $values() [...] // Inlined contents

    static {
        AppsErrorCause.InternalServerError = new AppsErrorCause("InternalServerError", 0);
        AppsErrorCause.InvalidRequest = new AppsErrorCause("InvalidRequest", 1);
        AppsErrorCause.InvalidParameter = new AppsErrorCause("InvalidParameter", 2);
        AppsErrorCause.TimeExpired = new AppsErrorCause("TimeExpired", 3);
        AppsErrorCause.InvalidChannel = new AppsErrorCause("InvalidChannel", 4);
        AppsErrorCause.IllegalStateChannel = new AppsErrorCause("IllegalStateChannel", 5);
        AppsErrorCause.AppTypeError = new AppsErrorCause("AppTypeError", 6);
        AppsErrorCause.AppScopeError = new AppsErrorCause("AppScopeError", 7);
        AppsErrorCause.PermissionError = new AppsErrorCause("PermissionError", 8);
        AppsErrorCause.AppKeyTypeError = new AppsErrorCause("AppKeyTypeError", 9);
        AppsErrorCause.AppChannelNotConnected = new AppsErrorCause("AppChannelNotConnected", 10);
        AppsErrorCause.AuthError = new AppsErrorCause("AuthError", 11);
        AppsErrorCause.NotRegisteredUser = new AppsErrorCause("NotRegisteredUser", 12);
        AppsErrorCause.InvalidScope = new AppsErrorCause("InvalidScope", 13);
        AppsErrorCause.AccountTermsError = new AppsErrorCause("AccountTermsError", 14);
        AppsErrorCause.LoginRequired = new AppsErrorCause("LoginRequired", 15);
        AppsErrorCause.InvalidShippingAddressId = new AppsErrorCause("InvalidShippingAddressId", 16);
        AppsErrorCause.Unknown = new AppsErrorCause("Unknown", 17);
        AppsErrorCause.$VALUES = new AppsErrorCause[]{AppsErrorCause.InternalServerError, AppsErrorCause.InvalidRequest, AppsErrorCause.InvalidParameter, AppsErrorCause.TimeExpired, AppsErrorCause.InvalidChannel, AppsErrorCause.IllegalStateChannel, AppsErrorCause.AppTypeError, AppsErrorCause.AppScopeError, AppsErrorCause.PermissionError, AppsErrorCause.AppKeyTypeError, AppsErrorCause.AppChannelNotConnected, AppsErrorCause.AuthError, AppsErrorCause.NotRegisteredUser, AppsErrorCause.InvalidScope, AppsErrorCause.AccountTermsError, AppsErrorCause.LoginRequired, AppsErrorCause.InvalidShippingAddressId, AppsErrorCause.Unknown};
    }

    private AppsErrorCause(String s, int v) {
        super(s, v);
    }

    public static AppsErrorCause valueOf(String s) {
        return (AppsErrorCause)Enum.valueOf(AppsErrorCause.class, s);
    }

    public static AppsErrorCause[] values() {
        return (AppsErrorCause[])AppsErrorCause.$VALUES.clone();
    }
}

