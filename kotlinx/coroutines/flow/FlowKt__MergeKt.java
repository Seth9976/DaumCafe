package kotlinx.coroutines.flow;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.flow.internal.e;
import kotlinx.coroutines.internal.O;

public abstract class FlowKt__MergeKt {
    public static final int a;

    static {
        FlowKt__MergeKt.a = O.systemProp("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, 0x7FFFFFFF);
    }

    public static final h flatMapConcat(h h0, p p0) {
        return j.flattenConcat(new v(h0, p0));
    }

    public static final h flatMapLatest(h h0, p p0) {
        return j.transformLatest(h0, new q(p0, null) {
            final p $transform;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$transform = p0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), object1, ((d)object2));
            }

            public final Object invoke(i i0, Object object0, d d0) {
                kotlinx.coroutines.flow.FlowKt__MergeKt.flatMapLatest.1 flowKt__MergeKt$flatMapLatest$10 = new kotlinx.coroutines.flow.FlowKt__MergeKt.flatMapLatest.1(this.$transform, d0);
                flowKt__MergeKt$flatMapLatest$10.L$0 = i0;
                flowKt__MergeKt$flatMapLatest$10.L$1 = object0;
                return flowKt__MergeKt$flatMapLatest$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform.invoke(this.L$1, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 2;
                return j.emitAll(i0, ((h)object0), this) == object1 ? object1 : L.INSTANCE;
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                j.emitAll(((i)this.L$0), ((h)this.$transform.invoke(this.L$1, this)), this);
                return L.INSTANCE;
            }
        });
    }

    public static final h flatMapMerge(h h0, int v, p p0) {
        return j.flattenMerge(new w(h0, p0), v);
    }

    public static h flatMapMerge$default(h h0, int v, p p0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = FlowKt__MergeKt.a;
        }
        return j.flatMapMerge(h0, v, p0);
    }

    public static final h flattenConcat(h h0) {
        return new x(h0);
    }

    public static final h flattenMerge(h h0, int v) {
        if(v <= 0) {
            throw new IllegalArgumentException(("Expected positive concurrency level, but had " + v).toString());
        }
        return v == 1 ? j.flattenConcat(h0) : new e(h0, v, null, 0, null, 28, null);
    }

    public static h flattenMerge$default(h h0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = FlowKt__MergeKt.a;
        }
        return j.flattenMerge(h0, v);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return FlowKt__MergeKt.a;
    }

    public static void getDEFAULT_CONCURRENCY$annotations() {
    }

    public static void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
    }

    public static final h mapLatest(h h0, p p0) {
        return j.transformLatest(h0, new q(p0, null) {
            final p $transform;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$transform = p0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), object1, ((d)object2));
            }

            public final Object invoke(i i0, Object object0, d d0) {
                kotlinx.coroutines.flow.FlowKt__MergeKt.mapLatest.1 flowKt__MergeKt$mapLatest$10 = new kotlinx.coroutines.flow.FlowKt__MergeKt.mapLatest.1(this.$transform, d0);
                flowKt__MergeKt$mapLatest$10.L$0 = i0;
                flowKt__MergeKt$mapLatest$10.L$1 = object0;
                return flowKt__MergeKt$mapLatest$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform.invoke(this.L$1, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.label = 2;
                return i0.emit(object0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    public static final h merge(Iterable iterable0) {
        return new kotlinx.coroutines.flow.internal.i(iterable0, null, 0, null, 14, null);
    }

    public static final h merge(h[] arr_h) {
        return j.merge(b0.asIterable(arr_h));
    }

    public static final h transformLatest(h h0, q q0) {
        return new kotlinx.coroutines.flow.internal.h(q0, h0, null, 0, null, 28, null);
    }
}

