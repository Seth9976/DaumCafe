package androidx.room;

import C1.d;
import android.database.Cursor;
import java.util.List;
import kotlin.Pair;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import kotlin.text.N;

public final class f0 {
    public f0(s s0) {
        super();
    }

    public final void dropAllTables$room_runtime_release(d d0) {
        A.checkNotNullParameter(d0, "db");
        Cursor cursor0 = d0.query("SELECT name, type FROM sqlite_master WHERE type = \'table\' OR type = \'view\'");
        try {
            List list0 = kotlin.collections.f0.createListBuilder();
            while(cursor0.moveToNext()) {
                String s = cursor0.getString(0);
                A.checkNotNull(s);
                if(!N.startsWith$default(s, "sqlite_", false, 2, null) && !A.areEqual(s, "android_metadata")) {
                    list0.add(t.to(s, Boolean.valueOf(A.areEqual(cursor0.getString(1), "view"))));
                }
            }
            List list1 = kotlin.collections.f0.build(list0);
            goto label_16;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            c.closeFinally(cursor0, throwable0);
            throw throwable1;
        }
    label_16:
        c.closeFinally(cursor0, null);
        for(Object object0: list1) {
            String s1 = (String)((Pair)object0).component1();
            if(((Boolean)((Pair)object0).component2()).booleanValue()) {
                d0.execSQL("DROP VIEW IF EXISTS " + s1);
            }
            else {
                d0.execSQL("DROP TABLE IF EXISTS " + s1);
            }
        }
    }

    public final boolean hasEmptySchema$room_runtime_release(d d0) {
        boolean z = false;
        A.checkNotNullParameter(d0, "db");
        Cursor cursor0 = d0.query("SELECT count(*) FROM sqlite_master WHERE name != \'android_metadata\'");
        try {
            if(cursor0.moveToFirst() && cursor0.getInt(0) == 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            c.closeFinally(cursor0, throwable0);
            throw throwable0;
        }
        c.closeFinally(cursor0, null);
        return z;
    }

    public final boolean hasRoomMasterTable$room_runtime_release(d d0) {
        boolean z = false;
        A.checkNotNullParameter(d0, "db");
        Cursor cursor0 = d0.query("SELECT 1 FROM sqlite_master WHERE type = \'table\' AND name=\'room_master_table\'");
        try {
            if(cursor0.moveToFirst() && cursor0.getInt(0) != 0) {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            c.closeFinally(cursor0, throwable0);
            throw throwable0;
        }
        c.closeFinally(cursor0, null);
        return z;
    }
}

