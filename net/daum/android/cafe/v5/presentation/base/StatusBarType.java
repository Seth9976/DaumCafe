package net.daum.android.cafe.v5.presentation.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "DARK_THEME_LIGHT_ICONS", "LIGHT_THEME_DARK_ICONS", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class StatusBarType extends Enum {
    private static final a $ENTRIES;
    private static final StatusBarType[] $VALUES;
    public static final enum StatusBarType DARK_THEME_LIGHT_ICONS;
    public static final enum StatusBarType DEFAULT;
    public static final enum StatusBarType LIGHT_THEME_DARK_ICONS;

    private static final StatusBarType[] $values() [...] // Inlined contents

    static {
        StatusBarType.DEFAULT = new StatusBarType("DEFAULT", 0);
        StatusBarType.DARK_THEME_LIGHT_ICONS = new StatusBarType("DARK_THEME_LIGHT_ICONS", 1);
        StatusBarType.LIGHT_THEME_DARK_ICONS = new StatusBarType("LIGHT_THEME_DARK_ICONS", 2);
        StatusBarType[] arr_statusBarType = {StatusBarType.DEFAULT, StatusBarType.DARK_THEME_LIGHT_ICONS, StatusBarType.LIGHT_THEME_DARK_ICONS};
        StatusBarType.$VALUES = arr_statusBarType;
        A.checkNotNullParameter(arr_statusBarType, "entries");
        StatusBarType.$ENTRIES = new EnumEntriesList(arr_statusBarType);
    }

    private StatusBarType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return StatusBarType.$ENTRIES;
    }

    public static StatusBarType valueOf(String s) {
        return (StatusBarType)Enum.valueOf(StatusBarType.class, s);
    }

    public static StatusBarType[] values() {
        return (StatusBarType[])StatusBarType.$VALUES.clone();
    }
}

