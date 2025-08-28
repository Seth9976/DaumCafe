package net.daum.android.cafe.db.history.visit;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/db/history/visit/VisitActionType;", "", "<init>", "(Ljava/lang/String;I)V", "VIEW", "ARTICLE_READ", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class VisitActionType extends Enum {
    private static final a $ENTRIES;
    private static final VisitActionType[] $VALUES;
    public static final enum VisitActionType ARTICLE_READ;
    public static final enum VisitActionType VIEW;

    private static final VisitActionType[] $values() [...] // Inlined contents

    static {
        VisitActionType.VIEW = new VisitActionType("VIEW", 0);
        VisitActionType.ARTICLE_READ = new VisitActionType("ARTICLE_READ", 1);
        VisitActionType[] arr_visitActionType = {VisitActionType.VIEW, VisitActionType.ARTICLE_READ};
        VisitActionType.$VALUES = arr_visitActionType;
        A.checkNotNullParameter(arr_visitActionType, "entries");
        VisitActionType.$ENTRIES = new EnumEntriesList(arr_visitActionType);
    }

    private VisitActionType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return VisitActionType.$ENTRIES;
    }

    public static VisitActionType valueOf(String s) {
        return (VisitActionType)Enum.valueOf(VisitActionType.class, s);
    }

    public static VisitActionType[] values() {
        return (VisitActionType[])VisitActionType.$VALUES.clone();
    }
}

