package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/util/setting/DevMode;", "", "<init>", "(Ljava/lang/String;I)V", "PRODUCTION", "DEV", "isDev", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DevMode extends Enum {
    private static final a $ENTRIES;
    private static final DevMode[] $VALUES;
    public static final k Companion;
    public static final enum DevMode DEV;
    public static final enum DevMode PRODUCTION;

    private static final DevMode[] $values() [...] // Inlined contents

    static {
        DevMode.PRODUCTION = new DevMode("PRODUCTION", 0);
        DevMode.DEV = new DevMode("DEV", 1);
        DevMode[] arr_devMode = {DevMode.PRODUCTION, DevMode.DEV};
        DevMode.$VALUES = arr_devMode;
        A.checkNotNullParameter(arr_devMode, "entries");
        DevMode.$ENTRIES = new EnumEntriesList(arr_devMode);
        DevMode.Companion = new k(null);
    }

    private DevMode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DevMode.$ENTRIES;
    }

    public final boolean isDev() {
        return this == DevMode.DEV;
    }

    public static DevMode valueOf(String s) {
        return (DevMode)Enum.valueOf(DevMode.class, s);
    }

    public static DevMode[] values() {
        return (DevMode[])DevMode.$VALUES.clone();
    }
}

