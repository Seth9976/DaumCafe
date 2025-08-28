package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/room/FtsOptions$Order", "", "Landroidx/room/FtsOptions$Order;", "<init>", "(Ljava/lang/String;I)V", "ASC", "DESC", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class FtsOptions.Order extends Enum {
    private static final a $ENTRIES;
    private static final FtsOptions.Order[] $VALUES;
    public static final enum FtsOptions.Order ASC;
    public static final enum FtsOptions.Order DESC;

    private static final FtsOptions.Order[] $values() [...] // Inlined contents

    static {
        FtsOptions.Order.ASC = new FtsOptions.Order("ASC", 0);
        FtsOptions.Order.DESC = new FtsOptions.Order("DESC", 1);
        FtsOptions.Order[] arr_ftsOptions$Order = {FtsOptions.Order.ASC, FtsOptions.Order.DESC};
        FtsOptions.Order.$VALUES = arr_ftsOptions$Order;
        A.checkNotNullParameter(arr_ftsOptions$Order, "entries");
        FtsOptions.Order.$ENTRIES = new EnumEntriesList(arr_ftsOptions$Order);
    }

    private FtsOptions.Order(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FtsOptions.Order.$ENTRIES;
    }

    public static FtsOptions.Order valueOf(String s) {
        return (FtsOptions.Order)Enum.valueOf(FtsOptions.Order.class, s);
    }

    public static FtsOptions.Order[] values() {
        return (FtsOptions.Order[])FtsOptions.Order.$VALUES.clone();
    }
}

