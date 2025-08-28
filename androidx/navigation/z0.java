package androidx.navigation;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class z0 {
    public z0(s s0) {
        super();
    }

    public final String getNameForNavigator$navigation_common_release(Class class0) {
        A.checkNotNullParameter(class0, "navigatorClass");
        String s = (String)A0.b.get(class0);
        if(s == null) {
            y0 y00 = (y0)class0.getAnnotation(y0.class);
            s = y00 == null ? null : y00.value();
            if(!this.validateName$navigation_common_release(s)) {
                throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + class0.getSimpleName()).toString());
            }
            A0.b.put(class0, s);
        }
        A.checkNotNull(s);
        return s;
    }

    public final boolean validateName$navigation_common_release(String s) {
        return s != null && s.length() > 0;
    }
}

