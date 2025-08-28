package com.kakao.kandinsky.resize;

import D8.a;
import D8.l;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.resize.contract.ResizeEvent.BounceAnimation;
import com.kakao.kandinsky.resize.contract.ResizeEvent.Go;
import com.kakao.kandinsky.resize.contract.ResizeEvent.ShowDialog;
import com.kakao.kandinsky.resize.contract.ResizeEvent.ShowToast;
import com.kakao.kandinsky.resize.contract.ResizeIntent.BackPressed;
import com.kakao.kandinsky.resize.contract.ResizeIntent.ChangeScreenType;
import com.kakao.kandinsky.resize.contract.ResizeIntent.ChangeWidth;
import com.kakao.kandinsky.resize.contract.ResizeIntent.Init;
import com.kakao.kandinsky.resize.contract.ResizeIntent.ResetWidth;
import com.kakao.kandinsky.resize.contract.ResizeIntent.UpdateContentBounds;
import com.kakao.kandinsky.resize.contract.ResizeIntent.UpdatePhoto;
import com.kakao.kandinsky.resize.contract.ResizeIntent;
import com.kakao.kandinsky.resize.contract.ResizeUiState;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0015B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000BJ\u001F\u0010\u000F\u001A\u00020\u00072\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\fH\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\u001F\u0010\u0013\u001A\u00020\u00022\u0006\u0010\u0011\u001A\u00020\u00022\u0006\u0010\u0012\u001A\u00020\u0003H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/resize/ResizeViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/resize/contract/ResizeUiState;", "Lcom/kakao/kandinsky/resize/contract/ResizeIntent;", "Lcom/kakao/kandinsky/resize/contract/ResizeEvent;", "<init>", "()V", "", "isChanged", "Lkotlin/L;", "onBackPressed", "(Z)V", "", "original", "require", "isValidWidth", "(II)Z", "current", "intent", "handleIntent", "(Lcom/kakao/kandinsky/resize/contract/ResizeUiState;Lcom/kakao/kandinsky/resize/contract/ResizeIntent;)Lcom/kakao/kandinsky/resize/contract/ResizeUiState;", "Companion", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ResizeViewModel extends KDMviViewModel {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001A\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/kakao/kandinsky/resize/ResizeViewModel$Companion;", "", "<init>", "()V", "LD8/l;", "", "FIXED_WIDTH_LIST", "LD8/l;", "PHOTO_MIN_WIDTH", "I", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[ResizeScreenType.values().length];
            try {
                arr_v[ResizeScreenType.Custom.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[ResizeScreenType.Default.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final l FIXED_WIDTH_LIST = null;
    private static final int PHOTO_MIN_WIDTH = 10;

    static {
        ResizeViewModel.Companion = new Companion(null);
        ResizeViewModel.FIXED_WIDTH_LIST = a.persistentListOf(new Integer[]{300, 400, 500, 600, 700, 800, 900, 1000});
    }

    public ResizeViewModel() {
        super(new ResizeUiState(null, null, null, null, null, false, 0, null, null, null, null, null, 0xFFF, null));
    }

    public ResizeUiState handleIntent(ResizeUiState resizeUiState0, ResizeIntent resizeIntent0) {
        A.checkNotNullParameter(resizeUiState0, "current");
        A.checkNotNullParameter(resizeIntent0, "intent");
        if(resizeIntent0 instanceof Init) {
            boolean z = ((Init)resizeIntent0).isSingleImage();
            com.kakao.kandinsky.resize.ResizeViewModel.handleIntent.1 resizeViewModel$handleIntent$10 = new U7.l() {
                {
                    ResizeViewModel.this = resizeViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((O.l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(O.l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds resizeIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    ResizeViewModel.this.sendIntent(resizeIntent$UpdateContentBounds0);
                }
            };
            com.kakao.kandinsky.resize.ResizeViewModel.handleIntent.2 resizeViewModel$handleIntent$20 = new U7.l() {
                {
                    ResizeViewModel.this = resizeViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(int v) {
                    ChangeWidth resizeIntent$ChangeWidth0 = new ChangeWidth(v);
                    ResizeViewModel.this.sendIntent(resizeIntent$ChangeWidth0);
                }
            };
            com.kakao.kandinsky.resize.ResizeViewModel.handleIntent.3 resizeViewModel$handleIntent$30 = new U7.a() {
                {
                    ResizeViewModel.this = resizeViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "size-tab", "original", null, "original", 4, null);
                    ResizeViewModel.this.sendIntent(ResetWidth.INSTANCE);
                }
            };
            com.kakao.kandinsky.resize.ResizeViewModel.handleIntent.4 resizeViewModel$handleIntent$40 = new U7.a() {
                {
                    ResizeViewModel.this = resizeViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "size-tab", "size-tab", null, null, 12, null);
                    ChangeScreenType resizeIntent$ChangeScreenType0 = new ChangeScreenType(ResizeScreenType.Custom);
                    ResizeViewModel.this.sendIntent(resizeIntent$ChangeScreenType0);
                }
            };
            com.kakao.kandinsky.resize.ResizeViewModel.handleIntent.5 resizeViewModel$handleIntent$50 = new U7.a() {
                {
                    ResizeViewModel.this = resizeViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    ResizeViewModel.this.sendIntent(BackPressed.INSTANCE);
                }
            };
            return ResizeUiState.copy$default(resizeUiState0, null, null, null, null, resizeViewModel$handleIntent$10, z, 10, ResizeViewModel.FIXED_WIDTH_LIST, resizeViewModel$handleIntent$20, resizeViewModel$handleIntent$30, resizeViewModel$handleIntent$40, resizeViewModel$handleIntent$50, 15, null);
        }
        if(resizeIntent0 instanceof UpdatePhoto) {
            return ResizeUiState.copy$default(resizeUiState0, null, ((UpdatePhoto)resizeIntent0).getPhoto(), ((UpdatePhoto)resizeIntent0).getPhoto(), null, null, false, 0, null, null, null, null, null, 0xFF9, null);
        }
        if(resizeIntent0 instanceof UpdateContentBounds) {
            return ResizeUiState.copy$default(resizeUiState0, null, null, null, ((UpdateContentBounds)resizeIntent0).getBounds(), null, false, 0, null, null, null, null, null, 0xFF7, null);
        }
        if(resizeIntent0 instanceof ChangeScreenType) {
            return ResizeUiState.copy$default(resizeUiState0, ((ChangeScreenType)resizeIntent0).getScreenType(), null, null, null, null, false, 0, null, null, null, null, null, 0xFFE, null);
        }
        if(resizeIntent0 instanceof ChangeWidth) {
            int v = g0.A.getWidth-impl(resizeUiState0.getOriginalSize-YbymL2g());
            int v1 = ((ChangeWidth)resizeIntent0).getWidth();
            if(!this.isValidWidth(v, v1)) {
                return resizeUiState0;
            }
            Integer integer0 = resizeUiState0.getModifiedWidth() > 0 ? resizeUiState0.getModifiedWidth() : null;
            this.sendEvent(new BounceAnimation((integer0 == null ? v : ((int)integer0)), v1));
            ResizeScreenType resizeScreenType0 = ResizeScreenType.Default;
            KDPhoto kDPhoto0 = resizeUiState0.getPhoto();
            if(v1 == v) {
                v1 = 0;
            }
            return ResizeUiState.copy$default(resizeUiState0, resizeScreenType0, KDPhoto.copy-2Ycw6ww$default(kDPhoto0, null, 0, null, 0L, false, v1, null, 0L, null, 0.0f, null, null, null, null, 0x3FDF, null), null, null, null, false, 0, null, null, null, null, null, 0xFFC, null);
        }
        if(A.areEqual(resizeIntent0, ResetWidth.INSTANCE)) {
            return ResizeUiState.copy$default(resizeUiState0, null, KDPhoto.copy-2Ycw6ww$default(resizeUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x3FDF, null), null, null, null, false, 0, null, null, null, null, null, 0xFFD, null);
        }
        if(!(resizeIntent0 instanceof BackPressed)) {
            throw new NoWhenBranchMatchedException();
        }
        switch(WhenMappings.$EnumSwitchMapping$0[resizeUiState0.getScreenType().ordinal()]) {
            case 1: {
                return ResizeUiState.copy$default(resizeUiState0, ResizeScreenType.Default, null, null, null, null, false, 0, null, null, null, null, null, 0xFFE, null);
            }
            case 2: {
                this.onBackPressed(resizeUiState0.getChanged());
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return resizeUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((ResizeUiState)object0), ((ResizeIntent)object1));
    }

    private final boolean isValidWidth(int v, int v1) {
        if(v < v1) {
            this.sendEvent(new ShowToast(string.resize_change_impossible_bigger_than_origin));
            return false;
        }
        if(v1 < 10) {
            this.sendEvent(new ShowToast(string.resize_change_impossible_small_than_origin));
            return false;
        }
        return true;
    }

    private final void onBackPressed(boolean z) {
        com.kakao.kandinsky.resize.ResizeViewModel.onBackPressed.sendGoHomeEvent.1 resizeViewModel$onBackPressed$sendGoHomeEvent$10 = new U7.a() {
            {
                ResizeViewModel.this = resizeViewModel0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                Go resizeEvent$Go0 = new Go(Destination.HOME);
                ResizeViewModel.this.sendEvent(resizeEvent$Go0);
            }
        };
        if(z) {
            this.sendEvent(new ShowDialog(new DialogUiState(0, 0, resizeViewModel$onBackPressed$sendGoHomeEvent$10, 3, null)));
            return;
        }
        resizeViewModel$onBackPressed$sendGoHomeEvent$10.invoke();
    }
}

