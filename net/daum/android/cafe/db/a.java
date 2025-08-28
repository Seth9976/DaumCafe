package net.daum.android.cafe.db;

import A1.b;
import kotlin.jvm.internal.A;

public final class a extends b {
    public static final int $stable = 8;

    public a() {
        super(3, 4);
    }

    @Override  // A1.b
    public void migrate(B1.b b0) {
        A.checkNotNullParameter(b0, "connection");
        B1.a.execSQL(b0, "CREATE TABLE IF NOT EXISTS `visitLog` (`userId` TEXT NOT NULL, `date` TEXT NOT NULL, `type` TEXT NOT NULL, `autoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `grpcode` TEXT, `fldid` TEXT, `dataid` TEXT, `tableid` INTEGER, `postid` TEXT)");
        B1.a.execSQL(b0, "CREATE INDEX IF NOT EXISTS `index_visitLog_userId_date_type` ON `visitLog` (`userId`, `date`, `type`)");
    }
}

