package androidx.room.driver;

import android.database.Cursor;
import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public static final int access$getDataType(h h0, Cursor cursor0, int v) {
        h0.getClass();
        int v1 = cursor0.getType(v);
        int v2 = cursor0.getType(v);
        switch(v2) {
            case 0: {
                return 5;
            label_6:
                if(v2 != 2 && v2 != 3 && v2 != 4) {
                    throw new IllegalStateException(("Unknown field type: " + v1).toString());
                }
                break;
            }
            case 1: {
                break;
            }
            default: {
                goto label_6;
            }
        }
        return 1;
    }
}

