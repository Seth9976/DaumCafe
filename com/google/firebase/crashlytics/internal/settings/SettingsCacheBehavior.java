package com.google.firebase.crashlytics.internal.settings;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SettingsCacheBehavior extends Enum {
    private static final SettingsCacheBehavior[] $VALUES;
    public static final enum SettingsCacheBehavior IGNORE_CACHE_EXPIRATION;
    public static final enum SettingsCacheBehavior SKIP_CACHE_LOOKUP;
    public static final enum SettingsCacheBehavior USE_CACHE;

    static {
        SettingsCacheBehavior.USE_CACHE = new SettingsCacheBehavior("USE_CACHE", 0);
        SettingsCacheBehavior.SKIP_CACHE_LOOKUP = new SettingsCacheBehavior("SKIP_CACHE_LOOKUP", 1);
        SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION = new SettingsCacheBehavior("IGNORE_CACHE_EXPIRATION", 2);
        SettingsCacheBehavior.$VALUES = new SettingsCacheBehavior[]{SettingsCacheBehavior.USE_CACHE, SettingsCacheBehavior.SKIP_CACHE_LOOKUP, SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION};
    }

    private SettingsCacheBehavior(String s, int v) {
        super(s, v);
    }

    public static SettingsCacheBehavior valueOf(String s) {
        return (SettingsCacheBehavior)Enum.valueOf(SettingsCacheBehavior.class, s);
    }

    public static SettingsCacheBehavior[] values() {
        return (SettingsCacheBehavior[])SettingsCacheBehavior.$VALUES.clone();
    }
}

