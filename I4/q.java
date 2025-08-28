package i4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.google.android.exoplayer2.database.DatabaseIOException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.HashMap;
import jeb.synthetic.TWR;
import u3.a;
import u3.c;

public final class q implements s {
    public final a a;
    public final SparseArray b;
    public String c;
    public String d;
    public static final String[] e;

    static {
        q.e = new String[]{"id", "key", "metadata"};
    }

    public q(a a0) {
        super();
        this.a = a0;
        this.b = new SparseArray();
    }

    public final void a(SQLiteDatabase sQLiteDatabase0, p p0) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        t.b(p0.getMetadata(), new DataOutputStream(byteArrayOutputStream0));
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("id", p0.id);
        contentValues0.put("key", p0.key);
        contentValues0.put("metadata", arr_b);
        sQLiteDatabase0.replaceOrThrow(this.d, null, contentValues0);
    }

    public static void b(a a0, String s) {
        SQLiteDatabase sQLiteDatabase0;
        try {
            sQLiteDatabase0 = a0.getWritableDatabase();
            sQLiteDatabase0.beginTransactionNonExclusive();
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
        try {
            c.removeVersion(sQLiteDatabase0, 1, s);
            sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS " + ("ExoPlayerCacheIndex" + s));
            sQLiteDatabase0.setTransactionSuccessful();
            goto label_9;
        }
        catch(Throwable throwable0) {
            try {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            label_9:
                sQLiteDatabase0.endTransaction();
                return;
            }
            catch(SQLException sQLException0) {
            }
        }
        throw new DatabaseIOException(sQLException0);
    }

    public final void c(SQLiteDatabase sQLiteDatabase0) {
        c.setVersion(sQLiteDatabase0, 1, this.c, 1);
        sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS " + this.d);
        sQLiteDatabase0.execSQL("CREATE TABLE " + this.d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }

    public static void delete(a a0, long v) {
        q.b(a0, Long.toHexString(v));
    }

    @Override  // i4.s
    public void delete() {
        q.b(this.a, this.c);
    }

    @Override  // i4.s
    public boolean exists() {
        return c.getVersion(this.a.getReadableDatabase(), 1, this.c) != -1;
    }

    @Override  // i4.s
    public void initialize(long v) {
        String s = Long.toHexString(v);
        this.c = s;
        this.d = "ExoPlayerCacheIndex" + s;
    }

    @Override  // i4.s
    public void load(HashMap hashMap0, SparseArray sparseArray0) {
        Cursor cursor0;
        SQLiteDatabase sQLiteDatabase0;
        a a0 = this.a;
        j4.a.checkState(this.b.size() == 0);
        try {
            if(c.getVersion(a0.getReadableDatabase(), 1, this.c) != 1) {
                sQLiteDatabase0 = a0.getWritableDatabase();
                sQLiteDatabase0.beginTransactionNonExclusive();
                goto label_5;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_25;
        }
        try {
        label_5:
            this.c(sQLiteDatabase0);
            sQLiteDatabase0.setTransactionSuccessful();
            goto label_11;
        }
        catch(Throwable throwable0) {
            try {
                sQLiteDatabase0.endTransaction();
                throw throwable0;
            label_11:
                sQLiteDatabase0.endTransaction();
            label_12:
                cursor0 = a0.getReadableDatabase().query(this.d, q.e, null, null, null, null, null);
            }
            catch(SQLiteException sQLiteException0) {
                goto label_25;
            }
        }
        while(true) {
            try {
                if(!cursor0.moveToNext()) {
                    goto label_22;
                }
                p p0 = new p(cursor0.getInt(0), cursor0.getString(1), t.a(new DataInputStream(new ByteArrayInputStream(cursor0.getBlob(2)))));
                hashMap0.put(p0.key, p0);
                sparseArray0.put(p0.id, p0.key);
            }
            catch(Throwable throwable1) {
                try {
                    TWR.safeClose$NT(cursor0, throwable1);
                    throw throwable1;
                label_22:
                    cursor0.close();
                    return;
                }
                catch(SQLiteException sQLiteException0) {
                }
                break;
            }
        }
    label_25:
        hashMap0.clear();
        sparseArray0.clear();
        throw new DatabaseIOException(sQLiteException0);
    }

    @Override  // i4.s
    public void onRemove(p p0, boolean z) {
        SparseArray sparseArray0 = this.b;
        if(z) {
            sparseArray0.delete(p0.id);
            return;
        }
        sparseArray0.put(p0.id, null);
    }

    @Override  // i4.s
    public void onUpdate(p p0) {
        this.b.put(p0.id, p0);
    }

    @Override  // i4.s
    public void storeFully(HashMap hashMap0) {
        SQLiteDatabase sQLiteDatabase0;
        try {
            sQLiteDatabase0 = this.a.getWritableDatabase();
            sQLiteDatabase0.beginTransactionNonExclusive();
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
        try {
            this.c(sQLiteDatabase0);
            for(Object object0: hashMap0.values()) {
                this.a(sQLiteDatabase0, ((p)object0));
            }
            sQLiteDatabase0.setTransactionSuccessful();
            this.b.clear();
            goto label_14;
        }
        catch(Throwable throwable0) {
        }
        try {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        label_14:
            sQLiteDatabase0.endTransaction();
            return;
        }
        catch(SQLException sQLException0) {
        }
        throw new DatabaseIOException(sQLException0);
    }

    @Override  // i4.s
    public void storeIncremental(HashMap hashMap0) {
        SQLiteDatabase sQLiteDatabase0;
        SparseArray sparseArray0 = this.b;
        if(sparseArray0.size() == 0) {
            return;
        }
        try {
            sQLiteDatabase0 = this.a.getWritableDatabase();
            sQLiteDatabase0.beginTransactionNonExclusive();
        }
        catch(SQLException sQLException0) {
            throw new DatabaseIOException(sQLException0);
        }
        try {
            for(int v = 0; v < sparseArray0.size(); ++v) {
                p p0 = (p)sparseArray0.valueAt(v);
                if(p0 == null) {
                    String[] arr_s = {Integer.toString(sparseArray0.keyAt(v))};
                    sQLiteDatabase0.delete(this.d, "id = ?", arr_s);
                }
                else {
                    this.a(sQLiteDatabase0, p0);
                }
            }
            sQLiteDatabase0.setTransactionSuccessful();
            sparseArray0.clear();
            goto label_21;
        }
        catch(Throwable throwable0) {
        }
        try {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        label_21:
            sQLiteDatabase0.endTransaction();
            return;
        }
        catch(SQLException sQLException0) {
        }
        throw new DatabaseIOException(sQLException0);
    }
}

