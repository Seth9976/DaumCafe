package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.d0;
import okhttp3.q;

public final class g0 {
    public final ConcurrentHashMap a;
    public final q b;
    public final d0 c;
    public final List d;
    public final List e;
    public final Executor f;
    public final boolean g;

    public g0(q q0, d0 d00, List list0, List list1, Executor executor0, boolean z) {
        super();
        this.a = new ConcurrentHashMap();
        this.b = q0;
        this.c = d00;
        this.d = list0;
        this.e = list1;
        this.f = executor0;
        this.g = z;
    }

    public final x a(Method method0) {
        x x1;
        x x0 = (x)this.a.get(method0);
        if(x0 != null) {
            return x0;
        }
        ConcurrentHashMap concurrentHashMap0 = this.a;
        __monitor_enter(concurrentHashMap0);
        try {
            x1 = (x)this.a.get(method0);
            if(x1 == null) {
                x1 = x.a(this, method0);
                this.a.put(method0, x1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(concurrentHashMap0);
            throw throwable0;
        }
        __monitor_exit(concurrentHashMap0);
        return x1;
    }

    public d0 baseUrl() {
        return this.c;
    }

    public j callAdapter(Type type0, Annotation[] arr_annotation) {
        return this.nextCallAdapter(null, type0, arr_annotation);
    }

    public List callAdapterFactories() {
        return this.e;
    }

    public q callFactory() {
        return this.b;
    }

    public Executor callbackExecutor() {
        return this.f;
    }

    public List converterFactories() {
        return this.d;
    }

    public Object create(Class class0) {
        if(!class0.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque0 = new ArrayDeque(1);
        arrayDeque0.add(class0);
        while(!arrayDeque0.isEmpty()) {
            Class class1 = (Class)arrayDeque0.removeFirst();
            if(class1.getTypeParameters().length != 0) {
                StringBuilder stringBuilder0 = new StringBuilder("Type parameters are unsupported on ");
                stringBuilder0.append(class1.getName());
                if(class1 != class0) {
                    stringBuilder0.append(" which is an interface of ");
                    stringBuilder0.append(class0.getName());
                }
                throw new IllegalArgumentException(stringBuilder0.toString());
            }
            Collections.addAll(arrayDeque0, class1.getInterfaces());
        }
        if(this.g) {
            Y y0 = Y.b;
            Method[] arr_method = class0.getDeclaredMethods();
            for(int v = 0; v < arr_method.length; ++v) {
                Method method0 = arr_method[v];
                y0.getClass();
                if(!method0.isDefault() && !Modifier.isStatic(method0.getModifiers())) {
                    this.a(method0);
                }
            }
        }
        e0 e00 = new e0(this, class0);
        return Proxy.newProxyInstance(class0.getClassLoader(), new Class[]{class0}, e00);
    }

    public f0 newBuilder() {
        return new f0(this);
    }

    public j nextCallAdapter(i i0, Type type0, Annotation[] arr_annotation) {
        Objects.requireNonNull(type0, "returnType == null");
        Objects.requireNonNull(arr_annotation, "annotations == null");
        List list0 = this.e;
        int v = list0.indexOf(i0) + 1;
        int v1 = list0.size();
        for(int v2 = v; v2 < v1; ++v2) {
            j j0 = ((i)list0.get(v2)).get(type0, arr_annotation, this);
            if(j0 != null) {
                return j0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Could not locate call adapter for ");
        stringBuilder0.append(type0);
        stringBuilder0.append(".\n");
        if(i0 != null) {
            stringBuilder0.append("  Skipped:");
            for(int v3 = 0; v3 < v; ++v3) {
                stringBuilder0.append("\n   * ");
                stringBuilder0.append(((i)list0.get(v3)).getClass().getName());
            }
            stringBuilder0.append('\n');
        }
        stringBuilder0.append("  Tried:");
        int v4 = list0.size();
        while(v < v4) {
            stringBuilder0.append("\n   * ");
            stringBuilder0.append(((i)list0.get(v)).getClass().getName());
            ++v;
        }
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public s nextRequestBodyConverter(r r0, Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1) {
        Objects.requireNonNull(type0, "type == null");
        Objects.requireNonNull(arr_annotation, "parameterAnnotations == null");
        Objects.requireNonNull(arr_annotation1, "methodAnnotations == null");
        List list0 = this.d;
        int v = list0.indexOf(r0) + 1;
        int v1 = list0.size();
        for(int v2 = v; v2 < v1; ++v2) {
            s s0 = ((r)list0.get(v2)).requestBodyConverter(type0, arr_annotation, arr_annotation1, this);
            if(s0 != null) {
                return s0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Could not locate RequestBody converter for ");
        stringBuilder0.append(type0);
        stringBuilder0.append(".\n");
        if(r0 != null) {
            stringBuilder0.append("  Skipped:");
            for(int v3 = 0; v3 < v; ++v3) {
                stringBuilder0.append("\n   * ");
                stringBuilder0.append(((r)list0.get(v3)).getClass().getName());
            }
            stringBuilder0.append('\n');
        }
        stringBuilder0.append("  Tried:");
        int v4 = list0.size();
        while(v < v4) {
            stringBuilder0.append("\n   * ");
            stringBuilder0.append(((r)list0.get(v)).getClass().getName());
            ++v;
        }
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public s nextResponseBodyConverter(r r0, Type type0, Annotation[] arr_annotation) {
        Objects.requireNonNull(type0, "type == null");
        Objects.requireNonNull(arr_annotation, "annotations == null");
        List list0 = this.d;
        int v = list0.indexOf(r0) + 1;
        int v1 = list0.size();
        for(int v2 = v; v2 < v1; ++v2) {
            s s0 = ((r)list0.get(v2)).responseBodyConverter(type0, arr_annotation, this);
            if(s0 != null) {
                return s0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder("Could not locate ResponseBody converter for ");
        stringBuilder0.append(type0);
        stringBuilder0.append(".\n");
        if(r0 != null) {
            stringBuilder0.append("  Skipped:");
            for(int v3 = 0; v3 < v; ++v3) {
                stringBuilder0.append("\n   * ");
                stringBuilder0.append(((r)list0.get(v3)).getClass().getName());
            }
            stringBuilder0.append('\n');
        }
        stringBuilder0.append("  Tried:");
        int v4 = list0.size();
        while(v < v4) {
            stringBuilder0.append("\n   * ");
            stringBuilder0.append(((r)list0.get(v)).getClass().getName());
            ++v;
        }
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public s requestBodyConverter(Type type0, Annotation[] arr_annotation, Annotation[] arr_annotation1) {
        return this.nextRequestBodyConverter(null, type0, arr_annotation, arr_annotation1);
    }

    public s responseBodyConverter(Type type0, Annotation[] arr_annotation) {
        return this.nextResponseBodyConverter(null, type0, arr_annotation);
    }

    public s stringConverter(Type type0, Annotation[] arr_annotation) {
        Objects.requireNonNull(type0, "type == null");
        Objects.requireNonNull(arr_annotation, "annotations == null");
        List list0 = this.d;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            s s0 = ((r)list0.get(v1)).stringConverter(type0, arr_annotation, this);
            if(s0 != null) {
                return s0;
            }
        }
        return d.a;
    }
}

