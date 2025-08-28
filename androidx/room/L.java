package androidx.room;

import C1.n;
import kotlin.jvm.internal.A;

public abstract class l extends p0 {
    public l(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "database");
        super(roomDatabase0);
    }

    public abstract void bind(n arg1, Object arg2);

    public final int handle(Object object0) {
        int v;
        n n0 = this.acquire();
        try {
            this.bind(n0, object0);
            v = n0.executeUpdateDelete();
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return v;
    }

    public final int handleMultiple(Iterable iterable0) {
        int v;
        A.checkNotNullParameter(iterable0, "entities");
        n n0 = this.acquire();
        try {
            v = 0;
            for(Object object0: iterable0) {
                this.bind(n0, object0);
                v += n0.executeUpdateDelete();
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return v;
    }

    public final int handleMultiple(Object[] arr_object) {
        int v1;
        A.checkNotNullParameter(arr_object, "entities");
        n n0 = this.acquire();
        try {
            v1 = 0;
            for(int v = 0; v < arr_object.length; ++v) {
                this.bind(n0, arr_object[v]);
                v1 += n0.executeUpdateDelete();
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return v1;
    }
}

