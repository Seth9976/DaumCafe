package com.kakao.tiara.data;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class IdType extends Enum {
    private static final IdType[] $VALUES;
    public static final enum IdType ACCOUNT_ID;
    public static final enum IdType APP_USER_ID;
    public static final enum IdType INTERNAL_USER_ID;
    public static final enum IdType UUID;
    final String name;

    static {
        IdType.UUID = new IdType("UUID", 0, "uuid");
        IdType.ACCOUNT_ID = new IdType("ACCOUNT_ID", 1, "account_id");
        IdType.APP_USER_ID = new IdType("APP_USER_ID", 2, "app_user_id");
        IdType.INTERNAL_USER_ID = new IdType("INTERNAL_USER_ID", 3, "internal_user_id");
        IdType.$VALUES = new IdType[]{IdType.UUID, IdType.ACCOUNT_ID, IdType.APP_USER_ID, IdType.INTERNAL_USER_ID};
    }

    private IdType(String s, int v, String s1) {
        super(s, v);
        this.name = s1;
    }

    public static IdType valueOf(String s) {
        return (IdType)Enum.valueOf(IdType.class, s);
    }

    public static IdType[] values() {
        return (IdType[])IdType.$VALUES.clone();
    }
}

