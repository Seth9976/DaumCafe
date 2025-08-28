package net.daum.android.cafe.db;

import Lb.e;
import Lb.g;
import Lb.k;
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
import net.daum.android.cafe.db.history.visit.VisitLogDao;
import net.daum.android.cafe.db.history.visit.VisitLogDao_Impl;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000B\u001A\u00020\fH\u0014J\b\u0010\r\u001A\u00020\u000EH\u0014J\b\u0010\u000F\u001A\u00020\u0010H\u0016J\"\u0010\u0011\u001A\u001C\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\u000E\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00140\u0012H\u0014J\u0016\u0010\u0015\u001A\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u00130\u0016H\u0016J*\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00190\u00142\u001A\u0010\u001A\u001A\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0013\u0012\u0004\u0012\u00020\u00170\u0012H\u0016J\b\u0010\u001B\u001A\u00020\u0006H\u0016J\b\u0010\u001C\u001A\u00020\bH\u0016J\b\u0010\u001D\u001A\u00020\nH\u0016R\u0014\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001A\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/db/CafeDatabase_Impl;", "Lnet/daum/android/cafe/db/CafeDatabase;", "<init>", "()V", "_otableReadUnreadHistoryDao", "Lkotlin/Lazy;", "Lnet/daum/android/cafe/db/history/readunread/OtableReadUnreadHistoryDao;", "_cafeReadUnreadHistoryDao", "Lnet/daum/android/cafe/db/history/readunread/CafeReadUnreadHistoryDao;", "_visitLogDao", "Lnet/daum/android/cafe/db/history/visit/VisitLogDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "readOtableUnreadHistoryDao", "readCafeUnreadHistoryDao", "visitLogDao", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeDatabase_Impl extends CafeDatabase {
    public static final int $stable = 8;
    public final l b;
    public final l c;
    public final l d;

    public CafeDatabase_Impl() {
        super();
        this.b = n.lazy(new c(this, 0));
        this.c = n.lazy(new c(this, 1));
        this.d = n.lazy(new c(this, 2));
    }

    @Override  // androidx.room.RoomDatabase
    public void clearAllTables() {
        this.performClear(false, new String[]{"otableReadUnreadHistory", "cafeReadUnreadHistory", "visitLog"});
    }

    @Override  // androidx.room.RoomDatabase
    public List createAutoMigrations(Map map0) {
        A.checkNotNullParameter(map0, "autoMigrationSpecs");
        List list0 = new ArrayList();
        list0.add(new a());
        list0.add(new b());
        return list0;
    }

    @Override  // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"otableReadUnreadHistory", "cafeReadUnreadHistory", "visitLog"});
    }

    @Override  // androidx.room.RoomDatabase
    public e0 createOpenDelegate() {
        return new d(this);
    }

    @Override  // androidx.room.RoomDatabase
    public Set getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override  // androidx.room.RoomDatabase
    public final Map getRequiredTypeConverterClasses() {
        Map map0 = new LinkedHashMap();
        map0.put(G.getOrCreateKotlinClass(g.class), k.Companion.getRequiredConverters());
        map0.put(G.getOrCreateKotlinClass(Lb.a.class), e.Companion.getRequiredConverters());
        map0.put(G.getOrCreateKotlinClass(VisitLogDao.class), VisitLogDao_Impl.Companion.getRequiredConverters());
        return map0;
    }

    @Override  // net.daum.android.cafe.db.CafeDatabase
    public Lb.a readCafeUnreadHistoryDao() {
        return (Lb.a)this.c.getValue();
    }

    @Override  // net.daum.android.cafe.db.CafeDatabase
    public g readOtableUnreadHistoryDao() {
        return (g)this.b.getValue();
    }

    @Override  // net.daum.android.cafe.db.CafeDatabase
    public VisitLogDao visitLogDao() {
        return (VisitLogDao)this.d.getValue();
    }
}

