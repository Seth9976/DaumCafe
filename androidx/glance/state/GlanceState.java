package androidx.glance.state;

import U7.p;
import android.content.Context;
import androidx.datastore.core.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class GlanceState implements a {
    public static final int $stable;
    public static final GlanceState INSTANCE;
    public static final b a;
    public static final LinkedHashMap b;

    static {
        GlanceState.INSTANCE = new GlanceState();  // 初始化器: Ljava/lang/Object;-><init>()V
        GlanceState.a = MutexKt.Mutex$default(false, 1, null);
        GlanceState.b = new LinkedHashMap();
        GlanceState.$stable = 8;
    }

    public final Object a(Context context0, androidx.glance.state.b b0, String s, d d0) {
        Object object4;
        b b3;
        Object object3;
        Object object2;
        LinkedHashMap linkedHashMap0;
        b b1;
        GlanceState.getDataStore.1 glanceState$getDataStore$10;
        if(d0 instanceof GlanceState.getDataStore.1) {
            glanceState$getDataStore$10 = (GlanceState.getDataStore.1)d0;
            int v = glanceState$getDataStore$10.label;
            if((v & 0x80000000) == 0) {
                glanceState$getDataStore$10 = new GlanceState.getDataStore.1(this, d0);
            }
            else {
                glanceState$getDataStore$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceState$getDataStore$10 = new GlanceState.getDataStore.1(this, d0);
        }
        Object object0 = glanceState$getDataStore$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(glanceState$getDataStore$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                glanceState$getDataStore$10.L$0 = context0;
                glanceState$getDataStore$10.L$1 = b0;
                glanceState$getDataStore$10.L$2 = s;
                b1 = GlanceState.a;
                glanceState$getDataStore$10.L$3 = b1;
                glanceState$getDataStore$10.label = 1;
                if(b1.lock(null, glanceState$getDataStore$10) == object1) {
                    return object1;
                }
                goto label_29;
            }
            case 1: {
                b b2 = (b)glanceState$getDataStore$10.L$3;
                s = (String)glanceState$getDataStore$10.L$2;
                b0 = (androidx.glance.state.b)glanceState$getDataStore$10.L$1;
                Context context1 = (Context)glanceState$getDataStore$10.L$0;
                r.throwOnFailure(object0);
                b1 = b2;
                context0 = context1;
                try {
                label_29:
                    linkedHashMap0 = GlanceState.b;
                    object2 = linkedHashMap0.get(s);
                    if(object2 == null) {
                        glanceState$getDataStore$10.L$0 = s;
                        glanceState$getDataStore$10.L$1 = b1;
                        glanceState$getDataStore$10.L$2 = linkedHashMap0;
                        glanceState$getDataStore$10.L$3 = null;
                        glanceState$getDataStore$10.label = 2;
                        object3 = b0.getDataStore(context0, s, glanceState$getDataStore$10);
                        goto label_42;
                    }
                    else {
                        b3 = b1;
                    }
                    goto label_56;
                }
                catch(Throwable throwable0) {
                    try {
                        b3 = b1;
                        break;
                    label_42:
                        if(object3 == object1) {
                            return object1;
                        }
                        b3 = b1;
                        object2 = (i)object3;
                        linkedHashMap0.put(s, object2);
                        goto label_56;
                    }
                    catch(Throwable throwable0) {
                        break;
                    }
                }
            }
            case 2: {
                Map map0 = (Map)glanceState$getDataStore$10.L$2;
                b3 = (b)glanceState$getDataStore$10.L$1;
                s = (String)glanceState$getDataStore$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object2 = (i)object0;
                    map0.put(s, object2);
                label_56:
                    A.checkNotNull(object2, "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore$lambda$2>");
                    object4 = (i)object2;
                    goto label_62;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b3.unlock(null);
        throw throwable0;
    label_62:
        b3.unlock(null);
        return object4;
    }

    public static final Object access$getDataStore(GlanceState glanceState0, Context context0, androidx.glance.state.b b0, String s, d d0) {
        return glanceState0.a(context0, b0, s, d0);
    }

    @Override  // androidx.glance.state.a
    public Object deleteStore(Context context0, androidx.glance.state.b b0, String s, d d0) {
        b b1;
        androidx.glance.state.GlanceState.deleteStore.1 glanceState$deleteStore$10;
        if(d0 instanceof androidx.glance.state.GlanceState.deleteStore.1) {
            glanceState$deleteStore$10 = (androidx.glance.state.GlanceState.deleteStore.1)d0;
            int v = glanceState$deleteStore$10.label;
            if((v & 0x80000000) == 0) {
                glanceState$deleteStore$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        GlanceState.this = glanceState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceState.this.deleteStore(null, null, null, this);
                    }
                };
            }
            else {
                glanceState$deleteStore$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceState$deleteStore$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    GlanceState.this = glanceState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceState.this.deleteStore(null, null, null, this);
                }
            };
        }
        Object object0 = glanceState$deleteStore$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(glanceState$deleteStore$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                glanceState$deleteStore$10.L$0 = context0;
                glanceState$deleteStore$10.L$1 = b0;
                glanceState$deleteStore$10.L$2 = s;
                b1 = GlanceState.a;
                glanceState$deleteStore$10.L$3 = b1;
                glanceState$deleteStore$10.label = 1;
                if(b1.lock(null, glanceState$deleteStore$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                b b2 = (b)glanceState$deleteStore$10.L$3;
                s = (String)glanceState$deleteStore$10.L$2;
                b0 = (androidx.glance.state.b)glanceState$deleteStore$10.L$1;
                Context context1 = (Context)glanceState$deleteStore$10.L$0;
                r.throwOnFailure(object0);
                b1 = b2;
                context0 = context1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            GlanceState.b.remove(s);
            b0.getLocation(context0, s).delete();
        }
        catch(Throwable throwable0) {
            b1.unlock(null);
            throw throwable0;
        }
        b1.unlock(null);
        return L.INSTANCE;
    }

    @Override  // androidx.glance.state.a
    public Object getValue(Context context0, androidx.glance.state.b b0, String s, d d0) {
        androidx.glance.state.GlanceState.getValue.1 glanceState$getValue$10;
        if(d0 instanceof androidx.glance.state.GlanceState.getValue.1) {
            glanceState$getValue$10 = (androidx.glance.state.GlanceState.getValue.1)d0;
            int v = glanceState$getValue$10.label;
            if((v & 0x80000000) == 0) {
                glanceState$getValue$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        GlanceState.this = glanceState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceState.this.getValue(null, null, null, this);
                    }
                };
            }
            else {
                glanceState$getValue$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceState$getValue$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    GlanceState.this = glanceState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceState.this.getValue(null, null, null, this);
                }
            };
        }
        Object object0 = glanceState$getValue$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(glanceState$getValue$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                glanceState$getValue$10.label = 1;
                object0 = this.a(context0, b0, s, glanceState$getValue$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        h h0 = ((i)object0).getData();
        glanceState$getValue$10.label = 2;
        object0 = j.first(h0, glanceState$getValue$10);
        return object0 == object1 ? object1 : object0;
    }

    @Override  // androidx.glance.state.a
    public Object updateValue(Context context0, androidx.glance.state.b b0, String s, p p0, d d0) {
        androidx.glance.state.GlanceState.updateValue.1 glanceState$updateValue$10;
        if(d0 instanceof androidx.glance.state.GlanceState.updateValue.1) {
            glanceState$updateValue$10 = (androidx.glance.state.GlanceState.updateValue.1)d0;
            int v = glanceState$updateValue$10.label;
            if((v & 0x80000000) == 0) {
                glanceState$updateValue$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        GlanceState.this = glanceState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlanceState.this.updateValue(null, null, null, null, this);
                    }
                };
            }
            else {
                glanceState$updateValue$10.label = v ^ 0x80000000;
            }
        }
        else {
            glanceState$updateValue$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    GlanceState.this = glanceState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlanceState.this.updateValue(null, null, null, null, this);
                }
            };
        }
        Object object0 = glanceState$updateValue$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(glanceState$updateValue$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                glanceState$updateValue$10.L$0 = p0;
                glanceState$updateValue$10.label = 1;
                object0 = this.a(context0, b0, s, glanceState$updateValue$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                p0 = (p)glanceState$updateValue$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        glanceState$updateValue$10.L$0 = null;
        glanceState$updateValue$10.label = 2;
        object0 = ((i)object0).updateData(p0, glanceState$updateValue$10);
        return object0 == object1 ? object1 : object0;
    }
}

