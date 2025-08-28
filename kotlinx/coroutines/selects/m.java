package kotlinx.coroutines.selects;

import O7.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p;
import kotlinx.coroutines.s;
import kotlinx.coroutines.u;

public class m implements p, d, o {
    public final kotlin.coroutines.m b;
    public ArrayList c;
    public Object d;
    public int e;
    public Object f;
    public static final AtomicReferenceFieldUpdater g;
    private volatile Object state$volatile;

    static {
        m.g = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "state$volatile");
    }

    public m(kotlin.coroutines.m m0) {
        super();
        this.b = m0;
        this.state$volatile = kotlinx.coroutines.selects.p.access$getSTATE_REG$p();
        this.c = new ArrayList(2);
        this.e = -1;
        this.f = kotlinx.coroutines.selects.p.access$getNO_RESULT$p();
    }

    public final Object a(kotlin.coroutines.d d0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.g;
        Object object0 = atomicReferenceFieldUpdater0.get(this);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        Object object1 = this.f;
        ArrayList arrayList0 = this.c;
        if(arrayList0 != null) {
            for(Object object2: arrayList0) {
                l l0 = (l)object2;
                if(l0 != ((l)object0)) {
                    l0.dispose();
                }
            }
            atomicReferenceFieldUpdater0.set(this, kotlinx.coroutines.selects.p.access$getSTATE_COMPLETED$p());
            this.f = kotlinx.coroutines.selects.p.access$getNO_RESULT$p();
            this.c = null;
        }
        return ((l)object0).invokeBlock(((l)object0).processResult(object1), d0);
    }

    public static final Object access$complete(m m0, kotlin.coroutines.d d0) {
        return m0.a(d0);
    }

    public static final boolean access$getInRegistrationPhase(m m0) {
        m0.getClass();
        Object object0 = m.g.get(m0);
        return object0 == kotlinx.coroutines.selects.p.access$getSTATE_REG$p() || object0 instanceof List;
    }

    public static final boolean access$isCancelled(m m0) {
        m0.getClass();
        return m.g.get(m0) == kotlinx.coroutines.selects.p.access$getSTATE_CANCELLED$p();
    }

    public static final Object access$processResultAndInvokeBlockRecoveringException(m m0, l l0, Object object0, kotlin.coroutines.d d0) {
        SelectImplementation.processResultAndInvokeBlockRecoveringException.1 selectImplementation$processResultAndInvokeBlockRecoveringException$10;
        m0.getClass();
        if(d0 instanceof SelectImplementation.processResultAndInvokeBlockRecoveringException.1) {
            selectImplementation$processResultAndInvokeBlockRecoveringException$10 = (SelectImplementation.processResultAndInvokeBlockRecoveringException.1)d0;
            int v = selectImplementation$processResultAndInvokeBlockRecoveringException$10.label;
            if((v & 0x80000000) == 0) {
                selectImplementation$processResultAndInvokeBlockRecoveringException$10 = new SelectImplementation.processResultAndInvokeBlockRecoveringException.1(m0, d0);
            }
            else {
                selectImplementation$processResultAndInvokeBlockRecoveringException$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectImplementation$processResultAndInvokeBlockRecoveringException$10 = new SelectImplementation.processResultAndInvokeBlockRecoveringException.1(m0, d0);
        }
        Object object1 = selectImplementation$processResultAndInvokeBlockRecoveringException$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(selectImplementation$processResultAndInvokeBlockRecoveringException$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Object object3 = l0.processResult(object0);
                selectImplementation$processResultAndInvokeBlockRecoveringException$10.label = 1;
                object1 = l0.invokeBlock(object3, selectImplementation$processResultAndInvokeBlockRecoveringException$10);
                return object1 == object2 ? object2 : object1;
            }
            case 1: {
                r.throwOnFailure(object1);
                return object1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final void access$reregisterClause(m m0, Object object0) {
        l l0 = m0.c(object0);
        A.checkNotNull(l0);
        l0.disposableHandleOrSegment = null;
        l0.indexInSegment = -1;
        m0.register(l0, true);
    }

    public static final Object access$waitUntilSelected(m m0, kotlin.coroutines.d d0) {
        return m0.e(d0);
    }

    public final Object b(kotlin.coroutines.d d0) {
        m m0;
        SelectImplementation.doSelectSuspend.1 selectImplementation$doSelectSuspend$10;
        if(d0 instanceof SelectImplementation.doSelectSuspend.1) {
            selectImplementation$doSelectSuspend$10 = (SelectImplementation.doSelectSuspend.1)d0;
            int v = selectImplementation$doSelectSuspend$10.label;
            if((v & 0x80000000) == 0) {
                selectImplementation$doSelectSuspend$10 = new SelectImplementation.doSelectSuspend.1(this, d0);
            }
            else {
                selectImplementation$doSelectSuspend$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectImplementation$doSelectSuspend$10 = new SelectImplementation.doSelectSuspend.1(this, d0);
        }
        Object object0 = selectImplementation$doSelectSuspend$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(selectImplementation$doSelectSuspend$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                selectImplementation$doSelectSuspend$10.L$0 = this;
                selectImplementation$doSelectSuspend$10.label = 1;
                if(this.e(selectImplementation$doSelectSuspend$10) == object1) {
                    return object1;
                }
                m0 = this;
                break;
            }
            case 1: {
                m0 = (m)selectImplementation$doSelectSuspend$10.L$0;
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
        selectImplementation$doSelectSuspend$10.L$0 = null;
        selectImplementation$doSelectSuspend$10.label = 2;
        object0 = m0.a(selectImplementation$doSelectSuspend$10);
        return object0 == object1 ? object1 : object0;
    }

    public final l c(Object object0) {
        ArrayList arrayList0 = this.c;
        Object object1 = null;
        if(arrayList0 == null) {
            return null;
        }
        for(Object object2: arrayList0) {
            if(((l)object2).clauseObject == object0) {
                object1 = object2;
                break;
            }
            if(false) {
                break;
            }
        }
        if(((l)object1) == null) {
            throw new IllegalStateException(("Clause with object " + object0 + " is not found").toString());
        }
        return (l)object1;
    }

    public final int d(Object object0, Object object1) {
        boolean z;
        Object object2;
        while(true) {
            while(true) {
                while(true) {
                label_0:
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.g;
                    object2 = atomicReferenceFieldUpdater0.get(this);
                    z = false;
                    if(!(object2 instanceof kotlinx.coroutines.r)) {
                        break;
                    }
                    l l0 = this.c(object0);
                    if(l0 != null) {
                        U7.l l1 = l0.createOnCancellationAction(this, object1);
                        do {
                            if(atomicReferenceFieldUpdater0.compareAndSet(this, object2, l0)) {
                                this.f = object1;
                                if(kotlinx.coroutines.selects.p.access$tryResume(((kotlinx.coroutines.r)object2), l1)) {
                                    return 0;
                                }
                                this.f = kotlinx.coroutines.selects.p.access$getNO_RESULT$p();
                                return 2;
                            }
                        }
                        while(atomicReferenceFieldUpdater0.get(this) == object2);
                    }
                }
                if((A.areEqual(object2, kotlinx.coroutines.selects.p.access$getSTATE_COMPLETED$p()) ? true : object2 instanceof l)) {
                    return 3;
                }
                if(A.areEqual(object2, kotlinx.coroutines.selects.p.access$getSTATE_CANCELLED$p())) {
                    return 2;
                }
                if(A.areEqual(object2, kotlinx.coroutines.selects.p.access$getSTATE_REG$p())) {
                    List list0 = f0.listOf(object0);
                    do {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, object2, list0)) {
                            z = true;
                            break;
                        }
                    }
                    while(atomicReferenceFieldUpdater0.get(this) == object2);
                    if(z) {
                        return 1;
                    }
                    goto label_0;
                }
                break;
            }
            if(!(object2 instanceof List)) {
                break;
            }
            List list1 = s0.plus(((Collection)object2), object0);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object2, list1)) {
                    z = true;
                    break;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object2);
            if(z) {
                return 1;
            }
        }
        throw new IllegalStateException(("Unexpected state: " + object2).toString());
    }

    @Override  // kotlinx.coroutines.selects.o
    public void disposeOnCompletion(l0 l00) {
        this.d = l00;
    }

    // 去混淆评级： 低(20)
    public Object doSelect(kotlin.coroutines.d d0) {
        return m.g.get(this) instanceof l ? this.a(d0) : this.b(d0);
    }

    public final Object e(kotlin.coroutines.d d0) {
        Object object0;
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.g;
        while(true) {
            object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == kotlinx.coroutines.selects.p.access$getSTATE_REG$p()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = m.g;
                do {
                    if(atomicReferenceFieldUpdater1.compareAndSet(this, object0, s0)) {
                        u.invokeOnCancellation(s0, this);
                        goto label_26;
                    }
                }
                while(atomicReferenceFieldUpdater1.get(this) == object0);
            }
            else {
                if(!(object0 instanceof List)) {
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = m.g;
                N n0 = kotlinx.coroutines.selects.p.access$getSTATE_REG$p();
                do {
                    if(atomicReferenceFieldUpdater2.compareAndSet(this, object0, n0)) {
                        for(Object object1: ((Iterable)object0)) {
                            m.access$reregisterClause(this, object1);
                        }
                        break;
                    }
                }
                while(atomicReferenceFieldUpdater2.get(this) == object0);
            }
        }
        if(!(object0 instanceof l)) {
            throw new IllegalStateException(("unexpected state: " + object0).toString());
        }
        U7.l l0 = ((l)object0).createOnCancellationAction(this, this.f);
        s0.resume(L.INSTANCE, l0);
    label_26:
        Object object2 = s0.getResult();
        if(object2 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object2 == a.getCOROUTINE_SUSPENDED() ? object2 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.selects.o
    public kotlin.coroutines.m getContext() {
        return this.b;
    }

    @Override  // kotlinx.coroutines.p
    public void invoke(Throwable throwable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.g;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == kotlinx.coroutines.selects.p.access$getSTATE_COMPLETED$p()) {
                return;
            }
            N n0 = kotlinx.coroutines.selects.p.access$getSTATE_CANCELLED$p();
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, n0)) {
                    ArrayList arrayList0 = this.c;
                    if(arrayList0 == null) {
                        return;
                    }
                    for(Object object1: arrayList0) {
                        ((l)object1).dispose();
                    }
                    this.f = kotlinx.coroutines.selects.p.access$getNO_RESULT$p();
                    this.c = null;
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
        }
    }

    @Override  // kotlinx.coroutines.selects.d
    public void invoke(e e0, U7.l l0) {
        m.register$default(this, new l(this, ((kotlinx.coroutines.selects.f)e0).getClauseObject(), ((kotlinx.coroutines.selects.f)e0).getRegFunc(), ((kotlinx.coroutines.selects.f)e0).getProcessResFunc(), kotlinx.coroutines.selects.p.getPARAM_CLAUSE_0(), l0, ((kotlinx.coroutines.selects.f)e0).getOnCancellationConstructor()), false, 1, null);
    }

    @Override  // kotlinx.coroutines.selects.d
    public void invoke(g g0, U7.p p0) {
        m.register$default(this, new l(this, ((h)g0).getClauseObject(), ((h)g0).getRegFunc(), ((h)g0).getProcessResFunc(), null, p0, ((h)g0).getOnCancellationConstructor()), false, 1, null);
    }

    @Override  // kotlinx.coroutines.selects.d
    public void invoke(i i0, U7.p p0) {
        c.invoke(this, i0, p0);
    }

    @Override  // kotlinx.coroutines.selects.d
    public void invoke(i i0, Object object0, U7.p p0) {
        m.register$default(this, new l(this, ((j)i0).getClauseObject(), ((j)i0).getRegFunc(), ((j)i0).getProcessResFunc(), object0, p0, ((j)i0).getOnCancellationConstructor()), false, 1, null);
    }

    @Override  // kotlinx.coroutines.selects.o
    public void invokeOnCancellation(K k0, int v) {
        this.d = k0;
        this.e = v;
    }

    @Override  // kotlinx.coroutines.selects.d
    @kotlin.f
    public void onTimeout(long v, U7.l l0) {
        c.onTimeout(this, v, l0);
    }

    public final void register(l l0, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = m.g;
        if(atomicReferenceFieldUpdater0.get(this) instanceof l) {
            return;
        }
        if(!z) {
            Object object0 = l0.clauseObject;
            ArrayList arrayList0 = this.c;
            A.checkNotNull(arrayList0);
            if(arrayList0 == null || !arrayList0.isEmpty()) {
                for(Object object1: arrayList0) {
                    if(((l)object1).clauseObject == object0) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + object0).toString());
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        if(l0.tryRegisterAsWaiter(this)) {
            if(!z) {
                ArrayList arrayList1 = this.c;
                A.checkNotNull(arrayList1);
                arrayList1.add(l0);
            }
            l0.disposableHandleOrSegment = this.d;
            l0.indexInSegment = this.e;
            this.d = null;
            this.e = -1;
            return;
        }
        atomicReferenceFieldUpdater0.set(this, l0);
    }

    public static void register$default(m m0, l l0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if((v & 1) != 0) {
            z = false;
        }
        m0.register(l0, z);
    }

    @Override  // kotlinx.coroutines.selects.o
    public void selectInRegistrationPhase(Object object0) {
        this.f = object0;
    }

    @Override  // kotlinx.coroutines.selects.o
    public boolean trySelect(Object object0, Object object1) {
        return this.d(object0, object1) == 0;
    }

    public final TrySelectDetailedResult trySelectDetailed(Object object0, Object object1) {
        return kotlinx.coroutines.selects.p.access$TrySelectDetailedResult(this.d(object0, object1));
    }
}

