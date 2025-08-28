package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class y {
    public final Method a;
    public final List b;

    public y(Method method0, ArrayList arrayList0) {
        super();
        this.a = method0;
        this.b = Collections.unmodifiableList(arrayList0);
    }

    public List arguments() {
        return this.b;
    }

    public Method method() {
        return this.a;
    }

    public static y of(Method method0, List list0) {
        Objects.requireNonNull(method0, "method == null");
        Objects.requireNonNull(list0, "arguments == null");
        return new y(method0, new ArrayList(list0));
    }

    @Override
    public String toString() {
        return String.format("%s.%s() %s", this.a.getDeclaringClass().getName(), this.a.getName(), this.b);
    }
}

