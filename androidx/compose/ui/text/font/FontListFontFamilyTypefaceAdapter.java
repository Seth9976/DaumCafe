package androidx.compose.ui.text.font;

import U7.l;
import U7.p;
import androidx.compose.ui.text.platform.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.N;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j;
import kotlinx.coroutines.o1;

public final class FontListFontFamilyTypefaceAdapter implements x {
    public static final int $stable;
    public static final A Companion;
    public final AsyncTypefaceCache a;
    public final V b;
    public static final F c;
    public static final B d;

    static {
        FontListFontFamilyTypefaceAdapter.Companion = new A(null);
        FontListFontFamilyTypefaceAdapter.$stable = 8;
        FontListFontFamilyTypefaceAdapter.c = new F();
        FontListFontFamilyTypefaceAdapter.d = new B(N.Key);
    }

    public FontListFontFamilyTypefaceAdapter() {
        this(null, null, 3, null);
    }

    public FontListFontFamilyTypefaceAdapter(AsyncTypefaceCache asyncTypefaceCache0, m m0) {
        super();
        this.a = asyncTypefaceCache0;
        this.b = W.CoroutineScope(FontListFontFamilyTypefaceAdapter.d.plus(n.getFontCacheManagementDispatcher()).plus(m0).plus(o1.SupervisorJob(((N0)m0.get(N0.Key)))));
    }

