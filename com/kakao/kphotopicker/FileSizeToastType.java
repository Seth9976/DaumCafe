package com.kakao.kphotopicker;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kphotopicker/FileSizeToastType;", "", "(Ljava/lang/String;I)V", "GB", "MB", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FileSizeToastType extends Enum {
    private static final a $ENTRIES;
    private static final FileSizeToastType[] $VALUES;
    public static final enum FileSizeToastType GB;
    public static final enum FileSizeToastType MB;

    private static final FileSizeToastType[] $values() [...] // Inlined contents

    static {
        FileSizeToastType.GB = new FileSizeToastType("GB", 0);
        FileSizeToastType.MB = new FileSizeToastType("MB", 1);
        FileSizeToastType[] arr_fileSizeToastType = {FileSizeToastType.GB, FileSizeToastType.MB};
        FileSizeToastType.$VALUES = arr_fileSizeToastType;
        A.checkNotNullParameter(arr_fileSizeToastType, "entries");
        FileSizeToastType.$ENTRIES = new EnumEntriesList(arr_fileSizeToastType);
    }

    private FileSizeToastType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FileSizeToastType.$ENTRIES;
    }

    public static FileSizeToastType valueOf(String s) {
        return (FileSizeToastType)Enum.valueOf(FileSizeToastType.class, s);
    }

    public static FileSizeToastType[] values() {
        return (FileSizeToastType[])FileSizeToastType.$VALUES.clone();
    }
}

