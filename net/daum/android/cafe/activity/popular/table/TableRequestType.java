package net.daum.android.cafe.activity.popular.table;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/activity/popular/table/TableRequestType;", "", "type", "", "size", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getType", "()Ljava/lang/String;", "getSize", "()I", "TABLE_REFRESH", "TABLE_REQUEST", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableRequestType extends Enum {
    private static final a $ENTRIES;
    private static final TableRequestType[] $VALUES;
    public static final enum TableRequestType TABLE_REFRESH;
    public static final enum TableRequestType TABLE_REQUEST;
    private final int size;
    private final String type;

    private static final TableRequestType[] $values() [...] // Inlined contents

    static {
        TableRequestType.TABLE_REFRESH = new TableRequestType("TABLE_REFRESH", 0, "RANDOM", 5);
        TableRequestType.TABLE_REQUEST = new TableRequestType("TABLE_REQUEST", 1, "SCORE", 100);
        TableRequestType[] arr_tableRequestType = {TableRequestType.TABLE_REFRESH, TableRequestType.TABLE_REQUEST};
        TableRequestType.$VALUES = arr_tableRequestType;
        A.checkNotNullParameter(arr_tableRequestType, "entries");
        TableRequestType.$ENTRIES = new EnumEntriesList(arr_tableRequestType);
    }

    private TableRequestType(String s, int v, String s1, int v1) {
        super(s, v);
        this.type = s1;
        this.size = v1;
    }

    public static a getEntries() {
        return TableRequestType.$ENTRIES;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getType() {
        return this.type;
    }

    public static TableRequestType valueOf(String s) {
        return (TableRequestType)Enum.valueOf(TableRequestType.class, s);
    }

    public static TableRequestType[] values() {
        return (TableRequestType[])TableRequestType.$VALUES.clone();
    }
}

