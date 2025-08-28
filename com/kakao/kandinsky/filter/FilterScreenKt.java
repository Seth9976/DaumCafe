package com.kakao.kandinsky.filter;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Z.k;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import androidx.lifecycle.compose.FlowExtKt;
import com.kakao.kandinsky.base.ConsumeKDEventKt;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.designsystem.common.FeatureBottomBarKt;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.RotatableScreenKt;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import com.kakao.kandinsky.filter.contract.EffectMenu;
import com.kakao.kandinsky.filter.contract.FeatureMenu;
import com.kakao.kandinsky.filter.contract.FilterTracker;
import com.kakao.kandinsky.filter.contract.FilterUiState;
import com.kakao.kandinsky.filter.ui.EffectMenuKt;
import com.kakao.kandinsky.filter.ui.EffectSliderKt;
import com.kakao.kandinsky.filter.ui.FilterMenuKt;
import com.kakao.kandinsky.filter.ui.FilterSliderKt;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001AS\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0018\u0010\b\u001A\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\tH\u0007¢\u0006\u0004\b\u000B\u0010\f¨\u0006\u000F²\u0006\f\u0010\u000E\u001A\u00020\r8\nX\u008A\u0084\u0002"}, d2 = {"Lcom/kakao/kandinsky/filter/FilterViewModel;", "filterViewModel", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlin/L;", "onConfirm", "Lkotlin/Function2;", "", "onMultipleConfirm", "Lkotlin/Function0;", "goHomeState", "FilterScreen", "(Lcom/kakao/kandinsky/filter/FilterViewModel;LU7/l;LU7/p;LU7/a;Landroidx/compose/runtime/o;I)V", "Lcom/kakao/kandinsky/filter/contract/FilterUiState;", "uiState", "filter_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class FilterScreenKt {
    public static final void FilterScreen(FilterViewModel filterViewModel0, l l0, p p0, a a0, o o0, int v) {
        A.checkNotNullParameter(filterViewModel0, "filterViewModel");
        A.checkNotNullParameter(l0, "onConfirm");
        A.checkNotNullParameter(p0, "onMultipleConfirm");
        A.checkNotNullParameter(a0, "goHomeState");
        o o1 = ((s)o0).startRestartGroup(0x4AD340C3);
        a2 a20 = FlowExtKt.collectAsStateWithLifecycle(filterViewModel0.getUiState(), null, null, null, o1, 8, 7);
        ((s)o1).startReplaceGroup(0x5587641);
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
                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                }
            };
            ((s)o1).updateRememberedValue(object0);
        }
        ((s)o1).endReplaceGroup();
        BackHandlerKt.BackHandler(false, ((a)object0), ((s)o1), 0, 1);
        ConsumeKDEventKt.ConsumeEvent(filterViewModel0.getEvent(), l0, a0, ((s)o1), v & 0x70 | 8 | v >> 3 & 0x380);
        ((s)o1).startReplaceGroup(0x55876E6);
        boolean z1 = ((s)o1).changed(a20);
        Object object1 = ((s)o1).rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            object1 = new l(a20) {
                final a2 $uiState$delegate;

                {
                    this.$uiState$delegate = a20;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((O.l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(O.l l0) {
                    A.checkNotNullParameter(l0, "it");
                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getUpdatePreviewBounds().invoke(l0);
                }
            };
            ((s)o1).updateRememberedValue(object1);
        }
        ((s)o1).endReplaceGroup();
        RotatableScreenKt.RotatableScreen-FHprtrg(null, null, ((l)object1), null, 0L, b.rememberComposableLambda(0xBB16ECE3, true, new p(a20, l0, a0, p0) {
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
            public final class WhenMappings {
                public static final int[] $EnumSwitchMapping$0;

                static {
                    int[] arr_v = new int[FeatureMenu.values().length];
                    try {
                        arr_v[FeatureMenu.Effect.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[FeatureMenu.Filter.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    WhenMappings.$EnumSwitchMapping$0 = arr_v;
                }
            }

            final a $goHomeState;
            final l $onConfirm;
            final p $onMultipleConfirm;
            final a2 $uiState$delegate;

            {
                this.$uiState$delegate = a20;
                this.$onConfirm = l0;
                this.$goHomeState = a0;
                this.$onMultipleConfirm = p0;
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
                switch(WhenMappings.$EnumSwitchMapping$0[FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu().ordinal()]) {
                    case 1: {
                        ((s)o0).startReplaceGroup(0x24FF6FC2);
                        Effect effect0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getEffect();
                        EffectMenu effectMenu0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getEffectMenu();
                        ((s)o0).startReplaceGroup(0x24FF7066);
                        boolean z = ((s)o0).changed(this.$uiState$delegate);
                        a2 a20 = this.$uiState$delegate;
                        Object object0 = ((s)o0).rememberedValue();
                        if(z || object0 == o.Companion.getEmpty()) {
                            object0 = new l() {
                                final a2 $uiState$delegate;

                                {
                                    this.$uiState$delegate = a20;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((EffectMenu)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(EffectMenu effectMenu0) {
                                    A.checkNotNullParameter(effectMenu0, "it");
                                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getOnClickEffectMenu().invoke(effectMenu0);
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        EffectMenuKt.EffectMenu(effect0, effectMenu0, ((l)object0), ((s)o0), 0);
                        EffectMenu effectMenu1 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getEffectMenu();
                        float f = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getEffectValue();
                        ((s)o0).startReplaceGroup(620720520);
                        boolean z1 = ((s)o0).changed(this.$uiState$delegate);
                        a2 a21 = this.$uiState$delegate;
                        Object object1 = ((s)o0).rememberedValue();
                        if(z1 || object1 == o.Companion.getEmpty()) {
                            object1 = new l() {
                                final a2 $uiState$delegate;

                                {
                                    this.$uiState$delegate = a20;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Number)object0).floatValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(float f) {
                                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getChangeEffectValue().invoke(f);
                                }
                            };
                            ((s)o0).updateRememberedValue(object1);
                        }
                        ((s)o0).endReplaceGroup();
                        ((s)o0).startReplaceGroup(0x24FF7207);
                        boolean z2 = ((s)o0).changed(this.$uiState$delegate);
                        a2 a22 = this.$uiState$delegate;
                        Object object2 = ((s)o0).rememberedValue();
                        if(z2 || object2 == o.Companion.getEmpty()) {
                            object2 = new p() {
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
                                    A.checkNotNullParameter(v0, "$this$EffectSlider");
                                    EffectMenu effectMenu0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getEffectMenu();
                                    FilterTracker.INSTANCE.effectTrackerClickEvent(effectMenu0, true);
                                }
                            };
                            ((s)o0).updateRememberedValue(object2);
                        }
                        ((s)o0).endReplaceGroup();
                        EffectSliderKt.EffectSlider(effectMenu1, f, ((l)object1), ((p)object2), ((s)o0), 0);
                        ((s)o0).endReplaceGroup();
                        break;
                    }
                    case 2: {
                        s s0 = (s)o0;
                        s0.startReplaceGroup(0x24FF72F8);
                        List list0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFilterList();
                        Filter filter0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFilter();
                        float f1 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFilterIntensity();
                        s0.startReplaceGroup(0x24FF73DF);
                        boolean z3 = s0.changed(this.$uiState$delegate);
                        a2 a23 = this.$uiState$delegate;
                        Object object3 = s0.rememberedValue();
                        if(z3 || object3 == o.Companion.getEmpty()) {
                            object3 = new q(null) {
                                final a2 $uiState$delegate;
                                int I$0;
                                Object L$0;
                                int label;

                                {
                                    this.$uiState$delegate = a20;
                                    super(3, d0);
                                }

                                public final Object invoke(Filter filter0, int v, d d0) {
                                    com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.4.1 filterScreenKt$FilterScreen$3$4$10 = new com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.4.1(this.$uiState$delegate, d0);
                                    filterScreenKt$FilterScreen$3$4$10.L$0 = filter0;
                                    filterScreenKt$FilterScreen$3$4$10.I$0 = v;
                                    return filterScreenKt$FilterScreen$3$4$10.invokeSuspend(L.INSTANCE);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    return this.invoke(((Filter)object0), ((Number)object1).intValue(), ((d)object2));
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            Filter filter0 = (Filter)this.L$0;
                                            int v = this.I$0;
                                            U7.r r0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getGetThumbnail();
                                            String s = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getPhoto().getOriginalUri();
                                            this.label = 1;
                                            object0 = r0.invoke(s, filter0, O7.a.boxInt(v), this);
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
                            s0.updateRememberedValue(object3);
                        }
                        s0.endReplaceGroup();
                        s0.startReplaceGroup(0x24FF748E);
                        boolean z4 = s0.changed(this.$uiState$delegate);
                        a2 a24 = this.$uiState$delegate;
                        Object object4 = s0.rememberedValue();
                        if(z4 || object4 == o.Companion.getEmpty()) {
                            object4 = new l() {
                                final a2 $uiState$delegate;

                                {
                                    this.$uiState$delegate = a20;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Filter)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(Filter filter0) {
                                    A.checkNotNullParameter(filter0, "it");
                                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getOnClickFilter().invoke(filter0);
                                }
                            };
                            s0.updateRememberedValue(object4);
                        }
                        s0.endReplaceGroup();
                        FilterMenuKt.FilterMenu(list0, filter0, f1, ((q)object3), ((l)object4), s0, 0x1008);
                        Filter filter1 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFilter();
                        float f2 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFilterIntensity();
                        s0.startReplaceGroup(0x24FF75BD);
                        boolean z5 = s0.changed(this.$uiState$delegate);
                        a2 a25 = this.$uiState$delegate;
                        Object object5 = s0.rememberedValue();
                        if(z5 || object5 == o.Companion.getEmpty()) {
                            object5 = new l() {
                                final a2 $uiState$delegate;

                                {
                                    this.$uiState$delegate = a20;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((Number)object0).floatValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(float f) {
                                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getChangeFilterIntensity().invoke(f);
                                }
                            };
                            s0.updateRememberedValue(object5);
                        }
                        s0.endReplaceGroup();
                        s0.startReplaceGroup(0x24FF7640);
                        boolean z6 = s0.changed(this.$uiState$delegate);
                        a2 a26 = this.$uiState$delegate;
                        Object object6 = s0.rememberedValue();
                        if(z6 || object6 == o.Companion.getEmpty()) {
                            object6 = new p() {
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
                                    A.checkNotNullParameter(v0, "$this$FilterSlider");
                                    String s = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFilter().getFilterId();
                                    FilterTracker.INSTANCE.filterTrackerClickEvent(s, true);
                                }
                            };
                            s0.updateRememberedValue(object6);
                        }
                        s0.endReplaceGroup();
                        FilterSliderKt.FilterSlider(filter1, f2, ((l)object5), ((p)object6), s0, 0);
                        s0.endReplaceGroup();
                        break;
                    }
                    default: {
                        ((s)o0).startReplaceGroup(0x24FF7708);
                        ((s)o0).endReplaceGroup();
                    }
                }
                i1.Spacer(OrientationKt.byOrientation(w.Companion, com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.8.INSTANCE, com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.9.INSTANCE), o0, 0);
                boolean z7 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).isSingleImage();
                s s1 = (s)o0;
                s1.startReplaceGroup(0x24FF7B8F);
                boolean z8 = s1.changed(this.$uiState$delegate);
                a2 a27 = this.$uiState$delegate;
                Object object7 = s1.rememberedValue();
                if(z8 || object7 == o.Companion.getEmpty()) {
                    object7 = new a() {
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
                            FeatureMenu featureMenu0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu();
                            FilterTracker.INSTANCE.cancelClickEvent(featureMenu0);
                            FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getOnClickCancel().invoke();
                        }
                    };
                    s1.updateRememberedValue(object7);
                }
                s1.endReplaceGroup();
                a a0 = FunctionStateKt.skippableLambda(((a)object7), s1, 0);
                s1.startReplaceGroup(0x24FF7C4A);
                boolean z9 = s1.changed(this.$uiState$delegate);
                boolean z10 = s1.changed(this.$onConfirm);
                boolean z11 = s1.changed(this.$goHomeState);
                l l0 = this.$onConfirm;
                a a1 = this.$goHomeState;
                a2 a28 = this.$uiState$delegate;
                Object object8 = s1.rememberedValue();
                if((z9 | z10 | z11) != 0 || object8 == o.Companion.getEmpty()) {
                    object8 = new a(a1, a28) {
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
                            FeatureMenu featureMenu0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu();
                            FilterTracker.INSTANCE.confirmClickEvent(featureMenu0);
                            KDPhoto kDPhoto0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getPhoto();
                            this.$onConfirm.invoke(kDPhoto0);
                            this.$goHomeState.invoke();
                        }
                    };
                    s1.updateRememberedValue(object8);
                }
                s1.endReplaceGroup();
                a a2 = FunctionStateKt.skippableLambda(((a)object8), s1, 0);
                s1.startReplaceGroup(0x24FF7D31);
                boolean z12 = s1.changed(this.$uiState$delegate);
                boolean z13 = s1.changed(this.$onMultipleConfirm);
                p p0 = this.$onMultipleConfirm;
                a2 a29 = this.$uiState$delegate;
                Object object9 = s1.rememberedValue();
                if((z12 | z13) != 0 || object9 == o.Companion.getEmpty()) {
                    object9 = new a(a29) {
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                        public final class com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.12.1.WhenMappings {
                            public static final int[] $EnumSwitchMapping$0;

                            static {
                                int[] arr_v = new int[FeatureMenu.values().length];
                                try {
                                    arr_v[FeatureMenu.Filter.ordinal()] = 1;
                                }
                                catch(NoSuchFieldError unused_ex) {
                                }
                                try {
                                    arr_v[FeatureMenu.Effect.ordinal()] = 2;
                                }
                                catch(NoSuchFieldError unused_ex) {
                                }
                                com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.12.1.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                            }
                        }

                        final p $onMultipleConfirm;
                        final a2 $uiState$delegate;

                        {
                            this.$onMultipleConfirm = p0;
                            this.$uiState$delegate = a20;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            String s;
                            FeatureMenu featureMenu0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu();
                            FilterTracker.INSTANCE.multiConfirmClickEvent(featureMenu0);
                            p p0 = this.$onMultipleConfirm;
                            KDPhoto kDPhoto0 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getPhoto();
                            switch(com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.12.1.WhenMappings.$EnumSwitchMapping$0[FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu().ordinal()]) {
                                case 1: {
                                    s = "filter";
                                    break;
                                }
                                case 2: {
                                    s = "retouch";
                                    break;
                                }
                                default: {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            p0.invoke(kDPhoto0, s);
                        }
                    };
                    s1.updateRememberedValue(object9);
                }
                s1.endReplaceGroup();
                FeatureBottomBarKt.CommonFeatureBottomBar(z7, a0, a2, FunctionStateKt.skippableLambda(((a)object9), s1, 0), b.rememberComposableLambda(0x3E5C475, true, new p() {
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
                        String s = k.stringResource(string.filter_feature_name, o0, 0);
                        boolean z = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu() == FeatureMenu.Filter;
                        ((s)o0).startReplaceGroup(0xA8D647F1);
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
                                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getOnClickFeatureMenu().invoke(FeatureMenu.Filter);
                                }
                            };
                            ((s)o0).updateRememberedValue(object0);
                        }
                        ((s)o0).endReplaceGroup();
                        FeatureBottomBarKt.BottomBarFeatureTypeText(s, false, z, FunctionStateKt.skippableLambda(((a)object0), ((s)o0), 0), ((s)o0), 0, 2);
                        String s1 = k.stringResource(string.effect_feature_name, ((s)o0), 0);
                        boolean z2 = FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getFeatureMenu() == FeatureMenu.Effect;
                        ((s)o0).startReplaceGroup(0xA8D64970);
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
                                    FilterScreenKt.access$FilterScreen$lambda$0(this.$uiState$delegate).getOnClickFeatureMenu().invoke(FeatureMenu.Effect);
                                }
                            };
                            ((s)o0).updateRememberedValue(object1);
                        }
                        ((s)o0).endReplaceGroup();
                        FeatureBottomBarKt.BottomBarFeatureTypeText(s1, false, z2, FunctionStateKt.skippableLambda(((a)object1), ((s)o0), 0), ((s)o0), 0, 2);
                    }
                }, s1, 54), s1, 0x6000, 0);

                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                final class com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.8 extends Lambda implements q {
                    public static final com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.8 INSTANCE;

                    static {
                        com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.8.INSTANCE = new com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.8();
                    }

                    public com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.8() {
                        super(3);
                    }

                    public final w invoke(w w0, o o0, int v) {
                        A.checkNotNullParameter(w0, "$this$byOrientation");
                        ((s)o0).startReplaceGroup(0xC6E36677);
                        w w1 = SizeKt.size-3ABfNKs(w0, 10.0f);
                        ((s)o0).endReplaceGroup();
                        return w1;
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                    }
                }


                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000*\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                final class com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.9 extends Lambda implements q {
                    public static final com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.9 INSTANCE;

                    static {
                        com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.9.INSTANCE = new com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.9();
                    }

                    public com.kakao.kandinsky.filter.FilterScreenKt.FilterScreen.3.9() {
                        super(3);
                    }

                    public final w invoke(w w0, o o0, int v) {
                        A.checkNotNullParameter(w0, "$this$byOrientation");
                        ((s)o0).startReplaceGroup(0xB16738B8);
                        w w1 = SizeKt.size-3ABfNKs(w0, 0.0f);
                        ((s)o0).endReplaceGroup();
                        return w1;
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
                    }
                }

            }
        }, ((s)o1), 54), ((s)o1), 0x30000, 27);
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(filterViewModel0, l0, p0, a0, v) {
                final int $$changed;
                final FilterViewModel $filterViewModel;
                final a $goHomeState;
                final l $onConfirm;
                final p $onMultipleConfirm;

                {
                    this.$filterViewModel = filterViewModel0;
                    this.$onConfirm = l0;
                    this.$onMultipleConfirm = p0;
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
                    FilterScreenKt.FilterScreen(this.$filterViewModel, this.$onConfirm, this.$onMultipleConfirm, this.$goHomeState, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final FilterUiState FilterScreen$lambda$0(a2 a20) {
        return (FilterUiState)a20.getValue();
    }

    public static final FilterUiState access$FilterScreen$lambda$0(a2 a20) {
        return FilterScreenKt.FilterScreen$lambda$0(a20);
    }
}

