package net.daum.android.cafe.db.history.visit;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/db/history/visit/VisitLogType;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "CAFE_FOLDER", "CAFE_ARTICLE", "TABLE", "TABLE_POST", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class VisitLogType extends Enum {
    private static final a $ENTRIES;
    private static final VisitLogType[] $VALUES;
    public static final enum VisitLogType CAFE;
    public static final enum VisitLogType CAFE_ARTICLE;
    public static final enum VisitLogType CAFE_FOLDER;
    public static final enum VisitLogType TABLE;
    public static final enum VisitLogType TABLE_POST;

    private static final VisitLogType[] $values() [...] // Inlined contents

    static {
        VisitLogType.CAFE = new VisitLogType("CAFE", 0);
        VisitLogType.CAFE_FOLDER = new VisitLogType("CAFE_FOLDER", 1);
        VisitLogType.CAFE_ARTICLE = new VisitLogType("CAFE_ARTICLE", 2);
        VisitLogType.TABLE = new VisitLogType("TABLE", 3);
        VisitLogType.TABLE_POST = new VisitLogType("TABLE_POST", 4);
        VisitLogType[] arr_visitLogType = {VisitLogType.CAFE, VisitLogType.CAFE_FOLDER, VisitLogType.CAFE_ARTICLE, VisitLogType.TABLE, VisitLogType.TABLE_POST};
        VisitLogType.$VALUES = arr_visitLogType;
        A.checkNotNullParameter(arr_visitLogType, "entries");
        VisitLogType.$ENTRIES = new EnumEntriesList(arr_visitLogType);
    }

    private VisitLogType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return VisitLogType.$ENTRIES;
    }

    public static VisitLogType valueOf(String s) {
        return (VisitLogType)Enum.valueOf(VisitLogType.class, s);
    }

    public static VisitLogType[] values() {
        return (VisitLogType[])VisitLogType.$VALUES.clone();
    }
}

