package X7;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public final class d implements g {
    public Object a;

    public d() {
        super();
    }

    @Override  // X7.g
    public Object getValue(Object object0, z z0) {
        A.checkNotNullParameter(z0, "property");
        Object object1 = this.a;
        if(object1 == null) {
            throw new IllegalStateException("Property " + z0.getName() + " should be initialized before get.");
        }
        return object1;
    }

    @Override  // X7.g
    public void setValue(Object object0, z z0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        A.checkNotNullParameter(object1, "value");
        this.a = object1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NotNullProperty(");
        return this.a == null ? j0.q(stringBuilder0, "value not initialized yet", ')') : j0.q(stringBuilder0, "value=" + this.a, ')');
    }
}

