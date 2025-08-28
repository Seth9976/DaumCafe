package com.kakao.kandinsky.mosaic;

import U7.a;
import U7.l;
import U7.p;
import Z.k;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.lifecycle.compose.FlowExtKt;
import com.kakao.feature.mosaic.R.string;
import com.kakao.kandinsky.base.ConsumeKDEventKt;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Mosaic.Type;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.KDSliderKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.mosaic.contract.MosaicUiState;
import com.kakao.kandinsky.mosaic.ui.BlurMenuKt;
import com.kakao.kandinsky.mosaic.ui.MosaicMenuKt;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A9\u0010\b\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\f\u0010\u000B\u001A\u00020\n8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/mosaic/MosaicViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "Lkotlin/Function0;", "goHomeState", "MosaicScreen", "(Lcom/kakao/kandinsky/mosaic/MosaicViewModel;LU7/l;LU7/a;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/mosaic/contract/MosaicUiState;", "uiState", "mosaic_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicScreenKt {
    public static final void MosaicScreen(MosaicViewModel mosaicViewModel0, l l0, a a0, o o0, int v) {
        A.checkNotNullParameter(mosaicViewModel0, "viewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(508941037);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(mosaicViewModel0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 731) != 0x92 || !((s)o1).getSkipping()) {
            a2 a20 = FlowExtKt.collectAsStateWithLifecycle(mosaicViewModel0.getUiState(), null, null, null, o1, 8, 7);
            ((s)o1).startReplaceGroup(-1308740454);
            boolean z = ((s)o1).changed(a20);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new a(a20) {
                    final a2 $uiState$delegate;

                    {
                        this.$uiState$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            boolean z1 = false;
            BackHandlerKt.BackHandler(false, ((a)object0), ((s)o1), 0, 1);
            L l1 = L.INSTANCE;
            ((s)o1).startReplaceGroup(-1308740388);
            boolean z2 = ((s)o1).changed(a20);
            Object object1 = ((s)o1).rememberedValue();
            if(((v1 & 14) == 4 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(mosaicViewModel0, a20, null) {
                    final a2 $uiState$delegate;
                    final MosaicViewModel $viewModel;
                    private Object L$0;
                    int label;

                    {
                        this.$viewModel = mosaicViewModel0;
                        this.$uiState$delegate = a20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1(this.$viewModel, this.$uiState$delegate, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0 = this.$viewModel.getBitmapLoader();
                        kotlinx.coroutines.l.launch$default(v0, null, null, new p(mosaicAndBlurBitmapLoader0, null) {
                            final MosaicAndBlurBitmapLoader $bitmapLoader;
                            final a2 $uiState$delegate;
                            int label;

                            {
                                this.$uiState$delegate = a20;
                                this.$bitmapLoader = mosaicAndBlurBitmapLoader0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.1(this.$uiState$delegate, this.$bitmapLoader, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        h h0 = N1.snapshotFlow(new a() {
                                            final a2 $uiState$delegate;

                                            {
                                                this.$uiState$delegate = a20;
                                                super(0);
                                            }

                                            public final KDPhoto invoke() {
                                                return MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                            }

                                            @Override  // U7.a
                                            public Object invoke() {
                                                return this.invoke();
                                            }
                                        });
                                        com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.1.2 mosaicScreenKt$MosaicScreen$2$1$1$20 = new p(this.$uiState$delegate, null) {
                                            final MosaicAndBlurBitmapLoader $bitmapLoader;
                                            final a2 $uiState$delegate;
                                            int label;

                                            {
                                                this.$bitmapLoader = mosaicAndBlurBitmapLoader0;
                                                this.$uiState$delegate = a20;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.1.2(this.$bitmapLoader, this.$uiState$delegate, d0);
                                            }

                                            public final Object invoke(KDPhoto kDPhoto0, d d0) {
                                                return ((com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.1.2)this.create(kDPhoto0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((KDPhoto)object0), ((d)object1));
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        KDPhoto kDPhoto0 = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                                        this.$bitmapLoader.setPhoto(kDPhoto0);
                                                        this.label = 1;
                                                        return this.$bitmapLoader.loadFullBitmap(this) == object1 ? object1 : L.INSTANCE;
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
                                        return j.collectLatest(h0, mosaicScreenKt$MosaicScreen$2$1$1$20, this) == object1 ? object1 : L.INSTANCE;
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
                        }, 3, null);
                        kotlinx.coroutines.l.launch$default(v0, null, null, new p(mosaicAndBlurBitmapLoader0, null) {
                            final MosaicAndBlurBitmapLoader $bitmapLoader;
                            final a2 $uiState$delegate;
                            int label;

                            {
                                this.$uiState$delegate = a20;
                                this.$bitmapLoader = mosaicAndBlurBitmapLoader0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.2(this.$uiState$delegate, this.$bitmapLoader, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        h h0 = N1.snapshotFlow(new a() {
                                            final a2 $uiState$delegate;

                                            {
                                                this.$uiState$delegate = a20;
                                                super(0);
                                            }

                                            public final Integer invoke() {
                                                return MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getSelectedNo();
                                            }

                                            @Override  // U7.a
                                            public Object invoke() {
                                                return this.invoke();
                                            }
                                        });
                                        com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.2.2 mosaicScreenKt$MosaicScreen$2$1$2$20 = new p(null) {
                                            final MosaicAndBlurBitmapLoader $bitmapLoader;
                                            Object L$0;
                                            int label;

                                            {
                                                this.$bitmapLoader = mosaicAndBlurBitmapLoader0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                d d1 = new com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.2.2(this.$bitmapLoader, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            public final Object invoke(Integer integer0, d d0) {
                                                return ((com.kakao.kandinsky.mosaic.MosaicScreenKt.MosaicScreen.2.1.2.2)this.create(integer0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((Integer)object0), ((d)object1));
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        Integer integer0 = (Integer)this.L$0;
                                                        this.label = 1;
                                                        return this.$bitmapLoader.loadBitmapExcludeSelected((integer0 == null ? -1 : ((int)integer0)), this) == object1 ? object1 : L.INSTANCE;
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
                                        return j.collectLatest(h0, mosaicScreenKt$MosaicScreen$2$1$2$20, this) == object1 ? object1 : L.INSTANCE;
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
                        }, 3, null);
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            EffectsKt.LaunchedEffect(l1, ((p)object1), ((s)o1), 70);
            ((s)o1).startReplaceGroup(0xB1FE36A5);
            if((v1 & 14) == 4) {
                z1 = true;
            }
            Object object2 = ((s)o1).rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new l(mosaicViewModel0) {
                    final MosaicViewModel $viewModel;

                    {
                        this.$viewModel = mosaicViewModel0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        A.checkNotNullParameter(a00, "$this$DisposableEffect");
                        return new Y() {
                            final MosaicViewModel $viewModel$inlined;

                            {
                                this.$viewModel$inlined = mosaicViewModel0;
                                super();
                            }

                            @Override  // androidx.compose.runtime.Y
                            public void dispose() {
                                this.$viewModel$inlined.getBitmapLoader().clear();
                            }
                        };
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            ((s)o1).endReplaceGroup();
            EffectsKt.DisposableEffect(l1, ((l)object2), ((s)o1), 6);
            ConsumeKDEventKt.ConsumeEvent(mosaicViewModel0.getEvent(), l0, a0, ((s)o1), v1 & 0x70 | 8 | v1 & 0x380);
            RotatableScreenKt.RotatableScreen-FHprtrg(null, null, MosaicScreenKt.MosaicScreen$lambda$0(a20).getOnChangedContentBounds(), null, 0L, b.rememberComposableLambda(0x56DC270D, true, new p(a20, l0, a0) {
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class WhenMappings {
                    public static final int[] $EnumSwitchMapping$0;
                    public static final int[] $EnumSwitchMapping$1;
                    public static final int[] $EnumSwitchMapping$2;

                    static {
                        int[] arr_v = new int[Type.values().length];
                        try {
                            arr_v[Type.Circle.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[Type.Rectangle.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        WhenMappings.$EnumSwitchMapping$0 = arr_v;
                        int[] arr_v1 = new int[com.kakao.kandinsky.core.kdphoto.Blur.Type.values().length];
                        try {
                            arr_v1[com.kakao.kandinsky.core.kdphoto.Blur.Type.Circle.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v1[com.kakao.kandinsky.core.kdphoto.Blur.Type.Rectangle.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        WhenMappings.$EnumSwitchMapping$1 = arr_v1;
                        int[] arr_v2 = new int[ViewType.values().length];
                        try {
                            arr_v2[ViewType.Mosaic.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v2[ViewType.Blur.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        WhenMappings.$EnumSwitchMapping$2 = arr_v2;
                    }
                }

                final a $goHomeState;
                final l $onConfirm;
                final a2 $uiState$delegate;

                {
                    this.$uiState$delegate = a20;
                    this.$onConfirm = l0;
                    this.$goHomeState = a0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BlurMenu blurMenu0;
                    MosaicMenu mosaicMenu0;
                    if((v & 11) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    float f = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getSelectedItemIntensity();
                    boolean z = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getSelectedItem() != null;
                    l l0 = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnChangeIntensity();
                    Z7.h h0 = Z7.A.rangeTo(0.0f, 100.0f);
                    s s0 = (s)o0;
                    s0.startReplaceGroup(-406400809);
                    boolean z1 = s0.changed(this.$uiState$delegate);
                    a2 a20 = this.$uiState$delegate;
                    Object object0 = s0.rememberedValue();
                    if(z1 || object0 == o.Companion.getEmpty()) {
                        object0 = new p() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((V)object0), ((Number)object1).floatValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(V v0, float f) {
                                A.checkNotNullParameter(v0, "$this$KDSlider");
                                String s = ViewTypeTrackerKt.getMainTrackerLayer(MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType());
                                String s1 = ViewTypeTrackerKt.getSlideTrackerLayer(MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType());
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, s, s1, null, null, 12, null);
                            }
                        };
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    KDSliderKt.KDSlider(null, z, f * 100.0f, l0, 100.0f, ((p)object0), true, "%s", 0, h0, s0, 0x6D86000, 1);
                    switch(WhenMappings.$EnumSwitchMapping$2[MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType().ordinal()]) {
                        case 1: {
                            s0.startReplaceGroup(-406400314);
                            switch(WhenMappings.$EnumSwitchMapping$0[MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getSelectedMosaicType().ordinal()]) {
                                case 1: {
                                    mosaicMenu0 = MosaicMenu.Circle;
                                    break;
                                }
                                case 2: {
                                    mosaicMenu0 = MosaicMenu.Rectangle;
                                    break;
                                }
                                default: {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            MosaicMenuKt.MosaicMenu(mosaicMenu0, MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnClickMosaicMenu(), s0, 0);
                            s0.endReplaceGroup();
                            break;
                        }
                        case 2: {
                            s0.startReplaceGroup(-406399906);
                            switch(WhenMappings.$EnumSwitchMapping$1[MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getSelectedBlurType().ordinal()]) {
                                case 1: {
                                    blurMenu0 = BlurMenu.Circle;
                                    break;
                                }
                                case 2: {
                                    blurMenu0 = BlurMenu.Rectangle;
                                    break;
                                }
                                default: {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            BlurMenuKt.BlurMenu(blurMenu0, MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnClickBlurMenu(), s0, 0);
                            s0.endReplaceGroup();
                            break;
                        }
                        default: {
                            s0.startReplaceGroup(-406399555);
                            s0.endReplaceGroup();
                        }
                    }
                    s0.startReplaceGroup(-406398845);
                    boolean z2 = s0.changed(this.$uiState$delegate);
                    a2 a21 = this.$uiState$delegate;
                    Object object1 = s0.rememberedValue();
                    if(z2 || object1 == o.Companion.getEmpty()) {
                        object1 = new a() {
                            final a2 $uiState$delegate;

                            {
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                String s = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType() == ViewType.Mosaic ? "cancel-mosaic" : "cancel-blur";
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", s, null, null, 12, null);
                                MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                            }
                        };
                        s0.updateRememberedValue(object1);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(-406398515);
                    boolean z3 = s0.changed(this.$uiState$delegate);
                    boolean z4 = s0.changed(this.$onConfirm);
                    boolean z5 = s0.changed(this.$goHomeState);
                    l l1 = this.$onConfirm;
                    a a0 = this.$goHomeState;
                    a2 a22 = this.$uiState$delegate;
                    Object object2 = s0.rememberedValue();
                    if((z3 | z4 | z5) != 0 || object2 == o.Companion.getEmpty()) {
                        object2 = new a(a0, a22) {
                            final a $goHomeState;
                            final l $onConfirm;
                            final a2 $uiState$delegate;

                            {
                                this.$onConfirm = l0;
                                this.$goHomeState = a0;
                                this.$uiState$delegate = a20;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                String s = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType() == ViewType.Mosaic ? "complete-mosaic" : "complete-blur";
                                KDTracker.clickEvent$default(KDTracker.INSTANCE, "footer", s, null, null, 12, null);
                                KDPhoto kDPhoto0 = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getPhoto();
                                this.$onConfirm.invoke(kDPhoto0);
                                this.$goHomeState.invoke();
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    s0.endReplaceGroup();
                    FeatureBottomBarKt.CommonFeatureBottomBar(false, ((a)object1), ((a)object2), null, b.rememberComposableLambda(0x5895ED1F, true, new p() {
                        final a2 $uiState$delegate;

                        {
                            this.$uiState$delegate = a20;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 11) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            String s = k.stringResource(string.menu_mosaic, o0, 0);
                            boolean z = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType() == ViewType.Mosaic;
                            ((s)o0).startReplaceGroup(1011828106);
                            boolean z1 = ((s)o0).changed(this.$uiState$delegate);
                            a2 a20 = this.$uiState$delegate;
                            Object object0 = ((s)o0).rememberedValue();
                            if(z1 || object0 == o.Companion.getEmpty()) {
                                object0 = new a() {
                                    final a2 $uiState$delegate;

                                    {
                                        this.$uiState$delegate = a20;
                                        super(0);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return L.INSTANCE;
                                    }

                                    public final void invoke() {
                                        MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnChangeViewType().invoke(ViewType.Mosaic);
                                    }
                                };
                                ((s)o0).updateRememberedValue(object0);
                            }
                            ((s)o0).endReplaceGroup();
                            FeatureBottomBarKt.BottomBarFeatureTypeText(s, false, z, ((a)object0), ((s)o0), 0, 2);
                            String s1 = k.stringResource(string.menu_blur, ((s)o0), 0);
                            boolean z2 = MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getViewType() == ViewType.Blur;
                            ((s)o0).startReplaceGroup(0x3C4F46AF);
                            boolean z3 = ((s)o0).changed(this.$uiState$delegate);
                            a2 a21 = this.$uiState$delegate;
                            Object object1 = ((s)o0).rememberedValue();
                            if(z3 || object1 == o.Companion.getEmpty()) {
                                object1 = new a() {
                                    final a2 $uiState$delegate;

                                    {
                                        this.$uiState$delegate = a20;
                                        super(0);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return L.INSTANCE;
                                    }

                                    public final void invoke() {
                                        MosaicScreenKt.access$MosaicScreen$lambda$0(this.$uiState$delegate).getOnChangeViewType().invoke(ViewType.Blur);
                                    }
                                };
                                ((s)o0).updateRememberedValue(object1);
                            }
                            ((s)o0).endReplaceGroup();
                            FeatureBottomBarKt.BottomBarFeatureTypeText(s1, false, z2, ((a)object1), ((s)o0), 0, 2);
                        }
                    }, s0, 54), s0, 0x6000, 9);
                }
            }, ((s)o1), 54), ((s)o1), 0x30000, 27);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(mosaicViewModel0, l0, a0, v) {
                final int $$changed;
                final a $goHomeState;
                final l $onConfirm;
                final MosaicViewModel $viewModel;

                {
                    this.$viewModel = mosaicViewModel0;
                    this.$onConfirm = l0;
                    this.$goHomeState = a0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MosaicScreenKt.MosaicScreen(this.$viewModel, this.$onConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final MosaicUiState MosaicScreen$lambda$0(a2 a20) {
        return (MosaicUiState)a20.getValue();
    }

    public static final MosaicUiState access$MosaicScreen$lambda$0(a2 a20) {
        return MosaicScreenKt.MosaicScreen$lambda$0(a20);
    }
}

