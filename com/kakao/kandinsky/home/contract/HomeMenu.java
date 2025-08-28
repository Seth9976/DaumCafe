package com.kakao.kandinsky.home.contract;

import com.kakao.feature.home.R.drawable;
import com.kakao.feature.home.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000F\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001B\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/kandinsky/home/contract/HomeMenu;", "", "title", "", "icon", "(Ljava/lang/String;III)V", "getIcon", "()I", "getTitle", "Resize", "Crop", "Effect", "Signature", "Sticker", "Mosaic", "Text", "Border", "Reset", "home_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HomeMenu extends Enum {
    private static final a $ENTRIES;
    private static final HomeMenu[] $VALUES;
    public static final enum HomeMenu Border;
    public static final enum HomeMenu Crop;
    public static final enum HomeMenu Effect;
    public static final enum HomeMenu Mosaic;
    public static final enum HomeMenu Reset;
    public static final enum HomeMenu Resize;
    public static final enum HomeMenu Signature;
    public static final enum HomeMenu Sticker;
    public static final enum HomeMenu Text;
    private final int icon;
    private final int title;

    private static final HomeMenu[] $values() [...] // Inlined contents

    static {
        HomeMenu.Resize = new HomeMenu("Resize", 0, string.menu_resize, drawable.icon_tools_size);
        HomeMenu.Crop = new HomeMenu("Crop", 1, string.menu_crop, drawable.icon_tools_crop);
        HomeMenu.Effect = new HomeMenu("Effect", 2, string.menu_effect, drawable.icon_tools_filter);
        HomeMenu.Signature = new HomeMenu("Signature", 3, string.menu_signature, drawable.icon_tools_signature);
        HomeMenu.Sticker = new HomeMenu("Sticker", 4, string.menu_sticker, drawable.icon_tools_sticker);
        HomeMenu.Mosaic = new HomeMenu("Mosaic", 5, string.menu_mosaic, drawable.icon_tools_mosaic);
        HomeMenu.Text = new HomeMenu("Text", 6, string.menu_text, drawable.icon_tools_text);
        HomeMenu.Border = new HomeMenu("Border", 7, string.menu_border, drawable.icon_tools_frame);
        HomeMenu.Reset = new HomeMenu("Reset", 8, string.menu_reset, drawable.icon_tools_initialize);
        HomeMenu[] arr_homeMenu = {HomeMenu.Resize, HomeMenu.Crop, HomeMenu.Effect, HomeMenu.Signature, HomeMenu.Sticker, HomeMenu.Mosaic, HomeMenu.Text, HomeMenu.Border, HomeMenu.Reset};
        HomeMenu.$VALUES = arr_homeMenu;
        A.checkNotNullParameter(arr_homeMenu, "entries");
        HomeMenu.$ENTRIES = new EnumEntriesList(arr_homeMenu);
    }

    private HomeMenu(String s, int v, int v1, int v2) {
        super(s, v);
        this.title = v1;
        this.icon = v2;
    }

    public static a getEntries() {
        return HomeMenu.$ENTRIES;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getTitle() {
        return this.title;
    }

    public static HomeMenu valueOf(String s) {
        return (HomeMenu)Enum.valueOf(HomeMenu.class, s);
    }

    public static HomeMenu[] values() {
        return (HomeMenu[])HomeMenu.$VALUES.clone();
    }
}

