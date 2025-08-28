package v9;

import Ad.e;
import F9.r;
import Ib.k3;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.widget.Button;
import androidx.fragment.app.J;
import androidx.fragment.app.n1;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.Y0;
import java.util.List;
import java.util.Random;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import kotlin.text.T;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.AppEntrance;
import net.daum.android.cafe.model.AppEntranceType;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;

public final class v extends a {
    public static final int $stable = 8;
    public final Handler b;
    public final k3 c;
    public AppEntrance d;

    public v(Context context0, t t0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(t0, "headerViewListener");
        super(context0, null, 0, 6, null);
        this.b = new Handler(Looper.getMainLooper());
        k3 k30 = k3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(k30, "inflate(...)");
        this.c = k30;
        A.checkNotNullExpressionValue(k30.bannerPager, "bannerPager");
        Y0 y00 = d0.getRecyclerView(k30.bannerPager).getItemAnimator();
        C1 c10 = y00 instanceof C1 ? ((C1)y00) : null;
        if(c10 != null) {
            c10.setSupportsChangeAnimations(false);
        }
        A.checkNotNullExpressionValue(k30.cafeHomeSubViewProfileBgManageBtn, "cafeHomeSubViewProfileBgManageBtn");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        e e0 = new e(context0, 3);
        j.applyAccessibilityInfo$default(k30.cafeHomeSubViewProfileBgManageBtn, d0, e0, null, null, null, null, 60, null);
        v5.a a0 = new v5.a(t0, 4);
        k30.cafeHomeSubViewProfileBgManageBtn.setOnClickListener(a0);
    }

    public final void a() {
        Handler handler0 = this.b;
        handler0.removeCallbacksAndMessages(null);
        k3 k30 = this.c;
        Q0 q00 = k30.bannerPager.getAdapter();
        if(q00 != null) {
            int v = q00.getItemCount();
            int v1 = k30.bannerPager.getCurrentItem();
            if(v1 >= 0 && v1 < v) {
                handler0.postDelayed(new com.kakao.keditor.widget.extention.a(25, this, q00), 5000L);
            }
        }
    }

    public static final void access$startAutoSlide(v v0) {
        v0.a();
    }

    public static final void access$stopAutoSlide(v v0) {
        v0.b.removeCallbacksAndMessages(null);
    }

    public final String getCurrentEntranceImage() {
        AppEntranceType appEntranceType0 = (AppEntranceType)s0.getOrNull(this.getEntranceTypeList(), this.c.bannerPager.getCurrentItem());
        return appEntranceType0 == null ? null : appEntranceType0.imageUrl();
    }

    private final List getEntranceTypeList() {
        AppEntrance appEntrance0 = this.d;
        if(appEntrance0 != null) {
            List list0 = appEntrance0.toTypeList();
            return list0 == null ? h0.emptyList() : list0;
        }
        return h0.emptyList();
    }

    @Override  // v9.a
    public int getUnfoldHeight() {
        return this.c.getRoot().getMeasuredHeight();
    }

    @Override  // v9.a
    public void onChangedOffset(float f) {
        this.c.infoLayer.setAlpha(f);
        this.c.banner.setAlpha(f);
        this.c.bgImage.setClearImageAlpha(f);
        this.c.cafeHomeSubViewProfileBgManageBtn.setAlpha(f);
    }

    @Override  // v9.a
    public void onPause() {
        this.b.removeCallbacksAndMessages(null);
    }

    @Override  // v9.a
    public void onResume() {
        this.refreshBannerAd();
    }

    @Override  // v9.a
    public void onUpdateData(CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(cafeDataModel0, "data");
        this.setHomeImage(cafeDataModel0);
        this.setImage(cafeDataModel0);
        this.setEmblem(cafeDataModel0);
        this.setTitle(cafeDataModel0);
        this.setSubTitle(cafeDataModel0);
        this.setEdit(cafeDataModel0);
        this.setBanner(cafeDataModel0.getAppEntrance());
    }

