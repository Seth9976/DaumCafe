package com.google.firebase.installations.remote;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TokenResult.ResponseCode extends Enum {
    private static final TokenResult.ResponseCode[] $VALUES;
    public static final enum TokenResult.ResponseCode AUTH_ERROR;
    public static final enum TokenResult.ResponseCode BAD_CONFIG;
    public static final enum TokenResult.ResponseCode OK;

    static {
        TokenResult.ResponseCode.OK = new TokenResult.ResponseCode("OK", 0);
        TokenResult.ResponseCode.BAD_CONFIG = new TokenResult.ResponseCode("BAD_CONFIG", 1);
        TokenResult.ResponseCode.AUTH_ERROR = new TokenResult.ResponseCode("AUTH_ERROR", 2);
        TokenResult.ResponseCode.$VALUES = new TokenResult.ResponseCode[]{TokenResult.ResponseCode.OK, TokenResult.ResponseCode.BAD_CONFIG, TokenResult.ResponseCode.AUTH_ERROR};
    }

    private TokenResult.ResponseCode(String s, int v) {
        super(s, v);
    }

    public static TokenResult.ResponseCode valueOf(String s) {
        return (TokenResult.ResponseCode)Enum.valueOf(TokenResult.ResponseCode.class, s);
    }

    public static TokenResult.ResponseCode[] values() {
        return (TokenResult.ResponseCode[])TokenResult.ResponseCode.$VALUES.clone();
    }
}

