package kotlin.reflect.full;

import O7.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.K;
import kotlin.r;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.c;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KParameterImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.Z;
import kotlin.reflect.q;

public abstract class KCallables {
    public static final Object callSuspend(c c0, Object[] arr_object, d d0) {
        kotlin.reflect.full.KCallables.callSuspend.1 kCallables$callSuspend$10;
        if(d0 instanceof kotlin.reflect.full.KCallables.callSuspend.1) {
            kCallables$callSuspend$10 = (kotlin.reflect.full.KCallables.callSuspend.1)d0;
            int v = kCallables$callSuspend$10.label;
            if((v & 0x80000000) == 0) {
                kCallables$callSuspend$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return KCallables.callSuspend(null, null, this);
                    }
                };
            }
            else {
                kCallables$callSuspend$10.label = v ^ 0x80000000;
            }
        }
        else {
            kCallables$callSuspend$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return KCallables.callSuspend(null, null, this);
                }
            };
        }
        Object object0 = kCallables$callSuspend$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(kCallables$callSuspend$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!c0.isSuspend()) {
                    return c0.call(Arrays.copyOf(arr_object, arr_object.length));
                }
                if(!(c0 instanceof h)) {
                    throw new IllegalArgumentException("Cannot callSuspend on a property " + c0 + ": suspend properties are not supported yet");
                }
                kCallables$callSuspend$10.L$0 = c0;
                kCallables$callSuspend$10.L$1 = arr_object;
                kCallables$callSuspend$10.label = 1;
                K k0 = new K(2);
                k0.addSpread(arr_object);
                k0.add(kCallables$callSuspend$10);
                object0 = c0.call(k0.toArray(new Object[k0.size()]));
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(kCallables$callSuspend$10);
                }
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                Object[] arr_object1 = (Object[])kCallables$callSuspend$10.L$1;
                c0 = (c)kCallables$callSuspend$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return A.areEqual(c0.getReturnType().getClassifier(), G.getOrCreateKotlinClass(L.class)) && !c0.getReturnType().isMarkedNullable() ? L.INSTANCE : object0;
    }

    public static final Object callSuspendBy(c c0, Map map0, d d0) {
        kotlin.reflect.full.KCallables.callSuspendBy.1 kCallables$callSuspendBy$10;
        if(d0 instanceof kotlin.reflect.full.KCallables.callSuspendBy.1) {
            kCallables$callSuspendBy$10 = (kotlin.reflect.full.KCallables.callSuspendBy.1)d0;
            int v = kCallables$callSuspendBy$10.label;
            if((v & 0x80000000) == 0) {
                kCallables$callSuspendBy$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return KCallables.callSuspendBy(null, null, this);
                    }
                };
            }
            else {
                kCallables$callSuspendBy$10.label = v ^ 0x80000000;
            }
        }
        else {
            kCallables$callSuspendBy$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return KCallables.callSuspendBy(null, null, this);
                }
            };
        }
        Object object0 = kCallables$callSuspendBy$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(kCallables$callSuspendBy$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!c0.isSuspend()) {
                    return c0.callBy(map0);
                }
                if(!(c0 instanceof h)) {
                    throw new IllegalArgumentException("Cannot callSuspendBy on a property " + c0 + ": suspend properties are not supported yet");
                }
                KCallableImpl kCallableImpl0 = Z.asKCallableImpl(c0);
                if(kCallableImpl0 == null) {
                    throw new KotlinReflectionInternalError("This callable does not support a default call: " + c0);
                }
                kCallables$callSuspendBy$10.L$0 = c0;
                kCallables$callSuspendBy$10.L$1 = map0;
                kCallables$callSuspendBy$10.L$2 = kCallableImpl0;
                kCallables$callSuspendBy$10.label = 1;
                object0 = kCallableImpl0.callDefaultMethod$kotlin_reflection(map0, kCallables$callSuspendBy$10);
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(kCallables$callSuspendBy$10);
                }
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                KCallableImpl kCallableImpl1 = (KCallableImpl)kCallables$callSuspendBy$10.L$2;
                Map map1 = (Map)kCallables$callSuspendBy$10.L$1;
                c0 = (c)kCallables$callSuspendBy$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return A.areEqual(c0.getReturnType().getClassifier(), G.getOrCreateKotlinClass(L.class)) && !c0.getReturnType().isMarkedNullable() ? L.INSTANCE : object0;
    }

    public static final q findParameterByName(c c0, String s) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(s, "name");
        Object object0 = null;
        boolean z = false;
        Object object1 = null;
        Iterator iterator0 = c0.getParameters().iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                if(!z) {
                    break;
                }
                object0 = object1;
                break;
            }
            Object object2 = iterator0.next();
            if(A.areEqual(((KParameterImpl)(((q)object2))).getName(), s)) {
                if(z) {
                    break;
                }
                z = true;
                object1 = object2;
            }
        }
        return (q)object0;
    }

    public static final q getExtensionReceiverParameter(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        Object object0 = null;
        boolean z = false;
        Object object1 = null;
        Iterator iterator0 = c0.getParameters().iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                if(!z) {
                    break;
                }
                object0 = object1;
                break;
            }
            Object object2 = iterator0.next();
            if(((KParameterImpl)(((q)object2))).getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                if(z) {
                    break;
                }
                z = true;
                object1 = object2;
            }
        }
        return (q)object0;
    }

    public static void getExtensionReceiverParameter$annotations(c c0) {
    }

    public static final q getInstanceParameter(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        Object object0 = null;
        boolean z = false;
        Object object1 = null;
        Iterator iterator0 = c0.getParameters().iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                if(!z) {
                    break;
                }
                object0 = object1;
                break;
            }
            Object object2 = iterator0.next();
            if(((KParameterImpl)(((q)object2))).getKind() == KParameter.Kind.INSTANCE) {
                if(z) {
                    break;
                }
                z = true;
                object1 = object2;
            }
        }
        return (q)object0;
    }

    public static void getInstanceParameter$annotations(c c0) {
    }

    public static final List getValueParameters(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        Iterable iterable0 = c0.getParameters();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((KParameterImpl)(((q)object0))).getKind() == KParameter.Kind.VALUE) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static void getValueParameters$annotations(c c0) {
    }
}

