package net.daum.android.cafe.activity.myfeed.subscribe.entity;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import qa.b;
import qa.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001A\u00020\nJ\u0006\u0010\u000B\u001A\u00020\nJ\u0006\u0010\f\u001A\u00020\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/FilterType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "KEYWORD", "HOTPLE", "BOARD", "FRIEND", "isDefault", "", "isKeyword", "toCategory", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FilterType extends Enum {
    private static final a $ENTRIES;
    private static final FilterType[] $VALUES;
    public static final enum FilterType BOARD;
    public static final b Companion;
    public static final enum FilterType DEFAULT;
    public static final enum FilterType FRIEND;
    public static final enum FilterType HOTPLE;
    public static final enum FilterType KEYWORD;

    private static final FilterType[] $values() [...] // Inlined contents

    static {
        FilterType.DEFAULT = new FilterType("DEFAULT", 0);
        FilterType.KEYWORD = new FilterType("KEYWORD", 1);
        FilterType.HOTPLE = new FilterType("HOTPLE", 2);
        FilterType.BOARD = new FilterType("BOARD", 3);
        FilterType.FRIEND = new FilterType("FRIEND", 4);
        FilterType[] arr_filterType = {FilterType.DEFAULT, FilterType.KEYWORD, FilterType.HOTPLE, FilterType.BOARD, FilterType.FRIEND};
        FilterType.$VALUES = arr_filterType;
        A.checkNotNullParameter(arr_filterType, "entries");
        FilterType.$ENTRIES = new EnumEntriesList(arr_filterType);
        FilterType.Companion = new b(null);
    }

    private FilterType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FilterType.$ENTRIES;
    }

    public final boolean isDefault() {
        return this == FilterType.DEFAULT;
    }

    public final boolean isKeyword() {
        return this == FilterType.KEYWORD;
    }

    public final String toCategory() {
        switch(c.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return "";
            }
            case 2: {
                return "KEYWORD";
            }
            case 3: {
                return "HOTARTICLE";
            }
            case 4: {
                return "BOARD";
            }
            case 5: {
                return "USER";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static FilterType valueOf(String s) {
        return (FilterType)Enum.valueOf(FilterType.class, s);
    }

    public static FilterType[] values() {
        return (FilterType[])FilterType.$VALUES.clone();
    }
}

