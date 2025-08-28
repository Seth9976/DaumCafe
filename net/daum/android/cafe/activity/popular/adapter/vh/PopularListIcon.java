package net.daum.android.cafe.activity.popular.adapter.vh;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\'\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/activity/popular/adapter/vh/PopularListIcon;", "", "title", "", "footer", "footerText", "<init>", "(Ljava/lang/String;IIII)V", "getTitle", "()I", "getFooter", "getFooterText", "CAFE_TYPE", "TABLE_TYPE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularListIcon extends Enum {
    private static final a $ENTRIES;
    private static final PopularListIcon[] $VALUES;
    public static final enum PopularListIcon CAFE_TYPE;
    public static final enum PopularListIcon TABLE_TYPE;
    private final int footer;
    private final int footerText;
    private final int title;

    private static final PopularListIcon[] $values() [...] // Inlined contents

    static {
        PopularListIcon.CAFE_TYPE = new PopularListIcon("CAFE_TYPE", 0, S0.ic_32_arrow_right, S0.ic_24_share, Z0.Popular_article_share);
        PopularListIcon.TABLE_TYPE = new PopularListIcon("TABLE_TYPE", 1, S0.ic_32_refresh, S0.ic_24_table, Z0.popular_article_list_table_footer);
        PopularListIcon[] arr_popularListIcon = {PopularListIcon.CAFE_TYPE, PopularListIcon.TABLE_TYPE};
        PopularListIcon.$VALUES = arr_popularListIcon;
        A.checkNotNullParameter(arr_popularListIcon, "entries");
        PopularListIcon.$ENTRIES = new EnumEntriesList(arr_popularListIcon);
    }

    private PopularListIcon(String s, int v, int v1, int v2, int v3) {
        super(s, v);
        this.title = v1;
        this.footer = v2;
        this.footerText = v3;
    }

    public static a getEntries() {
        return PopularListIcon.$ENTRIES;
    }

    public final int getFooter() {
        return this.footer;
    }

    public final int getFooterText() {
        return this.footerText;
    }

    public final int getTitle() {
        return this.title;
    }

    public static PopularListIcon valueOf(String s) {
        return (PopularListIcon)Enum.valueOf(PopularListIcon.class, s);
    }

    public static PopularListIcon[] values() {
        return (PopularListIcon[])PopularListIcon.$VALUES.clone();
    }
}

