package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\t\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000Bj\u0002\b\f¨\u0006\r"}, d2 = {"androidx/room/RoomDatabase$JournalMode", "", "Landroidx/room/RoomDatabase$JournalMode;", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "resolve$room_runtime_release", "(Landroid/content/Context;)Landroidx/room/RoomDatabase$JournalMode;", "resolve", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class RoomDatabase.JournalMode extends Enum {
    private static final a $ENTRIES;
    private static final RoomDatabase.JournalMode[] $VALUES;
    public static final enum RoomDatabase.JournalMode AUTOMATIC;
    public static final enum RoomDatabase.JournalMode TRUNCATE;
    public static final enum RoomDatabase.JournalMode WRITE_AHEAD_LOGGING;

    private static final RoomDatabase.JournalMode[] $values() [...] // Inlined contents

    static {
        RoomDatabase.JournalMode.AUTOMATIC = new RoomDatabase.JournalMode("AUTOMATIC", 0);
        RoomDatabase.JournalMode.TRUNCATE = new RoomDatabase.JournalMode("TRUNCATE", 1);
        RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING = new RoomDatabase.JournalMode("WRITE_AHEAD_LOGGING", 2);
        RoomDatabase.JournalMode[] arr_roomDatabase$JournalMode = {RoomDatabase.JournalMode.AUTOMATIC, RoomDatabase.JournalMode.TRUNCATE, RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING};
        RoomDatabase.JournalMode.$VALUES = arr_roomDatabase$JournalMode;
        A.checkNotNullParameter(arr_roomDatabase$JournalMode, "entries");
        RoomDatabase.JournalMode.$ENTRIES = new EnumEntriesList(arr_roomDatabase$JournalMode);
    }

    private RoomDatabase.JournalMode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return RoomDatabase.JournalMode.$ENTRIES;
    }

    public final RoomDatabase.JournalMode resolve$room_runtime_release(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(this != RoomDatabase.JournalMode.AUTOMATIC) {
            return this;
        }
        Object object0 = context0.getSystemService("activity");
        ActivityManager activityManager0 = object0 instanceof ActivityManager ? ((ActivityManager)object0) : null;
        return activityManager0 == null || activityManager0.isLowRamDevice() ? RoomDatabase.JournalMode.TRUNCATE : RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING;
    }

    public static RoomDatabase.JournalMode valueOf(String s) {
        return (RoomDatabase.JournalMode)Enum.valueOf(RoomDatabase.JournalMode.class, s);
    }

    public static RoomDatabase.JournalMode[] values() {
        return (RoomDatabase.JournalMode[])RoomDatabase.JournalMode.$VALUES.clone();
    }
}

