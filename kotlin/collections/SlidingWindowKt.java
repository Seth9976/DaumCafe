package kotlin.collections;

import U7.p;
import Z7.B;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.sequences.t;
import kotlin.sequences.v;
import kotlin.sequences.x;

public abstract class SlidingWindowKt {
    public static final void checkWindowSizeStep(int v, int v1) {
        if(v <= 0 || v1 <= 0) {
            throw new IllegalArgumentException((v == v1 ? "size " + v + " must be greater than zero." : "Both size " + v + " and step " + v1 + " must be greater than zero.").toString());
        }
    }

    public static final Iterator windowedIterator(Iterator iterator0, int v, int v1, boolean z, boolean z1) {
        A.checkNotNullParameter(iterator0, "iterator");
        return !iterator0.hasNext() ? u0.INSTANCE : x.iterator(new p(v, v1, iterator0, z1, z, null) {
            final Iterator $iterator;
            final boolean $partialWindows;
            final boolean $reuseBuffer;
            final int $size;
            final int $step;
            int I$0;
            int I$1;
            int I$2;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$size = v;
                this.$step = v1;
                this.$iterator = iterator0;
                this.$reuseBuffer = z;
                this.$partialWindows = z1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.collections.SlidingWindowKt.windowedIterator.1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.collections.SlidingWindowKt.windowedIterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                R0 r01;
                int v2;
                int v1;
                R0 r02;
                Iterator iterator0;
                int v3;
                int v5;
                ArrayList arrayList1;
                Iterator iterator1;
                int v4;
                v v0 = (v)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        int v6 = B.coerceAtMost(this.$size, 0x400);
                        v1 = this.$step - this.$size;
                        if(v1 >= 0) {
                            v4 = v6;
                            v5 = 0;
                            arrayList1 = new ArrayList(v6);
                            iterator1 = this.$iterator;
                            while(iterator1.hasNext()) {
                                Object object2 = iterator1.next();
                                if(v5 > 0) {
                                    --v5;
                                }
                                else {
                                    arrayList1.add(object2);
                                    if(arrayList1.size() == this.$size) {
                                        this.L$0 = v0;
                                        this.L$1 = arrayList1;
                                        this.L$2 = iterator1;
                                        this.L$3 = null;
                                        this.I$0 = v4;
                                        this.I$1 = v1;
                                        this.I$2 = v5;
                                        this.label = 1;
                                        if(v0.yield(arrayList1, this) == object1) {
                                            return object1;
                                        }
                                        v5 = v1;
                                    label_55:
                                        if(this.$reuseBuffer) {
                                            arrayList1.clear();
                                        }
                                        else {
                                            arrayList1 = new ArrayList(this.$size);
                                        }
                                        v1 = v5;
                                    }
                                }
                            }
                            if(!arrayList1.isEmpty() && (this.$partialWindows || arrayList1.size() == this.$size)) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.I$0 = v4;
                                this.I$1 = v1;
                                this.I$2 = v5;
                                this.label = 2;
                                if(v0.yield(arrayList1, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        else {
                            r02 = new R0(v6);
                            v3 = v6;
                            iterator0 = this.$iterator;
                        label_75:
                            while(iterator0.hasNext()) {
                                Object object3 = iterator0.next();
                                r02.add(object3);
                                if(r02.isFull()) {
                                    int v7 = this.$size;
                                    if(r02.size() < v7) {
                                        r02 = r02.expanded(v7);
                                    }
                                    else {
                                        R0 r03 = this.$reuseBuffer ? r02 : new ArrayList(r02);
                                        this.L$0 = v0;
                                        this.L$1 = r02;
                                        this.L$2 = iterator0;
                                        this.L$3 = null;
                                        this.I$0 = v3;
                                        this.I$1 = v1;
                                        this.label = 3;
                                        if(v0.yield(r03, this) == object1) {
                                            return object1;
                                        }
                                        r02.removeFirst(this.$step);
                                    }
                                }
                            }
                            if(this.$partialWindows) {
                                v2 = v3;
                                r01 = r02;
                            label_101:
                                while(r01.size() > this.$step) {
                                    R0 r04 = this.$reuseBuffer ? r01 : new ArrayList(r01);
                                    this.L$0 = v0;
                                    this.L$1 = r01;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.I$0 = v2;
                                    this.I$1 = v1;
                                    this.label = 4;
                                    if(v0.yield(r04, this) == object1) {
                                        return object1;
                                    }
                                    r01.removeFirst(this.$step);
                                }
                                if(!r01.isEmpty()) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.I$0 = v2;
                                    this.I$1 = v1;
                                    this.label = 5;
                                    if(v0.yield(r01, this) == object1) {
                                        return object1;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    case 1: {
                        v1 = this.I$1;
                        v4 = this.I$0;
                        iterator1 = (Iterator)this.L$2;
                        arrayList1 = (ArrayList)this.L$1;
                        r.throwOnFailure(object0);
                        v5 = v1;
                        goto label_55;
                    }
                    case 2: {
                        ArrayList arrayList0 = (ArrayList)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    case 3: {
                        v1 = this.I$1;
                        v3 = this.I$0;
                        iterator0 = (Iterator)this.L$2;
                        r02 = (R0)this.L$1;
                        r.throwOnFailure(object0);
                        r02.removeFirst(this.$step);
                        goto label_75;
                    }
                    case 4: {
                        v1 = this.I$1;
                        v2 = this.I$0;
                        r01 = (R0)this.L$1;
                        r.throwOnFailure(object0);
                        r01.removeFirst(this.$step);
                        goto label_101;
                    }
                    case 5: {
                        R0 r00 = (R0)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t windowedSequence(t t0, int v, int v1, boolean z, boolean z1) {
        A.checkNotNullParameter(t0, "<this>");
        SlidingWindowKt.checkWindowSizeStep(v, v1);
        return new W0(t0, v, v1, z, z1);
    }
}

