package u3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import jeb.synthetic.TWR;

public abstract class c {
    public static final int FEATURE_CACHE_CONTENT_METADATA = 1;
    public static final int FEATURE_CACHE_FILE_METADATA = 2;
    public static final int FEATURE_OFFLINE = 0;
    public static final int VERSION_UNSET = -1;

    public static int getVersion(SQLiteDatabase sQLiteDatabase0, int v, String s) {
        int v1;
        try {
            if(Long.compare(DatabaseUtils.queryNumEntries(sQLiteDatabase0, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}), 0L) <= 0) {
                return -1;
            }
            Cursor cursor0 = sQLiteDatabase0.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(v), s}, null, null, null);
            try {
                if(cursor0.getCount() != 0) {
                    cursor0.moveToNext();
                    v1 = cursor0.getInt(0);
                    goto label_10;
                }
                goto label_12;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        label_10:
            cursor0.close();
            return v1;
        label_12:
            cursor0.close();
            return -1;
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
    }

    public static void removeVersion(SQLiteDatabase sQLiteDatabase0, int v, String s) {
        try {
            if(DatabaseUtils.queryNumEntries(sQLiteDatabase0, "sqlite_master", "tbl_name = ?", new String[]{"ExoPlayerVersions"}) <= 0L) {
                return;
            }
            sQLiteDatabase0.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(v), s});
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
    }

    public static void setVersion(SQLiteDatabase sQLiteDatabase0, int v, String s, int v1) {
        try {
            sQLiteDatabase0.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues0 = new ContentValues();
            contentValues0.put("feature", v);
            contentValues0.put("instance_uid", s);
            contentValues0.put("version", v1);
            sQLiteDatabase0.replaceOrThrow("ExoPlayerVersions", null, contentValues0);
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
    }
}

