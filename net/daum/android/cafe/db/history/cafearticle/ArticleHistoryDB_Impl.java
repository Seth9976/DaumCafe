package net.daum.android.cafe.db.history.cafearticle;

import B1.b;
import E9.f;
import Kb.a;
import androidx.room.InvalidationTracker;
import androidx.room.e0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001A\u00020\bH\u0014J\b\u0010\t\u001A\u00020\nH\u0014J\b\u0010\u000B\u001A\u00020\fH\u0016J\"\u0010\r\u001A\u001C\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000F\u0012\u000E\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000F0\u00100\u000EH\u0014J\u0016\u0010\u0011\u001A\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000F0\u0012H\u0016J*\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u00102\u001A\u0010\u0016\u001A\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000F\u0012\u0004\u0012\u00020\u00130\u000EH\u0016J\b\u0010\u0017\u001A\u00020\u0006H\u0016R\u0014\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryDB_Impl;", "Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryDB;", "<init>", "()V", "_articleHistoryDao", "Lkotlin/Lazy;", "Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "articleHistoryDao", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleHistoryDB_Impl extends ArticleHistoryDB {
    public static final int $stable = 8;
    public final l b;

    public ArticleHistoryDB_Impl() {
        super();
        this.b = n.lazy(new f(this, 3));
    }

    public static final void access$internalInitInvalidationTracker(ArticleHistoryDB_Impl articleHistoryDB_Impl0, b b0) {
        articleHistoryDB_Impl0.internalInitInvalidationTracker(b0);
    }

    @Override  // net.daum.android.cafe.db.history.cafearticle.ArticleHistoryDB
    public Kb.b articleHistoryDao() {
        return (Kb.b)this.b.getValue();
    }

    @Override  // androidx.room.RoomDatabase
    public void clearAllTables() {
        this.performClear(false, new String[]{"articleHistories"});
    }

    @Override  // androidx.room.RoomDatabase
    public List createAutoMigrations(Map map0) {
        A.checkNotNullParameter(map0, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override  // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"articleHistories"});
    }

    @Override  // androidx.room.RoomDatabase
    public e0 createOpenDelegate() {
        return new a(this);
    }

    @Override  // androidx.room.RoomDatabase
    public Set getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override  // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverterClasses() {
        Map map0 = new LinkedHashMap();
        map0.put(G.getOrCreateKotlinClass(Kb.b.class), Kb.f.Companion.getRequiredConverters());
        return map0;
    }
}

