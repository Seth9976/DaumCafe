package androidx.core.os;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

public abstract class d {
    public static Object a(Bundle bundle0, String s, Class class0) {
        return bundle0.getParcelable(s, class0);
    }

    public static Object[] b(Bundle bundle0, String s, Class class0) {
        return bundle0.getParcelableArray(s, class0);
    }

    public static ArrayList c(Bundle bundle0, String s, Class class0) {
        return bundle0.getParcelableArrayList(s, class0);
    }

    public static Serializable d(Bundle bundle0, String s, Class class0) {
        return bundle0.getSerializable(s, class0);
    }

    public static SparseArray e(Bundle bundle0, String s, Class class0) {
        return bundle0.getSparseParcelableArray(s, class0);
    }
}

