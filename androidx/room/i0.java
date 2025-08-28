package androidx.room;

import C1.b;
import C1.d;
import C1.f;
import android.database.Cursor;
import androidx.room.driver.a;
import java.util.List;
import kotlin.io.c;
import kotlin.jvm.internal.A;

public final class i0 extends f {
    public static final f0 Companion;
    public j a;
    public final List b;
    public final g0 c;
    public final String d;
    public final String e;

    static {
        i0.Companion = new f0(null);
    }

    public i0(j j0, g0 g00, String s) {
        A.checkNotNullParameter(j0, "configuration");
        A.checkNotNullParameter(g00, "delegate");
        A.checkNotNullParameter(s, "legacyHash");
        this(j0, g00, "", s);
    }

    public i0(j j0, g0 g00, String s, String s1) {
        A.checkNotNullParameter(j0, "configuration");
        A.checkNotNullParameter(g00, "delegate");
        A.checkNotNullParameter(s, "identityHash");
        A.checkNotNullParameter(s1, "legacyHash");
        super(g00.version);
        this.b = j0.callbacks;
        this.a = j0;
        this.c = g00;
        this.d = s;
        this.e = s1;
    }

    @Override  // C1.f
    public void onConfigure(d d0) {
        A.checkNotNullParameter(d0, "db");
        super.onConfigure(d0);
    }

    @Override  // C1.f
    public void onCreate(d d0) {
        A.checkNotNullParameter(d0, "db");
        boolean z = i0.Companion.hasEmptySchema$room_runtime_release(d0);
        g0 g00 = this.c;
        g00.createAllTables(d0);
        if(!z) {
            h0 h00 = g00.onValidateSchema(d0);
            if(!h00.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + h00.expectedFoundMsg);
            }
        }
        d0.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        d0.execSQL(b0.createInsertQuery(this.d));
        g00.onCreate(d0);
        List list0 = this.b;
        if(list0 != null) {
            for(Object object0: list0) {
                ((U)object0).onCreate(d0);
            }
        }
    }

    @Override  // C1.f
    public void onDowngrade(d d0, int v, int v1) {
        A.checkNotNullParameter(d0, "db");
        this.onUpgrade(d0, v, v1);
    }

    @Override  // C1.f
    public void onOpen(d d0) {
        String s1;
        A.checkNotNullParameter(d0, "db");
        super.onOpen(d0);
        boolean z = i0.Companion.hasRoomMasterTable$room_runtime_release(d0);
        String s = this.d;
        g0 g00 = this.c;
        if(z) {
            Cursor cursor0 = d0.query(new b("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                s1 = cursor0.moveToFirst() ? cursor0.getString(0) : null;
            }
            catch(Throwable throwable0) {
                c.closeFinally(cursor0, throwable0);
                throw throwable0;
            }
            c.closeFinally(cursor0, null);
            if(!A.areEqual(s, s1) && !A.areEqual(this.e, s1)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you\'ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + s + ", found: " + s1);
            }
        }
        else {
            h0 h00 = g00.onValidateSchema(d0);
            if(!h00.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + h00.expectedFoundMsg);
            }
            g00.onPostMigrate(d0);
            d0.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            d0.execSQL(b0.createInsertQuery(s));
        }
        g00.onOpen(d0);
        List list0 = this.b;
        if(list0 != null) {
            for(Object object0: list0) {
                ((U)object0).onOpen(d0);
            }
        }
        this.a = null;
    }

    @Override  // C1.f
    public void onUpgrade(d d0, int v, int v1) {
        A.checkNotNullParameter(d0, "db");
        j j0 = this.a;
        g0 g00 = this.c;
        if(j0 != null) {
            List list0 = j0.migrationContainer.findMigrationPath(v, v1);
            if(list0 != null) {
                g00.onPreMigrate(d0);
                for(Object object0: list0) {
                    ((A1.b)object0).migrate(new a(d0));
                }
                h0 h00 = g00.onValidateSchema(d0);
                if(!h00.isValid) {
                    throw new IllegalStateException("Migration didn\'t properly handle: " + h00.expectedFoundMsg);
                }
                g00.onPostMigrate(d0);
                d0.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                d0.execSQL(b0.createInsertQuery(this.d));
                return;
            }
        }
        j j1 = this.a;
        if(j1 == null || j1.isMigrationRequired(v, v1)) {
            throw new IllegalStateException("A migration from " + v + " to " + v1 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if(j1.allowDestructiveMigrationForAllTables) {
            i0.Companion.dropAllTables$room_runtime_release(d0);
        }
        else {
            g00.dropAllTables(d0);
        }
        List list1 = this.b;
        if(list1 != null) {
            for(Object object1: list1) {
                ((U)object1).onDestructiveMigration(d0);
            }
        }
        g00.createAllTables(d0);
    }
}

