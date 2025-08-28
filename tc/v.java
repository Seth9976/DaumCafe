package Tc;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public abstract class v {
    public static final int $stable;

    public v(s s0) {
        super();
    }

    public final ErrorLayoutType getErrorLayout() {
        r r0 = this instanceof r ? ((r)this) : null;
        if(r0 != null) {
            ErrorLayoutType errorLayoutType0 = r0.getErrorLayoutType();
            return errorLayoutType0 == null ? ErrorLayoutType.NONE : errorLayoutType0;
        }
        return ErrorLayoutType.NONE;
    }
}

