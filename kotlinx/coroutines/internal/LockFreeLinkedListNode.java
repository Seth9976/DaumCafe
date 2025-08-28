package kotlinx.coroutines.internal;

import U7.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.Y;

public class LockFreeLinkedListNode {
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;
    private volatile Object _removedRef$volatile;
    public static final AtomicReferenceFieldUpdater b;
    public static final AtomicReferenceFieldUpdater c;
    public static final AtomicReferenceFieldUpdater d;

    static {
        LockFreeLinkedListNode.b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");
        LockFreeLinkedListNode.c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");
        LockFreeLinkedListNode.d = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    }

    public LockFreeLinkedListNode() {
        super();
        this._next$volatile = this;
        this._prev$volatile = this;
    }

    public final LockFreeLinkedListNode a() {
        LockFreeLinkedListNode lockFreeLinkedListNode1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0;
    alab1:
        while(true) {
            atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.c;
            LockFreeLinkedListNode lockFreeLinkedListNode0 = (LockFreeLinkedListNode)atomicReferenceFieldUpdater0.get(this);
            lockFreeLinkedListNode1 = lockFreeLinkedListNode0;
            while(true) {
                LockFreeLinkedListNode lockFreeLinkedListNode2 = null;
            label_4:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = LockFreeLinkedListNode.b;
                Object object0 = atomicReferenceFieldUpdater1.get(lockFreeLinkedListNode1);
                if(object0 == this) {
                    if(lockFreeLinkedListNode0 == lockFreeLinkedListNode1) {
                        return lockFreeLinkedListNode1;
                    }
                    do {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, lockFreeLinkedListNode0, lockFreeLinkedListNode1)) {
                            return lockFreeLinkedListNode1;
                        }
                    }
                    while(atomicReferenceFieldUpdater0.get(this) == lockFreeLinkedListNode0);
                    break;
                }
                if(this.isRemoved()) {
                    return null;
                }
                if(object0 == null) {
                    return lockFreeLinkedListNode1;
                }
                if(object0 instanceof G) {
                    ((G)object0).perform(lockFreeLinkedListNode1);
                    break;
                }
                if(!(object0 instanceof H)) {
                    A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    lockFreeLinkedListNode2 = lockFreeLinkedListNode1;
                    lockFreeLinkedListNode1 = (LockFreeLinkedListNode)object0;
                    goto label_4;
                }
                if(lockFreeLinkedListNode2 == null) {
                    break alab1;
                }
                LockFreeLinkedListNode lockFreeLinkedListNode3 = ((H)object0).ref;
            label_27:
                if(!atomicReferenceFieldUpdater1.compareAndSet(lockFreeLinkedListNode2, lockFreeLinkedListNode1, lockFreeLinkedListNode3)) {
                    if(atomicReferenceFieldUpdater1.get(lockFreeLinkedListNode2) == lockFreeLinkedListNode1) {
                        goto label_27;
                    }
                    break;
                }
                lockFreeLinkedListNode1 = lockFreeLinkedListNode2;
            }
        }
        lockFreeLinkedListNode1 = (LockFreeLinkedListNode)atomicReferenceFieldUpdater0.get(lockFreeLinkedListNode1);
        goto label_4;
    }

    public final void addLast(LockFreeLinkedListNode lockFreeLinkedListNode0) {
        while(!this.getPrevNode().addNext(lockFreeLinkedListNode0, this)) {
        }
    }

    public final boolean addLastIf(LockFreeLinkedListNode lockFreeLinkedListNode0, a a0) {
        x x0 = new x(lockFreeLinkedListNode0, a0);
    alab1:
        while(true) {
            switch(this.getPrevNode().tryCondAddNext(lockFreeLinkedListNode0, this, x0)) {
                case 1: {
                    return true;
                }
                case 2: {
                    break alab1;
                }
            }
        }
        return false;
    }

    public final boolean addNext(LockFreeLinkedListNode lockFreeLinkedListNode0, LockFreeLinkedListNode lockFreeLinkedListNode1) {
        LockFreeLinkedListNode.c.set(lockFreeLinkedListNode0, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.b;
        atomicReferenceFieldUpdater0.set(lockFreeLinkedListNode0, lockFreeLinkedListNode1);
        do {
            if(atomicReferenceFieldUpdater0.compareAndSet(this, lockFreeLinkedListNode1, lockFreeLinkedListNode0)) {
                lockFreeLinkedListNode0.b(lockFreeLinkedListNode1);
                return true;
            }
        }
        while(atomicReferenceFieldUpdater0.get(this) == lockFreeLinkedListNode1);
        return false;
    }

    public final boolean addOneIfEmpty(LockFreeLinkedListNode lockFreeLinkedListNode0) {
        LockFreeLinkedListNode.c.set(lockFreeLinkedListNode0, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.b;
        atomicReferenceFieldUpdater0.set(lockFreeLinkedListNode0, this);
        while(true) {
            if(this.getNext() != this) {
                return false;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, this, lockFreeLinkedListNode0)) {
                    lockFreeLinkedListNode0.b(this);
                    return true;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == this);
        }
    }

    public final void b(LockFreeLinkedListNode lockFreeLinkedListNode0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.c;
            LockFreeLinkedListNode lockFreeLinkedListNode1 = (LockFreeLinkedListNode)atomicReferenceFieldUpdater0.get(lockFreeLinkedListNode0);
            if(this.getNext() != lockFreeLinkedListNode0) {
                return;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(lockFreeLinkedListNode0, lockFreeLinkedListNode1, this)) {
                    if(this.isRemoved()) {
                        lockFreeLinkedListNode0.a();
                    }
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(lockFreeLinkedListNode0) == lockFreeLinkedListNode1);
        }
    }

    public final Object getNext() {
        Object object0;
        while(true) {
            object0 = LockFreeLinkedListNode.b.get(this);
            if(!(object0 instanceof G)) {
                break;
            }
            ((G)object0).perform(this);
        }
        return object0;
    }

    public final LockFreeLinkedListNode getNextNode() {
        Object object0 = this.getNext();
        H h0 = object0 instanceof H ? ((H)object0) : null;
        if(h0 != null) {
            LockFreeLinkedListNode lockFreeLinkedListNode0 = h0.ref;
            if(lockFreeLinkedListNode0 != null) {
                return lockFreeLinkedListNode0;
            }
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (LockFreeLinkedListNode)object0;
    }

    public final LockFreeLinkedListNode getPrevNode() {
        LockFreeLinkedListNode lockFreeLinkedListNode0 = this.a();
        if(lockFreeLinkedListNode0 == null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.c;
            for(lockFreeLinkedListNode0 = (LockFreeLinkedListNode)atomicReferenceFieldUpdater0.get(this); lockFreeLinkedListNode0.isRemoved(); lockFreeLinkedListNode0 = (LockFreeLinkedListNode)atomicReferenceFieldUpdater0.get(lockFreeLinkedListNode0)) {
            }
        }
        return lockFreeLinkedListNode0;
    }

    public boolean isRemoved() {
        return this.getNext() instanceof H;
    }

    public final w makeCondAddOp(LockFreeLinkedListNode lockFreeLinkedListNode0, a a0) {
        return new x(lockFreeLinkedListNode0, a0);
    }

    public boolean remove() {
        return this.removeOrNext() == null;
    }

    public final LockFreeLinkedListNode removeOrNext() {
        while(true) {
            Object object0 = this.getNext();
            if(object0 instanceof H) {
                return ((H)object0).ref;
            }
            if(object0 == this) {
                return (LockFreeLinkedListNode)object0;
            }
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            ((LockFreeLinkedListNode)object0).getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.d;
            H h0 = (H)atomicReferenceFieldUpdater0.get(((LockFreeLinkedListNode)object0));
            if(h0 == null) {
                h0 = new H(((LockFreeLinkedListNode)object0));
                atomicReferenceFieldUpdater0.set(((LockFreeLinkedListNode)object0), h0);
            }
            do {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = LockFreeLinkedListNode.b;
                if(atomicReferenceFieldUpdater1.compareAndSet(this, object0, h0)) {
                    ((LockFreeLinkedListNode)object0).a();
                    return null;
                }
            }
            while(atomicReferenceFieldUpdater1.get(this) == object0);
        }
    }

    @Override
    public String toString() {
        return new PropertyReference0Impl() {
            {
                super(object0, Y.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
            }

            @Override  // kotlin.jvm.internal.PropertyReference0Impl
            public Object get() {
                return Y.getClassSimpleName(this.receiver);
            }
        } + '@' + Y.getHexAddress(this);
    }

    public final int tryCondAddNext(LockFreeLinkedListNode lockFreeLinkedListNode0, LockFreeLinkedListNode lockFreeLinkedListNode1, w w0) {
        LockFreeLinkedListNode.c.set(lockFreeLinkedListNode0, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = LockFreeLinkedListNode.b;
        atomicReferenceFieldUpdater0.set(lockFreeLinkedListNode0, lockFreeLinkedListNode1);
        w0.oldNext = lockFreeLinkedListNode1;
        do {
            if(atomicReferenceFieldUpdater0.compareAndSet(this, lockFreeLinkedListNode1, w0)) {
                return w0.perform(this) == null ? 1 : 2;
            }
        }
        while(atomicReferenceFieldUpdater0.get(this) == lockFreeLinkedListNode1);
        return 0;
    }

    public final void validateNode$kotlinx_coroutines_core(LockFreeLinkedListNode lockFreeLinkedListNode0, LockFreeLinkedListNode lockFreeLinkedListNode1) {
    }
}

