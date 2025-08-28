package u0;

import android.content.Intent;
import java.io.Serializable;
import java.util.ArrayList;

public abstract class l {
    public static Object[] a(Intent intent0, String s, Class class0) {
        return intent0.getParcelableArrayExtra(s, class0);
    }

    public static ArrayList b(Intent intent0, String s, Class class0) {
        return intent0.getParcelableArrayListExtra(s, class0);
    }

    public static Object c(Intent intent0, String s, Class class0) {
        return intent0.getParcelableExtra(s, class0);
    }

    public static Serializable d(Intent intent0, String s, Class class0) {
        return intent0.getSerializableExtra(s, class0);
    }
}

