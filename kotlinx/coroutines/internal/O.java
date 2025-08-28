package kotlinx.coroutines.internal;

import T7.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.I;

public abstract class o {
    public static final int a;
    public static final l b;

    static {
        o.a = o.a(-1, Throwable.class);
        o.b = Z.INSTANCE;
    }

    public static final int a(int v, Class class0) {
        Object object0;
        a.getKotlinClass(class0);
        try {
            int v1 = 0;
            do {
                Field[] arr_field = class0.getDeclaredFields();
                int v3 = 0;
                for(int v2 = 0; v2 < arr_field.length; ++v2) {
                    if(!Modifier.isStatic(arr_field[v2].getModifiers())) {
                        ++v3;
                    }
                }
                v1 += v3;
                class0 = class0.getSuperclass();
            }
            while(class0 != null);
            object0 = v1;
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        Integer integer0 = v;
        if(Result.isFailure-impl(object0)) {
            object0 = integer0;
        }
        return ((Number)object0).intValue();
    }

    public static final U7.l access$createConstructor(Class class0) {
        Pair pair0;
        Object object0;
        U7.l l0 = ExceptionsConstructorKt.createConstructor.nullResult.1.INSTANCE;
        int v = o.a(0, class0);
        if(o.a == v) {
            Constructor[] arr_constructor = class0.getConstructors();
            ArrayList arrayList0 = new ArrayList(arr_constructor.length);
            for(int v1 = 0; true; ++v1) {
                object0 = null;
                if(v1 >= arr_constructor.length) {
                    break;
                }
                Constructor constructor0 = arr_constructor[v1];
                Class[] arr_class = constructor0.getParameterTypes();
                int v2 = arr_class.length;
                if(v2 == 0) {
                    pair0 = t.to(new ExceptionsConstructorKt.safeCtor.1(new ExceptionsConstructorKt.createConstructor.1.4(constructor0)), 0);
                }
                else {
                    Class class1 = Throwable.class;
                    Class class2 = String.class;
                    switch(v2) {
                        case 1: {
                            Class class3 = arr_class[0];
                            if(A.areEqual(class3, class2)) {
                                pair0 = t.to(new ExceptionsConstructorKt.safeCtor.1(new ExceptionsConstructorKt.createConstructor.1.2(constructor0)), 2);
                            }
                            else if(A.areEqual(class3, class1)) {
                                pair0 = t.to(new ExceptionsConstructorKt.safeCtor.1(new ExceptionsConstructorKt.createConstructor.1.3(constructor0)), 1);
                            }
                            else {
                                pair0 = t.to(null, -1);
                            }
                            break;
                        }
                        case 2: {
                            pair0 = !A.areEqual(arr_class[0], class2) || !A.areEqual(arr_class[1], class1) ? t.to(null, -1) : t.to(new ExceptionsConstructorKt.safeCtor.1(new ExceptionsConstructorKt.createConstructor.1.1(constructor0)), 3);
                            break;
                        }
                        default: {
                            pair0 = t.to(null, -1);
                        }
                    }
                }
                arrayList0.add(pair0);
            }
            Iterator iterator0 = arrayList0.iterator();
            if(iterator0.hasNext()) {
                object0 = iterator0.next();
                if(iterator0.hasNext()) {
                    int v3 = ((Number)((Pair)object0).getSecond()).intValue();
                    while(true) {
                        Object object1 = iterator0.next();
                        int v4 = ((Number)((Pair)object1).getSecond()).intValue();
                        if(v3 < v4) {
                            object0 = object1;
                            v3 = v4;
                        }
                        if(!iterator0.hasNext()) {
                            break;
                        }
                    }
                }
            }
            if(((Pair)object0) != null) {
                U7.l l1 = (U7.l)((Pair)object0).getFirst();
                return l1 == null ? l0 : l1;
            }
        }
        return l0;
    }

    public static final Throwable tryCopyException(Throwable throwable0) {
        Object object0;
        if(throwable0 instanceof I) {
            try {
                object0 = Result.constructor-impl(((I)throwable0).createCopy());
            }
            catch(Throwable throwable1) {
                object0 = Result.constructor-impl(r.createFailure(throwable1));
            }
            if(Result.isFailure-impl(object0)) {
                object0 = null;
            }
            return (Throwable)object0;
        }
        Class class0 = throwable0.getClass();
        return (Throwable)o.b.get(class0).invoke(throwable0);
    }
}

