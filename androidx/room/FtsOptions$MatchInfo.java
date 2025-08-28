package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/room/FtsOptions$MatchInfo", "", "Landroidx/room/FtsOptions$MatchInfo;", "<init>", "(Ljava/lang/String;I)V", "FTS3", "FTS4", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class FtsOptions.MatchInfo extends Enum {
    private static final a $ENTRIES;
    private static final FtsOptions.MatchInfo[] $VALUES;
    public static final enum FtsOptions.MatchInfo FTS3;
    public static final enum FtsOptions.MatchInfo FTS4;

    private static final FtsOptions.MatchInfo[] $values() [...] // Inlined contents

    static {
        FtsOptions.MatchInfo.FTS3 = new FtsOptions.MatchInfo("FTS3", 0);
        FtsOptions.MatchInfo.FTS4 = new FtsOptions.MatchInfo("FTS4", 1);
        FtsOptions.MatchInfo[] arr_ftsOptions$MatchInfo = {FtsOptions.MatchInfo.FTS3, FtsOptions.MatchInfo.FTS4};
        FtsOptions.MatchInfo.$VALUES = arr_ftsOptions$MatchInfo;
        A.checkNotNullParameter(arr_ftsOptions$MatchInfo, "entries");
        FtsOptions.MatchInfo.$ENTRIES = new EnumEntriesList(arr_ftsOptions$MatchInfo);
    }

    private FtsOptions.MatchInfo(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FtsOptions.MatchInfo.$ENTRIES;
    }

    public static FtsOptions.MatchInfo valueOf(String s) {
        return (FtsOptions.MatchInfo)Enum.valueOf(FtsOptions.MatchInfo.class, s);
    }

    public static FtsOptions.MatchInfo[] values() {
        return (FtsOptions.MatchInfo[])FtsOptions.MatchInfo.$VALUES.clone();
    }
}