    @Override  // v9.a
    public void refreshBannerAd() {
        if(this.d != null && this.d.hasLegacyAd()) {
            this.c.bannerPager.setCurrentItem(0, false);
            Q0 q00 = this.c.bannerPager.getAdapter();
            if(q00 != null) {
                q00.notifyItemChanged(0);
            }
        }
        this.a();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void setBanner(AppEntrance appEntrance0) {
        this.d = appEntrance0;
        k3 k30 = this.c;
        if(appEntrance0 != null && appEntrance0.hasBanner()) {
            ViewKt.setVisible(k30.banner);
            k30.banner.setClipToOutline(true);
            int v = z0.dp2px(0x90);
            k30.guideInfoLayerBottom.setGuidelineBegin(v);
            List list0 = appEntrance0.toTypeList();
            J j0 = n1.findFragment(this);
            m m0 = new m(qc.a.INSTANCE.get(j0, CafeAdManager.Type.CAFE_HOME_ENTRANCE), list0, new r(this, 7));
            k30.bannerPager.setAdapter(m0);
            u u0 = new u(this);
            k30.bannerPager.registerOnPageChangeCallback(u0);
            if(list0.size() == 1) {
                ViewKt.setGone(k30.indicator);
                ViewKt.setVisible(k30.singleItemIndicatorMargin);
            }
            else {
                ViewKt.setVisible(k30.indicator);
                ViewKt.setGone(k30.singleItemIndicatorMargin);
                A.checkNotNullExpressionValue(k30.bannerPager, "bannerPager");
                k30.indicator.attachToPager(k30.bannerPager);
            }
            if(appEntrance0.hasNotAd()) {
                int v1 = new Random().nextInt(list0.size());
                k30.bannerPager.setCurrentItem(v1, false);
            }
            this.a();
            return;
        }
        int v2 = z0.dp2px(0xA6);
        k30.guideInfoLayerBottom.setGuidelineBegin(v2);
        ViewKt.setGone(k30.banner);
        ViewKt.setGone(k30.indicator);
        ViewKt.setGone(k30.singleItemIndicatorMargin);
    }

    private final void setEdit(CafeDataModel cafeDataModel0) {
        int v = cafeDataModel0.isAdmin() ? 0 : 8;
        this.c.cafeHomeSubViewProfileBgManageBtn.setVisibility(v);
    }

    private final void setEmblem(CafeDataModel cafeDataModel0) {
        CafeInfo cafeInfo0 = cafeDataModel0.getCafeInfo();
        boolean z = cafeInfo0.isPopularEmblem();
        boolean z1 = cafeInfo0.isGameEmblem();
        k3 k30 = this.c;
        k30.cafeHomeSubViewCafeIconEmblem.setVisibility((z || z1 ? 0 : 8));
        if(z) {
            k30.cafeHomeSubViewCafeIconEmblem.setImageResource(S0.ico_46_popular);
            return;
        }
        if(z1) {
            k30.cafeHomeSubViewCafeIconEmblem.setImageResource(S0.ico_46_game);
        }
    }

    private final void setHomeImage(CafeDataModel cafeDataModel0) {
        String s = cafeDataModel0.getHomeImage();
        boolean z = z.isMatchFind("https?://", s).booleanValue();
        k3 k30 = this.c;
        if(z) {
            k30.bgImage.setImageUrl(s);
            return;
        }
        k30.bgImage.setImageLocalUri(s);
    }

    private final void setImage(CafeDataModel cafeDataModel0) {
        k3 k30 = this.c;
        k30.cafeHomeSubViewCafeIconWrapper.setClipToOutline(true);
        if(!T.isBlank(cafeDataModel0.getIconImage())) {
            A.checkNotNullExpressionValue(k30.cafeHomeSubViewCafeIcon, "cafeHomeSubViewCafeIcon");
            String s = c.convertImageSize(cafeDataModel0.getIconImage(), new g(150, 150));
            Qb.z z0 = new Qb.z().placeholder98();
            Qb.m.loadImage$default(k30.cafeHomeSubViewCafeIcon, s, z0, null, null, null, 28, null);
            return;
        }
        k30.cafeHomeSubViewCafeIcon.setImageResource(S0.img_placeholder_cafe_98_only_white);
    }

    private final void setSubTitle(CafeDataModel cafeDataModel0) {
        String s = x.getFormattedCount(cafeDataModel0.getTotalMember());
        String s1 = x.getFormattedCount(cafeDataModel0.getCafeStat().getHomeVisitCnt());
        String s2 = this.getContext().getString(Z0.CafeHomeSubView_label_total_member, new Object[]{s});
        this.c.cafeHomeSubViewUnfoldSubtitleMember.setText(s2);
        String s3 = this.getContext().getString(Z0.CafeHomeSubView_label_visit_count, new Object[]{s1});
        this.c.cafeHomeSubViewUnfoldSubtitleVisit.setText(s3);
        A.checkNotNullExpressionValue(this.c.cafeHomeSubViewUnfoldSubtitleMember, "cafeHomeSubViewUnfoldSubtitleMember");
        j.setContentDescriptionWith(this.c.cafeHomeSubViewUnfoldSubtitleMember, Z0.acc_member_count_info, new Object[]{s});
        A.checkNotNullExpressionValue(this.c.cafeHomeSubViewUnfoldSubtitleVisit, "cafeHomeSubViewUnfoldSubtitleVisit");
        j.setContentDescriptionWith(this.c.cafeHomeSubViewUnfoldSubtitleVisit, Z0.acc_visit_count_info, new Object[]{s1});
    }

    private final void setTitle(CafeDataModel cafeDataModel0) {
        Spanned spanned0 = cafeDataModel0.getCafeInfo().getEscapedName();
        this.c.cafeHomeSubViewFoldTitle.setText(spanned0);
    }

    @Override  // v9.a
    public void showFoldContent() {
        this.c.infoLayer.setVisibility(8);
    }

    @Override  // v9.a
    public void showUnfoldContent() {
        this.c.infoLayer.setVisibility(0);
    }
}

