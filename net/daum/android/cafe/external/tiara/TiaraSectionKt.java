package net.daum.android.cafe.external.tiara;

import O7.a;
import O7.d;
import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.tiara.data.Meta;
import com.kakao.tiara.data.Search;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import net.daum.android.cafe.external.editor.g;

public abstract class TiaraSectionKt {
    public static final Z0 a;

    static {
        TiaraSectionKt.a = CompositionLocalKt.staticCompositionLocalOf(new g(2));
    }

    public static final void clickCode(n n0, Layer layer0, Search search0, i i0, Map map0) {
        A.checkNotNullParameter(layer0, "layer");
        if(n0 != null) {
            t.click(n0.getSection(), n0.getPage(), layer0, search0, i0, map0);
        }
    }

    public static final void clickCode(n n0, Layer layer0, String s, SearchType searchType0) {
        A.checkNotNullParameter(layer0, "layer");
        A.checkNotNullParameter(searchType0, "sType");
        if(n0 != null) {
            t.click(n0.getSection(), n0.getPage(), layer0, s, searchType0);
        }
    }

    public static void clickCode$default(n n0, Layer layer0, Search search0, i i0, Map map0, int v, Object object0) {
        if((v & 2) != 0) {
            search0 = null;
        }
        if((v & 4) != 0) {
            i0 = null;
        }
        if((v & 8) != 0) {
            map0 = null;
        }
        TiaraSectionKt.clickCode(n0, layer0, search0, i0, map0);
    }

    public static final Z0 getLocalTiaraSection() {
        return TiaraSectionKt.a;
    }

