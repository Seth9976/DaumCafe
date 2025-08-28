package net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/PagingLoadType;", "", "<init>", "(Ljava/lang/String;I)V", "REFRESH", "PAGE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PagingLoadType extends Enum {
    private static final a $ENTRIES;
    private static final PagingLoadType[] $VALUES;
    public static final enum PagingLoadType PAGE;
    public static final enum PagingLoadType REFRESH;

    private static final PagingLoadType[] $values() [...] // Inlined contents

    static {
        PagingLoadType.REFRESH = new PagingLoadType("REFRESH", 0);
        PagingLoadType.PAGE = new PagingLoadType("PAGE", 1);
        PagingLoadType[] arr_pagingLoadType = {PagingLoadType.REFRESH, PagingLoadType.PAGE};
        PagingLoadType.$VALUES = arr_pagingLoadType;
        A.checkNotNullParameter(arr_pagingLoadType, "entries");
        PagingLoadType.$ENTRIES = new EnumEntriesList(arr_pagingLoadType);
    }

    private PagingLoadType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PagingLoadType.$ENTRIES;
    }

    public static PagingLoadType valueOf(String s) {
        return (PagingLoadType)Enum.valueOf(PagingLoadType.class, s);
    }

    public static PagingLoadType[] values() {
        return (PagingLoadType[])PagingLoadType.$VALUES.clone();
    }
}

