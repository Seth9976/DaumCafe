package me.saket.telephoto.subsamplingimage.internal;

import U7.p;
import java.util.List;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;

public final class ResourcePool {
    public final List a;
    public final k b;

    public ResourcePool(List list0) {
        A.checkNotNullParameter(list0, "resources");
        super();
        this.a = list0;
        k k0 = n.Channel$default(0x7FFFFFFF, null, null, 6, null);
        for(Object object0: list0) {
            k0.trySend-JP2dKIU(object0);
        }
        this.b = k0;
    }

    public final Object borrow(p p0, d d0) {
        Object object4;
        Throwable throwable0;
        ResourcePool resourcePool0;
        Object object3;
        me.saket.telephoto.subsamplingimage.internal.ResourcePool.borrow.1 resourcePool$borrow$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.internal.ResourcePool.borrow.1) {
            resourcePool$borrow$10 = (me.saket.telephoto.subsamplingimage.internal.ResourcePool.borrow.1)d0;
            int v = resourcePool$borrow$10.label;
            if((v & 0x80000000) == 0) {
                resourcePool$borrow$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        ResourcePool.this = resourcePool0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ResourcePool.this.borrow(null, this);
                    }
                };
            }
            else {
                resourcePool$borrow$10.label = v ^ 0x80000000;
            }
        }
        else {
            resourcePool$borrow$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    ResourcePool.this = resourcePool0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ResourcePool.this.borrow(null, this);
                }
            };
        }
        Object object0 = resourcePool$borrow$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(resourcePool$borrow$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                resourcePool$borrow$10.L$0 = this;
                resourcePool$borrow$10.L$1 = p0;
                resourcePool$borrow$10.label = 1;
                object0 = this.b.receive(resourcePool$borrow$10);
                if(object0 == object1) {
                    return object1;
                }
                resourcePool0 = this;
                break;
            }
            case 1: {
                p0 = (p)resourcePool$borrow$10.L$1;
                resourcePool0 = (ResourcePool)resourcePool$borrow$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                object3 = resourcePool$borrow$10.L$1;
                resourcePool0 = (ResourcePool)resourcePool$borrow$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    resourcePool$borrow$10.L$0 = object0;
                    resourcePool$borrow$10.L$1 = null;
                    resourcePool$borrow$10.label = 3;
                    return resourcePool0.b.send(object3, resourcePool$borrow$10) == object1 ? object1 : object0;
                }
                catch(Throwable throwable1) {
                    object0 = object3;
                    throwable0 = throwable1;
                    goto label_45;
                }
            }
            case 3: {
                Object object2 = resourcePool$borrow$10.L$0;
                r.throwOnFailure(object0);
                return object2;
            }
            case 4: {
                throwable0 = (Throwable)resourcePool$borrow$10.L$0;
                r.throwOnFailure(object0);
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            resourcePool$borrow$10.L$0 = resourcePool0;
            resourcePool$borrow$10.L$1 = object0;
            resourcePool$borrow$10.label = 2;
            object4 = p0.invoke(object0, resourcePool$borrow$10);
            goto label_51;
        }
        catch(Throwable throwable0) {
        }
    label_45:
        resourcePool$borrow$10.L$0 = throwable0;
        resourcePool$borrow$10.L$1 = null;
        resourcePool$borrow$10.label = 4;
        if(resourcePool0.b.send(object0, resourcePool$borrow$10) != object1) {
            throw throwable0;
        }
        return object1;
    label_51:
        if(object4 == object1) {
            return object1;
        }
        Object object5 = object0;
        object0 = object4;
        object3 = object5;
        resourcePool$borrow$10.L$0 = object0;
        resourcePool$borrow$10.L$1 = null;
        resourcePool$borrow$10.label = 3;
        return resourcePool0.b.send(object3, resourcePool$borrow$10) == object1 ? object1 : object0;
    }

    public final List getResources() {
        return this.a;
    }
}

