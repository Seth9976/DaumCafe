package n1;

import T7.a;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class d implements J0 {
    public final h[] a;

    public d(h[] arr_h) {
        A.checkNotNullParameter(arr_h, "initializers");
        super();
        this.a = arr_h;
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        return J0.super.create(class0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, c c0) {
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        kotlin.reflect.d d0 = a.getKotlinClass(class0);
        h[] arr_h = (h[])Arrays.copyOf(this.a, this.a.length);
        return o1.h.INSTANCE.createViewModelFromInitializers$lifecycle_viewmodel_release(d0, c0, arr_h);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(kotlin.reflect.d d0, c c0) {
        return J0.super.create(d0, c0);
    }
}

