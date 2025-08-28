package o1;

import U7.l;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.A;
import n1.a;
import n1.c;
import n1.d;

public final class h {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final J0 createInitializerFactory$lifecycle_viewmodel_release(Collection collection0) {
        A.checkNotNullParameter(collection0, "initializers");
        n1.h[] arr_h = (n1.h[])collection0.toArray(new n1.h[0]);
        return new d(((n1.h[])Arrays.copyOf(arr_h, arr_h.length)));
    }

    public final J0 createInitializerFactory$lifecycle_viewmodel_release(n1.h[] arr_h) {
        A.checkNotNullParameter(arr_h, "initializers");
        return new d(((n1.h[])Arrays.copyOf(arr_h, arr_h.length)));
    }

    public final D0 createViewModelFromInitializers$lifecycle_viewmodel_release(kotlin.reflect.d d0, c c0, n1.h[] arr_h) {
        D0 d00;
        n1.h h0;
        A.checkNotNullParameter(d0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        A.checkNotNullParameter(arr_h, "initializers");
        for(int v = 0; true; ++v) {
            h0 = null;
            d00 = null;
            if(v >= arr_h.length) {
                break;
            }
            n1.h h1 = arr_h[v];
            if(A.areEqual(h1.getClazz$lifecycle_viewmodel_release(), d0)) {
                h0 = h1;
                break;
            }
        }
        if(h0 != null) {
            l l0 = h0.getInitializer$lifecycle_viewmodel_release();
            if(l0 != null) {
                d00 = (D0)l0.invoke(c0);
            }
        }
        if(d00 == null) {
            throw new IllegalArgumentException(("No initializer set for given class " + i.getCanonicalName(d0)).toString());
        }
        return d00;
    }

    public final c getDefaultCreationExtras$lifecycle_viewmodel_release(P0 p00) {
        A.checkNotNullParameter(p00, "owner");
        return p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : a.INSTANCE;
    }

    public final J0 getDefaultFactory$lifecycle_viewmodel_release(P0 p00) {
        A.checkNotNullParameter(p00, "owner");
        return p00 instanceof r ? ((r)p00).getDefaultViewModelProviderFactory() : o1.c.INSTANCE;
    }

    public final String getDefaultKey$lifecycle_viewmodel_release(kotlin.reflect.d d0) {
        A.checkNotNullParameter(d0, "modelClass");
        String s = i.getCanonicalName(d0);
        if(s == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + s;
    }

    public final D0 unsupportedCreateViewModel$lifecycle_viewmodel_release() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}

