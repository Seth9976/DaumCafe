package com.kakao.emoticon.auth;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/emoticon/auth/IdpType;", "", "(Ljava/lang/String;I)V", "KAKAO", "DAUM", "KAKAO_V1", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class IdpType extends Enum {
    private static final IdpType[] $VALUES;
    public static final enum IdpType DAUM;
    public static final enum IdpType KAKAO;
    public static final enum IdpType KAKAO_V1;

    static {
        IdpType.KAKAO = new IdpType("KAKAO", 0);
        IdpType.DAUM = new IdpType("DAUM", 1);
        IdpType.KAKAO_V1 = new IdpType("KAKAO_V1", 2);
        IdpType.$VALUES = new IdpType[]{IdpType.KAKAO, IdpType.DAUM, IdpType.KAKAO_V1};
    }

    private IdpType(String s, int v) {
        super(s, v);
    }

    public static IdpType valueOf(String s) {
        return (IdpType)Enum.valueOf(IdpType.class, s);
    }

    public static IdpType[] values() {
        return (IdpType[])IdpType.$VALUES.clone();
    }
}

