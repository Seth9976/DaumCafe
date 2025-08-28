package androidx.room;

import kotlin.jvm.internal.A;

public final class b0 {
    public static final String CREATE_QUERY = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
    public static final String DEFAULT_ID = "42";
    public static final b0 INSTANCE = null;
    public static final String NAME = "room_master_table";
    public static final String READ_QUERY = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";
    public static final String TABLE_NAME = "room_master_table";

    static {
        b0.INSTANCE = new b0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final String createInsertQuery(String s) {
        A.checkNotNullParameter(s, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'" + s + "\')";
    }
}

