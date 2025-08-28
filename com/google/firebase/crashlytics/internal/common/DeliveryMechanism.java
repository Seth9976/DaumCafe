package com.google.firebase.crashlytics.internal.common;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DeliveryMechanism extends Enum {
    private static final DeliveryMechanism[] $VALUES;
    public static final enum DeliveryMechanism APP_STORE;
    public static final enum DeliveryMechanism DEVELOPER;
    public static final enum DeliveryMechanism TEST_DISTRIBUTION;
    public static final enum DeliveryMechanism USER_SIDELOAD;
    private final int id;

    static {
        DeliveryMechanism.DEVELOPER = new DeliveryMechanism("DEVELOPER", 0, 1);
        DeliveryMechanism.USER_SIDELOAD = new DeliveryMechanism("USER_SIDELOAD", 1, 2);
        DeliveryMechanism.TEST_DISTRIBUTION = new DeliveryMechanism("TEST_DISTRIBUTION", 2, 3);
        DeliveryMechanism.APP_STORE = new DeliveryMechanism("APP_STORE", 3, 4);
        DeliveryMechanism.$VALUES = new DeliveryMechanism[]{DeliveryMechanism.DEVELOPER, DeliveryMechanism.USER_SIDELOAD, DeliveryMechanism.TEST_DISTRIBUTION, DeliveryMechanism.APP_STORE};
    }

    private DeliveryMechanism(String s, int v, int v1) {
        super(s, v);
        this.id = v1;
    }

    public static DeliveryMechanism determineFrom(String s) {
        return s == null ? DeliveryMechanism.DEVELOPER : DeliveryMechanism.APP_STORE;
    }

    public int getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return Integer.toString(this.id);
    }

    public static DeliveryMechanism valueOf(String s) {
        return (DeliveryMechanism)Enum.valueOf(DeliveryMechanism.class, s);
    }

    public static DeliveryMechanism[] values() {
        return (DeliveryMechanism[])DeliveryMechanism.$VALUES.clone();
    }
}

