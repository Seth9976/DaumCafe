package net.daum.android.cafe.activity.notice;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class MyNoticeEventFeature {
    public static final int $stable = 8;
    public final r a;
    public boolean b;

    public MyNoticeEventFeature(r r0) {
        A.checkNotNullParameter(r0, "eventBus");
        super();
        this.a = r0;
    }

    public final Object observeNoticeEvent(d d0, l l0, kotlin.coroutines.d d1) {
        net.daum.android.cafe.activity.notice.MyNoticeEventFeature.observeNoticeEvent.1 myNoticeEventFeature$observeNoticeEvent$10;
        if(d1 instanceof net.daum.android.cafe.activity.notice.MyNoticeEventFeature.observeNoticeEvent.1) {
            myNoticeEventFeature$observeNoticeEvent$10 = (net.daum.android.cafe.activity.notice.MyNoticeEventFeature.observeNoticeEvent.1)d1;
            int v = myNoticeEventFeature$observeNoticeEvent$10.label;
            if((v & 0x80000000) == 0) {
                myNoticeEventFeature$observeNoticeEvent$10 = new ContinuationImpl(d1) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        MyNoticeEventFeature.this = myNoticeEventFeature0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MyNoticeEventFeature.this.observeNoticeEvent(null, null, this);
                    }
                };
            }
            else {
                myNoticeEventFeature$observeNoticeEvent$10.label = v ^ 0x80000000;
            }
        }
        else {
            myNoticeEventFeature$observeNoticeEvent$10 = new ContinuationImpl(d1) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    MyNoticeEventFeature.this = myNoticeEventFeature0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MyNoticeEventFeature.this.observeNoticeEvent(null, null, this);
                }
            };
        }
        Object object0 = myNoticeEventFeature$observeNoticeEvent$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(myNoticeEventFeature$observeNoticeEvent$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                h h0 = j.filterIsInstance(this.a.getEvents(), d0);
                net.daum.android.cafe.activity.notice.MyNoticeEventFeature.observeNoticeEvent.2 myNoticeEventFeature$observeNoticeEvent$20 = new p(null) {
                    final l $action;
                    int label;

                    {
                        this.$action = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.activity.notice.MyNoticeEventFeature.observeNoticeEvent.2(this.$action, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(f f0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.activity.notice.MyNoticeEventFeature.observeNoticeEvent.2)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return this.$action.invoke(this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                myNoticeEventFeature$observeNoticeEvent$10.L$0 = null;
                myNoticeEventFeature$observeNoticeEvent$10.L$1 = null;
                myNoticeEventFeature$observeNoticeEvent$10.label = 1;
                if(j.collectLatest(h0, myNoticeEventFeature$observeNoticeEvent$20, myNoticeEventFeature$observeNoticeEvent$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                l l1 = (l)myNoticeEventFeature$observeNoticeEvent$10.L$1;
                d d2 = (d)myNoticeEventFeature$observeNoticeEvent$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.b = true;
        return L.INSTANCE;
    }

    public final Object produceEvent(f f0, kotlin.coroutines.d d0) {
        if(this.b) {
            return L.INSTANCE;
        }
        Object object0 = this.a.produceEvent(f0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

