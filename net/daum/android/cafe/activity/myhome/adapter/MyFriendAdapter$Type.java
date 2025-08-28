package net.daum.android.cafe.activity.myhome.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import ua.l;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/adapter/MyFriendAdapter$Type;", "", "<init>", "(Ljava/lang/String;I)V", "FavFavoriteFolderHeader", "FavoriteFolderItem", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyFriendAdapter.Type extends Enum {
    private static final a $ENTRIES;
    private static final MyFriendAdapter.Type[] $VALUES;
    public static final l Companion;
    public static final enum MyFriendAdapter.Type FavFavoriteFolderHeader;
    public static final enum MyFriendAdapter.Type FavoriteFolderItem;

    private static final MyFriendAdapter.Type[] $values() [...] // Inlined contents

    static {
        MyFriendAdapter.Type.FavFavoriteFolderHeader = new MyFriendAdapter.Type("FavFavoriteFolderHeader", 0);
        MyFriendAdapter.Type.FavoriteFolderItem = new MyFriendAdapter.Type("FavoriteFolderItem", 1);
        MyFriendAdapter.Type[] arr_myFriendAdapter$Type = {MyFriendAdapter.Type.FavFavoriteFolderHeader, MyFriendAdapter.Type.FavoriteFolderItem};
        MyFriendAdapter.Type.$VALUES = arr_myFriendAdapter$Type;
        A.checkNotNullParameter(arr_myFriendAdapter$Type, "entries");
        MyFriendAdapter.Type.$ENTRIES = new EnumEntriesList(arr_myFriendAdapter$Type);
        MyFriendAdapter.Type.Companion = new l(null);
    }

    private MyFriendAdapter.Type(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MyFriendAdapter.Type.$ENTRIES;
    }

    public static MyFriendAdapter.Type valueOf(String s) {
        return (MyFriendAdapter.Type)Enum.valueOf(MyFriendAdapter.Type.class, s);
    }

    public static MyFriendAdapter.Type[] values() {
        return (MyFriendAdapter.Type[])MyFriendAdapter.Type.$VALUES.clone();
    }
}

