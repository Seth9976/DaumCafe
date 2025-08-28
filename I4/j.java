package i4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import jeb.synthetic.TWR;
import u3.a;
import u3.c;

public final class j {
    public final a a;
    public String b;
    public static final String[] c;

    static {
        j.c = new String[]{"name", "length", "last_touch_timestamp"};
    }

    public j(a a0) {
        super();
        this.a = a0;
    }

    public static void delete(a a0, long v) {
        SQLiteDatabase sQLiteDatabase0;
        String s;
        try {
            s = Long.toHexString(v);
            sQLiteDatabase0 = a0.getWritableDatabase();
            sQLiteDatabase0.beginTransactionNonExclusive();
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
        try {
            c.removeVersion(sQLiteDatabase0, 2, s);
            sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS " + ("ExoPlayerCacheFileMetadata" + s));
            sQLiteDatabase0.setTransactionSuccessful();
            goto label_10;
        }
        catch(Throwable throwable0) {
            try {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            label_10:
                sQLiteDatabase0.endTransaction();
                return;
            }
            catch(SQLException sQLException0) {
            }
        }
        throw new DatabaseIOException(sQLException0);
    }

    public Map getAll() {
        Map map0;
        try {
            j4.a.checkNotNull(this.b);
            Cursor cursor0 = this.a.getReadableDatabase().query(this.b, j.c, null, null, null, null, null);
            try {
                map0 = new HashMap(cursor0.getCount());
                while(cursor0.moveToNext()) {
                    ((HashMap)map0).put(cursor0.getString(0), new i(cursor0.getLong(1), cursor0.getLong(2)));
                }
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
            cursor0.close();
            return map0;
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
    }

    public void initialize(long v) {
        SQLiteDatabase sQLiteDatabase0;
        String s;
        try {
            a a0 = this.a;
            s = Long.toHexString(v);
            this.b = "ExoPlayerCacheFileMetadata" + s;
            if(c.getVersion(a0.getReadableDatabase(), 2, s) == 1) {
                return;
            }
            sQLiteDatabase0 = a0.getWritableDatabase();
            sQLiteDatabase0.beginTransactionNonExclusive();
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
        try {
            c.setVersion(sQLiteDatabase0, 2, s, 1);
            sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS " + this.b);
            sQLiteDatabase0.execSQL("CREATE TABLE " + this.b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
            sQLiteDatabase0.setTransactionSuccessful();
            goto label_15;
        }
        catch(Throwable throwable0) {
            try {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            label_15:
                sQLiteDatabase0.endTransaction();
                return;
            }
            catch(SQLException sQLException0) {
            }
        }
        throw new DatabaseIOException(sQLException0);
    }

    public void remove(String s) {
        j4.a.checkNotNull(this.b);
        try {
            this.a.getWritableDatabase().delete(this.b, "name = ?", new String[]{s});
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
    }

    public void removeAll(Set set0) {
        SQLiteDatabase sQLiteDatabase0;
        j4.a.checkNotNull(this.b);
        try {
            sQLiteDatabase0 = this.a.getWritableDatabase();
            sQLiteDatabase0.beginTransactionNonExclusive();
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
        try {
            for(Object object0: set0) {
                sQLiteDatabase0.delete(this.b, "name = ?", new String[]{((String)object0)});
            }
            sQLiteDatabase0.setTransactionSuccessful();
            goto label_13;
        }
        catch(Throwable throwable0) {
        }
        try {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        label_13:
            sQLiteDatabase0.endTransaction();
            return;
        }
        catch(SQLException sQLException0) {
        }
        throw new DatabaseIOException(sQLException0);
    }

    public void set(String s, long v, long v1) {
        j4.a.checkNotNull(this.b);
        try {
            SQLiteDatabase sQLiteDatabase0 = this.a.getWritableDatabase();
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("name", s);
            contentValues0.put("length", v);
            contentValues0.put("last_touch_timestamp", v1);
            sQLiteDatabase0.replaceOrThrow(this.b, null, contentValues0);
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
    }
}

