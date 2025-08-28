package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.A;

public final class n extends m implements C1.n {
    public final SQLiteStatement c;

    public n(SQLiteStatement sQLiteStatement0) {
        A.checkNotNullParameter(sQLiteStatement0, "delegate");
        super(sQLiteStatement0);
        this.c = sQLiteStatement0;
    }

    @Override  // C1.n
    public void execute() {
        this.c.execute();
    }

    @Override  // C1.n
    public long executeInsert() {
        return this.c.executeInsert();
    }

    @Override  // C1.n
    public int executeUpdateDelete() {
        return this.c.executeUpdateDelete();
    }

    @Override  // C1.n
    public long simpleQueryForLong() {
        return this.c.simpleQueryForLong();
    }

    @Override  // C1.n
    public String simpleQueryForString() {
        return this.c.simpleQueryForString();
    }
}

