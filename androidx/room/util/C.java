package androidx.room.util;

import B1.b;
import C1.d;
import C1.m;
import U7.l;
import U7.p;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import java.io.File;
import kotlin.f;

public abstract class c {
    @f
    public static final CancellationSignal createCancellationSignal() {
        return DBUtil__DBUtil_androidKt.createCancellationSignal();
    }

    public static final void dropFtsSyncTriggers(b b0) {
        DBUtil__DBUtilKt.dropFtsSyncTriggers(b0);
    }

    @f
    public static final void dropFtsSyncTriggers(d d0) {
        DBUtil__DBUtil_androidKt.dropFtsSyncTriggers(d0);
    }

    public static final void foreignKeyCheck(b b0, String s) {
        DBUtil__DBUtilKt.foreignKeyCheck(b0, s);
    }

    public static final void foreignKeyCheck(d d0, String s) {
        DBUtil__DBUtil_androidKt.foreignKeyCheck(d0, s);
    }

    public static final Object getCoroutineContext(RoomDatabase roomDatabase0, boolean z, kotlin.coroutines.d d0) {
        return DBUtil__DBUtil_androidKt.getCoroutineContext(roomDatabase0, z, d0);
    }

    public static final Object internalPerform(RoomDatabase roomDatabase0, boolean z, boolean z1, p p0, kotlin.coroutines.d d0) {
        return DBUtil__DBUtilKt.internalPerform(roomDatabase0, z, z1, p0, d0);
    }

    public static final Object performBlocking(RoomDatabase roomDatabase0, boolean z, boolean z1, l l0) {
        return DBUtil__DBUtil_androidKt.performBlocking(roomDatabase0, z, z1, l0);
    }

    public static final Object performInTransactionSuspending(RoomDatabase roomDatabase0, l l0, kotlin.coroutines.d d0) {
        return DBUtil__DBUtil_androidKt.performInTransactionSuspending(roomDatabase0, l0, d0);
    }

    public static final Object performSuspending(RoomDatabase roomDatabase0, boolean z, boolean z1, l l0, kotlin.coroutines.d d0) {
        return DBUtil__DBUtil_androidKt.performSuspending(roomDatabase0, z, z1, l0, d0);
    }

    @f
    public static final Cursor query(RoomDatabase roomDatabase0, m m0, boolean z) {
        return DBUtil__DBUtil_androidKt.query(roomDatabase0, m0, z);
    }

    public static final Cursor query(RoomDatabase roomDatabase0, m m0, boolean z, CancellationSignal cancellationSignal0) {
        return DBUtil__DBUtil_androidKt.query(roomDatabase0, m0, z, cancellationSignal0);
    }

    public static final int readVersion(File file0) {
        return DBUtil__DBUtil_androidKt.readVersion(file0);
    }

    public static final b toSQLiteConnection(d d0) {
        return DBUtil__DBUtil_androidKt.toSQLiteConnection(d0);
    }
}

