package com.kakao.sdk.common.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000B\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/common/model/AuthErrorCause;", "", "(Ljava/lang/String;I)V", "InvalidRequest", "InvalidClient", "InvalidScope", "InvalidGrant", "Misconfigured", "Unauthorized", "AccessDenied", "ServerError", "Unknown", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AuthErrorCause extends Enum {
    private static final AuthErrorCause[] $VALUES;
    @c("access_denied")
    public static final enum AuthErrorCause AccessDenied;
    @c("invalid_client")
    public static final enum AuthErrorCause InvalidClient;
    @c("invalid_grant")
    public static final enum AuthErrorCause InvalidGrant;
    @c("invalid_request")
    public static final enum AuthErrorCause InvalidRequest;
    @c("invalid_scope")
    public static final enum AuthErrorCause InvalidScope;
    @c("misconfigured")
    public static final enum AuthErrorCause Misconfigured;
    @c("server_error")
    public static final enum AuthErrorCause ServerError;
    @c("unauthorized")
    public static final enum AuthErrorCause Unauthorized;
    @UnknownValue
    public static final enum AuthErrorCause Unknown;

    private static final AuthErrorCause[] $values() [...] // Inlined contents

    static {
        AuthErrorCause.InvalidRequest = new AuthErrorCause("InvalidRequest", 0);
        AuthErrorCause.InvalidClient = new AuthErrorCause("InvalidClient", 1);
        AuthErrorCause.InvalidScope = new AuthErrorCause("InvalidScope", 2);
        AuthErrorCause.InvalidGrant = new AuthErrorCause("InvalidGrant", 3);
        AuthErrorCause.Misconfigured = new AuthErrorCause("Misconfigured", 4);
        AuthErrorCause.Unauthorized = new AuthErrorCause("Unauthorized", 5);
        AuthErrorCause.AccessDenied = new AuthErrorCause("AccessDenied", 6);
        AuthErrorCause.ServerError = new AuthErrorCause("ServerError", 7);
        AuthErrorCause.Unknown = new AuthErrorCause("Unknown", 8);
        AuthErrorCause.$VALUES = new AuthErrorCause[]{AuthErrorCause.InvalidRequest, AuthErrorCause.InvalidClient, AuthErrorCause.InvalidScope, AuthErrorCause.InvalidGrant, AuthErrorCause.Misconfigured, AuthErrorCause.Unauthorized, AuthErrorCause.AccessDenied, AuthErrorCause.ServerError, AuthErrorCause.Unknown};
    }

    private AuthErrorCause(String s, int v) {
        super(s, v);
    }

    public static AuthErrorCause valueOf(String s) {
        return (AuthErrorCause)Enum.valueOf(AuthErrorCause.class, s);
    }

    public static AuthErrorCause[] values() {
        return (AuthErrorCause[])AuthErrorCause.$VALUES.clone();
    }
}

