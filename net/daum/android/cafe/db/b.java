package net.daum.android.cafe.db;

import B1.a;
import kotlin.jvm.internal.A;

public final class b extends A1.b {
    public static final int $stable = 8;
    public final e a;

    public b() {
        super(4, 5);
        this.a = new e();
    }

    @Override  // A1.b
    public void migrate(B1.b b0) {
        A.checkNotNullParameter(b0, "connection");
        a.execSQL(b0, "DROP TABLE `recentShotQueries`");
        this.a.onPostMigrate(b0);
    }
}

