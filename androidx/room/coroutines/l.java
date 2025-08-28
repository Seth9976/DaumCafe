package androidx.room.coroutines;

import androidx.room.RoomDatabase;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public abstract class l {
    public static final h createFlow(RoomDatabase roomDatabase0, boolean z, String[] arr_s, U7.l l0) {
        A.checkNotNullParameter(roomDatabase0, "db");
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(l0, "block");
        return new k(j.conflate(roomDatabase0.getInvalidationTracker().createFlow(((String[])Arrays.copyOf(arr_s, arr_s.length)), true)), roomDatabase0, z, l0);
    }
}

