package q3;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

public final class a {
    public static final SparseArray a;
    public static final HashMap b;

    static {
        a.a = new SparseArray();
        HashMap hashMap0 = new HashMap();
        a.b = hashMap0;
        hashMap0.put(Priority.DEFAULT, 0);
        hashMap0.put(Priority.VERY_LOW, 1);
        hashMap0.put(Priority.HIGHEST, 2);
        for(Object object0: hashMap0.keySet()) {
            int v = (int)(((Integer)a.b.get(((Priority)object0))));
            a.a.append(v, ((Priority)object0));
        }
    }

    public a() {
        super();
    }

    public static int toInt(Priority priority0) {
        Integer integer0 = (Integer)a.b.get(priority0);
        if(integer0 == null) {
            throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority0);
        }
        return (int)integer0;
    }

    public static Priority valueOf(int v) {
        Priority priority0 = (Priority)a.a.get(v);
        if(priority0 == null) {
            throw new IllegalArgumentException("Unknown Priority for value " + v);
        }
        return priority0;
    }
}

