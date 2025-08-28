package net.daum.android.cafe.widget.setting.general;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/widget/setting/general/BaseGeneralSettingItemView$ItemPosition;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "Top", "Inside", "Bottom", "Single", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BaseGeneralSettingItemView.ItemPosition extends Enum {
    private static final a $ENTRIES;
    private static final BaseGeneralSettingItemView.ItemPosition[] $VALUES;
    public static final enum BaseGeneralSettingItemView.ItemPosition Bottom;
    public static final enum BaseGeneralSettingItemView.ItemPosition Inside;
    public static final enum BaseGeneralSettingItemView.ItemPosition Single;
    public static final enum BaseGeneralSettingItemView.ItemPosition Top;
    private final int type;

    private static final BaseGeneralSettingItemView.ItemPosition[] $values() [...] // Inlined contents

    static {
        BaseGeneralSettingItemView.ItemPosition.Top = new BaseGeneralSettingItemView.ItemPosition("Top", 0, 0);
        BaseGeneralSettingItemView.ItemPosition.Inside = new BaseGeneralSettingItemView.ItemPosition("Inside", 1, 1);
        BaseGeneralSettingItemView.ItemPosition.Bottom = new BaseGeneralSettingItemView.ItemPosition("Bottom", 2, 2);
        BaseGeneralSettingItemView.ItemPosition.Single = new BaseGeneralSettingItemView.ItemPosition("Single", 3, 3);
        BaseGeneralSettingItemView.ItemPosition[] arr_baseGeneralSettingItemView$ItemPosition = {BaseGeneralSettingItemView.ItemPosition.Top, BaseGeneralSettingItemView.ItemPosition.Inside, BaseGeneralSettingItemView.ItemPosition.Bottom, BaseGeneralSettingItemView.ItemPosition.Single};
        BaseGeneralSettingItemView.ItemPosition.$VALUES = arr_baseGeneralSettingItemView$ItemPosition;
        A.checkNotNullParameter(arr_baseGeneralSettingItemView$ItemPosition, "entries");
        BaseGeneralSettingItemView.ItemPosition.$ENTRIES = new EnumEntriesList(arr_baseGeneralSettingItemView$ItemPosition);
    }

    private BaseGeneralSettingItemView.ItemPosition(String s, int v, int v1) {
        super(s, v);
        this.type = v1;
    }

    public static a getEntries() {
        return BaseGeneralSettingItemView.ItemPosition.$ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BaseGeneralSettingItemView.ItemPosition valueOf(String s) {
        return (BaseGeneralSettingItemView.ItemPosition)Enum.valueOf(BaseGeneralSettingItemView.ItemPosition.class, s);
    }

    public static BaseGeneralSettingItemView.ItemPosition[] values() {
        return (BaseGeneralSettingItemView.ItemPosition[])BaseGeneralSettingItemView.ItemPosition.$VALUES.clone();
    }
}

