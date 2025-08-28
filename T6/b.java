package t6;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class b extends a {
    @Override  // t6.a
    public final String[] a(Class class0) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override  // t6.a
    public final boolean b(Class class0) {
        return false;
    }

    @Override  // t6.a
    public Method getAccessor(Class class0, Field field0) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }

    @Override  // t6.a
    public final Constructor getCanonicalRecordConstructor(Class class0) {
        throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
    }
}

