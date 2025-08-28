package com.kakao.kandinsky.base.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/kandinsky/base/contract/Destination;", "", "(Ljava/lang/String;I)V", "HOME", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Destination extends Enum {
    private static final a $ENTRIES;
    private static final Destination[] $VALUES;
    public static final enum Destination HOME;

    private static final Destination[] $values() [...] // Inlined contents

    static {
        Destination.HOME = new Destination("HOME", 0);
        Destination[] arr_destination = {Destination.HOME};
        Destination.$VALUES = arr_destination;
        A.checkNotNullParameter(arr_destination, "entries");
        Destination.$ENTRIES = new EnumEntriesList(arr_destination);
    }

    private Destination(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Destination.$ENTRIES;
    }

    public static Destination valueOf(String s) {
        return (Destination)Enum.valueOf(Destination.class, s);
    }

    public static Destination[] values() {
        return (Destination[])Destination.$VALUES.clone();
    }
}

