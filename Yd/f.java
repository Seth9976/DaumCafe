package Yd;

import android.content.Context;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class f {
    public f(s s0) {
        super();
    }

    public final String toString(Context context0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        if(this instanceof e) {
            return ((e)this).getText();
        }
        if(!(this instanceof d)) {
            throw new NoWhenBranchMatchedException();
        }
        if(((d)this).getFormatArgs().length == 0) {
            s = context0.getString(((d)this).getRes());
        }
        else {
            int v = ((d)this).getRes();
            Object[] arr_object = ((d)this).getFormatArgs();
            s = context0.getString(v, Arrays.copyOf(arr_object, arr_object.length));
        }
        A.checkNotNull(s);
        return s;
    }
}

