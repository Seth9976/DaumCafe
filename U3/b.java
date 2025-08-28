package u3;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import j4.v;
import jeb.synthetic.TWR;

public final class b extends SQLiteOpenHelper implements a {
    public static final String DATABASE_NAME = "exoplayer_internal.db";

    public b(Context context0) {
        super(context0.getApplicationContext(), "exoplayer_internal.db", null, 1);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        Cursor cursor0 = sQLiteDatabase0.query("sqlite_master", new String[]{"type", "name"}, null, null, null, null, null);
        try {
            while(cursor0.moveToNext()) {
                String s = cursor0.getString(0);
                String s1 = cursor0.getString(1);
                if(!"sqlite_sequence".equals(s1)) {
                    String s2 = "DROP " + s + " IF EXISTS " + s1;
                    try {
                        sQLiteDatabase0.execSQL(s2);
                    }
                    catch(SQLException sQLException0) {
                        v.e("ExoDatabaseProvider", "Error executing " + s2, sQLException0);
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

