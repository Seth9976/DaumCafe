package com.kakao.kandinsky.mosaic;

import com.kakao.feature.mosaic.R.drawable;
import com.kakao.feature.mosaic.R.string;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001B\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/mosaic/BlurMenu;", "", "titleResId", "", "iconResId", "(Ljava/lang/String;III)V", "getIconResId", "()I", "getTitleResId", "Circle", "Rectangle", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BlurMenu extends Enum {
    private static final a $ENTRIES;
    private static final BlurMenu[] $VALUES;
    public static final enum BlurMenu Circle;
    public static final enum BlurMenu Rectangle;
    private final int iconResId;
    private final int titleResId;

    private static final BlurMenu[] $values() [...] // Inlined contents

    static {
        BlurMenu.Circle = new BlurMenu("Circle", 0, string.menu_circle, drawable.icon_circle);
        BlurMenu.Rectangle = new BlurMenu("Rectangle", 1, string.menu_rectangle, drawable.icon_rectangle);
        BlurMenu[] arr_blurMenu = {BlurMenu.Circle, BlurMenu.Rectangle};
        BlurMenu.$VALUES = arr_blurMenu;
        A.checkNotNullParameter(arr_blurMenu, "entries");
        BlurMenu.$ENTRIES = new EnumEntriesList(arr_blurMenu);
    }

    private BlurMenu(String s, int v, int v1, int v2) {
        super(s, v);
        this.titleResId = v1;
        this.iconResId = v2;
    }

    public static a getEntries() {
        return BlurMenu.$ENTRIES;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public static BlurMenu valueOf(String s) {
        return (BlurMenu)Enum.valueOf(BlurMenu.class, s);
    }

    public static BlurMenu[] values() {
        return (BlurMenu[])BlurMenu.$VALUES.clone();
    }
}

