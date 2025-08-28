package kotlin.sequences;

import O7.f;
import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class u extends v implements a, Iterator, d {
    public int b;
    public Object c;
    public Iterator d;
    public d e;

    public u() {
        super();
    }

    public final RuntimeException a() {
        switch(this.b) {
            case 4: {
                return new NoSuchElementException();
            }
            case 5: {
                return new IllegalStateException("Iterator has failed.");
            }
            default: {
                return new IllegalStateException("Unexpected state of the iterator: " + this.b);
            }
        }
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final d getNextStep() {
        return this.e;
    }

    @Override
    public boolean hasNext() {
        while(true) {
            int v = this.b;
            if(v != 0) {
                switch(v) {
                    case 1: {
                        Iterator iterator0 = this.d;
                        A.checkNotNull(iterator0);
                        if(iterator0.hasNext()) {
                            this.b = 2;
                            return true;
                        }
                        this.d = null;
                        break;
                    }
                    case 2: 
                    case 3: {
                        return true;
                    }
                    case 4: {
                        return false;
                    }
                    default: {
                        throw this.a();
                    }
                }
            }
            this.b = 5;
            d d0 = this.e;
            A.checkNotNull(d0);
            this.e = null;
            d0.resumeWith(L.INSTANCE);
        }
    }

    @Override
    public Object next() {
        switch(this.b) {
            case 0: 
            case 1: {
                if(!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return this.next();
            }
            case 2: {
                this.b = 1;
                Iterator iterator0 = this.d;
                A.checkNotNull(iterator0);
                return iterator0.next();
            }
            case 3: {
                this.b = 0;
                Object object1 = this.c;
                this.c = null;
                return object1;
            }
            default: {
                throw this.a();
            }
        }
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        r.throwOnFailure(object0);
        this.b = 4;
    }

    public final void setNextStep(d d0) {
        this.e = d0;
    }

    @Override  // kotlin.sequences.v
    public Object yield(Object object0, d d0) {
        this.c = object0;
        this.b = 3;
        this.e = d0;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if(object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // kotlin.sequences.v
    public Object yieldAll(Iterator iterator0, d d0) {
        if(!iterator0.hasNext()) {
            return L.INSTANCE;
        }
        this.d = iterator0;
        this.b = 2;
        this.e = d0;
        Object object0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

