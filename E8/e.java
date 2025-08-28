package e8;

import kotlin.jvm.internal.A;

public abstract class e {
    public static final Class tryLoadClass(ClassLoader classLoader0, String s) {
        A.checkNotNullParameter(classLoader0, "<this>");
        A.checkNotNullParameter(s, "fqName");
        try {
            return Class.forName(s, false, classLoader0);
        }
        catch(ClassNotFoundException unused_ex) {
            return null;
        }
    }
}

