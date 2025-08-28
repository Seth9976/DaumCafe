package dagger.internal;

public abstract class d {
    public static void checkBuilderRequirement(Object object0, Class class0) {
        if(object0 == null) {
            throw new IllegalStateException(class0.getCanonicalName() + " must be set");
        }
    }

    public static Object checkNotNull(Object object0) {
        object0.getClass();
        return object0;
    }

    public static Object checkNotNull(Object object0, String s) {
        if(object0 == null) {
            throw new NullPointerException(s);
        }
        return object0;
    }

    public static Object checkNotNull(Object object0, String s, Object object1) {
        if(object0 == null) {
            if(!s.contains("%s")) {
                throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
            }
            if(s.indexOf("%s") != s.lastIndexOf("%s")) {
                throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
            }
            if(object1 instanceof Class) {
                object1 = ((Class)object1).getCanonicalName();
            }
            throw new NullPointerException(s.replace("%s", String.valueOf(object1)));
        }
        return object0;
    }

    public static Object checkNotNullFromComponent(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable component method");
        }
        return object0;
    }

    public static Object checkNotNullFromProvides(Object object0) {
        if(object0 == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
        return object0;
    }
}

