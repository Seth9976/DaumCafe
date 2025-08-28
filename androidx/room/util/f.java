package androidx.room.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public abstract class f {
    public static final Object findAndInstantiateDatabaseImpl(Class class0, String s) {
        String s1;
        A.checkNotNullParameter(class0, "klass");
        A.checkNotNullParameter(s, "suffix");
        Package package0 = class0.getPackage();
        if(package0 == null) {
            s1 = "";
        }
        else {
            s1 = package0.getName();
            if(s1 == null) {
                s1 = "";
            }
        }
        String s2 = class0.getCanonicalName();
        A.checkNotNull(s2);
        if(s1.length() != 0) {
            s2 = s2.substring(s1.length() + 1);
            A.checkNotNullExpressionValue(s2, "substring(...)");
        }
        String s3 = j0.r(new StringBuilder(), N.replace$default(s2, '.', '_', false, 4, null), s);
        try {
            Class class1 = Class.forName((s1.length() == 0 ? s3 : s1 + '.' + s3), true, class0.getClassLoader());
            A.checkNotNull(class1, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            return class1.getDeclaredConstructor(null).newInstance(null);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException("Cannot find implementation for " + class0.getCanonicalName() + ". " + s3 + " does not exist. Is Room annotation processor correctly configured?", classNotFoundException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Cannot access the constructor " + class0.getCanonicalName(), illegalAccessException0);
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException("Failed to create an instance of " + class0.getCanonicalName(), instantiationException0);
        }
    }

    public static Object findAndInstantiateDatabaseImpl$default(Class class0, String s, int v, Object object0) {
        if((v & 2) != 0) {
            s = "_Impl";
        }
        return f.findAndInstantiateDatabaseImpl(class0, s);
    }
}

