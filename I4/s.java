package i4;

import android.util.SparseArray;
import java.util.HashMap;

public interface s {
    void delete();

    boolean exists();

    void initialize(long arg1);

    void load(HashMap arg1, SparseArray arg2);

    void onRemove(p arg1, boolean arg2);

    void onUpdate(p arg1);

    void storeFully(HashMap arg1);

    void storeIncremental(HashMap arg1);
}

