package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public abstract class y0 {
    public static final List a;
    public static final List b;

    static {
        y0.a = h0.listOf(new Class[]{Application.class, r0.class});
        y0.b = f0.listOf(r0.class);
    }

    public static final List access$getANDROID_VIEWMODEL_SIGNATURE$p() {
        return y0.a;
    }

    public static final List access$getVIEWMODEL_SIGNATURE$p() {
        return y0.b;
    }

    public static final Constructor findMatchingConstructor(Class class0, List list0) {
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(list0, "signature");
        Constructor[] arr_constructor = class0.getConstructors();
        A.checkNotNullExpressionValue(arr_constructor, "modelClass.constructors");
        for(int v = 0; v < arr_constructor.length; ++v) {
            Constructor constructor0 = arr_constructor[v];
            Class[] arr_class = constructor0.getParameterTypes();
            A.checkNotNullExpressionValue(arr_class, "constructor.parameterTypes");
            List list1 = b0.toList(arr_class);
            if(A.areEqual(list0, list1)) {
                A.checkNotNull(constructor0, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor0;
            }
            if(list0.size() == list1.size() && list1.containsAll(list0)) {
                throw new UnsupportedOperationException("Class " + class0.getSimpleName() + " must have parameters in the proper order: " + list0);
            }
        }
        return null;
    }

    public static final D0 newInstance(Class class0, Constructor constructor0, Object[] arr_object) {
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(constructor0, "constructor");
        A.checkNotNullParameter(arr_object, "params");
        try {
            return (D0)constructor0.newInstance(Arrays.copyOf(arr_object, arr_object.length));
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Failed to access " + class0, illegalAccessException0);
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException("A " + class0 + " cannot be instantiated.", instantiationException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException("An exception happened in constructor of " + class0, invocationTargetException0.getCause());
        }
    }
}

