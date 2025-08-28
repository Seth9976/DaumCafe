package net.daum.android.cafe.activity.myhome.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import ua.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/adapter/MyBoardAdapter$Type;", "", "<init>", "(Ljava/lang/String;I)V", "FavFavoriteFolderHeader", "FavoriteFolderItem", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyBoardAdapter.Type extends Enum {
    private static final a $ENTRIES;
    private static final MyBoardAdapter.Type[] $VALUES;
    public static final c Companion;
    public static final enum MyBoardAdapter.Type FavFavoriteFolderHeader;
    public static final enum MyBoardAdapter.Type FavoriteFolderItem;

    private static final MyBoardAdapter.Type[] $values() [...] // Inlined contents

    static {
        MyBoardAdapter.Type.FavFavoriteFolderHeader = new MyBoardAdapter.Type("FavFavoriteFolderHeader", 0);
        MyBoardAdapter.Type.FavoriteFolderItem = new MyBoardAdapter.Type("FavoriteFolderItem", 1);
        MyBoardAdapter.Type[] arr_myBoardAdapter$Type = {MyBoardAdapter.Type.FavFavoriteFolderHeader, MyBoardAdapter.Type.FavoriteFolderItem};
        MyBoardAdapter.Type.$VALUES = arr_myBoardAdapter$Type;
        A.checkNotNullParameter(arr_myBoardAdapter$Type, "entries");
        MyBoardAdapter.Type.$ENTRIES = new EnumEntriesList(arr_myBoardAdapter$Type);
        MyBoardAdapter.Type.Companion = new c(null);
    }

    private MyBoardAdapter.Type(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MyBoardAdapter.Type.$ENTRIES;
    }

    public static MyBoardAdapter.Type valueOf(String s) {
        return (MyBoardAdapter.Type)Enum.valueOf(MyBoardAdapter.Type.class, s);
    }

    public static MyBoardAdapter.Type[] values() {
        return (MyBoardAdapter.Type[])MyBoardAdapter.Type.$VALUES.clone();
    }
}

