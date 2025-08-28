package u3;

import android.database.sqlite.SQLiteDatabase;

public interface a {
    public static final String TABLE_PREFIX = "ExoPlayer";

    SQLiteDatabase getReadableDatabase();

    SQLiteDatabase getWritableDatabase();
}

