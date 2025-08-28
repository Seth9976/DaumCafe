package Z;

import androidx.compose.runtime.o;
import java.util.Arrays;

public abstract class k {
    public static final String pluralStringResource(int v, int v1, o o0, int v2) {
        return j.resources(o0, 0).getQuantityString(v, v1);
    }

    public static final String pluralStringResource(int v, int v1, Object[] arr_object, o o0, int v2) {
        return j.resources(o0, 0).getQuantityString(v, v1, Arrays.copyOf(arr_object, arr_object.length));
    }

    public static final String[] stringArrayResource(int v, o o0, int v1) {
        return j.resources(o0, 0).getStringArray(v);
    }

    public static final String stringResource(int v, o o0, int v1) {
        return j.resources(o0, 0).getString(v);
    }

    public static final String stringResource(int v, Object[] arr_object, o o0, int v1) {
        return j.resources(o0, 0).getString(v, Arrays.copyOf(arr_object, arr_object.length));
    }
}

