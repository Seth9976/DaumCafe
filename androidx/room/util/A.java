package androidx.room.util;

import android.database.Cursor;
import android.database.CursorWrapper;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class a extends CursorWrapper {
    public final String[] b;
    public final int[] c;

    public a(Cursor cursor0, String[] arr_s, int[] arr_v) {
        this.b = arr_s;
        this.c = arr_v;
        super(cursor0);
    }

    @Override  // android.database.CursorWrapper
    public int getColumnIndex(String s) {
        A.checkNotNullParameter(s, "columnName");
        String[] arr_s = this.b;
        int v = 0;
        for(int v1 = 0; v < arr_s.length; ++v1) {
            if(N.equals(arr_s[v], s, true)) {
                return this.c[v1];
            }
            ++v;
        }
        return super.getColumnIndex(s);
    }
}

