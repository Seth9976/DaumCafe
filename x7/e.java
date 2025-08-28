package X7;

import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public abstract class e implements g {
    private Object value;

    public e(Object object0) {
        super();
        this.value = object0;
    }

    public void afterChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
    }

    public boolean beforeChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        return true;
    }

    @Override  // X7.g
    public Object getValue(Object object0, z z0) {
        A.checkNotNullParameter(z0, "property");
        return this.value;
    }

    @Override  // X7.g
    public void setValue(Object object0, z z0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        Object object2 = this.value;
        if(!this.beforeChange(z0, object2, object1)) {
            return;
        }
        this.value = object1;
        this.afterChange(z0, object2, object1);
    }

    @Override
    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}