    public FontListFontFamilyTypefaceAdapter(AsyncTypefaceCache asyncTypefaceCache0, m m0, int v, s s0) {
        if((v & 1) != 0) {
            asyncTypefaceCache0 = new AsyncTypefaceCache();
        }
        if((v & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        this(asyncTypefaceCache0, m0);
    }

    public static final N access$getDropExceptionHandler$cp() {
        return FontListFontFamilyTypefaceAdapter.d;
    }

    public static final F access$getFontMatcher$cp() {
        return FontListFontFamilyTypefaceAdapter.c;
    }

    public final Object preload(t t0, a0 a00, d d0) {
        if(!(t0 instanceof z)) {
            return L.INSTANCE;
        }
        List list0 = ((z)t0).getFonts();
        List list1 = ((z)t0).getFonts();
        ArrayList arrayList0 = new ArrayList(list1.size());
        int v = list1.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = list1.get(v1);
            if(E.equals-impl0(((q)object0).getLoadingStrategy-PKNRLFQ(), E.Companion.getAsync-PKNRLFQ())) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(arrayList0.size());
        int v2 = arrayList0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            q q0 = (q)arrayList0.get(v3);
            arrayList1.add(kotlin.t.to(q0.getWeight(), H.box-impl(q0.getStyle-_-LCdwA())));
        }
        HashSet hashSet0 = new HashSet(arrayList1.size());
        ArrayList arrayList2 = new ArrayList(arrayList1.size());
        int v4 = arrayList1.size();
        for(int v5 = 0; v5 < v4; ++v5) {
            Object object1 = arrayList1.get(v5);
            if(hashSet0.add(((Pair)object1))) {
                arrayList2.add(object1);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int v6 = arrayList2.size();
        for(int v7 = 0; v7 < v6; ++v7) {
            Pair pair0 = (Pair)arrayList2.get(v7);
            Object object2 = pair0.component1();
            int v8 = ((H)pair0.component2()).unbox-impl();
            List list2 = (List)C.access$firstImmediatelyAvailable(FontListFontFamilyTypefaceAdapter.c.matchFont-RetOiIg(list0, ((T)object2), v8), new m0(t0, ((T)object2), v8, J.Companion.getAll-GVVA2EU(), a00.getCacheKey(), null), this.a, a00, androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.2.1.INSTANCE).component1();
            if(list2 != null) {
                arrayList3.add(s0.first(list2));
            }
        }
        Object object3 = W.coroutineScope(new p(this, a00, null) {
            final List $asyncLoads;
            final a0 $resourceLoader;
            private Object L$0;
            int label;

            {
                this.$asyncLoads = list0;
                FontListFontFamilyTypefaceAdapter.this = fontListFontFamilyTypefaceAdapter0;
                this.$resourceLoader = a00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3(this.$asyncLoads, FontListFontFamilyTypefaceAdapter.this, this.$resourceLoader, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        List list0 = this.$asyncLoads;
                        HashSet hashSet0 = new HashSet(list0.size());
                        ArrayList arrayList0 = new ArrayList(list0.size());
                        int v1 = list0.size();
                        for(int v2 = 0; v2 < v1; ++v2) {
                            Object object2 = list0.get(v2);
                            if(hashSet0.add(((q)object2))) {
                                arrayList0.add(object2);
                            }
                        }
                        FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter0 = FontListFontFamilyTypefaceAdapter.this;
                        a0 a00 = this.$resourceLoader;
                        ArrayList arrayList1 = new ArrayList(arrayList0.size());
                        int v3 = arrayList0.size();
                        for(int v4 = 0; v4 < v3; ++v4) {
                            arrayList1.add(j.async$default(v0, null, null, new p(((q)arrayList0.get(v4)), a00, null) {
                                final q $font;
                                final a0 $resourceLoader;
                                int label;

                                {
                                    FontListFontFamilyTypefaceAdapter.this = fontListFontFamilyTypefaceAdapter0;
                                    this.$font = q0;
                                    this.$resourceLoader = a00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1(FontListFontFamilyTypefaceAdapter.this, this.$font, this.$resourceLoader, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1.1 fontListFontFamilyTypefaceAdapter$preload$3$2$1$10 = new l(this.$resourceLoader, null) {
                                                final q $font;
                                                final a0 $resourceLoader;
                                                int label;

                                                {
                                                    this.$font = q0;
                                                    this.$resourceLoader = a00;
                                                    super(1, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(d d0) {
                                                    return new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1.1(this.$font, this.$resourceLoader, d0);
                                                }

                                                @Override  // U7.l
                                                public Object invoke(Object object0) {
                                                    return this.invoke(((d)object0));
                                                }

                                                public final Object invoke(d d0) {
                                                    return ((androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            try {
                                                                androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1.1.1 fontListFontFamilyTypefaceAdapter$preload$3$2$1$1$10 = new p(this.$font, null) {
                                                                    final q $font;
                                                                    final a0 $resourceLoader;
                                                                    int label;

                                                                    {
                                                                        this.$resourceLoader = a00;
                                                                        this.$font = q0;
                                                                        super(2, d0);
                                                                    }

                                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final d create(Object object0, d d0) {
                                                                        return new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1.1.1(this.$resourceLoader, this.$font, d0);
                                                                    }

                                                                    @Override  // U7.p
                                                                    public Object invoke(Object object0, Object object1) {
                                                                        return this.invoke(((V)object0), ((d)object1));
                                                                    }

                                                                    public final Object invoke(V v0, d d0) {
                                                                        return ((androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.3.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                                    }

                                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final Object invokeSuspend(Object object0) {
                                                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                                                        switch(this.label) {
                                                                            case 0: {
                                                                                r.throwOnFailure(object0);
                                                                                this.label = 1;
                                                                                object0 = this.$resourceLoader.awaitLoad(this.$font, this);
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
                                                                this.label = 1;
                                                                object0 = TimeoutKt.withTimeout(15000L, fontListFontFamilyTypefaceAdapter$preload$3$2$1$1$10, this);
                                                                if(object0 == object1) {
                                                                    return object1;
                                                                label_9:
                                                                    r.throwOnFailure(object0);
                                                                }
                                                                break;
                                                            }
                                                            catch(Exception exception0) {
                                                                throw new IllegalStateException("Unable to load font " + this.$font, exception0);
                                                            }
                                                        }
                                                        case 1: {
                                                            goto label_9;
                                                        }
                                                        default: {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                    }
                                                    if(object0 == null) {
                                                        throw new IllegalStateException("Unable to load font " + this.$font);
                                                    }
                                                    return object0;
                                                }
                                            };
                                            this.label = 1;
                                            object0 = FontListFontFamilyTypefaceAdapter.this.a.runCached(this.$font, this.$resourceLoader, true, fontListFontFamilyTypefaceAdapter$preload$3$2$1$10, this);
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
                            }, 3, null));
                        }
                        this.label = 1;
                        return AwaitKt.joinAll(arrayList1, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object3 == a.getCOROUTINE_SUSPENDED() ? object3 : L.INSTANCE;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/font/m0;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/font/m0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.2.1 extends Lambda implements l {
            public static final androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.2.1 INSTANCE;

            static {
                androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.2.1.INSTANCE = new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.2.1();
            }

            public androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.preload.2.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((m0)object0));
                return L.INSTANCE;
            }

            public final void invoke(m0 m00) {
            }
        }

    }

    @Override  // androidx.compose.ui.text.font.x
    public p0 resolve(m0 m00, a0 a00, l l0, l l1) {
        if(!(m00.getFontFamily() instanceof z)) {
            return null;
        }
        Pair pair0 = C.access$firstImmediatelyAvailable(FontListFontFamilyTypefaceAdapter.c.matchFont-RetOiIg(((z)m00.getFontFamily()).getFonts(), m00.getFontWeight(), m00.getFontStyle-_-LCdwA()), m00, this.a, a00, l1);
        Object object0 = pair0.component1();
        Object object1 = pair0.component2();
        if(((List)object0) == null) {
            return new o0(object1, false, 2, null);
        }
        AsyncFontListLoader asyncFontListLoader0 = new AsyncFontListLoader(((List)object0), object1, m00, this.a, l0, a00);
        androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.resolve.1 fontListFontFamilyTypefaceAdapter$resolve$10 = new p(null) {
            final AsyncFontListLoader $asyncLoader;
            int label;

            {
                this.$asyncLoader = asyncFontListLoader0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.resolve.1(this.$asyncLoader, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter.resolve.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$asyncLoader.load(this) == object1 ? object1 : L.INSTANCE;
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
        kotlinx.coroutines.l.launch$default(this.b, null, CoroutineStart.UNDISPATCHED, fontListFontFamilyTypefaceAdapter$resolve$10, 1, null);
        return new n0(asyncFontListLoader0);
    }
}

