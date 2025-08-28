package androidx.navigation.compose;

import androidx.activity.d;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.z0;
import kotlin.L;
import kotlinx.coroutines.flow.i;

public final class n implements i {
    public final a2 b;
    public final D0 c;
    public final z0 d;

    public n(a2 a20, D0 d00, z0 z00) {
        super();
        this.b = a20;
        this.c = d00;
        this.d = z00;
    }

    public final Object emit(d d0, kotlin.coroutines.d d1) {
        if(NavHostKt.access$NavHost$lambda$6(this.b).size() > 1) {
            NavHostKt.access$NavHost$lambda$12(this.c, true);
            NavHostKt.access$NavHost$lambda$9(this.d, d0.getProgress());
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, kotlin.coroutines.d d0) {
        return this.emit(((d)object0), d0);
    }
}

