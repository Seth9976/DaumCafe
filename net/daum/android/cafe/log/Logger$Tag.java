package net.daum.android.cafe.log;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/log/Logger$Tag;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "DEFAULT", "LIFE_CYCLE", "API", "CIPHER", "EXCEPTION", "TIARA", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Logger.Tag extends Enum {
    private static final a $ENTRIES;
    private static final Logger.Tag[] $VALUES;
    public static final enum Logger.Tag API;
    public static final enum Logger.Tag CIPHER;
    public static final enum Logger.Tag DEFAULT;
    public static final enum Logger.Tag EXCEPTION;
    public static final enum Logger.Tag LIFE_CYCLE;
    public static final enum Logger.Tag TIARA;
    private final String tag;

    private static final Logger.Tag[] $values() [...] // Inlined contents

    static {
        Logger.Tag.DEFAULT = new Logger.Tag("DEFAULT", 0, "daumcafe");
        Logger.Tag.LIFE_CYCLE = new Logger.Tag("LIFE_CYCLE", 1, "lifecycle");
        Logger.Tag.API = new Logger.Tag("API", 2, "API");
        Logger.Tag.CIPHER = new Logger.Tag("CIPHER", 3, "CIPHER");
        Logger.Tag.EXCEPTION = new Logger.Tag("EXCEPTION", 4, "exception");
        Logger.Tag.TIARA = new Logger.Tag("TIARA", 5, "tiara");
        Logger.Tag[] arr_logger$Tag = {Logger.Tag.DEFAULT, Logger.Tag.LIFE_CYCLE, Logger.Tag.API, Logger.Tag.CIPHER, Logger.Tag.EXCEPTION, Logger.Tag.TIARA};
        Logger.Tag.$VALUES = arr_logger$Tag;
        A.checkNotNullParameter(arr_logger$Tag, "entries");
        Logger.Tag.$ENTRIES = new EnumEntriesList(arr_logger$Tag);
    }

    private Logger.Tag(String s, int v, String s1) {
        super(s, v);
        this.tag = s1;
    }

    public static a getEntries() {
        return Logger.Tag.$ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static Logger.Tag valueOf(String s) {
        return (Logger.Tag)Enum.valueOf(Logger.Tag.class, s);
    }

    public static Logger.Tag[] values() {
        return (Logger.Tag[])Logger.Tag.$VALUES.clone();
    }
}

