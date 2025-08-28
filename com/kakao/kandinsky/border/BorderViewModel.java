package com.kakao.kandinsky.border;

import U7.a;
import U7.l;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.border.contract.BorderIntent.Cancel;
import com.kakao.kandinsky.border.contract.BorderIntent.Init;
import com.kakao.kandinsky.border.contract.BorderIntent.SelectBorder;
import com.kakao.kandinsky.border.contract.BorderIntent.UpdateContentBounds;
import com.kakao.kandinsky.border.contract.BorderIntent.UpdatePhoto;
import com.kakao.kandinsky.border.contract.BorderIntent;
import com.kakao.kandinsky.border.contract.BorderUiState;
import com.kakao.kandinsky.core.kdphoto.Border;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\u0003H\u0014¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/border/BorderViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/border/contract/BorderUiState;", "Lcom/kakao/kandinsky/border/contract/BorderIntent;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "()V", "handleIntent", "current", "intent", "border_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BorderViewModel extends KDMviViewModel {
    public static final int $stable;

    public BorderViewModel() {
        super(new BorderUiState(null, null, null, null, false, null, null, null, 0xFF, null));
    }

    public BorderUiState handleIntent(BorderUiState borderUiState0, BorderIntent borderIntent0) {
        A.checkNotNullParameter(borderUiState0, "current");
        A.checkNotNullParameter(borderIntent0, "intent");
        if(borderIntent0 instanceof Init) {
            boolean z = ((Init)borderIntent0).isSingleImage();
            return BorderUiState.copy$default(borderUiState0, null, null, null, new l() {
                {
                    BorderViewModel.this = borderViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((O.l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(O.l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds borderIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    BorderViewModel.this.sendIntent(borderIntent$UpdateContentBounds0);
                }
            }, z, null, new l() {
                {
                    BorderViewModel.this = borderViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Border)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Border border0) {
                    A.checkNotNullParameter(border0, "it");
                    KDTracker.clickEvent$default(KDTracker.INSTANCE, "frame-tab", (border0.getIndex() == 0 ? "original" : "frame" + border0.getIndex()), null, null, 12, null);
                    SelectBorder borderIntent$SelectBorder0 = new SelectBorder(border0);
                    BorderViewModel.this.sendIntent(borderIntent$SelectBorder0);
                }
            }, new a() {
                {
                    BorderViewModel.this = borderViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    BorderViewModel.this.sendIntent(Cancel.INSTANCE);
                }
            }, 39, null);
        }
        if(borderIntent0 instanceof UpdateContentBounds) {
            return BorderUiState.copy$default(borderUiState0, null, null, ((UpdateContentBounds)borderIntent0).getBounds(), null, false, null, null, null, 0xFB, null);
        }
        if(borderIntent0 instanceof UpdatePhoto) {
            return BorderUiState.copy$default(borderUiState0, ((UpdatePhoto)borderIntent0).getPhoto(), ((UpdatePhoto)borderIntent0).getPhoto(), null, null, false, null, null, null, 0xFC, null);
        }
        if(borderIntent0 instanceof SelectBorder) {
            return BorderUiState.copy$default(borderUiState0, KDPhoto.copy-2Ycw6ww$default(borderUiState0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, ((SelectBorder)borderIntent0).getBorder(), null, 0x2FFF, null), null, null, null, false, null, null, null, 0xFE, null);
        }
        if(!A.areEqual(borderIntent0, Cancel.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        this.cancel(this, borderUiState0.getChanged());
        return borderUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((BorderUiState)object0), ((BorderIntent)object1));
    }
}

