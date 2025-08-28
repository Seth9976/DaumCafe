package retrofit2;

import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.coroutines.d;

public final class e0 implements InvocationHandler {
    public final Y a;
    public final Object[] b;
    public final Class c;
    public final g0 d;

    public e0(g0 g00, Class class0) {
        super();
        this.d = g00;
        this.c = class0;
        this.a = Y.b;
        this.b = new Object[0];
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) {
        if(method0.getDeclaringClass() == Object.class) {
            return method0.invoke(this, arr_object);
        }
        if(arr_object == null) {
            arr_object = this.b;
        }
        Y y0 = this.a;
        y0.getClass();
        if(method0.isDefault()) {
            return y0.a == null ? MethodHandles.lookup().unreflectSpecial(method0, this.c).bindTo(object0).invokeWithArguments(arr_object) : ((MethodHandles.Lookup)y0.a.newInstance(this.c, -1)).unreflectSpecial(method0, this.c).bindTo(object0).invokeWithArguments(arr_object);
        }
        x x0 = this.d.a(method0);
        H h0 = new H(x0.a, arr_object, x0.b, x0.c);
        switch(x0.d) {
            case 0: {
                return x0.e.adapt(h0);
            }
            case 1: {
                h h2 = (h)x0.e.adapt(h0);
                d d1 = (d)arr_object[arr_object.length - 1];
                try {
                    return KotlinExtensions.await(h2, d1);
                }
                catch(Exception exception1) {
                    return KotlinExtensions.suspendAndThrow(exception1, d1);
                }
            }
            default: {
                h h1 = (h)x0.e.adapt(h0);
                d d0 = (d)arr_object[arr_object.length - 1];
                try {
                    return KotlinExtensions.awaitResponse(h1, d0);
                }
                catch(Exception exception0) {
                    return KotlinExtensions.suspendAndThrow(exception0, d0);
                }
            }
        }
    }
}

