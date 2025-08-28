package com.kakao.kandinsky.selector;

import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.b;
import androidx.compose.foundation.lazy.grid.e;
import androidx.compose.foundation.lazy.grid.q;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001A\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001AE\u0010\b\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u00032\u0018\u0010\u0007\u001A\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Landroidx/compose/ui/w;", "modifier", "", "items", "Lkotlin/Function2;", "Lkotlin/L;", "content", "SelectorGrid", "(Landroidx/compose/ui/w;Ljava/util/List;LU7/r;Landroidx/compose/runtime/o;I)V", "selector_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SelectorGridKt {
    public static final void SelectorGrid(w w0, List list0, r r0, o o0, int v) {
        A.checkNotNullParameter(w0, "modifier");
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(r0, "content");
        o o1 = ((s)o0).startRestartGroup(-1315532404);
        w w1 = SizeKt.fillMaxSize$default(w0, 0.0f, 1, null);
        t t0 = Arrangement.INSTANCE.spacedBy-0680j_4(3.0f);
        t t1 = Arrangement.INSTANCE.spacedBy-0680j_4(3.0f);
        LazyGridDslKt.LazyVerticalGrid(new b(110.0f, null), w1, null, null, false, t1, t0, null, false, new l(list0, r0) {
            final r $content;
            final List $items;

            {
                this.$items = list0;
                this.$content = r0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LazyGridScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(LazyGridScope lazyGridScope0) {
                A.checkNotNullParameter(lazyGridScope0, "$this$LazyVerticalGrid");
                com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.4 selectorGridKt$SelectorGrid$1$invoke$$inlined$items$default$40 = new l(this.$items) {
                    final l $contentType;
                    final List $items;

                    {
                        this.$contentType = l0;
                        this.$items = list0;
                        super(1);
                    }

                    public final Object invoke(int v) {
                        Object object0 = this.$items.get(v);
                        return this.$contentType.invoke(object0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((Number)object0).intValue());
                    }
                };
                a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x29B3C0FE, true, new r(this.$content) {
                    final r $content$inlined;
                    final List $items;

                    {
                        this.$items = list0;
                        this.$content$inlined = r0;
                        super(4);
                    }

                    @Override  // U7.r
                    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                        this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(o0) ? 4 : 2) | v1 : v1;
                        if((v1 & 0x30) == 0) {
                            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
                        }
                        if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
                            ((s)o1).skipToGroupEnd();
                            return;
                        }
                        Object object0 = this.$items.get(v);
                        w w0 = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 1.0f, false, 2, null);
                        this.$content$inlined.invoke(w0, object0, o1, 6);
                    }
                });
                ((LazyGridIntervalContent)lazyGridScope0).items(this.$items.size(), null, null, selectorGridKt$SelectorGrid$1$invoke$$inlined$items$default$40, a0);

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0005\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$1"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.1 extends Lambda implements l {
                    public static final com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.1 INSTANCE;

                    static {
                        com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.1.INSTANCE = new com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.1();
                    }

                    public com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return null;
                    }

                    public final Void invoke(Object object0) [...] // Inlined contents
                }


                @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$2"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.2 extends Lambda implements l {
                    final List $items;
                    final l $key;

                    public com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.2(l l0, List list0) {
                        this.$key = l0;
                        this.$items = list0;
                        super(1);
                    }

                    public final Object invoke(int v) {
                        Object object0 = this.$items.get(v);
                        return this.$key.invoke(object0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((Number)object0).intValue());
                    }
                }


                @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/e;", "invoke-_-orMbw", "(Landroidx/compose/foundation/lazy/grid/q;I)J", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$3", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                public final class com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.3 extends Lambda implements p {
                    final List $items;
                    final p $span;

                    public com.kakao.kandinsky.selector.SelectorGridKt.SelectorGrid.1.invoke..inlined.items.default.3(p p0, List list0) {
                        this.$span = p0;
                        this.$items = list0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return e.box-impl(this.invoke-_-orMbw(((q)object0), ((Number)object1).intValue()));
                    }

                    public final long invoke-_-orMbw(q q0, int v) {
                        Object object0 = this.$items.get(v);
                        return ((e)this.$span.invoke(q0, object0)).unbox-impl();
                    }
                }

            }
        }, o1, 0x1B0000, 412);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, list0, r0, v) {
                final int $$changed;
                final r $content;
                final List $items;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$items = list0;
                    this.$content = r0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SelectorGridKt.SelectorGrid(this.$modifier, this.$items, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

