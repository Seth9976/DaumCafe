package coil.request;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcoil/request/CachePolicy;", "", "readEnabled", "", "writeEnabled", "(Ljava/lang/String;IZZ)V", "getReadEnabled", "()Z", "getWriteEnabled", "ENABLED", "READ_ONLY", "WRITE_ONLY", "DISABLED", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CachePolicy extends Enum {
    private static final a $ENTRIES;
    private static final CachePolicy[] $VALUES;
    public static final enum CachePolicy DISABLED;
    public static final enum CachePolicy ENABLED;
    public static final enum CachePolicy READ_ONLY;
    public static final enum CachePolicy WRITE_ONLY;
    private final boolean readEnabled;
    private final boolean writeEnabled;

    private static final CachePolicy[] $values() [...] // Inlined contents

    static {
        CachePolicy.ENABLED = new CachePolicy("ENABLED", 0, true, true);
        CachePolicy.READ_ONLY = new CachePolicy("READ_ONLY", 1, true, false);
        CachePolicy.WRITE_ONLY = new CachePolicy("WRITE_ONLY", 2, false, true);
        CachePolicy.DISABLED = new CachePolicy("DISABLED", 3, false, false);
        CachePolicy[] arr_cachePolicy = {CachePolicy.ENABLED, CachePolicy.READ_ONLY, CachePolicy.WRITE_ONLY, CachePolicy.DISABLED};
        CachePolicy.$VALUES = arr_cachePolicy;
        A.checkNotNullParameter(arr_cachePolicy, "entries");
        CachePolicy.$ENTRIES = new EnumEntriesList(arr_cachePolicy);
    }

    private CachePolicy(String s, int v, boolean z, boolean z1) {
        super(s, v);
        this.readEnabled = z;
        this.writeEnabled = z1;
    }

    public static a getEntries() {
        return CachePolicy.$ENTRIES;
    }

    public final boolean getReadEnabled() {
        return this.readEnabled;
    }

    public final boolean getWriteEnabled() {
        return this.writeEnabled;
    }

    public static CachePolicy valueOf(String s) {
        return (CachePolicy)Enum.valueOf(CachePolicy.class, s);
    }

    public static CachePolicy[] values() {
        return (CachePolicy[])CachePolicy.$VALUES.clone();
    }
}

