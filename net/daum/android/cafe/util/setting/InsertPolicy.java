package net.daum.android.cafe.util.setting;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/util/setting/InsertPolicy;", "", "<init>", "(Ljava/lang/String;I)V", "DROP_OLDEST", "DROP_LATEST", "FAILURE_ON_LIMIT", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class InsertPolicy extends Enum {
    private static final a $ENTRIES;
    private static final InsertPolicy[] $VALUES;
    public static final enum InsertPolicy DROP_LATEST;
    public static final enum InsertPolicy DROP_OLDEST;
    public static final enum InsertPolicy FAILURE_ON_LIMIT;

    private static final InsertPolicy[] $values() [...] // Inlined contents

    static {
        InsertPolicy.DROP_OLDEST = new InsertPolicy("DROP_OLDEST", 0);
        InsertPolicy.DROP_LATEST = new InsertPolicy("DROP_LATEST", 1);
        InsertPolicy.FAILURE_ON_LIMIT = new InsertPolicy("FAILURE_ON_LIMIT", 2);
        InsertPolicy[] arr_insertPolicy = {InsertPolicy.DROP_OLDEST, InsertPolicy.DROP_LATEST, InsertPolicy.FAILURE_ON_LIMIT};
        InsertPolicy.$VALUES = arr_insertPolicy;
        A.checkNotNullParameter(arr_insertPolicy, "entries");
        InsertPolicy.$ENTRIES = new EnumEntriesList(arr_insertPolicy);
    }

    private InsertPolicy(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return InsertPolicy.$ENTRIES;
    }

    public static InsertPolicy valueOf(String s) {
        return (InsertPolicy)Enum.valueOf(InsertPolicy.class, s);
    }

    public static InsertPolicy[] values() {
        return (InsertPolicy[])InsertPolicy.$VALUES.clone();
    }
}

