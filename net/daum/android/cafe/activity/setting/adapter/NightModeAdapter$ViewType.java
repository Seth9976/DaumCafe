package net.daum.android.cafe.activity.setting.adapter;

import db.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/setting/adapter/NightModeAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "NIGHT_MODE_HEADER", "NIGHT_MODE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NightModeAdapter.ViewType extends Enum {
    private static final a $ENTRIES;
    private static final NightModeAdapter.ViewType[] $VALUES;
    public static final i Companion;
    public static final enum NightModeAdapter.ViewType NIGHT_MODE;
    public static final enum NightModeAdapter.ViewType NIGHT_MODE_HEADER;

    private static final NightModeAdapter.ViewType[] $values() [...] // Inlined contents

    static {
        NightModeAdapter.ViewType.NIGHT_MODE_HEADER = new NightModeAdapter.ViewType("NIGHT_MODE_HEADER", 0);
        NightModeAdapter.ViewType.NIGHT_MODE = new NightModeAdapter.ViewType("NIGHT_MODE", 1);
        NightModeAdapter.ViewType[] arr_nightModeAdapter$ViewType = {NightModeAdapter.ViewType.NIGHT_MODE_HEADER, NightModeAdapter.ViewType.NIGHT_MODE};
        NightModeAdapter.ViewType.$VALUES = arr_nightModeAdapter$ViewType;
        A.checkNotNullParameter(arr_nightModeAdapter$ViewType, "entries");
        NightModeAdapter.ViewType.$ENTRIES = new EnumEntriesList(arr_nightModeAdapter$ViewType);
        NightModeAdapter.ViewType.Companion = new i(null);
    }

    private NightModeAdapter.ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return NightModeAdapter.ViewType.$ENTRIES;
    }

    public static NightModeAdapter.ViewType valueOf(String s) {
        return (NightModeAdapter.ViewType)Enum.valueOf(NightModeAdapter.ViewType.class, s);
    }

    public static NightModeAdapter.ViewType[] values() {
        return (NightModeAdapter.ViewType[])NightModeAdapter.ViewType.$VALUES.clone();
    }
}

