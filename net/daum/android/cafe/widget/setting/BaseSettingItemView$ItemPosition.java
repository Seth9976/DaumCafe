package net.daum.android.cafe.widget.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/widget/setting/BaseSettingItemView$ItemPosition;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "Top", "Inner", "Bottom", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BaseSettingItemView.ItemPosition extends Enum {
    private static final a $ENTRIES;
    private static final BaseSettingItemView.ItemPosition[] $VALUES;
    public static final enum BaseSettingItemView.ItemPosition Bottom;
    public static final enum BaseSettingItemView.ItemPosition Inner;
    public static final enum BaseSettingItemView.ItemPosition Top;
    private final int type;

    private static final BaseSettingItemView.ItemPosition[] $values() [...] // Inlined contents

    static {
        BaseSettingItemView.ItemPosition.Top = new BaseSettingItemView.ItemPosition("Top", 0, 0);
        BaseSettingItemView.ItemPosition.Inner = new BaseSettingItemView.ItemPosition("Inner", 1, 1);
        BaseSettingItemView.ItemPosition.Bottom = new BaseSettingItemView.ItemPosition("Bottom", 2, 2);
        BaseSettingItemView.ItemPosition[] arr_baseSettingItemView$ItemPosition = {BaseSettingItemView.ItemPosition.Top, BaseSettingItemView.ItemPosition.Inner, BaseSettingItemView.ItemPosition.Bottom};
        BaseSettingItemView.ItemPosition.$VALUES = arr_baseSettingItemView$ItemPosition;
        A.checkNotNullParameter(arr_baseSettingItemView$ItemPosition, "entries");
        BaseSettingItemView.ItemPosition.$ENTRIES = new EnumEntriesList(arr_baseSettingItemView$ItemPosition);
    }

    private BaseSettingItemView.ItemPosition(String s, int v, int v1) {
        super(s, v);
        this.type = v1;
    }

    public static a getEntries() {
        return BaseSettingItemView.ItemPosition.$ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BaseSettingItemView.ItemPosition valueOf(String s) {
        return (BaseSettingItemView.ItemPosition)Enum.valueOf(BaseSettingItemView.ItemPosition.class, s);
    }

    public static BaseSettingItemView.ItemPosition[] values() {
        return (BaseSettingItemView.ItemPosition[])BaseSettingItemView.ItemPosition.$VALUES.clone();
    }
}

