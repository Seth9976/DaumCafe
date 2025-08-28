package androidx.room;

import B1.b;
import kotlin.jvm.internal.A;

public abstract class d0 implements e0 {
    public final int a;
    public final String b;
    public final String c;

    public d0(int v, String s, String s1) {
        A.checkNotNullParameter(s, "identityHash");
        A.checkNotNullParameter(s1, "legacyIdentityHash");
        super();
        this.a = v;
        this.b = s;
        this.c = s1;
    }

    public abstract void createAllTables(b arg1);

    public abstract void dropAllTables(b arg1);

    public final String getIdentityHash() {
        return this.b;
    }

    public final String getLegacyIdentityHash() {
        return this.c;
    }

    public final int getVersion() {
        return this.a;
    }

    public abstract void onCreate(b arg1);

    public abstract void onOpen(b arg1);

    public abstract void onPostMigrate(b arg1);

    public abstract void onPreMigrate(b arg1);

    public abstract c0 onValidateSchema(b arg1);
}

