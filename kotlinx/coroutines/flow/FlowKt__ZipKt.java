package kotlinx.coroutines.flow;

import O7.d;
import U7.a;
import U7.p;
import U7.q;
import U7.s;
import U7.t;
import U7.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.flow.internal.CombineKt;

public abstract class FlowKt__ZipKt {
    public static final a access$nullArrayFactory() {
        return FlowKt__ZipKt.nullArrayFactory.1.INSTANCE;
    }

    public static final h combine(Iterable iterable0, p p0) {
        h[] arr_h = (h[])s0.toList(iterable0).toArray(new h[0]);
        A.needClassReification();
        return new FlowKt__ZipKt.combine..inlined.unsafeFlow.3(arr_h, p0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0010\u0000\u001A\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "R", "invoke", "()[Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.FlowKt__ZipKt.combine.6.1 extends Lambda implements a {
            final h[] $flowArray;

            public kotlinx.coroutines.flow.FlowKt__ZipKt.combine.6.1(h[] arr_h) {
                this.$flowArray = arr_h;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Object[] invoke() {
                A.reifiedOperationMarker(0, "T?");
                return new Object[this.$flowArray.length];
            }
        }


        @d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$6$2", f = "Zip.kt", i = {}, l = {0x120, 0x120}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001A\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008A@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "", "it", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;Lkotlin/Array;)V"}, k = 3, mv = {1, 9, 0})
        public final class kotlinx.coroutines.flow.FlowKt__ZipKt.combine.6.2 extends SuspendLambda implements q {
            final p $transform;
            private Object L$0;
            Object L$1;
            int label;

            public kotlinx.coroutines.flow.FlowKt__ZipKt.combine.6.2(p p0, kotlin.coroutines.d d0) {
                this.$transform = p0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combine.6.2 flowKt__ZipKt$combine$6$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combine.6.2(this.$transform, d0);
                flowKt__ZipKt$combine$6$20.L$0 = i0;
                flowKt__ZipKt$combine$6$20.L$1 = arr_object;
                return flowKt__ZipKt$combine$6$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform.invoke(((Object[])this.L$1), this);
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

            public final Object invokeSuspend$$forInline(Object object0) {
                ((i)this.L$0).emit(this.$transform.invoke(((Object[])this.L$1), this), this);
                return L.INSTANCE;
            }
        }

    }

    public static final h combine(h h0, h h1, q q0) {
        return j.flowCombine(h0, h1, q0);
    }

    public static final h combine(h h0, h h1, h h2, U7.r r0) {
        return new FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.1(new h[]{h0, h1, h2}, r0);
    }

    public static final h combine(h h0, h h1, h h2, h h3, s s0) {
        return new FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.2(new h[]{h0, h1, h2, h3}, s0);
    }

    public static final h combine(h h0, h h1, h h2, h h3, h h4, t t0) {
        return new FlowKt__ZipKt.combine..inlined.combineUnsafe.FlowKt__ZipKt.3(new h[]{h0, h1, h2, h3, h4}, t0);
    }

