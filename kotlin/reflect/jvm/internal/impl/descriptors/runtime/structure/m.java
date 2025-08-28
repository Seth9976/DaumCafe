package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class m extends i implements e {
    public final Object[] b;

    public m(kotlin.reflect.jvm.internal.impl.name.i i0, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "values");
        super(i0, null);
        this.b = arr_object;
    }

    @Override  // i8.e
    public List getElements() {
        Object[] arr_object = this.b;
        List list0 = new ArrayList(arr_object.length);
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            A.checkNotNull(object0);
            list0.add(i.Factory.create(object0, null));
        }
        return list0;
    }
}

