package net.daum.android.cafe.db.history.cafearticle;

import Kb.b;
import androidx.room.RoomDatabase;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001A\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryDB;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "articleHistoryDao", "Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryDao;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class ArticleHistoryDB extends RoomDatabase {
    public static final int $stable = 8;

    public ArticleHistoryDB() {
        super();
    }

    public abstract b articleHistoryDao();
}

