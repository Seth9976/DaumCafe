package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.work.a;
import androidx.work.impl.model.C;
import androidx.work.impl.model.L;
import androidx.work.impl.model.b;
import androidx.work.impl.model.f;
import androidx.work.impl.model.j;
import androidx.work.impl.model.q;
import androidx.work.impl.model.t0;
import androidx.work.impl.model.y;
import java.util.concurrent.Executor;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\'\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH&¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH&¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0011\u001A\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0014\u001A\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0017\u001A\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u001A\u001A\u00020\u0019H&¢\u0006\u0004\b\u001A\u0010\u001B¨\u0006\u001E"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Landroidx/work/impl/model/L;", "workSpecDao", "()Landroidx/work/impl/model/L;", "Landroidx/work/impl/model/b;", "dependencyDao", "()Landroidx/work/impl/model/b;", "Landroidx/work/impl/model/t0;", "workTagDao", "()Landroidx/work/impl/model/t0;", "Landroidx/work/impl/model/q;", "systemIdInfoDao", "()Landroidx/work/impl/model/q;", "Landroidx/work/impl/model/y;", "workNameDao", "()Landroidx/work/impl/model/y;", "Landroidx/work/impl/model/C;", "workProgressDao", "()Landroidx/work/impl/model/C;", "Landroidx/work/impl/model/f;", "preferenceDao", "()Landroidx/work/impl/model/f;", "Landroidx/work/impl/model/j;", "rawWorkInfoDao", "()Landroidx/work/impl/model/j;", "Companion", "androidx/work/impl/A", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public abstract class WorkDatabase extends RoomDatabase {
    public static final A Companion;

    static {
        WorkDatabase.Companion = new A(null);
    }

    public WorkDatabase() {
        super();
    }

    public static final WorkDatabase create(Context context0, Executor executor0, a a0, boolean z) {
        return WorkDatabase.Companion.create(context0, executor0, a0, z);
    }

    public abstract b dependencyDao();

    public abstract f preferenceDao();

    public abstract j rawWorkInfoDao();

    public abstract q systemIdInfoDao();

    public abstract y workNameDao();

    public abstract C workProgressDao();

    public abstract L workSpecDao();

    public abstract t0 workTagDao();
}

