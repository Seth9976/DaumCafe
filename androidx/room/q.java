package androidx.room;

import C1.d;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class Q implements l {
    public final int b;
    public final RoomDatabase c;

    public Q(RoomDatabase roomDatabase0, int v) {
        this.b = v;
        this.c = roomDatabase0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((d)object0), "it");
                RoomDatabase roomDatabase0 = this.c;
                roomDatabase0.getOpenHelper().getWritableDatabase().endTransaction();
                if(!roomDatabase0.inTransaction()) {
                    roomDatabase0.getInvalidationTracker().refreshVersionsAsync();
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((j)object0), "config");
                return this.c.createOpenHelper(((j)object0));
            }
            default: {
                A.checkNotNullParameter(((d)object0), "it");
                this.c.b();
                return L.INSTANCE;
            }
        }
    }
}

