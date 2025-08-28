package androidx.room;

import C1.d;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class g0 {
    public final int version;

    public g0(int v) {
        super();
        this.version = v;
    }

    public abstract void createAllTables(d arg1);

    public abstract void dropAllTables(d arg1);

    public abstract void onCreate(d arg1);

    public abstract void onOpen(d arg1);

    public void onPostMigrate(d d0) {
        A.checkNotNullParameter(d0, "db");
    }

    public void onPreMigrate(d d0) {
        A.checkNotNullParameter(d0, "db");
    }

    public h0 onValidateSchema(d d0) {
        A.checkNotNullParameter(d0, "db");
        this.validateMigration(d0);
        return new h0(true, null);
    }

    @f
    public void validateMigration(d d0) {
        A.checkNotNullParameter(d0, "db");
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}

