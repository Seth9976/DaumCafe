package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

public abstract class e {
    @Deprecated
    public static IBinder getBinder(Bundle bundle0, String s) {
        return bundle0.getBinder(s);
    }

    public static Object getParcelable(Bundle bundle0, String s, Class class0) {
        if(Build.VERSION.SDK_INT >= 34) {
            return d.a(bundle0, s, class0);
        }
        Object object0 = bundle0.getParcelable(s);
        return class0.isInstance(object0) ? object0 : null;
    }

    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] getParcelableArray(Bundle bundle0, String s, Class class0) {
        return Build.VERSION.SDK_INT < 34 ? bundle0.getParcelableArray(s) : ((Parcelable[])d.b(bundle0, s, class0));
    }

    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static ArrayList getParcelableArrayList(Bundle bundle0, String s, Class class0) {
        return Build.VERSION.SDK_INT < 34 ? bundle0.getParcelableArrayList(s) : d.c(bundle0, s, class0);
    }

    public static Serializable getSerializable(Bundle bundle0, String s, Class class0) {
        if(Build.VERSION.SDK_INT >= 34) {
            return d.d(bundle0, s, class0);
        }
        Serializable serializable0 = bundle0.getSerializable(s);
        return class0.isInstance(serializable0) ? serializable0 : null;
    }

    public static SparseArray getSparseParcelableArray(Bundle bundle0, String s, Class class0) {
        return Build.VERSION.SDK_INT < 34 ? bundle0.getSparseParcelableArray(s) : d.e(bundle0, s, class0);
    }

    @Deprecated
    public static void putBinder(Bundle bundle0, String s, IBinder iBinder0) {
        bundle0.putBinder(s, iBinder0);
    }
}