    public static final void itemsIndexedWithTiaraSection(LazyListScope lazyListScope0, List list0, p p0, p p1, p p2, U7.t t0) {
        A.checkNotNullParameter(lazyListScope0, "<this>");
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(p1, "contentType");
        A.checkNotNullParameter(p2, "viewImpUserAction");
        A.checkNotNullParameter(t0, "itemContent");
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), (p0 == null ? null : new l(p0, list0) {
            final List $items;
            final p $key;

            {
                this.$key = p0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$key.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }), new l(p1, list0) {
            final p $contentType;
            final List $items;

            {
                this.$contentType = p0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$contentType.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(0xBEF78951, true, new r(list0, t0, p2) {
            final U7.t $itemContent$inlined;
            final List $items;
            final p $viewImpUserAction$inlined;

            {
                this.$items = list0;
                this.$itemContent$inlined = t0;
                this.$viewImpUserAction$inlined = p0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                ((s)o0).startReplaceGroup(0x8C8180E0);
                Object object1 = ((s)o0).consume(TiaraSectionKt.getLocalTiaraSection());
                this.$itemContent$inlined.invoke(b0, ((n)object1), v, object0, ((s)o0), ((int)((v2 & 0x7E) << 3 & 0x380 | v2 & 14)));
                boolean z = ((s)o0).changed(this.$viewImpUserAction$inlined);
                boolean z1 = (v2 & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(v) || (v2 & 0x30) == 0x20;
                boolean z2 = ((s)o0).changedInstance(object0);
                boolean z3 = ((s)o0).changed(((n)object1));
                Object object2 = ((s)o0).rememberedValue();
                if((z | z1 | z2 | z3) != 0 || object2 == o.Companion.getEmpty()) {
                    object2 = new net.daum.android.cafe.external.tiara.TiaraSectionKt.itemsIndexedWithTiaraSection.3.1.1(this.$viewImpUserAction$inlined, v, object0, ((n)object1), null);
                    ((s)o0).updateRememberedValue(object2);
                }
                EffectsKt.LaunchedEffect(object0, ((p)object2), ((s)o0), 0);
                ((s)o0).endReplaceGroup();
            }
        }));

        @d(c = "net.daum.android.cafe.external.tiara.TiaraSectionKt$itemsIndexedWithTiaraSection$3$1$1", f = "TiaraSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.external.tiara.TiaraSectionKt.itemsIndexedWithTiaraSection.3.1.1 extends SuspendLambda implements p {
            final int $index;
            final Object $item;
            final n $tiaraSection;
            final p $viewImpUserAction;
            int label;

            public net.daum.android.cafe.external.tiara.TiaraSectionKt.itemsIndexedWithTiaraSection.3.1.1(p p0, int v, Object object0, n n0, kotlin.coroutines.d d0) {
                this.$viewImpUserAction = p0;
                this.$index = v;
                this.$item = object0;
                this.$tiaraSection = n0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.external.tiara.TiaraSectionKt.itemsIndexedWithTiaraSection.3.1.1(this.$viewImpUserAction, this.$index, this.$item, this.$tiaraSection, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.external.tiara.TiaraSectionKt.itemsIndexedWithTiaraSection.3.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                c c0 = (c)this.$viewImpUserAction.invoke(a.boxInt(this.$index), this.$item);
                if(c0 != null) {
                    net.daum.android.cafe.external.tiara.s.viewImpUserAction(this.$tiaraSection, c0);
                }
                return L.INSTANCE;
            }
        }

    }

    public static void itemsIndexedWithTiaraSection$default(LazyListScope lazyListScope0, List list0, p p0, p p1, p p2, U7.t t0, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            p1 = net.daum.android.cafe.external.tiara.o.INSTANCE;
        }
        if((v & 8) != 0) {
            p2 = net.daum.android.cafe.external.tiara.p.INSTANCE;
        }
        TiaraSectionKt.itemsIndexedWithTiaraSection(lazyListScope0, list0, p0, p1, p2, t0);
    }

    public static final void pageView(n n0, Map map0, Meta meta0) {
        if(n0 != null) {
            t.pageViewWithQuery(n0.getSection(), n0.getPage(), map0, meta0);
        }
    }

    public static void pageView$default(n n0, Map map0, Meta meta0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = null;
        }
        if((v & 2) != 0) {
            meta0 = null;
        }
        TiaraSectionKt.pageView(n0, map0, meta0);
    }

    public static final void viewImpUserAction(n n0, Object object0, l l0, p p0, o o0, int v, int v1) {
        p p1;
        A.checkNotNullParameter(l0, "items");
        o o1 = ((s)o0).startRestartGroup(-1013722698);
        int v2 = (v & 6) == 0 ? (((s)o1).changed(n0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v2 |= (((v & 0x40) == 0 ? ((s)o1).changed(object0) : ((s)o1).changedInstance(object0)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
            p1 = p0;
        }
        else if((v & 0xC00) == 0) {
            p1 = p0;
            v2 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        else {
            p1 = p0;
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 4) != 0) {
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == o.Companion.getEmpty()) {
                    object1 = q.INSTANCE;
                    ((s)o1).updateRememberedValue(object1);
                }
                p1 = (p)object1;
            }
            int v3 = 0;
            int v4 = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && ((s)o1).changedInstance(object0) ? 1 : 0;
            if((v2 & 14) == 4) {
                v3 = 1;
            }
            Object object2 = ((s)o1).rememberedValue();
            if((((v2 & 0x380) == 0x100 ? 1 : 0) | v4 | ((v2 & 0x1C00) == 0x800 ? 1 : 0) | v3) != 0 || object2 == o.Companion.getEmpty()) {
                net.daum.android.cafe.external.tiara.TiaraSectionKt.viewImpUserAction.2.1 tiaraSectionKt$viewImpUserAction$2$10 = new p(l0, object0, p1, n0, null) {
                    final p $customProps;
                    final l $items;
                    final Object $key;
                    final n $this_viewImpUserAction;
                    int label;

                    {
                        this.$items = l0;
                        this.$key = object0;
                        this.$customProps = p0;
                        this.$this_viewImpUserAction = n0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.external.tiara.TiaraSectionKt.viewImpUserAction.2.1(this.$items, this.$key, this.$customProps, this.$this_viewImpUserAction, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.external.tiara.TiaraSectionKt.viewImpUserAction.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        List list0 = (List)this.$items.invoke(this.$key);
                        if(list0 != null) {
                            p p0 = this.$customProps;
                            ArrayList arrayList0 = new ArrayList();
                            int v = 0;
                            for(Object object1: list0) {
                                if(v < 0) {
                                    h0.throwIndexOverflow();
                                }
                                Object object2 = p0.invoke(a.boxInt(v), object1);
                                if(object2 != null) {
                                    arrayList0.add(object2);
                                }
                                ++v;
                            }
                            n n0 = this.$this_viewImpUserAction;
                            for(Object object3: arrayList0) {
                                net.daum.android.cafe.external.tiara.s.viewImpUserAction(n0, ((c)object3));
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(tiaraSectionKt$viewImpUserAction$2$10);
                object2 = tiaraSectionKt$viewImpUserAction$2$10;
            }
            EffectsKt.LaunchedEffect(object0, ((p)object2), ((s)o1), v2 >> 3 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(n0, object0, l0, p1, v, v1, 5));
        }
    }
}

