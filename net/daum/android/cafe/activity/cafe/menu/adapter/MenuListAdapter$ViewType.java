package net.daum.android.cafe.activity.cafe.menu.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import z9.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/menu/adapter/MenuListAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "MENU_FOLDER", "MENU_BOARD", "MENU_SEPARATOR", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MenuListAdapter.ViewType extends Enum {
    private static final a $ENTRIES;
    private static final MenuListAdapter.ViewType[] $VALUES;
    public static final b Companion;
    public static final enum MenuListAdapter.ViewType MENU_BOARD;
    public static final enum MenuListAdapter.ViewType MENU_FOLDER;
    public static final enum MenuListAdapter.ViewType MENU_SEPARATOR;

    private static final MenuListAdapter.ViewType[] $values() [...] // Inlined contents

    static {
        MenuListAdapter.ViewType.MENU_FOLDER = new MenuListAdapter.ViewType("MENU_FOLDER", 0);
        MenuListAdapter.ViewType.MENU_BOARD = new MenuListAdapter.ViewType("MENU_BOARD", 1);
        MenuListAdapter.ViewType.MENU_SEPARATOR = new MenuListAdapter.ViewType("MENU_SEPARATOR", 2);
        MenuListAdapter.ViewType[] arr_menuListAdapter$ViewType = {MenuListAdapter.ViewType.MENU_FOLDER, MenuListAdapter.ViewType.MENU_BOARD, MenuListAdapter.ViewType.MENU_SEPARATOR};
        MenuListAdapter.ViewType.$VALUES = arr_menuListAdapter$ViewType;
        A.checkNotNullParameter(arr_menuListAdapter$ViewType, "entries");
        MenuListAdapter.ViewType.$ENTRIES = new EnumEntriesList(arr_menuListAdapter$ViewType);
        MenuListAdapter.ViewType.Companion = new b(null);
    }

    private MenuListAdapter.ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MenuListAdapter.ViewType.$ENTRIES;
    }

    public static MenuListAdapter.ViewType valueOf(String s) {
        return (MenuListAdapter.ViewType)Enum.valueOf(MenuListAdapter.ViewType.class, s);
    }

    public static MenuListAdapter.ViewType[] values() {
        return (MenuListAdapter.ViewType[])MenuListAdapter.ViewType.$VALUES.clone();
    }
}

