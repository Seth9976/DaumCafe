package com.kakao.kandinsky.filter;

import U7.l;
import U7.p;
import U7.r;
import android.graphics.Bitmap;
import android.util.Size;
import androidx.lifecycle.E0;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapUseCase;
import com.kakao.kandinsky.core.filter.usecase.DeleteBitmapFilterEngineUseCase;
import com.kakao.kandinsky.core.filter.usecase.GetFilterListUseCase;
import com.kakao.kandinsky.core.filter.usecase.GetFilteredBitmapUseCase;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.filter.contract.EffectMenu;
import com.kakao.kandinsky.filter.contract.FeatureMenu;
import com.kakao.kandinsky.filter.contract.FilterIntent.Cancel;
import com.kakao.kandinsky.filter.contract.FilterIntent.ChangeCurrentFeatureMenu;
import com.kakao.kandinsky.filter.contract.FilterIntent.ChangeEffectValue;
import com.kakao.kandinsky.filter.contract.FilterIntent.ChangeFilter;
import com.kakao.kandinsky.filter.contract.FilterIntent.ChangeFilterIntensity;
import com.kakao.kandinsky.filter.contract.FilterIntent.ClickEffectMenu;
import com.kakao.kandinsky.filter.contract.FilterIntent.Init;
import com.kakao.kandinsky.filter.contract.FilterIntent.OnActivityDestroy;
import com.kakao.kandinsky.filter.contract.FilterIntent.Reset;
import com.kakao.kandinsky.filter.contract.FilterIntent.UpdateContentBounds;
import com.kakao.kandinsky.filter.contract.FilterIntent.UpdatePhoto;
import com.kakao.kandinsky.filter.contract.FilterIntent;
import com.kakao.kandinsky.filter.contract.FilterTracker;
import com.kakao.kandinsky.filter.contract.FilterUiState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.G0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\'\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0002\u0010\rJ \u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018H\u0002J\u0018\u0010\u0019\u001A\u00020\u00022\u0006\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u001A\u001A\u00020\u0003H\u0014R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001A\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000FX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001B"}, d2 = {"Lcom/kakao/kandinsky/filter/FilterViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/filter/contract/FilterUiState;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "getFilterListUseCase", "Lcom/kakao/kandinsky/core/filter/usecase/GetFilterListUseCase;", "getBitmapUseCase", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;", "getFilteredBitmapUseCase", "Lcom/kakao/kandinsky/core/filter/usecase/GetFilteredBitmapUseCase;", "deleteFilterEngineUseCase", "Lcom/kakao/kandinsky/core/filter/usecase/DeleteBitmapFilterEngineUseCase;", "(Lcom/kakao/kandinsky/core/filter/usecase/GetFilterListUseCase;Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;Lcom/kakao/kandinsky/core/filter/usecase/GetFilteredBitmapUseCase;Lcom/kakao/kandinsky/core/filter/usecase/DeleteBitmapFilterEngineUseCase;)V", "thumbnailList", "", "", "Landroid/graphics/Bitmap;", "changeEffectValue", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "current", "changeEffect", "Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "value", "", "handleIntent", "intent", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FilterViewModel extends KDMviViewModel {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[EffectMenu.values().length];
            try {
                arr_v[EffectMenu.Brightness.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Contrast.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Saturation.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Temperature.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Vignette.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 8;
    private final DeleteBitmapFilterEngineUseCase deleteFilterEngineUseCase;
    private final GetBitmapUseCase getBitmapUseCase;
    private final GetFilterListUseCase getFilterListUseCase;
    private final GetFilteredBitmapUseCase getFilteredBitmapUseCase;
    private final Map thumbnailList;

    public FilterViewModel(GetFilterListUseCase getFilterListUseCase0, GetBitmapUseCase getBitmapUseCase0, GetFilteredBitmapUseCase getFilteredBitmapUseCase0, DeleteBitmapFilterEngineUseCase deleteBitmapFilterEngineUseCase0) {
        A.checkNotNullParameter(getFilterListUseCase0, "getFilterListUseCase");
        A.checkNotNullParameter(getBitmapUseCase0, "getBitmapUseCase");
        A.checkNotNullParameter(getFilteredBitmapUseCase0, "getFilteredBitmapUseCase");
        A.checkNotNullParameter(deleteBitmapFilterEngineUseCase0, "deleteFilterEngineUseCase");
        super(new FilterUiState(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFF, null));
        this.getFilterListUseCase = getFilterListUseCase0;
        this.getBitmapUseCase = getBitmapUseCase0;
        this.getFilteredBitmapUseCase = getFilteredBitmapUseCase0;
        this.deleteFilterEngineUseCase = deleteBitmapFilterEngineUseCase0;
        this.thumbnailList = new LinkedHashMap();
    }

    private final Effect changeEffectValue(Effect effect0, EffectMenu effectMenu0, float f) {
        switch(WhenMappings.$EnumSwitchMapping$0[effectMenu0.ordinal()]) {
            case 1: {
                return Effect.copy$default(effect0, f, 0.0f, 0.0f, 0.0f, 0.0f, 30, null);
            }
            case 2: {
                return Effect.copy$default(effect0, 0.0f, f, 0.0f, 0.0f, 0.0f, 29, null);
            }
            case 3: {
                return Effect.copy$default(effect0, 0.0f, 0.0f, f, 0.0f, 0.0f, 27, null);
            }
            case 4: {
                return Effect.copy$default(effect0, 0.0f, 0.0f, 0.0f, f, 0.0f, 23, null);
            }
            case 5: {
                return Effect.copy$default(effect0, 0.0f, 0.0f, 0.0f, 0.0f, f, 15, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public FilterUiState handleIntent(FilterUiState filterUiState0, FilterIntent filterIntent0) {
        Map map1;
        float f = 1.0f;
        A.checkNotNullParameter(filterUiState0, "current");
        A.checkNotNullParameter(filterIntent0, "intent");
        if(filterIntent0 instanceof Init) {
            return FilterUiState.copy$default(filterUiState0, null, null, null, ((Init)filterIntent0).isSingleImage(), this.getFilterListUseCase.invoke(), null, null, null, new r(null) {
                int I$0;
                Object L$0;
                Object L$1;
                int label;

                {
                    FilterViewModel.this = filterViewModel0;
                    super(4, d0);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    return this.invoke(((String)object0), ((Filter)object1), ((Number)object2).intValue(), ((d)object3));
                }

                public final Object invoke(String s, Filter filter0, int v, d d0) {
                    com.kakao.kandinsky.filter.FilterViewModel.handleIntent.1 filterViewModel$handleIntent$10 = new com.kakao.kandinsky.filter.FilterViewModel.handleIntent.1(FilterViewModel.this, d0);
                    filterViewModel$handleIntent$10.L$0 = s;
                    filterViewModel$handleIntent$10.L$1 = filter0;
                    filterViewModel$handleIntent$10.I$0 = v;
                    return filterViewModel$handleIntent$10.invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Filter filter3;
                    FilterViewModel filterViewModel2;
                    FilterViewModel filterViewModel1;
                    Filter filter1;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            String s = (String)this.L$0;
                            Filter filter0 = (Filter)this.L$1;
                            int v = this.I$0;
                            Object object2 = (Bitmap)FilterViewModel.this.thumbnailList.get(filter0.getFilterId());
                            if(object2 == null) {
                                FilterViewModel filterViewModel0 = FilterViewModel.this;
                                Size size0 = new Size(v, v);
                                this.L$0 = filter0;
                                this.L$1 = filterViewModel0;
                                this.label = 1;
                                object0 = filterViewModel0.getBitmapUseCase.invoke(s, size0, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                filter1 = filter0;
                                filterViewModel1 = filterViewModel0;
                                goto label_25;
                            }
                            return object2;
                        }
                        case 1: {
                            filterViewModel1 = (FilterViewModel)this.L$1;
                            Filter filter2 = (Filter)this.L$0;
                            kotlin.r.throwOnFailure(object0);
                            filter1 = filter2;
                        label_25:
                            if(((Bitmap)object0) != null) {
                                this.L$0 = filter1;
                                this.L$1 = filterViewModel1;
                                this.label = 2;
                                object0 = GetFilteredBitmapUseCase.invoke$default(filterViewModel1.getFilteredBitmapUseCase, ((Bitmap)object0), filter1, 0.0f, null, null, null, this, 60, null);
                                if(object0 == object1) {
                                    return object1;
                                }
                                filterViewModel2 = filterViewModel1;
                                filter3 = filter1;
                                break;
                            }
                            return null;
                        }
                        case 2: {
                            filterViewModel2 = (FilterViewModel)this.L$1;
                            filter3 = (Filter)this.L$0;
                            kotlin.r.throwOnFailure(object0);
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    filterViewModel2.thumbnailList.put(filter3.getFilterId(), ((Bitmap)object0));
                    return (Bitmap)object0;
                }
            }, new l() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((O.l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(O.l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds filterIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    FilterViewModel.this.sendIntent(filterIntent$UpdateContentBounds0);
                }
            }, new l() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((FeatureMenu)object0));
                    return L.INSTANCE;
                }

                public final void invoke(FeatureMenu featureMenu0) {
                    A.checkNotNullParameter(featureMenu0, "it");
                    ChangeCurrentFeatureMenu filterIntent$ChangeCurrentFeatureMenu0 = new ChangeCurrentFeatureMenu(featureMenu0);
                    FilterViewModel.this.sendIntent(filterIntent$ChangeCurrentFeatureMenu0);
                }
            }, new l() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Filter)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Filter filter0) {
                    A.checkNotNullParameter(filter0, "it");
                    ChangeFilter filterIntent$ChangeFilter0 = new ChangeFilter(filter0);
                    FilterViewModel.this.sendIntent(filterIntent$ChangeFilter0);
                }
            }, new l() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    ChangeFilterIntensity filterIntent$ChangeFilterIntensity0 = new ChangeFilterIntensity(f);
                    FilterViewModel.this.sendIntent(filterIntent$ChangeFilterIntensity0);
                }
            }, new l() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((EffectMenu)object0));
                    return L.INSTANCE;
                }

                public final void invoke(EffectMenu effectMenu0) {
                    A.checkNotNullParameter(effectMenu0, "it");
                    ClickEffectMenu filterIntent$ClickEffectMenu0 = new ClickEffectMenu(effectMenu0);
                    FilterViewModel.this.sendIntent(filterIntent$ClickEffectMenu0);
                }
            }, new U7.a() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    FilterViewModel.this.sendIntent(Reset.INSTANCE);
                }
            }, new l() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    ChangeEffectValue filterIntent$ChangeEffectValue0 = new ChangeEffectValue(f);
                    FilterViewModel.this.sendIntent(filterIntent$ChangeEffectValue0);
                }
            }, new U7.a() {
                {
                    FilterViewModel.this = filterViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    FilterViewModel.this.sendIntent(Cancel.INSTANCE);
                }
            }, 0xE7, null);
        }
        if(filterIntent0 instanceof UpdatePhoto) {
            KDPhoto kDPhoto0 = ((UpdatePhoto)filterIntent0).getPhoto();
            boolean z = A.areEqual(filterUiState0.getPhoto().getOriginalUri(), kDPhoto0.getOriginalUri());
            if(!z) {
                this.thumbnailList.clear();
            }
            return z ? FilterUiState.copy$default(filterUiState0, kDPhoto0, kDPhoto0, null, false, null, filterUiState0.getFilterIntensityMap(), null, null, null, null, null, null, null, null, null, null, null, 0x1FFDC, null) : FilterUiState.copy$default(filterUiState0, kDPhoto0, kDPhoto0, null, false, null, G0.emptyMap(), null, null, null, null, null, null, null, null, null, null, null, 0x1FFDC, null);
        }
        if(filterIntent0 instanceof UpdateContentBounds) {
            return FilterUiState.copy$default(filterUiState0, null, null, ((UpdateContentBounds)filterIntent0).getRect(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFB, null);
        }
        if(filterIntent0 instanceof ChangeCurrentFeatureMenu) {
            FeatureMenu featureMenu0 = ((ChangeCurrentFeatureMenu)filterIntent0).getFeatureMenu();
            FilterTracker.INSTANCE.featureMenuClickEvent(featureMenu0);
            return FilterUiState.copy$default(filterUiState0, null, null, null, false, null, null, ((ChangeCurrentFeatureMenu)filterIntent0).getFeatureMenu(), null, null, null, null, null, null, null, null, null, null, 0x1FFBF, null);
        }
        if(filterIntent0 instanceof ChangeFilter) {
            Filter filter0 = ((ChangeFilter)filterIntent0).getFilter();
            FilterTracker.filterTrackerClickEvent$default(FilterTracker.INSTANCE, filter0.getFilterId(), false, 2, null);
            KDPhoto kDPhoto1 = filterUiState0.getPhoto();
            Float float0 = (Float)filterUiState0.getFilterIntensityMap().get(filter0.getFilterId());
            if(float0 != null) {
                f = (float)float0;
            }
            return FilterUiState.copy$default(filterUiState0, KDPhoto.copy-2Ycw6ww$default(kDPhoto1, null, 0, null, 0L, false, 0, null, 0L, filter0, f, null, null, null, null, 0x3CFF, null), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFE, null);
        }
        if(filterIntent0 instanceof ChangeFilterIntensity) {
            Filter filter1 = filterUiState0.getFilter();
            float f1 = ((ChangeFilterIntensity)filterIntent0).getValue();
            Map map0 = filterUiState0.getFilterIntensityMap();
            if(f1 == 1.0f) {
                map1 = G0.minus(map0, filter1.getFilterId());
                return FilterUiState.copy$default(filterUiState0, KDPhoto.copy-2Ycw6ww$default(filterUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 1.0f, null, null, null, null, 0x3DFF, null), null, null, false, null, map1, null, null, null, null, null, null, null, null, null, null, null, 0x1FFDE, null);
            }
            map1 = G0.plus(map0, t.to(filter1.getFilterId(), f1));
            return FilterUiState.copy$default(filterUiState0, KDPhoto.copy-2Ycw6ww$default(filterUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, f1, null, null, null, null, 0x3DFF, null), null, null, false, null, map1, null, null, null, null, null, null, null, null, null, null, null, 0x1FFDE, null);
        }
        if(filterIntent0 instanceof ClickEffectMenu) {
            EffectMenu effectMenu0 = ((ClickEffectMenu)filterIntent0).getMenu();
            FilterTracker.effectTrackerClickEvent$default(FilterTracker.INSTANCE, effectMenu0, false, 2, null);
            return effectMenu0 == filterUiState0.getEffectMenu() ? FilterUiState.copy$default(filterUiState0, KDPhoto.copy-2Ycw6ww$default(filterUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, this.changeEffectValue(filterUiState0.getEffect(), effectMenu0, 0.0f), null, null, null, 0x3BFF, null), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFE, null) : FilterUiState.copy$default(filterUiState0, null, null, null, false, null, null, null, effectMenu0, null, null, null, null, null, null, null, null, null, 0x1FF7F, null);
        }
        if(filterIntent0 instanceof ChangeEffectValue) {
            return FilterUiState.copy$default(filterUiState0, KDPhoto.copy-2Ycw6ww$default(filterUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, this.changeEffectValue(filterUiState0.getEffect(), filterUiState0.getEffectMenu(), ((ChangeEffectValue)filterIntent0).getValue() / ((Number)filterUiState0.getEffectMenu().getRange().getEndInclusive()).floatValue()), null, null, null, 0x3BFF, null), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFE, null);
        }
        if(A.areEqual(filterIntent0, Reset.INSTANCE)) {
            FilterTracker.INSTANCE.resetClickEvent();
            return FilterUiState.copy$default(filterUiState0, KDPhoto.copy-2Ycw6ww$default(filterUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, new Effect(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null), null, null, null, 0x3BFF, null), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFE, null);
        }
        if(A.areEqual(filterIntent0, Cancel.INSTANCE)) {
            this.cancel(this, filterUiState0.getChanged());
            return filterUiState0;
        }
        if(!A.areEqual(filterIntent0, OnActivityDestroy.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        kotlinx.coroutines.l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                FilterViewModel.this = filterViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.filter.FilterViewModel.handleIntent.10(FilterViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.filter.FilterViewModel.handleIntent.10)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return FilterViewModel.this.deleteFilterEngineUseCase.invoke(this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
        return filterUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((FilterUiState)object0), ((FilterIntent)object1));
    }
}

