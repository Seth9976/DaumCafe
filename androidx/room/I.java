package androidx.room;

import android.os.CancellationSignal;
import java.util.concurrent.Callable;
import kotlin.coroutines.d;
import kotlin.f;
import kotlinx.coroutines.flow.h;

public abstract class i {
    public static final CoroutinesRoom.Companion Companion;

    static {
        i.Companion = new CoroutinesRoom.Companion(null);
    }

    @f
    public static final h createFlow(RoomDatabase roomDatabase0, boolean z, String[] arr_s, Callable callable0) {
        return i.Companion.createFlow(roomDatabase0, z, arr_s, callable0);
    }

    @f
    public static final Object execute(RoomDatabase roomDatabase0, boolean z, CancellationSignal cancellationSignal0, Callable callable0, d d0) {
        return i.Companion.execute(roomDatabase0, z, cancellationSignal0, callable0, d0);
    }

    @f
    public static final Object execute(RoomDatabase roomDatabase0, boolean z, Callable callable0, d d0) {
        return i.Companion.execute(roomDatabase0, z, callable0, d0);
    }
}

