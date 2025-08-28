package G5;

import A3.b;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

public interface j {
    public static final j NOOP;

    static {
        j.NOOP = new b(18);
    }

    List processRegistrar(ComponentRegistrar arg1);
}

