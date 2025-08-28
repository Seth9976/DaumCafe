package com.kakao.kandinsky.sticker.ui;

import D8.e;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.grid.b;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;
import com.kakao.kandinsky.base.ui.KDAsyncImageKt;
import com.kakao.kandinsky.designsystem.common.KDButtonKt;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.sticker.contract.StickerItem;
import com.kakao.kandinsky.sticker.contract.StickerSizeType;
import g0.j;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A9\u0010\b\u001A\u00020\u00062\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001A\u00020\u00032\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LD8/e;", "Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "items", "Lcom/kakao/kandinsky/sticker/contract/StickerSizeType;", "sizeType", "Lkotlin/Function1;", "Lkotlin/L;", "onClickItem", "StickerList", "(LD8/e;Lcom/kakao/kandinsky/sticker/contract/StickerSizeType;LU7/l;Landroidx/compose/runtime/o;I)V", "sticker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class StickerListKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            int[] arr_v = new int[StickerSizeType.values().length];
            try {
                arr_v[StickerSizeType.Large.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[StickerSizeType.Small.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
            int[] arr_v1 = new int[Orientation.values().length];
            try {
                arr_v1[Orientation.Portrait.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v1[Orientation.Landscape.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$1 = arr_v1;
        }
    }

    public static final void StickerList(e e0, StickerSizeType stickerSizeType0, l l0, o o0, int v) {
        t t1;
        t t0;
        float f3;
        Pair pair0;
        float f;
        A.checkNotNullParameter(e0, "items");
        A.checkNotNullParameter(stickerSizeType0, "sizeType");
        A.checkNotNullParameter(l0, "onClickItem");
        o o1 = ((s)o0).startRestartGroup(1185452410);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(e0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(stickerSizeType0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            LazyGridState lazyGridState0 = LazyGridStateKt.rememberLazyGridState(0, 0, o1, 0, 3);
            ((s)o1).startReplaceGroup(1701485857);
            boolean z = ((s)o1).changed(lazyGridState0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new p(lazyGridState0, null) {
                    final LazyGridState $state;
                    int label;

                    {
                        this.$state = lazyGridState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.1.1(this.$state, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return LazyGridState.scrollToItem$default(this.$state, 0, 0, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            EffectsKt.LaunchedEffect(e0, ((p)object0), ((s)o1), v1 & 14 | 0x40);
            int[] arr_v = WhenMappings.$EnumSwitchMapping$0;
            switch(arr_v[stickerSizeType0.ordinal()]) {
                case 1: {
                    f = 60.0f;
                    break;
                }
                case 2: {
                    f = 36.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            switch(arr_v[stickerSizeType0.ordinal()]) {
                case 1: {
                    pair0 = kotlin.t.to(j.box-impl(12.0f), j.box-impl(8.0f));
                    break;
                }
                case 2: {
                    pair0 = kotlin.t.to(j.box-impl(24.0f), j.box-impl(16.0f));
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            float f1 = ((j)pair0.component1()).unbox-impl();
            float f2 = ((j)pair0.component2()).unbox-impl();
            switch(arr_v[stickerSizeType0.ordinal()]) {
                case 1: {
                    f3 = 12.0f;
                    break;
                }
                case 2: {
                    f3 = 16.0f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            b b0 = new b(f, null);
            w w0 = OrientationKt.byOrientation(w.Companion, com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.2.INSTANCE, com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.3.INSTANCE);
            Orientation orientation0 = (Orientation)((s)o1).consume(OrientationKt.getLocalOrientation());
            int[] arr_v1 = WhenMappings.$EnumSwitchMapping$1;
            switch(arr_v1[orientation0.ordinal()]) {
                case 1: {
                    t0 = Arrangement.INSTANCE.spacedBy-0680j_4(f2);
                    break;
                }
                case 2: {
                    t0 = Arrangement.INSTANCE.spacedBy-0680j_4(f1);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            switch(arr_v1[((Orientation)((s)o1).consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                case 1: {
                    t1 = Arrangement.INSTANCE.spacedBy-0680j_4(f1);
                    break;
                }
                case 2: {
                    t1 = Arrangement.INSTANCE.spacedBy-0680j_4(f2);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            O0 o00 = PaddingKt.PaddingValues-0680j_4(f3);
            ((s)o1).startReplaceGroup(0x656AA20F);
            boolean z1 = ((s)o1).changed(f);
            Object object1 = ((s)o1).rememberedValue();
            if(((v1 & 14) == 4 | z1 | ((v1 & 0x380) == 0x100 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new l(e0, f, l0) {
                    final e $items;
                    final l $onClickItem;
                    final float $size;

                    {
                        this.$items = e0;
                        this.$size = f;
                        this.$onClickItem = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((LazyGridScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(LazyGridScope lazyGridScope0) {
                        A.checkNotNullParameter(lazyGridScope0, "$this$LazyVerticalGrid");
                        com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.4 stickerListKt$StickerList$4$1$invoke$$inlined$items$default$40 = new l(this.$items) {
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
                        androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(0x29B3C0FE, true, new U7.r(this.$size, this.$onClickItem) {
                            final List $items;
                            final l $onClickItem$inlined;
                            final float $size$inlined;

                            {
                                this.$items = list0;
                                this.$size$inlined = f;
                                this.$onClickItem$inlined = l0;
                                super(4);
                            }

                            @Override  // U7.r
                            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                                this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                                int v2 = (v1 & 6) == 0 ? v1 | (((s)o1).changed(o0) ? 4 : 2) : v1;
                                if((v1 & 0x30) == 0) {
                                    v2 |= (((s)o1).changed(v) ? 0x20 : 16);
                                }
                                if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
                                    ((s)o1).skipToGroupEnd();
                                    return;
                                }
                                StickerItem stickerItem0 = (StickerItem)this.$items.get(v);
                                w w0 = AspectRatioKt.aspectRatio$default(SizeKt.requiredSize-3ABfNKs(w.Companion, this.$size$inlined), 1.0f, false, 2, null);
                                ((s)o1).startReplaceGroup(0x3FD390AD);
                                boolean z = ((s)o1).changed(this.$onClickItem$inlined);
                                boolean z1 = ((s)o1).changed(stickerItem0);
                                Object object0 = ((s)o1).rememberedValue();
                                if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                                    object0 = new com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.1.1.1(this.$onClickItem$inlined, stickerItem0);
                                    ((s)o1).updateRememberedValue(object0);
                                }
                                ((s)o1).endReplaceGroup();
                                KDButtonKt.KDButton(((U7.a)object0), w0, false, null, null, null, null, null, androidx.compose.runtime.internal.b.rememberComposableLambda(0xBF0F87A7, true, new com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.1.2(stickerItem0), ((s)o1), 54), ((s)o1), 0x6000000, 0xFC);
                            }
                        });
                        ((LazyGridIntervalContent)lazyGridScope0).items(this.$items.size(), null, null, stickerListKt$StickerList$4$1$invoke$$inlined$items$default$40, a0);

                        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.1.1.1 extends Lambda implements U7.a {
                            final StickerItem $it;
                            final l $onClickItem;

                            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.1.1.1(l l0, StickerItem stickerItem0) {
                                this.$onClickItem = l0;
                                this.$it = stickerItem0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$onClickItem.invoke(this.$it);
                            }
                        }


                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/C;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/C;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.1.2 extends Lambda implements q {
                            final StickerItem $it;

                            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.1.2(StickerItem stickerItem0) {
                                this.$it = stickerItem0;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(C c0, o o0, int v) {
                                A.checkNotNullParameter(c0, "$this$KDButton");
                                if((v & 81) == 16 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                KDAsyncImageKt.AsyncImage(this.$it.getThumbnailUrl(), false, this.$it.getLabel(), SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), null, B.Companion.getFillBounds(), o0, 0x30C00, 18);
                            }
                        }


                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0005\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$1"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
                        public final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.1 extends Lambda implements l {
                            public static final com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.1 INSTANCE;

                            static {
                                com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.1.INSTANCE = new com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.1();
                            }

                            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.1() {
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return null;
                            }

                            public final Void invoke(Object object0) [...] // Inlined contents
                        }


                        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$items$2"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
                        public final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.2 extends Lambda implements l {
                            final List $items;
                            final l $key;

                            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.2(l l0, List list0) {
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
                        public final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.3 extends Lambda implements p {
                            final List $items;
                            final p $span;

                            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.4.1.invoke..inlined.items.default.3(p p0, List list0) {
                                this.$span = p0;
                                this.$items = list0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return androidx.compose.foundation.lazy.grid.e.box-impl(this.invoke-_-orMbw(((androidx.compose.foundation.lazy.grid.q)object0), ((Number)object1).intValue()));
                            }

                            public final long invoke-_-orMbw(androidx.compose.foundation.lazy.grid.q q0, int v) {
                                Object object0 = this.$items.get(v);
                                return ((androidx.compose.foundation.lazy.grid.e)this.$span.invoke(q0, object0)).unbox-impl();
                            }
                        }

                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            LazyGridDslKt.LazyVerticalGrid(b0, w0, lazyGridState0, o00, false, t0, t1, null, false, ((l)object1), ((s)o1), 0, 400);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(e0, stickerSizeType0, l0, v) {
                final int $$changed;
                final e $items;
                final l $onClickItem;
                final StickerSizeType $sizeType;

                {
                    this.$items = e0;
                    this.$sizeType = stickerSizeType0;
                    this.$onClickItem = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    StickerListKt.StickerList(this.$items, this.$sizeType, this.$onClickItem, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.2 extends Lambda implements q {
            public static final com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.2 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.2.INSTANCE = new com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.2();
            }

            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.2() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(0x5052C76B);
                w w1 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w0, 200.0f), 0.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.3 extends Lambda implements q {
            public static final com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.3 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.3.INSTANCE = new com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.3();
            }

            public com.kakao.kandinsky.sticker.ui.StickerListKt.StickerList.3() {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$byOrientation");
                ((s)o0).startReplaceGroup(1041967754);
                w w1 = SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(w0, 220.0f), 0.0f, 1, null);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }
}

