package kotlin.reflect.jvm.internal;

import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.reflect.j;

public final class z extends KPropertyImpl.Setter implements j {
    public final KMutableProperty0Impl j;

    public z(KMutableProperty0Impl kMutableProperty0Impl0) {
        A.checkNotNullParameter(kMutableProperty0Impl0, "property");
        super();
        this.j = kMutableProperty0Impl0;
    }

    @Override  // kotlin.reflect.jvm.internal.F
    public H getProperty() {
        return this.getProperty();
    }

    public KMutableProperty0Impl getProperty() {
        return this.j;
    }

    @Override  // kotlin.reflect.jvm.internal.KPropertyImpl$Setter, kotlin.reflect.j
    public kotlin.reflect.z getProperty() {
        return this.getProperty();
    }

    @Override  // kotlin.reflect.j
    public Object invoke(Object object0) {
        this.invoke(object0);
        return L.INSTANCE;
    }

    public void invoke(Object object0) {
        this.getProperty().set(object0);
    }
}

