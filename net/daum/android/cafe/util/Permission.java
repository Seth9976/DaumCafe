package net.daum.android.cafe.util;

import android.os.Build.VERSION;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001A\u0004\b\u0007\u0010\bj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/util/Permission;", "", "value", "", "", "<init>", "(Ljava/lang/String;I[Ljava/lang/String;)V", "getValue", "()[Ljava/lang/String;", "[Ljava/lang/String;", "READ_WRITE_SHARED_STORAGE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Permission extends Enum {
    private static final a $ENTRIES;
    private static final Permission[] $VALUES;
    public static final enum Permission READ_WRITE_SHARED_STORAGE;
    private final String[] value;

    private static final Permission[] $values() [...] // Inlined contents

    static {
        Permission.READ_WRITE_SHARED_STORAGE = new Permission("READ_WRITE_SHARED_STORAGE", 0, (Build.VERSION.SDK_INT >= 30 ? new String[0] : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}));
        Permission[] arr_permission = {Permission.READ_WRITE_SHARED_STORAGE};
        Permission.$VALUES = arr_permission;
        Permission.$ENTRIES = new EnumEntriesList(arr_permission);
    }

    private Permission(String s, int v, String[] arr_s) {
        super(s, v);
        this.value = arr_s;
    }

    public static a getEntries() {
        return Permission.$ENTRIES;
    }

    public final String[] getValue() {
        return this.value;
    }

    public static Permission valueOf(String s) {
        return (Permission)Enum.valueOf(Permission.class, s);
    }

    public static Permission[] values() {
        return (Permission[])Permission.$VALUES.clone();
    }
}

