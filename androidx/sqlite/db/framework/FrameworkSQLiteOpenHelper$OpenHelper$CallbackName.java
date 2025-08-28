package androidx.sqlite.db.framework;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"androidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName", "", "Landroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$CallbackName;", "<init>", "(Ljava/lang/String;I)V", "ON_CONFIGURE", "ON_CREATE", "ON_UPGRADE", "ON_DOWNGRADE", "ON_OPEN", "sqlite-framework_release"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class FrameworkSQLiteOpenHelper.OpenHelper.CallbackName extends Enum {
    private static final a $ENTRIES;
    private static final FrameworkSQLiteOpenHelper.OpenHelper.CallbackName[] $VALUES;
    public static final enum FrameworkSQLiteOpenHelper.OpenHelper.CallbackName ON_CONFIGURE;
    public static final enum FrameworkSQLiteOpenHelper.OpenHelper.CallbackName ON_CREATE;
    public static final enum FrameworkSQLiteOpenHelper.OpenHelper.CallbackName ON_DOWNGRADE;
    public static final enum FrameworkSQLiteOpenHelper.OpenHelper.CallbackName ON_OPEN;
    public static final enum FrameworkSQLiteOpenHelper.OpenHelper.CallbackName ON_UPGRADE;

    private static final FrameworkSQLiteOpenHelper.OpenHelper.CallbackName[] $values() [...] // Inlined contents

    static {
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CONFIGURE = new FrameworkSQLiteOpenHelper.OpenHelper.CallbackName("ON_CONFIGURE", 0);
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CREATE = new FrameworkSQLiteOpenHelper.OpenHelper.CallbackName("ON_CREATE", 1);
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_UPGRADE = new FrameworkSQLiteOpenHelper.OpenHelper.CallbackName("ON_UPGRADE", 2);
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_DOWNGRADE = new FrameworkSQLiteOpenHelper.OpenHelper.CallbackName("ON_DOWNGRADE", 3);
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_OPEN = new FrameworkSQLiteOpenHelper.OpenHelper.CallbackName("ON_OPEN", 4);
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName[] arr_frameworkSQLiteOpenHelper$OpenHelper$CallbackName = {FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CONFIGURE, FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_CREATE, FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_UPGRADE, FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_DOWNGRADE, FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.ON_OPEN};
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.$VALUES = arr_frameworkSQLiteOpenHelper$OpenHelper$CallbackName;
        A.checkNotNullParameter(arr_frameworkSQLiteOpenHelper$OpenHelper$CallbackName, "entries");
        FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.$ENTRIES = new EnumEntriesList(arr_frameworkSQLiteOpenHelper$OpenHelper$CallbackName);
    }

    private FrameworkSQLiteOpenHelper.OpenHelper.CallbackName(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.$ENTRIES;
    }

    public static FrameworkSQLiteOpenHelper.OpenHelper.CallbackName valueOf(String s) {
        return (FrameworkSQLiteOpenHelper.OpenHelper.CallbackName)Enum.valueOf(FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.class, s);
    }

    public static FrameworkSQLiteOpenHelper.OpenHelper.CallbackName[] values() {
        return (FrameworkSQLiteOpenHelper.OpenHelper.CallbackName[])FrameworkSQLiteOpenHelper.OpenHelper.CallbackName.$VALUES.clone();
    }
}

