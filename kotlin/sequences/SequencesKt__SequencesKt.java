package kotlin.sequences;

import E9.f;
import U7.l;
import U7.p;
import androidx.room.S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.random.g;

public class SequencesKt__SequencesKt extends y {
    public SequencesKt__SequencesKt() {
        super();
    }

    public static t asSequence(Iterator iterator0) {
        A.checkNotNullParameter(iterator0, "<this>");
        return SequencesKt__SequencesKt.constrainOnce(new z(iterator0));
    }

    public static t constrainOnce(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return !(t0 instanceof a) ? new a(t0) : t0;
    }

    public static t emptySequence() {
        return i.INSTANCE;
    }

    public static final t flatMapIndexed(t t0, p p0, l l0) {
        A.checkNotNullParameter(t0, "source");
        A.checkNotNullParameter(p0, "transform");
        A.checkNotNullParameter(l0, "iterator");
        return x.sequence(new p(t0, p0, l0, null) {
            final l $iterator;
            final t $source;
            final p $transform;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$source = t0;
                this.$transform = p0;
                this.$iterator = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt__SequencesKt.flatMapIndexed.1(this.$source, this.$transform, this.$iterator, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt__SequencesKt.flatMapIndexed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Iterator iterator0;
                int v1;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v1 = 0;
                        iterator0 = this.$source.iterator();
                        break;
                    }
                    case 1: {
                        v1 = this.I$0;
                        iterator0 = (Iterator)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(iterator0.hasNext()) {
                    Object object2 = iterator0.next();
                    p p0 = this.$transform;
                    if(v1 < 0) {
                        h0.throwIndexOverflow();
                    }
                    Object object3 = p0.invoke(O7.a.boxInt(v1), object2);
                    Iterator iterator1 = (Iterator)this.$iterator.invoke(object3);
                    this.L$0 = v0;
                    this.L$1 = iterator0;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = v1 + 1;
                    this.label = 1;
                    if(v0.yieldAll(iterator1, this) == object1) {
                        return object1;
                    }
                    ++v1;
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t flatten(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        bd.a a0 = new bd.a(5);
        return t0 instanceof W ? ((W)t0).flatten$kotlin_stdlib(a0) : new m(t0, new bd.a(7), a0);
    }

    public static final t flattenSequenceOfIterable(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        bd.a a0 = new bd.a(6);
        return t0 instanceof W ? ((W)t0).flatten$kotlin_stdlib(a0) : new m(t0, new bd.a(7), a0);
    }

    public static t generateSequence(U7.a a0) {
        A.checkNotNullParameter(a0, "nextFunction");
        return SequencesKt__SequencesKt.constrainOnce(new o(a0, new S(a0, 1)));
    }

    public static t generateSequence(U7.a a0, l l0) {
        A.checkNotNullParameter(a0, "seedFunction");
        A.checkNotNullParameter(l0, "nextFunction");
        return new o(a0, l0);
    }

    public static t generateSequence(Object object0, l l0) {
        A.checkNotNullParameter(l0, "nextFunction");
        return object0 == null ? i.INSTANCE : new o(new f(object0, 24), l0);
    }

    public static final t ifEmpty(t t0, U7.a a0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(a0, "defaultValue");
        return x.sequence(new p(t0, a0, null) {
            final U7.a $defaultValue;
            final t $this_ifEmpty;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$this_ifEmpty = t0;
                this.$defaultValue = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt__SequencesKt.ifEmpty.1(this.$this_ifEmpty, this.$defaultValue, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt__SequencesKt.ifEmpty.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Iterator iterator0 = this.$this_ifEmpty.iterator();
                        if(iterator0.hasNext()) {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 1;
                            if(v0.yieldAll(iterator0, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            t t0 = (t)this.$defaultValue.invoke();
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 2;
                            if(v0.yieldAll(t0, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        Iterator iterator1 = (Iterator)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public static final t sequenceOf(Object object0) {
        return new kotlin.sequences.A(object0);
    }

    public static t sequenceOf(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        return b0.asSequence(arr_object);
    }

    public static final t shuffled(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt__SequencesKt.shuffled(t0, g.Default);
    }

    public static final t shuffled(t t0, g g0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(g0, "random");
        return x.sequence(new p(t0, g0, null) {
            final g $random;
            final t $this_shuffled;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$this_shuffled = t0;
                this.$random = g0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt__SequencesKt.shuffled.1(this.$this_shuffled, this.$random, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt__SequencesKt.shuffled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        list0 = SequencesKt___SequencesKt.toMutableList(this.$this_shuffled);
                        break;
                    }
                    case 1: {
                        list0 = (List)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(!list0.isEmpty()) {
                    int v1 = this.$random.nextInt(list0.size());
                    Object object2 = n0.removeLast(list0);
                    Object object3 = v1 >= list0.size() ? object2 : list0.set(v1, object2);
                    this.L$0 = v0;
                    this.L$1 = list0;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = v1;
                    this.label = 1;
                    if(v0.yield(object3, this) == object1) {
                        return object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final Pair unzip(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: t0) {
            arrayList0.add(((Pair)object0).getFirst());
            arrayList1.add(((Pair)object0).getSecond());
        }
        return kotlin.t.to(arrayList0, arrayList1);
    }
}

