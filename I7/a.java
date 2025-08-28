package i7;

import r7.b;

public abstract class a {
    public static Object get(Object object0, Class class0) {
        if(object0 instanceof r7.a) {
            return class0.cast(object0);
        }
        if(!(object0 instanceof b)) {
            throw new IllegalStateException("Given component holder " + object0.getClass() + " does not implement " + r7.a.class + " or " + b.class);
        }
        return a.get(((b)object0).generatedComponent(), class0);
    }
}

