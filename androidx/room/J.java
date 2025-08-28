package androidx.room;

import B1.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.room.util.h;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.collections.h0;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class j {
    public final Set a;
    public final boolean allowDestructiveMigrationForAllTables;
    public final boolean allowDestructiveMigrationOnDowngrade;
    public final boolean allowMainThreadQueries;
    public final List autoMigrationSpecs;
    public boolean b;
    public final List callbacks;
    public final Context context;
    public final String copyFromAssetPath;
    public final File copyFromFile;
    public final Callable copyFromInputStream;
    public final RoomDatabase.JournalMode journalMode;
    public final W migrationContainer;
    public final boolean multiInstanceInvalidation;
    public final Intent multiInstanceInvalidationServiceIntent;
    public final String name;
    public final X prepackagedDatabaseCallback;
    public final m queryCoroutineContext;
    public final Executor queryExecutor;
    public final boolean requireMigration;
    public final c sqliteDriver;
    public final C1.j sqliteOpenHelperFactory;
    public final Executor transactionExecutor;
    public final List typeConverters;

    @SuppressLint({"LambdaLast"})
    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, Intent intent0, boolean z1, boolean z2, Set set0, String s1, File file0, Callable callable0, X x0, List list1, List list2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        A.checkNotNullParameter(list1, "typeConverters");
        A.checkNotNullParameter(list2, "autoMigrationSpecs");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, intent0, z1, z2, set0, s1, file0, callable0, null, list1, list2, false, null, null);
    }

    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, Intent intent0, boolean z1, boolean z2, Set set0, String s1, File file0, Callable callable0, X x0, List list1, List list2, boolean z3) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        A.checkNotNullParameter(list1, "typeConverters");
        A.checkNotNullParameter(list2, "autoMigrationSpecs");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, intent0, z1, z2, set0, s1, file0, callable0, null, list1, list2, z3, null, null);
    }

    @SuppressLint({"LambdaLast"})
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, Intent intent0, boolean z1, boolean z2, Set set0, String s1, File file0, Callable callable0, X x0, List list1, List list2, boolean z3, c c0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        A.checkNotNullParameter(list1, "typeConverters");
        A.checkNotNullParameter(list2, "autoMigrationSpecs");
        super();
        this.context = context0;
        this.name = s;
        this.sqliteOpenHelperFactory = j0;
        this.migrationContainer = w0;
        this.callbacks = list0;
        this.allowMainThreadQueries = z;
        this.journalMode = roomDatabase$JournalMode0;
        this.queryExecutor = executor0;
        this.transactionExecutor = executor1;
        this.multiInstanceInvalidationServiceIntent = intent0;
        this.requireMigration = z1;
        this.allowDestructiveMigrationOnDowngrade = z2;
        this.a = set0;
        this.copyFromAssetPath = s1;
        this.copyFromFile = file0;
        this.copyFromInputStream = callable0;
        this.prepackagedDatabaseCallback = x0;
        this.typeConverters = list1;
        this.autoMigrationSpecs = list2;
        this.allowDestructiveMigrationForAllTables = z3;
        this.sqliteDriver = c0;
        this.queryCoroutineContext = m0;
        this.multiInstanceInvalidation = intent0 != null;
        this.b = true;
    }

    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, boolean z1, boolean z2, boolean z3, Set set0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, (z1 ? new Intent(context0, MultiInstanceInvalidationService.class) : null), z2, z3, set0, null, null, null, null, h0.emptyList(), h0.emptyList(), false, null, null);
    }

    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, boolean z1, boolean z2, boolean z3, Set set0, String s1, File file0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, (z1 ? new Intent(context0, MultiInstanceInvalidationService.class) : null), z2, z3, set0, s1, file0, null, null, h0.emptyList(), h0.emptyList(), false, null, null);
    }

    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, boolean z1, boolean z2, boolean z3, Set set0, String s1, File file0, Callable callable0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, (z1 ? new Intent(context0, MultiInstanceInvalidationService.class) : null), z2, z3, set0, s1, file0, callable0, null, h0.emptyList(), h0.emptyList(), false, null, null);
    }

    @SuppressLint({"LambdaLast"})
    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, boolean z1, boolean z2, boolean z3, Set set0, String s1, File file0, Callable callable0, X x0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, (z1 ? new Intent(context0, MultiInstanceInvalidationService.class) : null), z2, z3, set0, s1, file0, callable0, x0, h0.emptyList(), h0.emptyList(), false, null, null);
    }

    @SuppressLint({"LambdaLast"})
    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, boolean z1, boolean z2, boolean z3, Set set0, String s1, File file0, Callable callable0, X x0, List list1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        A.checkNotNullParameter(list1, "typeConverters");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, (z1 ? new Intent(context0, MultiInstanceInvalidationService.class) : null), z2, z3, set0, s1, file0, callable0, x0, list1, h0.emptyList(), false, null, null);
    }

    @SuppressLint({"LambdaLast"})
    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, boolean z1, boolean z2, boolean z3, Set set0, String s1, File file0, Callable callable0, X x0, List list1, List list2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        A.checkNotNullParameter(list1, "typeConverters");
        A.checkNotNullParameter(list2, "autoMigrationSpecs");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, (z1 ? new Intent(context0, MultiInstanceInvalidationService.class) : null), z2, z3, set0, s1, file0, callable0, null, list1, list2, false, null, null);
    }

    @f
    public j(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, boolean z1, Set set0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "sqliteOpenHelperFactory");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        this(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor0, null, z1, false, set0, null, null, null, null, h0.emptyList(), h0.emptyList(), false, null, null);
    }

    public final j copy(Context context0, String s, C1.j j0, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, Intent intent0, boolean z1, boolean z2, Set set0, String s1, File file0, Callable callable0, X x0, List list1, List list2, boolean z3, c c0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(w0, "migrationContainer");
        A.checkNotNullParameter(roomDatabase$JournalMode0, "journalMode");
        A.checkNotNullParameter(executor0, "queryExecutor");
        A.checkNotNullParameter(executor1, "transactionExecutor");
        A.checkNotNullParameter(list1, "typeConverters");
        A.checkNotNullParameter(list2, "autoMigrationSpecs");
        return new j(context0, s, j0, w0, list0, z, roomDatabase$JournalMode0, executor0, executor1, intent0, z1, z2, set0, s1, file0, callable0, x0, list1, list2, z3, c0, m0);
    }

    public static j copy$default(j j0, Context context0, String s, C1.j j1, W w0, List list0, boolean z, RoomDatabase.JournalMode roomDatabase$JournalMode0, Executor executor0, Executor executor1, Intent intent0, boolean z1, boolean z2, Set set0, String s1, File file0, Callable callable0, X x0, List list1, List list2, boolean z3, c c0, m m0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context1 = (v & 1) == 0 ? context0 : j0.context;
        String s2 = (v & 2) == 0 ? s : j0.name;
        C1.j j2 = (v & 4) == 0 ? j1 : j0.sqliteOpenHelperFactory;
        W w1 = (v & 8) == 0 ? w0 : j0.migrationContainer;
        List list3 = (v & 16) == 0 ? list0 : j0.callbacks;
        boolean z4 = (v & 0x20) == 0 ? z : j0.allowMainThreadQueries;
        RoomDatabase.JournalMode roomDatabase$JournalMode1 = (v & 0x40) == 0 ? roomDatabase$JournalMode0 : j0.journalMode;
        Executor executor2 = (v & 0x80) == 0 ? executor0 : j0.queryExecutor;
        Executor executor3 = (v & 0x100) == 0 ? executor1 : j0.transactionExecutor;
        Intent intent1 = (v & 0x200) == 0 ? intent0 : j0.multiInstanceInvalidationServiceIntent;
        boolean z5 = (v & 0x400) == 0 ? z1 : j0.requireMigration;
        boolean z6 = (v & 0x800) == 0 ? z2 : j0.allowDestructiveMigrationOnDowngrade;
        Set set1 = (v & 0x1000) == 0 ? set0 : j0.a;
        String s3 = (v & 0x2000) == 0 ? s1 : j0.copyFromAssetPath;
        File file1 = (v & 0x4000) == 0 ? file0 : j0.copyFromFile;
        Callable callable1 = (v & 0x8000) == 0 ? callable0 : j0.copyFromInputStream;
        X x1 = (v & 0x10000) == 0 ? x0 : j0.prepackagedDatabaseCallback;
        List list4 = (v & 0x20000) == 0 ? list1 : j0.typeConverters;
        List list5 = (v & 0x40000) == 0 ? list2 : j0.autoMigrationSpecs;
        boolean z7 = (v & 0x80000) == 0 ? z3 : j0.allowDestructiveMigrationForAllTables;
        c c1 = (v & 0x100000) == 0 ? c0 : j0.sqliteDriver;
        return (v & 0x200000) == 0 ? j0.copy(context1, s2, j2, w1, list3, z4, roomDatabase$JournalMode1, executor2, executor3, intent1, z5, z6, set1, s3, file1, callable1, x1, list4, list5, z7, c1, m0) : j0.copy(context1, s2, j2, w1, list3, z4, roomDatabase$JournalMode1, executor2, executor3, intent1, z5, z6, set1, s3, file1, callable1, x1, list4, list5, z7, c1, j0.queryCoroutineContext);
    }

    public final Set getMigrationNotRequiredFrom$room_runtime_release() {
        return this.a;
    }

    public final boolean getUseTempTrackingTable$room_runtime_release() {
        return this.b;
    }

    public boolean isMigrationRequired(int v, int v1) {
        return h.isMigrationRequired(this, v, v1);
    }

    @f
    public boolean isMigrationRequiredFrom(int v) {
        return this.isMigrationRequired(v, v + 1);
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean z) {
        this.b = z;
    }
}

