package com.kakao.kandinsky.filter.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "", "(Ljava/lang/String;I)V", "Filter", "Effect", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FeatureMenu extends Enum {
    private static final a $ENTRIES;
    private static final FeatureMenu[] $VALUES;
    public static final enum FeatureMenu Effect;
    public static final enum FeatureMenu Filter;

    private static final FeatureMenu[] $values() [...] // Inlined contents

    static {
        FeatureMenu.Filter = new FeatureMenu("Filter", 0);
        FeatureMenu.Effect = new FeatureMenu("Effect", 1);
        FeatureMenu[] arr_featureMenu = {FeatureMenu.Filter, FeatureMenu.Effect};
        FeatureMenu.$VALUES = arr_featureMenu;
        A.checkNotNullParameter(arr_featureMenu, "entries");
        FeatureMenu.$ENTRIES = new EnumEntriesList(arr_featureMenu);
    }

    private FeatureMenu(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FeatureMenu.$ENTRIES;
    }

    public static FeatureMenu valueOf(String s) {
        return (FeatureMenu)Enum.valueOf(FeatureMenu.class, s);
    }

    public static FeatureMenu[] values() {
        return (FeatureMenu[])FeatureMenu.$VALUES.clone();
    }
}

