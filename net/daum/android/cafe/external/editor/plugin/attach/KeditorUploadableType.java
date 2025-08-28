package net.daum.android.cafe.external.editor.plugin.attach;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorUploadableType;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "VIDEO", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KeditorUploadableType extends Enum {
    private static final a $ENTRIES;
    private static final KeditorUploadableType[] $VALUES;
    public static final enum KeditorUploadableType IMAGE;
    public static final enum KeditorUploadableType VIDEO;

    private static final KeditorUploadableType[] $values() [...] // Inlined contents

    static {
        KeditorUploadableType.IMAGE = new KeditorUploadableType("IMAGE", 0);
        KeditorUploadableType.VIDEO = new KeditorUploadableType("VIDEO", 1);
        KeditorUploadableType[] arr_keditorUploadableType = {KeditorUploadableType.IMAGE, KeditorUploadableType.VIDEO};
        KeditorUploadableType.$VALUES = arr_keditorUploadableType;
        A.checkNotNullParameter(arr_keditorUploadableType, "entries");
        KeditorUploadableType.$ENTRIES = new EnumEntriesList(arr_keditorUploadableType);
    }

    private KeditorUploadableType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return KeditorUploadableType.$ENTRIES;
    }

    public static KeditorUploadableType valueOf(String s) {
        return (KeditorUploadableType)Enum.valueOf(KeditorUploadableType.class, s);
    }

    public static KeditorUploadableType[] values() {
        return (KeditorUploadableType[])KeditorUploadableType.$VALUES.clone();
    }
}

