package ge;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.A;

public final class k implements InvocationHandler {
    public final List a;
    public boolean b;
    public String c;

    public k(List list0) {
        A.checkNotNullParameter(list0, "protocols");
        super();
        this.a = list0;
    }

    public final String getSelected() {
        return this.c;
    }

    public final boolean getUnsupported() {
        return this.b;
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) {
        A.checkNotNullParameter(object0, "proxy");
        A.checkNotNullParameter(method0, "method");
        if(arr_object == null) {
            arr_object = new Object[0];
        }
        String s = method0.getName();
        Class class0 = method0.getReturnType();
        if(A.areEqual(s, "supports") && A.areEqual(Boolean.TYPE, class0)) {
            return true;
        }
        if(A.areEqual(s, "unsupported") && A.areEqual(Void.TYPE, class0)) {
            this.b = true;
            return null;
        }
        boolean z = A.areEqual(s, "protocols");
        Object object1 = this.a;
        if(z && arr_object.length == 0) {
            return object1;
        }
        if((A.areEqual(s, "selectProtocol") || A.areEqual(s, "select")) && A.areEqual(String.class, class0) && arr_object.length == 1) {
            Object object2 = arr_object[0];
            if(object2 instanceof List) {
                A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                int v = ((List)object2).size();
                if(v >= 0) {
                    for(int v1 = 0; true; ++v1) {
                        Object object3 = ((List)object2).get(v1);
                        A.checkNotNull(object3, "null cannot be cast to non-null type kotlin.String");
                        String s1 = (String)object3;
                        if(((List)object1).contains(s1)) {
                            this.c = s1;
                            return s1;
                        }
                        if(v1 == v) {
                            break;
                        }
                    }
                }
                String s2 = (String)((List)object1).get(0);
                this.c = s2;
                return s2;
            }
        }
        if((A.areEqual(s, "protocolSelected") || A.areEqual(s, "selected")) && arr_object.length == 1) {
            Object object4 = arr_object[0];
            A.checkNotNull(object4, "null cannot be cast to non-null type kotlin.String");
            this.c = (String)object4;
            return null;
        }
        return method0.invoke(this, Arrays.copyOf(arr_object, arr_object.length));
    }

    public final void setSelected(String s) {
        this.c = s;
    }

    public final void setUnsupported(boolean z) {
        this.b = z;
    }
}

