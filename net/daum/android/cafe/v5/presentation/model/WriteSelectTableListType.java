package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableListType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Recommend", "RecentlyVisited", "Favorite", "CreatedTables", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteSelectTableListType extends Enum {
    private static final a $ENTRIES;
    private static final WriteSelectTableListType[] $VALUES;
    public static final enum WriteSelectTableListType CreatedTables;
    public static final enum WriteSelectTableListType Favorite;
    public static final enum WriteSelectTableListType RecentlyVisited;
    public static final enum WriteSelectTableListType Recommend;
    private final String key;

    private static final WriteSelectTableListType[] $values() [...] // Inlined contents

    static {
        WriteSelectTableListType.Recommend = new WriteSelectTableListType("Recommend", 0, "RECOMMEND");
        WriteSelectTableListType.RecentlyVisited = new WriteSelectTableListType("RecentlyVisited", 1, "RECENT_VISITED");
        WriteSelectTableListType.Favorite = new WriteSelectTableListType("Favorite", 2, "FAVORITE");
        WriteSelectTableListType.CreatedTables = new WriteSelectTableListType("CreatedTables", 3, "CREATED");
        WriteSelectTableListType[] arr_writeSelectTableListType = {WriteSelectTableListType.Recommend, WriteSelectTableListType.RecentlyVisited, WriteSelectTableListType.Favorite, WriteSelectTableListType.CreatedTables};
        WriteSelectTableListType.$VALUES = arr_writeSelectTableListType;
        A.checkNotNullParameter(arr_writeSelectTableListType, "entries");
        WriteSelectTableListType.$ENTRIES = new EnumEntriesList(arr_writeSelectTableListType);
    }

    private WriteSelectTableListType(String s, int v, String s1) {
        super(s, v);
        this.key = s1;
    }

    public static a getEntries() {
        return WriteSelectTableListType.$ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static WriteSelectTableListType valueOf(String s) {
        return (WriteSelectTableListType)Enum.valueOf(WriteSelectTableListType.class, s);
    }

    public static WriteSelectTableListType[] values() {
        return (WriteSelectTableListType[])WriteSelectTableListType.$VALUES.clone();
    }
}

