package com.kakao.keditor.plugin.attrs.item;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/item/Location;", "", "Ljava/io/Serializable;", "(Ljava/lang/String;I)V", "UPLOADED", "LOCAL", "FAILED", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Location extends Enum implements Serializable {
    private static final a $ENTRIES;
    private static final Location[] $VALUES;
    public static final enum Location FAILED;
    public static final enum Location LOCAL;
    public static final enum Location UPLOADED;

    private static final Location[] $values() [...] // Inlined contents

    static {
        Location.UPLOADED = new Location("UPLOADED", 0);
        Location.LOCAL = new Location("LOCAL", 1);
        Location.FAILED = new Location("FAILED", 2);
        Location[] arr_location = {Location.UPLOADED, Location.LOCAL, Location.FAILED};
        Location.$VALUES = arr_location;
        A.checkNotNullParameter(arr_location, "entries");
        Location.$ENTRIES = new EnumEntriesList(arr_location);
    }

    private Location(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Location.$ENTRIES;
    }

    public static Location valueOf(String s) {
        return (Location)Enum.valueOf(Location.class, s);
    }

    public static Location[] values() {
        return (Location[])Location.$VALUES.clone();
    }
}

