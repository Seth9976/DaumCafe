package androidx.room.util;

import U7.l;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.util.Log;
import kotlin.collections.b0;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public abstract class b {
    public static final Cursor copyAndClose(Cursor cursor0) {
        Cursor cursor1;
        A.checkNotNullParameter(cursor0, "c");
        try {
            cursor1 = new MatrixCursor(cursor0.getColumnNames(), cursor0.getCount());
            while(true) {
                if(!cursor0.moveToNext()) {
                    goto label_27;
                }
                Object[] arr_object = new Object[cursor0.getColumnCount()];
                int v = cursor0.getColumnCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    switch(cursor0.getType(v1)) {
                        case 0: {
                            arr_object[v1] = null;
                            break;
                        }
                        case 1: {
                            arr_object[v1] = cursor0.getLong(v1);
                            break;
                        }
                        case 2: {
                            arr_object[v1] = cursor0.getDouble(v1);
                            break;
                        }
                        case 3: {
                            arr_object[v1] = cursor0.getString(v1);
                            break;
                        }
                        case 4: {
                            arr_object[v1] = cursor0.getBlob(v1);
                            break;
                        }
                        default: {
                            throw new IllegalStateException();
                        }
                    }
                }
                ((MatrixCursor)cursor1).addRow(arr_object);
            }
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
    label_27:
        c.closeFinally(cursor0, null);
        return cursor1;
    }

    public static final int findColumnIndexBySuffix(String[] arr_s, String s) {
        A.checkNotNullParameter(arr_s, "columnNames");
        A.checkNotNullParameter(s, "name");
        int v = 0;
        for(int v1 = 0; v < arr_s.length; ++v1) {
            String s1 = arr_s[v];
            if(s1.length() >= s.length() + 2) {
                if(N.endsWith$default(s1, "." + s, false, 2, null)) {
                    return v1;
                }
                if(s1.charAt(0) == 0x60 && N.endsWith$default(s1, "." + s + '`', false, 2, null)) {
                    return v1;
                }
            }
            ++v;
        }
        return -1;
    }

    public static final int getColumnIndex(Cursor cursor0, String s) {
        A.checkNotNullParameter(cursor0, "c");
        A.checkNotNullParameter(s, "name");
        int v = cursor0.getColumnIndex(s);
        if(v >= 0) {
            return v;
        }
        int v1 = cursor0.getColumnIndex("`" + s + '`');
        return v1 >= 0 ? v1 : -1;
    }

    public static final int getColumnIndexOrThrow(Cursor cursor0, String s) {
        String s1;
        A.checkNotNullParameter(cursor0, "c");
        A.checkNotNullParameter(s, "name");
        int v = b.getColumnIndex(cursor0, s);
        if(v >= 0) {
            return v;
        }
        try {
            String[] arr_s = cursor0.getColumnNames();
            A.checkNotNullExpressionValue(arr_s, "getColumnNames(...)");
            s1 = b0.joinToString$default(arr_s, null, null, null, 0, null, null, 0x3F, null);
        }
        catch(Exception exception0) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", exception0);
            s1 = "unknown";
        }
        throw new IllegalArgumentException("column \'" + s + "\' does not exist. Available columns: " + s1);
    }

    public static final Object useCursor(Cursor cursor0, l l0) {
        Object object0;
        A.checkNotNullParameter(cursor0, "<this>");
        A.checkNotNullParameter(l0, "block");
        try {
            object0 = l0.invoke(cursor0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(cursor0, throwable0);
            throw throwable0;
        }
        c.closeFinally(cursor0, null);
        return object0;
    }

    public static final Cursor wrapMappedColumns(Cursor cursor0, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(cursor0, "cursor");
        A.checkNotNullParameter(arr_s, "columnNames");
        A.checkNotNullParameter(arr_v, "mapping");
        if(arr_s.length != arr_v.length) {
            throw new IllegalStateException("Expected columnNames.length == mapping.length");
        }
        return new a(cursor0, arr_s, arr_v);
    }
}

