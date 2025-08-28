package androidx.compose.ui.text.font;

import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.F1;
import kotlinx.coroutines.N;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;

public final class AsyncFontListLoader implements a2 {
    public static final int $stable;
    public final List b;
    public final m0 c;
    public final AsyncTypefaceCache d;
    public final l e;
    public final a0 f;
    public final D0 g;
    public boolean h;

    public AsyncFontListLoader(List list0, Object object0, m0 m00, AsyncTypefaceCache asyncTypefaceCache0, l l0, a0 a00) {
        super();
        this.b = list0;
        this.c = m00;
        this.d = asyncTypefaceCache0;
        this.e = l0;
        this.f = a00;
        this.g = S1.mutableStateOf$default(object0, null, 2, null);
        this.h = true;
    }

    public final boolean getCacheable$ui_text_release() {
        return this.h;
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.g.getValue();
    }

    public final Object load(d d0) {
        List list2;
        q q1;
        int v3;
        AsyncFontListLoader asyncFontListLoader1;
        int v2;
        AsyncFontListLoader asyncFontListLoader0;
        int v1;
        List list0;
        androidx.compose.ui.text.font.AsyncFontListLoader.load.1 asyncFontListLoader$load$10;
        if(d0 instanceof androidx.compose.ui.text.font.AsyncFontListLoader.load.1) {
            asyncFontListLoader$load$10 = (androidx.compose.ui.text.font.AsyncFontListLoader.load.1)d0;
            int v = asyncFontListLoader$load$10.label;
            if((v & 0x80000000) == 0) {
                asyncFontListLoader$load$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        AsyncFontListLoader.this = asyncFontListLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AsyncFontListLoader.this.load(this);
                    }
                };
            }
            else {
                asyncFontListLoader$load$10.label = v ^ 0x80000000;
            }
        }
        else {
            asyncFontListLoader$load$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    AsyncFontListLoader.this = asyncFontListLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AsyncFontListLoader.this.load(this);
                }
            };
        }
        Object object0 = asyncFontListLoader$load$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(asyncFontListLoader$load$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    list0 = this.b;
                    v1 = list0.size();
                    asyncFontListLoader0 = this;
                    v2 = 0;
                    goto label_48;
                }
                catch(Throwable throwable0) {
                    asyncFontListLoader1 = this;
                    goto label_83;
                }
            }
            case 1: {
                v1 = asyncFontListLoader$load$10.I$1;
                v3 = asyncFontListLoader$load$10.I$0;
                q q0 = (q)asyncFontListLoader$load$10.L$2;
                List list1 = (List)asyncFontListLoader$load$10.L$1;
                AsyncFontListLoader asyncFontListLoader2 = (AsyncFontListLoader)asyncFontListLoader$load$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    asyncFontListLoader0 = asyncFontListLoader2;
                    q1 = q0;
                    list2 = list1;
                    goto label_65;
                }
                catch(Throwable throwable0) {
                    asyncFontListLoader1 = asyncFontListLoader2;
                    goto label_83;
                }
            }
            case 2: {
                v1 = asyncFontListLoader$load$10.I$1;
                v3 = asyncFontListLoader$load$10.I$0;
                list2 = (List)asyncFontListLoader$load$10.L$1;
                asyncFontListLoader1 = (AsyncFontListLoader)asyncFontListLoader$load$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                goto label_83;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            v2 = v3;
            list0 = list2;
            asyncFontListLoader0 = asyncFontListLoader1;
            while(true) {
                ++v2;
            label_48:
                if(v2 >= v1) {
                    break alab1;
                }
                try {
                    q q2 = (q)list0.get(v2);
                    if(!E.equals-impl0(q2.getLoadingStrategy-PKNRLFQ(), E.Companion.getAsync-PKNRLFQ())) {
                        continue;
                    }
                    androidx.compose.ui.text.font.AsyncFontListLoader.load.2.typeface.1 asyncFontListLoader$load$2$typeface$10 = new l(q2, null) {
                        final q $font;
                        int label;

                        {
                            AsyncFontListLoader.this = asyncFontListLoader0;
                            this.$font = q0;
                            super(1, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(d d0) {
                            return new androidx.compose.ui.text.font.AsyncFontListLoader.load.2.typeface.1(AsyncFontListLoader.this, this.$font, d0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((d)object0));
                        }

                        public final Object invoke(d d0) {
                            return ((androidx.compose.ui.text.font.AsyncFontListLoader.load.2.typeface.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    object0 = AsyncFontListLoader.this.loadWithTimeoutOrNull$ui_text_release(this.$font, this);
                                    return object0 == object1 ? object1 : object0;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return object0;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    asyncFontListLoader$load$10.L$0 = asyncFontListLoader0;
                    asyncFontListLoader$load$10.L$1 = list0;
                    asyncFontListLoader$load$10.L$2 = q2;
                    asyncFontListLoader$load$10.I$0 = v2;
                    asyncFontListLoader$load$10.I$1 = v1;
                    asyncFontListLoader$load$10.label = 1;
                    Object object2 = asyncFontListLoader0.d.runCached(q2, asyncFontListLoader0.f, false, asyncFontListLoader$load$2$typeface$10, asyncFontListLoader$load$10);
                    if(object2 == object1) {
                        return object1;
                    }
                    list2 = list0;
                    object0 = object2;
                    q1 = q2;
                    v3 = v2;
                label_65:
                    if(object0 != null) {
                        Object object3 = K.synthesizeTypeface-FxwP2eA(asyncFontListLoader0.c.getFontSynthesis-GVVA2EU(), object0, q1, asyncFontListLoader0.c.getFontWeight(), asyncFontListLoader0.c.getFontStyle-_-LCdwA());
                        asyncFontListLoader0.g.setValue(object3);
                        break;
                    }
                    goto label_73;
                }
                catch(Throwable throwable0) {
                    goto label_82;
                }
            }
            boolean z = Q0.isActive(asyncFontListLoader$load$10.getContext());
            asyncFontListLoader0.h = false;
            o0 o00 = new o0(asyncFontListLoader0.getValue(), z);
            asyncFontListLoader0.e.invoke(o00);
            return L.INSTANCE;
            try {
            label_73:
                asyncFontListLoader$load$10.L$0 = asyncFontListLoader0;
                asyncFontListLoader$load$10.L$1 = list2;
                asyncFontListLoader$load$10.L$2 = null;
                asyncFontListLoader$load$10.I$0 = v3;
                asyncFontListLoader$load$10.I$1 = v1;
                asyncFontListLoader$load$10.label = 2;
                if(F1.yield(asyncFontListLoader$load$10) == object1) {
                    return object1;
                }
                goto label_89;
            }
            catch(Throwable throwable0) {
            label_82:
                asyncFontListLoader1 = asyncFontListLoader0;
            }
        label_83:
            boolean z1 = Q0.isActive(asyncFontListLoader$load$10.getContext());
            asyncFontListLoader1.h = false;
            o0 o01 = new o0(asyncFontListLoader1.getValue(), z1);
            asyncFontListLoader1.e.invoke(o01);
            throw throwable0;
        label_89:
            asyncFontListLoader1 = asyncFontListLoader0;
        }
        boolean z2 = Q0.isActive(asyncFontListLoader$load$10.getContext());
        asyncFontListLoader0.h = false;
        o0 o02 = new o0(asyncFontListLoader0.getValue(), z2);
        asyncFontListLoader0.e.invoke(o02);
        return L.INSTANCE;
    }

    public final Object loadWithTimeoutOrNull$ui_text_release(q q0, d d0) {
        androidx.compose.ui.text.font.AsyncFontListLoader.loadWithTimeoutOrNull.1 asyncFontListLoader$loadWithTimeoutOrNull$10;
        if(d0 instanceof androidx.compose.ui.text.font.AsyncFontListLoader.loadWithTimeoutOrNull.1) {
            asyncFontListLoader$loadWithTimeoutOrNull$10 = (androidx.compose.ui.text.font.AsyncFontListLoader.loadWithTimeoutOrNull.1)d0;
            int v = asyncFontListLoader$loadWithTimeoutOrNull$10.label;
            if((v & 0x80000000) == 0) {
                asyncFontListLoader$loadWithTimeoutOrNull$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AsyncFontListLoader.this = asyncFontListLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AsyncFontListLoader.this.loadWithTimeoutOrNull$ui_text_release(null, this);
                    }
                };
            }
            else {
                asyncFontListLoader$loadWithTimeoutOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            asyncFontListLoader$loadWithTimeoutOrNull$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AsyncFontListLoader.this = asyncFontListLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AsyncFontListLoader.this.loadWithTimeoutOrNull$ui_text_release(null, this);
                }
            };
        }
        Object object0 = asyncFontListLoader$loadWithTimeoutOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(asyncFontListLoader$loadWithTimeoutOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    androidx.compose.ui.text.font.AsyncFontListLoader.loadWithTimeoutOrNull.2 asyncFontListLoader$loadWithTimeoutOrNull$20 = new p(q0, null) {
                        final q $this_loadWithTimeoutOrNull;
                        int label;

                        {
                            AsyncFontListLoader.this = asyncFontListLoader0;
                            this.$this_loadWithTimeoutOrNull = q0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.compose.ui.text.font.AsyncFontListLoader.loadWithTimeoutOrNull.2(AsyncFontListLoader.this, this.$this_loadWithTimeoutOrNull, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.ui.text.font.AsyncFontListLoader.loadWithTimeoutOrNull.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    object0 = AsyncFontListLoader.this.f.awaitLoad(this.$this_loadWithTimeoutOrNull, this);
                                    return object0 == object1 ? object1 : object0;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return object0;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    asyncFontListLoader$loadWithTimeoutOrNull$10.L$0 = q0;
                    asyncFontListLoader$loadWithTimeoutOrNull$10.label = 1;
                    object0 = TimeoutKt.withTimeoutOrNull(15000L, asyncFontListLoader$loadWithTimeoutOrNull$20, asyncFontListLoader$loadWithTimeoutOrNull$10);
                    return object0 == object1 ? object1 : object0;
                }
                catch(CancellationException cancellationException0) {
                    goto label_25;
                }
                catch(Exception exception0) {
                    goto label_28;
                }
                return object1;
            }
            case 1: {
                q0 = (q)asyncFontListLoader$loadWithTimeoutOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return object0;
                }
                catch(CancellationException cancellationException0) {
                label_25:
                    if(!Q0.isActive(asyncFontListLoader$loadWithTimeoutOrNull$10.getContext())) {
                        throw cancellationException0;
                    }
                }
                catch(Exception exception0) {
                label_28:
                    N n0 = (N)asyncFontListLoader$loadWithTimeoutOrNull$10.getContext().get(N.Key);
                    if(n0 != null) {
                        n0.handleException(asyncFontListLoader$loadWithTimeoutOrNull$10.getContext(), new IllegalStateException("Unable to load font " + q0, exception0));
                        return null;
                    }
                }
                return null;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final void setCacheable$ui_text_release(boolean z) {
        this.h = z;
    }
}

