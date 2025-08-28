package kotlinx.android.extensions;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lkotlinx/android/extensions/CacheImplementation;", "", "<init>", "(Ljava/lang/String;I)V", "SPARSE_ARRAY", "HASH_MAP", "NO_CACHE", "Companion", "kotlin-android-extensions-runtime"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CacheImplementation extends Enum {
    private static final a $ENTRIES;
    private static final CacheImplementation[] $VALUES;
    public static final C8.a Companion;
    private static final CacheImplementation DEFAULT;
    public static final enum CacheImplementation HASH_MAP;
    public static final enum CacheImplementation NO_CACHE;
    public static final enum CacheImplementation SPARSE_ARRAY;

    private static final CacheImplementation[] $values() [...] // Inlined contents

    static {
        CacheImplementation.SPARSE_ARRAY = new CacheImplementation("SPARSE_ARRAY", 0);
        CacheImplementation.HASH_MAP = new CacheImplementation("HASH_MAP", 1);
        CacheImplementation.NO_CACHE = new CacheImplementation("NO_CACHE", 2);
        CacheImplementation[] arr_cacheImplementation = {CacheImplementation.SPARSE_ARRAY, CacheImplementation.HASH_MAP, CacheImplementation.NO_CACHE};
        CacheImplementation.$VALUES = arr_cacheImplementation;
        A.checkNotNullParameter(arr_cacheImplementation, "entries");
        CacheImplementation.$ENTRIES = new EnumEntriesList(arr_cacheImplementation);
        CacheImplementation.Companion = new C8.a(null);
        CacheImplementation.DEFAULT = CacheImplementation.HASH_MAP;
    }

    private CacheImplementation(String s, int v) {
        super(s, v);
    }

    public static final CacheImplementation access$getDEFAULT$cp() {
        return CacheImplementation.DEFAULT;
    }

    public static a getEntries() {
        return CacheImplementation.$ENTRIES;
    }

    public static CacheImplementation valueOf(String s) {
        return (CacheImplementation)Enum.valueOf(CacheImplementation.class, s);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[])CacheImplementation.$VALUES.clone();
    }
}

