package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void execPerConnectionSQL(SQLiteDatabase sQLiteDatabase0, String s, Object[] arr_object) {
        A.checkNotNullParameter(sQLiteDatabase0, "sQLiteDatabase");
        A.checkNotNullParameter(s, "sql");
        sQLiteDatabase0.execPerConnectionSQL(s, arr_object);
    }
}

