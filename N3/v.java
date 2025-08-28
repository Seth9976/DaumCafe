package n3;

import B.e;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

public final class v extends SQLiteOpenHelper {
    public final int b;
    public boolean c;
    public static final String d;
    public static final int e;
    public static final List f;

    static {
        v.d = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";
        v.e = 5;
        v.f = Arrays.asList(new u[]{new t(0), new t(1), new t(2), new t(3), new t(4)});
    }

    public v(Context context0, String s, int v) {
        super(context0, s, null, v);
        this.c = false;
        this.b = v;
    }

    public static void a(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        List list0 = v.f;
        if(v1 <= list0.size()) {
            while(v < v1) {
                ((u)list0.get(v)).upgrade(sQLiteDatabase0);
                ++v;
            }
            return;
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "Migration from ", " to ", " was requested, but cannot be performed. Only ");
        stringBuilder0.append(list0.size());
        stringBuilder0.append(" migrations are provided");
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase0) {
        this.c = true;
        sQLiteDatabase0.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase0.setForeignKeyConstraintsEnabled(true);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
        if(!this.c) {
            this.onConfigure(sQLiteDatabase0);
        }
        v.a(sQLiteDatabase0, 0, this.b);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        sQLiteDatabase0.execSQL("DROP TABLE events");
        sQLiteDatabase0.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase0.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        if(!this.c) {
            this.onConfigure(sQLiteDatabase0);
        }
        v.a(sQLiteDatabase0, 0, v1);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase0) {
        if(!this.c) {
            this.onConfigure(sQLiteDatabase0);
        }
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        if(!this.c) {
            this.onConfigure(sQLiteDatabase0);
        }
        v.a(sQLiteDatabase0, v, v1);
    }
}