    public static final h combine(h[] arr_h, p p0) {
        A.needClassReification();
        return new FlowKt__ZipKt.combine..inlined.unsafeFlow.2(arr_h, p0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0010\u0000\u001A\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "R", "invoke", "()[Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 0xB0)
        public final class kotlinx.coroutines.flow.FlowKt__ZipKt.combine.5.1 extends Lambda implements a {
            final h[] $flows;

            public kotlinx.coroutines.flow.FlowKt__ZipKt.combine.5.1(h[] arr_h) {
                this.$flows = arr_h;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Object[] invoke() {
                A.reifiedOperationMarker(0, "T?");
                return new Object[this.$flows.length];
            }
        }


        @d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$5$2", f = "Zip.kt", i = {}, l = {0xEA, 0xEA}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001A\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008A@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "", "it", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;Lkotlin/Array;)V"}, k = 3, mv = {1, 9, 0})
        public final class kotlinx.coroutines.flow.FlowKt__ZipKt.combine.5.2 extends SuspendLambda implements q {
            final p $transform;
            private Object L$0;
            Object L$1;
            int label;

            public kotlinx.coroutines.flow.FlowKt__ZipKt.combine.5.2(p p0, kotlin.coroutines.d d0) {
                this.$transform = p0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combine.5.2 flowKt__ZipKt$combine$5$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combine.5.2(this.$transform, d0);
                flowKt__ZipKt$combine$5$20.L$0 = i0;
                flowKt__ZipKt$combine$5$20.L$1 = arr_object;
                return flowKt__ZipKt$combine$5$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform.invoke(((Object[])this.L$1), this);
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

            public final Object invokeSuspend$$forInline(Object object0) {
                ((i)this.L$0).emit(this.$transform.invoke(((Object[])this.L$1), this), this);
                return L.INSTANCE;
            }
        }

    }

    public static final h combineTransform(Iterable iterable0, q q0) {
        h[] arr_h = (h[])s0.toList(iterable0).toArray(new h[0]);
        A.needClassReification();
        return j.flow(new p(arr_h, q0, null) {
            final h[] $flowArray;
            final q $transform;
            private Object L$0;
            int label;

            {
                this.$flowArray = arr_h;
                this.$transform = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7(this.$flowArray, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        A.needClassReification();
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.1 flowKt__ZipKt$combineTransform$7$10 = new a() {
                            final h[] $flowArray;

                            {
                                this.$flowArray = arr_h;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final Object[] invoke() {
                                A.reifiedOperationMarker(0, "T?");
                                return new Object[this.$flowArray.length];
                            }
                        };
                        A.needClassReification();
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.2 flowKt__ZipKt$combineTransform$7$20 = new q(null) {
                            final q $transform;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform = q0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                A.needClassReification();
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.2 flowKt__ZipKt$combineTransform$7$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.2(this.$transform, d0);
                                flowKt__ZipKt$combineTransform$7$20.L$0 = i0;
                                flowKt__ZipKt$combineTransform$7$20.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$7$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        this.L$0 = null;
                                        this.label = 1;
                                        return this.$transform.invoke(i0, ((Object[])this.L$1), this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }

                            public final Object invokeSuspend$$forInline(Object object0) {
                                this.$transform.invoke(((i)this.L$0), ((Object[])this.L$1), this);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flowArray, flowKt__ZipKt$combineTransform$7$10, flowKt__ZipKt$combineTransform$7$20, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                i i0 = (i)this.L$0;
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.1 flowKt__ZipKt$combineTransform$7$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.1(this.$flowArray);
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.2 flowKt__ZipKt$combineTransform$7$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.7.2(this.$transform, null);
                CombineKt.combineInternal(i0, this.$flowArray, flowKt__ZipKt$combineTransform$7$10, flowKt__ZipKt$combineTransform$7$20, this);
                return L.INSTANCE;
            }
        });
    }

    public static final h combineTransform(h h0, h h1, U7.r r0) {
        return j.flow(new p(new h[]{h0, h1}, null, r0) {
            final h[] $flows;
            final U7.r $transform$inlined;
            private Object L$0;
            int label;

            {
                this.$flows = arr_h;
                this.$transform$inlined = r0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.2(this.$flows, d0, this.$transform$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.2)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.2.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$10 = new q(this.$transform$inlined) {
                            final U7.r $transform$inlined;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform$inlined = r0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.2.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.2.1(d0, this.$transform$inlined);
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$10.L$0 = i0;
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$10.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$10.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        Object[] arr_object = (Object[])this.L$1;
                                        this.label = 1;
                                        return this.$transform$inlined.invoke(i0, arr_object[0], arr_object[1], this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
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

    public static final h combineTransform(h h0, h h1, h h2, s s0) {
        return j.flow(new p(new h[]{h0, h1, h2}, null, s0) {
            final h[] $flows;
            final s $transform$inlined;
            private Object L$0;
            int label;

            {
                this.$flows = arr_h;
                this.$transform$inlined = s0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.3(this.$flows, d0, this.$transform$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.3)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.3.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$10 = new q(this.$transform$inlined) {
                            final s $transform$inlined;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform$inlined = s0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.3.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.3.1(d0, this.$transform$inlined);
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$10.L$0 = i0;
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$10.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$10.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        Object[] arr_object = (Object[])this.L$1;
                                        this.label = 1;
                                        return this.$transform$inlined.invoke(i0, arr_object[0], arr_object[1], arr_object[2], this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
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

    public static final h combineTransform(h h0, h h1, h h2, h h3, t t0) {
        return j.flow(new p(new h[]{h0, h1, h2, h3}, null, t0) {
            final h[] $flows;
            final t $transform$inlined;
            private Object L$0;
            int label;

            {
                this.$flows = arr_h;
                this.$transform$inlined = t0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.4(this.$flows, d0, this.$transform$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.4)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.4.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$10 = new q(this.$transform$inlined) {
                            final t $transform$inlined;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform$inlined = t0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.4.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.4.1(d0, this.$transform$inlined);
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$10.L$0 = i0;
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$10.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$10.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        Object[] arr_object = (Object[])this.L$1;
                                        this.label = 1;
                                        return this.$transform$inlined.invoke(i0, arr_object[0], arr_object[1], arr_object[2], arr_object[3], this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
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

    public static final h combineTransform(h h0, h h1, h h2, h h3, h h4, u u0) {
        return j.flow(new p(new h[]{h0, h1, h2, h3, h4}, null, u0) {
            final h[] $flows;
            final u $transform$inlined;
            private Object L$0;
            int label;

            {
                this.$flows = arr_h;
                this.$transform$inlined = u0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.5(this.$flows, d0, this.$transform$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.5)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.5.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$10 = new q(this.$transform$inlined) {
                            final u $transform$inlined;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform$inlined = u0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.5.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.5.1(d0, this.$transform$inlined);
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$10.L$0 = i0;
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$10.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$10.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        Object[] arr_object = (Object[])this.L$1;
                                        this.label = 1;
                                        return this.$transform$inlined.invoke(i0, arr_object[0], arr_object[1], arr_object[2], arr_object[3], arr_object[4], this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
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

    public static final h combineTransform(h[] arr_h, q q0) {
        A.needClassReification();
        return j.flow(new p(arr_h, q0, null) {
            final h[] $flows;
            final q $transform;
            private Object L$0;
            int label;

            {
                this.$flows = arr_h;
                this.$transform = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6(this.$flows, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        A.needClassReification();
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.1 flowKt__ZipKt$combineTransform$6$10 = new a() {
                            final h[] $flows;

                            {
                                this.$flows = arr_h;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final Object[] invoke() {
                                A.reifiedOperationMarker(0, "T?");
                                return new Object[this.$flows.length];
                            }
                        };
                        A.needClassReification();
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.2 flowKt__ZipKt$combineTransform$6$20 = new q(null) {
                            final q $transform;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform = q0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                A.needClassReification();
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.2 flowKt__ZipKt$combineTransform$6$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.2(this.$transform, d0);
                                flowKt__ZipKt$combineTransform$6$20.L$0 = i0;
                                flowKt__ZipKt$combineTransform$6$20.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$6$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        this.L$0 = null;
                                        this.label = 1;
                                        return this.$transform.invoke(i0, ((Object[])this.L$1), this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }

                            public final Object invokeSuspend$$forInline(Object object0) {
                                this.$transform.invoke(((i)this.L$0), ((Object[])this.L$1), this);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flows, flowKt__ZipKt$combineTransform$6$10, flowKt__ZipKt$combineTransform$6$20, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            public final Object invokeSuspend$$forInline(Object object0) {
                i i0 = (i)this.L$0;
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.1 flowKt__ZipKt$combineTransform$6$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.1(this.$flows);
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.2 flowKt__ZipKt$combineTransform$6$20 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform.6.2(this.$transform, null);
                CombineKt.combineInternal(i0, this.$flows, flowKt__ZipKt$combineTransform$6$10, flowKt__ZipKt$combineTransform$6$20, this);
                return L.INSTANCE;
            }
        });
    }

    public static final h flowCombine(h h0, h h1, q q0) {
        return new N(h0, h1, q0);

        @d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", i = {}, l = {29, 29}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u001A\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001A\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u00032\u000E\u0010\u0006\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u008A@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/flow/i;", "", "", "it", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;Lkotlin/Array;)V"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.coroutines.flow.FlowKt__ZipKt.combine.1.1 extends SuspendLambda implements q {
            final q $transform;
            private Object L$0;
            Object L$1;
            int label;

            public kotlinx.coroutines.flow.FlowKt__ZipKt.combine.1.1(q q0, kotlin.coroutines.d d0) {
                this.$transform = q0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                kotlinx.coroutines.flow.FlowKt__ZipKt.combine.1.1 flowKt__ZipKt$combine$1$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combine.1.1(this.$transform, d0);
                flowKt__ZipKt$combine$1$10.L$0 = i0;
                flowKt__ZipKt$combine$1$10.L$1 = arr_object;
                return flowKt__ZipKt$combine$1$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        Object[] arr_object = (Object[])this.L$1;
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = this.$transform.invoke(arr_object[0], arr_object[1], this);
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
        }

    }

    public static final h flowCombineTransform(h h0, h h1, U7.r r0) {
        return j.flow(new p(new h[]{h0, h1}, null, r0) {
            final h[] $flows;
            final U7.r $transform$inlined;
            private Object L$0;
            int label;

            {
                this.$flows = arr_h;
                this.$transform$inlined = r0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.1(this.$flows, d0, this.$transform$inlined);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(i i0, kotlin.coroutines.d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.1.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$10 = new q(this.$transform$inlined) {
                            final U7.r $transform$inlined;
                            private Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$transform$inlined = r0;
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.1.1 flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransform..inlined.combineTransformUnsafe.FlowKt__ZipKt.1.1(d0, this.$transform$inlined);
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$10.L$0 = i0;
                                flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$10.L$1 = arr_object;
                                return flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$10.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        i i0 = (i)this.L$0;
                                        Object[] arr_object = (Object[])this.L$1;
                                        this.label = 1;
                                        return this.$transform$inlined.invoke(i0, arr_object[0], arr_object[1], this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        return CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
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

    public static final h zip(h h0, h h1, q q0) {
        return CombineKt.zipImpl(h0, h1, q0);
    }
}

