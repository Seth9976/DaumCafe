package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import Ib.D;
import Vc.u0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.adfit.ads.media.NativeAdLayout.Builder;
import com.kakao.adfit.ads.media.NativeAdLayout.ImageResIds;
import com.kakao.adfit.ads.media.NativeAdLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.k;

public abstract class a {
    public static final void AdNativeLayout(Ad latestPostItem$AdItem$Ad0, o o0, int v) {
        A.checkNotNullParameter(latestPostItem$AdItem$Ad0, "ad");
        o o1 = ((s)o0).startRestartGroup(0xA59F29C4);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(latestPostItem$AdItem$Ad0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            k.OcafeMainCard-vywBR7E(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), null, false, 3, null), null, null, 0L, 0L, 0.0f, b.rememberComposableLambda(0x653642B0, true, new u0(latestPostItem$AdItem$Ad0, 6), o1, 54), o1, 0x180006, 62);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ld.b(latestPostItem$AdItem$Ad0, v, 1));
        }
    }

    public static final NativeAdLayout createNativeLayout(D d0) {
        A.checkNotNullParameter(d0, "binding");
        ConstraintLayout constraintLayout0 = d0.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        Builder nativeAdLayout$Builder0 = new Builder(constraintLayout0);
        A.checkNotNullExpressionValue(d0.tvTitle, "tvTitle");
        Builder nativeAdLayout$Builder1 = nativeAdLayout$Builder0.setTitleView(d0.tvTitle);
        A.checkNotNullExpressionValue(d0.ivProfile, "ivProfile");
        ImageResIds nativeAdLayout$ImageResIds0 = new ImageResIds(S0.img_default_98_cafe_circle, 0, 2, null);
        Builder nativeAdLayout$Builder2 = nativeAdLayout$Builder1.setProfileIconView(d0.ivProfile, nativeAdLayout$ImageResIds0);
        A.checkNotNullExpressionValue(d0.tvProfileName, "tvProfileName");
        Builder nativeAdLayout$Builder3 = nativeAdLayout$Builder2.setProfileNameView(d0.tvProfileName);
        ImageResIds nativeAdLayout$ImageResIds1 = new ImageResIds(S0.img_placeholder_table_rectangle_375_187, 0, 2, null);
        return nativeAdLayout$Builder3.setMediaAdView(d0.ivImage, nativeAdLayout$ImageResIds1).setContainerViewClickable(true).build();
    }
}

