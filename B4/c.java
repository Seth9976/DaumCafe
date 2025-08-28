package B4;

import android.os.IBinder;
import java.lang.reflect.Field;
import u4.s;

public final class c extends a {
    public final Object a;

    public c(Object object0) {
        super();
        this.a = object0;
    }

    public static Object unwrap(b b0) {
        if(b0 instanceof c) {
            return ((c)b0).a;
        }
        IBinder iBinder0 = b0.asBinder();
        Field[] arr_field = iBinder0.getClass().getDeclaredFields();
        Field field0 = null;
        int v1 = 0;
        for(int v = 0; v < arr_field.length; ++v) {
            Field field1 = arr_field[v];
            if(!field1.isSynthetic()) {
                ++v1;
                field0 = field1;
            }
        }
        if(v1 != 1) {
            throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + arr_field.length);
        }
        s.checkNotNull(field0);
        if(!field0.isAccessible()) {
            field0.setAccessible(true);
            try {
                return field0.get(iBinder0);
            }
            catch(NullPointerException nullPointerException0) {
                throw new IllegalArgumentException("Binder object is null.", nullPointerException0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw new IllegalArgumentException("Could not access the field in remoteBinder.", illegalAccessException0);
            }
        }
        throw new IllegalArgumentException("IObjectWrapper declared field not private!");
    }

    public static b wrap(Object object0) {
        return new c(object0);
    }
}

