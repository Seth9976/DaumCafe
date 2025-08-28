package v9;

import Ea.d;
import Ib.h3;
import Qb.z;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.J;
import androidx.fragment.app.n1;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.Y0;
import java.net.UnknownHostException;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.api.CheerupRequestResult;
import net.daum.android.cafe.activity.search.suggest.j;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.converter.ChargeRequestResult;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.h;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.AppEntrance;
import net.daum.android.cafe.model.CafeCalendar;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.FanCafe;
import net.daum.android.cafe.model.fancafe.Pocket;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import v7.N;

public final class r extends a {
    public static final int $stable = 8;
    public String b;
    public String c;
    public int d;
    public final Handler e;
    public final RetrofitManager f;
    public final net.daum.android.cafe.activity.cafe.home.view.fancafe.api.a g;
    public boolean h;
    public final h3 i;
    public AppEntrance j;

    public r(Context context0, s s0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "fanHeaderViewListener");
        super(context0, null, 0, 6, null);
        this.e = new Handler(Looper.getMainLooper());
        this.f = new RetrofitManager();
        this.g = v.INSTANCE.getFanCafeApi();
        h3 h30 = h3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(h30, "inflate(...)");
        this.i = h30;
        p p0 = new p(this, s0);
        h30.cheerupWidgetView.setListener(p0);
        this.setCheerable(true);
        A.checkNotNullExpressionValue(h30.bannerPager, "bannerPager");
        Y0 y00 = d0.getRecyclerView(h30.bannerPager).getItemAnimator();
        C1 c10 = y00 instanceof C1 ? ((C1)y00) : null;
        if(c10 != null) {
            c10.setSupportsChangeAnimations(false);
        }
        o o0 = new o(s0, 0);
        h30.foldNavigationBar.setOnClickListener(o0);
        o o1 = new o(s0, 1);
        h30.unfoldNavigationBar.setOnClickListener(o1);
        v5.a a0 = new v5.a(this, 3);
        h30.rankingLink.setOnClickListener(a0);
    }

    public static void a(r r0, CheerupRequestResult cheerupRequestResult0) {
        A.checkNotNullParameter(cheerupRequestResult0, "cheerupResult");
        if(cheerupRequestResult0.isResultOk()) {
            r0.getClass();
            r0.i.cheerupWidgetView.onSuccessCheerup(cheerupRequestResult0.getTotalScore(), cheerupRequestResult0.getAddScore());
            return;
        }
        r0.setCheerable(true);
    }

    public static final void access$onRequestLogin(r r0) {
        r0.e();
    }

    public static final void access$requestCharge(r r0) {
        r0.getClass();
        t.click$default(Section.cafe, Page.cafe_home, Layer.cheerup_btn, null, null, null, 56, null);
        N n0 = r0.g.charge(r0.c);
        A.checkNotNullExpressionValue(n0, "charge(...)");
        n n1 = new n(r0, 0);
        n n2 = new n(r0, 1);
        r0.f.subscribe(n0, n1, n2);
    }

    public static final void access$requestCheerup(r r0, int v) {
        N n0 = r0.g.cheerup(r0.c, r0.d, v);
        A.checkNotNullExpressionValue(n0, "cheerup(...)");
        n n1 = new n(r0, 2);
        n n2 = new n(r0, 3);
        r0.f.subscribe(n0, n1, n2);
    }

    public static final void access$startAutoSlide(r r0) {
        r0.f();
    }

    public static final void access$stopAutoSlide(r r0) {
        r0.e.removeCallbacksAndMessages(null);
    }

    public static void b(r r0, ChargeRequestResult chargeRequestResult0) {
        A.checkNotNullParameter(chargeRequestResult0, "chargeRequestResult");
        int v = 0;
        if(chargeRequestResult0.isResultOk()) {
            r0.getClass();
            Pocket pocket0 = chargeRequestResult0.getPocket();
            if(pocket0 != null) {
                v = pocket0.getTotalHeartCount();
            }
            r0.i.cheerupWidgetView.onSuccessCharge(v, chargeRequestResult0.getWidgetScore());
            return;
        }
        r0.setCheerable(false);
    }

    public static void c(r r0, Throwable throwable0) {
        r0.i.cheerupWidgetView.onFailCharge();
        if(throwable0 instanceof NestedCafeException) {
            Integer integer0 = Integer.valueOf(((NestedCafeException)throwable0).getNestException().getResultCode());
            if(integer0 != null && ((int)integer0) == 402) {
                r0.setCheerable(true);
                r0.e();
                return;
            }
            x0.showToast(r0.getContext(), Z0.ErrorLayout_description_common_exception_dao);
            r0.setCheerable(true);
            return;
        }
        if(throwable0 instanceof UnknownHostException) {
            x0.showToast(r0.getContext(), Z0.ErrorLayout_description_bad_network);
            r0.setCheerable(true);
            return;
        }
        x0.showToast(r0.getContext(), Z0.ErrorLayout_description_common_exception_dao);
        r0.setCheerable(true);
    }

    public static void d(r r0, Throwable throwable0) {
        r0.i.cheerupWidgetView.onFailCharge();
        if(throwable0 instanceof NestedCafeException) {
            Integer integer0 = Integer.valueOf(((NestedCafeException)throwable0).getNestException().getResultCode());
            if(integer0 != null && ((int)integer0) == 402) {
                r0.setCheerable(true);
                r0.e();
                return;
            }
            x0.showToast(r0.getContext(), Z0.ErrorLayout_description_common_exception_dao);
            r0.setCheerable(true);
            return;
        }
        if(throwable0 instanceof UnknownHostException) {
            x0.showToast(r0.getContext(), Z0.ErrorLayout_description_bad_network);
            r0.setCheerable(true);
            return;
        }
        x0.showToast(r0.getContext(), Z0.ErrorLayout_description_common_exception_dao);
        r0.setCheerable(true);
    }

    public final void e() {
        this.i.cheerupWidgetView.onFailCharge();
        Context context0 = this.getContext();
        ComponentActivity componentActivity0 = context0 instanceof ComponentActivity ? ((ComponentActivity)context0) : null;
        if(componentActivity0 != null) {
            LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, componentActivity0, null, null, 6, null);
        }
    }

    public final void f() {
        Handler handler0 = this.e;
        handler0.removeCallbacksAndMessages(null);
        h3 h30 = this.i;
        Q0 q00 = h30.bannerPager.getAdapter();
        if(q00 != null) {
            int v = q00.getItemCount();
            int v1 = h30.bannerPager.getCurrentItem();
            if(v1 >= 0 && v1 < v) {
                handler0.postDelayed(new com.kakao.keditor.widget.extention.a(24, this, q00), 5000L);
            }
        }
    }

    @Override  // v9.a
    public int getUnfoldHeight() {
        return this.getMeasuredHeight();
    }

    @Override  // v9.a
    public void onChangedOffset(float f) {
        this.i.cafeInfoLayer.setAlpha(f);
        this.i.cheerupWidgetView.setAlpha(f);
        this.i.unfoldCafeName.setAlpha(f);
        this.i.links.setAlpha(f);
    }

    @Override  // v9.a
    public void onPause() {
        this.i.cheerupWidgetView.onPause();
        this.e.removeCallbacksAndMessages(null);
    }

    @Override  // v9.a
    public void onResume() {
        this.refreshBannerAd();
        this.i.cheerupWidgetView.onResume();
    }

    @Override  // v9.a
    public void onUpdateData(CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(cafeDataModel0, "data");
        FanCafe fanCafe0 = cafeDataModel0.getCafeInfo().getFanCafeInfo();
        this.setUnfoldTitle(cafeDataModel0);
        this.setFanCafeInfo(cafeDataModel0);
        A.checkNotNull(fanCafe0);
        this.setImage(fanCafe0);
        int v = 8;
        this.i.badgeOfficialManaged.setVisibility((fanCafe0.isManage() ? 0 : 8));
        this.i.badgeStarJoin.setVisibility((fanCafe0.isStarJoin() ? 0 : 8));
        LinearLayoutCompat linearLayoutCompat0 = this.i.badgeOfficialFanCafe;
        if(cafeDataModel0.getCafeInfo().isFanEmblem()) {
            v = 0;
        }
        linearLayoutCompat0.setVisibility(v);
        if(fanCafe0.getFandomRanking() == null) {
            this.setFandomRank(0);
        }
        else {
            this.setFandomRank(fanCafe0.getFandomRanking().getRank());
        }
        this.setMemberCount(cafeDataModel0.getTotalMember());
        this.setCalendar(cafeDataModel0.getCafeCalendar());
        this.setBanner(cafeDataModel0.getAppEntrance());
    }

    @Override  // v9.a
    public void refreshBannerAd() {
        if(this.j != null && this.j.hasLegacyAd()) {
            this.i.bannerPager.setCurrentItem(0, false);
            Q0 q00 = this.i.bannerPager.getAdapter();
            if(q00 != null) {
                q00.notifyItemChanged(0);
            }
        }
        this.f();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void setBanner(AppEntrance appEntrance0) {
        this.j = appEntrance0;
        h3 h30 = this.i;
        if(appEntrance0 != null && appEntrance0.hasBanner()) {
            ViewKt.setVisible(h30.banner);
            h30.banner.setClipToOutline(true);
            List list0 = appEntrance0.toTypeList();
            int v = z0.dp2px(300);
            h30.guideLineBg.setGuidelineBegin(v);
            int v1 = z0.dp2px(0x108);
            h30.guideLineContentBottom.setGuidelineBegin(v1);
            J j0 = n1.findFragment(this);
            m m0 = new m(qc.a.INSTANCE.get(j0, CafeAdManager.Type.CAFE_HOME_ENTRANCE), list0, new F9.r(this, 6));
            h30.bannerPager.setAdapter(m0);
            q q0 = new q(this);
            h30.bannerPager.registerOnPageChangeCallback(q0);
            if(list0.size() == 1) {
                ViewKt.setGone(h30.indicator);
                ViewKt.setVisible(h30.singleItemIndicatorMargin);
            }
            else {
                ViewKt.setVisible(h30.indicator);
                ViewKt.setGone(h30.singleItemIndicatorMargin);
                A.checkNotNullExpressionValue(h30.bannerPager, "bannerPager");
                h30.indicator.attachToPager(h30.bannerPager);
            }
            if(appEntrance0.hasNotAd()) {
                int v2 = new Random().nextInt(list0.size());
                h30.bannerPager.setCurrentItem(v2, false);
            }
            this.f();
            return;
        }
        int v3 = z0.dp2px(340);
        h30.guideLineBg.setGuidelineBegin(v3);
        int v4 = z0.dp2px(334);
        h30.guideLineContentBottom.setGuidelineBegin(v4);
        ViewKt.setGone(h30.banner);
        ViewKt.setGone(h30.indicator);
        ViewKt.setGone(h30.singleItemIndicatorMargin);
    }

    private final void setCalendar(CafeCalendar cafeCalendar0) {
        h3 h30 = this.i;
        if(cafeCalendar0 == null) {
            h30.scheduleLink.setVisibility(8);
            return;
        }
        h30.scheduleLink.setVisibility(0);
        String s = this.getContext().getResources().getString(Z0.CafeHomeView_fancafe_schedule_content_description);
        h30.scheduleLink.setContentDescription(s);
        j j0 = new j(8, this, cafeCalendar0);
        h30.scheduleLink.setOnClickListener(j0);
        String s1 = ZonedDateTime.now().getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
        A.checkNotNullExpressionValue(s1, "getDisplayName(...)");
        Locale locale0 = Locale.getDefault();
        A.checkNotNullExpressionValue(locale0, "getDefault(...)");
        String s2 = s1.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s2, "toUpperCase(...)");
        h30.monthText.setText(s2);
        String s3 = String.valueOf(ZonedDateTime.now().getDayOfMonth());
        h30.dateText.setText(s3);
    }

    private final void setCheerable(boolean z) {
        this.h = !z;
    }

    private final void setFanCafeInfo(CafeDataModel cafeDataModel0) {
        cafeDataModel0.getCafeInfo().getName();
        this.c = cafeDataModel0.getCafeInfo().getGrpid();
        this.b = cafeDataModel0.getCafeInfo().getGrpcode();
        this.d = cafeDataModel0.getCafeInfo().getFanCafeInfo().getCheerWidget().getWidgetId();
    }

    private final void setFandomRank(int v) {
        ViewKt.setVisibleOrGone(this.i.rankingLink, v > 0);
        this.i.rankingText.setText(String.valueOf(v));
    }

    private final void setImage(FanCafe fanCafe0) {
        String s = c.convertImageSize(fanCafe0.getCheerWidget().getBgImage(), h.INSTANCE);
        A.checkNotNullExpressionValue(this.i.unfoldWidgetBackground, "unfoldWidgetBackground");
        Qb.m.loadImage$default(this.i.unfoldWidgetBackground, s, null, null, null, null, 30, null);
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Qb.m.loadBitmap$default(context0, s, z.blur$default(new z(), 0.0f, 1, null), new d(this, 14), null, 8, null);
    }

    private final void setMemberCount(int v) {
        String s = this.getContext().getString(Z0.CafeHomeSubView_label_total_member, new Object[]{x.getFormattedCount(v)});
        this.i.memberCount.setText(s);
    }

    private final void setUnfoldTitle(CafeDataModel cafeDataModel0) {
        this.i.unfoldCafeName.setText(cafeDataModel0.getCafeInfo().getName());
    }

    @Override  // v9.a
    public void showFoldContent() {
        this.i.unfoldWrapper.setVisibility(8);
        this.i.foldNavigationBar.setVisibility(0);
        this.i.foldNavigationbarBackgroudBlurImage.setVisibility(0);
    }

    @Override  // v9.a
    public void showUnfoldContent() {
        this.i.unfoldWrapper.setVisibility(0);
        this.i.foldNavigationBar.setVisibility(8);
        this.i.foldNavigationbarBackgroudBlurImage.setVisibility(8);
    }
}

