package net.daum.android.cafe.activity.cafe.home;

import Ib.Y;
import Q8.b;
import U7.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import g9.e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.text.T;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.CafeBizInfo;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.base.StatusBarType;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.ProgressableView;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;
import xd.m;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0019\u001A\u0004\u0018\u00010\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\u001A\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u001A2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\b\u0010$\u001A\u00020\"H\u0002J\b\u0010%\u001A\u00020\"H\u0002J\b\u0010&\u001A\u00020\"H\u0002J\b\u0010\'\u001A\u00020\"H\u0016J\b\u0010(\u001A\u00020\"H\u0002J\b\u0010)\u001A\u00020\"H\u0016J\b\u0010*\u001A\u00020\"H\u0002J\b\u0010+\u001A\u00020\"H\u0002J\u0010\u0010,\u001A\u00020\"2\u0006\u0010-\u001A\u00020.H\u0016J\u0010\u0010/\u001A\u00020\"2\u0006\u0010-\u001A\u00020.H\u0016J\u0010\u00100\u001A\u00020\"2\u0006\u00101\u001A\u00020.H\u0016J\u0010\u00102\u001A\u00020\"2\u0006\u00103\u001A\u000204H\u0016J\b\u00105\u001A\u000204H\u0016J\u0010\u00106\u001A\u00020\"2\u0006\u00107\u001A\u000204H\u0016J\b\u00108\u001A\u00020\"H\u0016J\b\u00109\u001A\u00020\"H\u0016J \u0010:\u001A\u00020\"2\u0006\u0010;\u001A\u0002042\u0006\u0010<\u001A\u00020=2\u0006\u0010>\u001A\u00020=H\u0016J\u0010\u0010?\u001A\u00020\"2\u0006\u0010@\u001A\u00020=H\u0016J\u0010\u0010A\u001A\u00020\"2\u0006\u0010@\u001A\u00020=H\u0016J\u0010\u0010B\u001A\u00020\"2\u0006\u0010@\u001A\u00020=H\u0016J\u0010\u0010C\u001A\u00020\"2\u0006\u0010D\u001A\u000204H\u0016J\u0010\u0010E\u001A\u00020\"2\u0006\u0010D\u001A\u000204H\u0016J\u0010\u0010F\u001A\u00020\"2\u0006\u0010D\u001A\u000204H\u0002J\u0010\u0010G\u001A\u00020\"2\u0006\u0010H\u001A\u00020.H\u0017J\u0010\u0010I\u001A\u00020\"2\u0006\u0010J\u001A\u00020.H\u0016J \u0010K\u001A\u00020\"2\u0006\u0010L\u001A\u00020.2\u0006\u0010M\u001A\u00020=2\u0006\u0010N\u001A\u000204H\u0016J\u0010\u0010O\u001A\u00020=2\u0006\u0010N\u001A\u000204H\u0002J\u0018\u0010P\u001A\u00020\"2\u0006\u0010Q\u001A\u00020.2\u0006\u0010R\u001A\u00020.H\u0017J\u0010\u0010S\u001A\u00020\"2\u0006\u0010T\u001A\u00020.H\u0016J\u0012\u0010U\u001A\u00020\"2\b\u0010V\u001A\u0004\u0018\u00010WH\u0016J\u0010\u0010X\u001A\u00020\"2\u0006\u0010Y\u001A\u00020.H\u0016J\u0010\u0010Z\u001A\u00020\"2\u0006\u0010\u000B\u001A\u00020\fH\u0016J\u0010\u0010[\u001A\u00020\"2\u0006\u0010H\u001A\u00020.H\u0016J\u0012\u0010\\\u001A\u00020\"2\b\u0010H\u001A\u0004\u0018\u00010.H\u0002J(\u0010]\u001A\u00020\"2\u0006\u0010H\u001A\u00020.2\u0006\u0010^\u001A\u00020.2\u0006\u0010_\u001A\u00020.2\u0006\u0010`\u001A\u00020.H\u0016J \u0010a\u001A\u00020\"2\u0006\u0010H\u001A\u00020.2\u0006\u00101\u001A\u00020.2\u0006\u0010`\u001A\u00020.H\u0016J\b\u0010b\u001A\u00020\"H\u0002J\u0014\u0010c\u001A\u00020\"2\n\u0010d\u001A\u00060ej\u0002`fH\u0016J\b\u0010g\u001A\u00020\"H\u0016J\b\u0010h\u001A\u00020\"H\u0016J\b\u0010i\u001A\u00020\"H\u0016J\b\u0010j\u001A\u00020\"H\u0016J\b\u0010k\u001A\u00020\"H\u0016J\b\u0010l\u001A\u00020\"H\u0016J\b\u0010m\u001A\u00020\"H\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u0016\u0010\u000B\u001A\u0004\u0018\u00010\f8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\r\u0010\u000ER\u001A\u0010\u000F\u001A\u00020\u0010X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001A\u0004\u0018\u00010\u0016X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001A\u0004\u0018\u00010\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006n"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/CafeProfileFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/cafe/home/CafeProfileView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/home/CafeProfileViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/CafeProfileViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "cafeDataModel", "Lnet/daum/android/cafe/model/CafeDataModel;", "getCafeDataModel", "()Lnet/daum/android/cafe/model/CafeDataModel;", "statusBarType", "Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "getStatusBarType", "()Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "setStatusBarType", "(Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;)V", "presenter", "Lnet/daum/android/cafe/activity/cafe/home/CafeProfilePresenter;", "binding", "Lnet/daum/android/cafe/databinding/FragmentCafeProfileBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "initObserve", "initCafeProfile", "onDestroyView", "initStatusBarState", "onResume", "initOnClickListener", "onClickBizInfo", "setBackgroundImage", "url", "", "setIconImage", "setCafeName", "name", "setGradation", "isFanCafe", "", "isNotValidate", "showExit", "b", "showFavErrorToast", "showFavErrorToastBecauseNotMember", "setCafeEmblemArea", "visible", "badgeRes", "", "titleRes", "setCafeMemberCount", "n", "setCafeVisitCount", "setCafeShortcutCount", "setCafeFavorite", "favorite", "showFavToast", "showFavoriteChangeMessage", "setCafeUrl", "grpCode", "setCafeOwner", "nickname", "setCafeRanking", "rankingName", "ranking", "isPublic", "isPrivate", "setCafeCategory", "parentCategoryName", "category", "setQualification", "qualification", "setCafeCompanyInfo", "cafeBizInfo", "Lnet/daum/android/cafe/model/CafeBizInfo;", "setIntroduction", "introduction", "showDialogSelectAlarmType", "showJoinDialog", "startJoinActivity", "showDialogSelectInviteType", "cafeName", "nickName", "iconImage", "createShortcut", "cafeExit", "showJoinException", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "finishActivity", "noDataFinish", "setQualificationHide", "hideProgress", "showProgress", "onStart", "onStop", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeProfileFragment extends CafeNewBaseFragment implements s {
    public static final int $stable = 8;
    public final l l;
    public StatusBarType m;
    public k n;
    public Y o;

    public CafeProfileFragment() {
        super();
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(t.class), new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(this) {
            final a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.m = StatusBarType.DARK_THEME_LIGHT_ICONS;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void createShortcut(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "name");
        A.checkNotNullParameter(s2, "iconImage");
        net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_profile, Layer.shortcut_add_btn_2, null, null, null, 56, null);
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.ShortcutDialog_button_make).setPositiveButton(Z0.add, new b(this, s, s1, s2, 2)).setNegativeButton(Z0.cancel, new e(14)).show();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void finishActivity() {
        if(this.getActivity() != null && !this.requireActivity().isFinishing()) {
            this.f();
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public StatusBarType getStatusBarType() {
        return this.m;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void hideProgress() {
        Y y0 = this.o;
        if(y0 != null) {
            ProgressLayout progressLayout0 = y0.infoProgress;
            if(progressLayout0 != null) {
                progressLayout0.hide();
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public boolean isNotValidate() {
        return this.isRemoving() || this.getContext() == null;
    }

    public final CafeDataModel l() {
        return (CafeDataModel)((t)this.l.getValue()).getCafeDataModel().getValue();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void noDataFinish() {
        Toast.makeText(this.getActivity(), "카페 프로필 정보가 없습니다", 1).show();
        this.j();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        Y y0 = Y.inflate(layoutInflater0);
        this.o = y0;
        return y0 != null ? y0.getRoot() : null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.o = null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        String s;
        super.onResume();
        if(this.isFirstOnResume()) {
            CafeDataModel cafeDataModel0 = this.l();
            if(cafeDataModel0 == null) {
                s = "";
            }
            else {
                CafeInfo cafeInfo0 = cafeDataModel0.getCafeInfo();
                if(cafeInfo0 == null) {
                    s = "";
                }
                else {
                    s = cafeInfo0.getGrpcode();
                    if(s == null) {
                        s = "";
                    }
                }
            }
            Map map0 = new net.daum.android.cafe.external.tiara.c(s, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFE, null).toMap();
            net.daum.android.cafe.external.tiara.t.pageViewWithQuery$default(Section.cafe, Page.cafe_profile, map0, null, 8, null);
            this.g = false;
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void onStart() {
        super.onStart();
        O o0 = this.getActivity();
        CafeProfileActivity cafeProfileActivity0 = o0 instanceof CafeProfileActivity ? ((CafeProfileActivity)o0) : null;
        if(cafeProfileActivity0 != null) {
            cafeProfileActivity0.setStatusBarFullScreen();
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void onStop() {
        O o0 = this.getActivity();
        CafeProfileActivity cafeProfileActivity0 = o0 instanceof CafeProfileActivity ? ((CafeProfileActivity)o0) : null;
        if(cafeProfileActivity0 != null) {
            cafeProfileActivity0.clearStatusBarFullScreen();
        }
        super.onStop();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams1;
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        int v = z0.getStatusBarHeight();
        Y y0 = this.o;
        if(y0 != null) {
            FrameLayout frameLayout0 = y0.headerBackgroundWrapper;
            if(frameLayout0 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = frameLayout0.getLayoutParams();
                if(viewGroup$LayoutParams0 != null) {
                    viewGroup$LayoutParams0.height = z0.dp2px(100) + v;
                }
            }
        }
        Y y1 = this.o;
        Object object0 = null;
        if(y1 == null) {
            viewGroup$LayoutParams1 = null;
        }
        else {
            LinearLayout linearLayout0 = y1.cafeInfoWrapper;
            viewGroup$LayoutParams1 = linearLayout0 == null ? null : linearLayout0.getLayoutParams();
        }
        A.checkNotNull(viewGroup$LayoutParams1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams)viewGroup$LayoutParams1).topMargin = v;
        Y y2 = this.o;
        if(y2 != null) {
            RelativeLayout relativeLayout0 = y2.navigationWrapper;
            if(relativeLayout0 != null) {
                object0 = relativeLayout0.getLayoutParams();
            }
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams)object0).topMargin = v;
        Y y3 = this.o;
        if(y3 != null) {
            FrameLayout frameLayout1 = y3.getRoot();
            if(frameLayout1 != null) {
                frameLayout1.setClickable(true);
            }
        }
        Y y4 = this.o;
        if(y4 != null) {
            TextView textView0 = y4.headerButtonAlarm;
            if(textView0 != null) {
                ViewKt.onClick$default(textView0, 0L, 0, false, false, false, new net.daum.android.cafe.activity.cafe.home.e(this, 1), 0x1F, null);
            }
        }
        Y y5 = this.o;
        if(y5 != null) {
            TextView textView1 = y5.headerButtonShare;
            if(textView1 != null) {
                ViewKt.onClick$default(textView1, 0L, 0, false, false, false, new net.daum.android.cafe.activity.cafe.home.e(this, 2), 0x1F, null);
            }
        }
        Y y6 = this.o;
        if(y6 != null) {
            TextView textView2 = y6.headerButtonAddShortcut;
            if(textView2 != null) {
                ViewKt.onClick$default(textView2, 0L, 0, false, false, false, new net.daum.android.cafe.activity.cafe.home.e(this, 3), 0x1F, null);
            }
        }
        Y y7 = this.o;
        if(y7 != null) {
            TextView textView3 = y7.infoCafeExit;
            if(textView3 != null) {
                ViewKt.onClick$default(textView3, 0L, 0, false, false, false, new net.daum.android.cafe.activity.cafe.home.e(this, 4), 0x1F, null);
            }
        }
        Y y8 = this.o;
        if(y8 != null) {
            ProgressableView progressableView0 = y8.favoriteWrapper;
            if(progressableView0 != null) {
                progressableView0.setOnClickListener(new f(this, 0));
            }
        }
        Y y9 = this.o;
        if(y9 != null) {
            TextView textView4 = y9.infoCafeCompanyInfo;
            if(textView4 != null) {
                textView4.setOnClickListener(new f(this, 1));
            }
        }
        Y y10 = this.o;
        if(y10 != null) {
            ImageView imageView0 = y10.back;
            if(imageView0 != null) {
                ViewKt.onClick$default(imageView0, 0L, 0, false, false, false, new net.daum.android.cafe.activity.cafe.home.e(this, 0), 0x1F, null);
            }
        }
        ((t)this.l.getValue()).getCafeDataModel().observe(this.getViewLifecycleOwner(), new h(new Ac.c(this, 26)));
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setBackgroundImage(String s) {
        A.checkNotNullParameter(s, "url");
        Y y0 = this.o;
        if(y0 != null) {
            ImageView imageView0 = y0.headerBackgroundImage;
            if(imageView0 != null) {
                Qb.m.loadImage$default(imageView0, net.daum.android.cafe.image.c.convertImageSize(s, net.daum.android.cafe.image.h.INSTANCE), null, null, null, null, 30, null);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    @SuppressLint({"SetTextI18n"})
    public void setCafeCategory(String s, String s1) {
        A.checkNotNullParameter(s, "parentCategoryName");
        A.checkNotNullParameter(s1, "category");
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeCategory;
            if(textView0 != null) {
                textView0.setText(s + " > " + s1);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeCompanyInfo(CafeBizInfo cafeBizInfo0) {
        ViewKt.setVisibleOrGone((this.o == null ? null : this.o.infoCafeCompanyInfoWrapper), cafeBizInfo0 != null);
        if(cafeBizInfo0 != null) {
            SpannableString spannableString0 = new SpannableString(F0.e.fromHtml(cafeBizInfo0.getBizname(), 0));
            spannableString0.setSpan(new UnderlineSpan(), 0, spannableString0.length(), 0);
            Y y0 = this.o;
            if(y0 != null) {
                TextView textView0 = y0.infoCafeCompanyInfo;
                if(textView0 != null) {
                    textView0.setText(spannableString0);
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeEmblemArea(boolean z, int v, int v1) {
        Y y0 = this.o;
        if(y0 != null) {
            FrameLayout frameLayout0 = y0.infoEmblemArea;
            if(frameLayout0 != null) {
                frameLayout0.setVisibility((z ? 0 : 8));
            }
        }
        Y y1 = this.o;
        if(y1 != null) {
            ImageView imageView0 = y1.infoEmblemIcon;
            if(imageView0 != null) {
                imageView0.setImageResource(v);
            }
        }
        if(v1 > 0) {
            Y y2 = this.o;
            if(y2 != null) {
                TextView textView0 = y2.infoEmblemTitle;
                if(textView0 != null) {
                    textView0.setText(v1);
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeFavorite(boolean z) {
        Y y0 = this.o;
        if(y0 != null) {
            ProgressableView progressableView0 = y0.favoriteWrapper;
            if(progressableView0 != null) {
                progressableView0.setProgressColor(Q0.ic_only_white);
            }
        }
        Y y1 = this.o;
        if(y1 != null) {
            ProgressableView progressableView1 = y1.favoriteWrapper;
            if(progressableView1 != null) {
                progressableView1.setProgressing(false);
            }
        }
        Y y2 = this.o;
        if(y2 != null) {
            FavoriteButton favoriteButton0 = y2.favorite;
            if(favoriteButton0 != null) {
                UnSubscribed favoriteState$Favorite$UnSubscribed0 = z ? UnSubscribed.INSTANCE : None.INSTANCE;
                favoriteButton0.setState(favoriteState$Favorite$UnSubscribed0);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeMemberCount(int v) {
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.headerCafeMemberCount;
            if(textView0 != null) {
                textView0.setText(z.separateLargeNumberByComma(v));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeName(String s) {
        A.checkNotNullParameter(s, "name");
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.headerCafeName;
            if(textView0 != null) {
                textView0.setText(s);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeOwner(String s) {
        A.checkNotNullParameter(s, "nickname");
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeOwner;
            if(textView0 != null) {
                textView0.setText(F0.e.fromHtml(s, 0));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeRanking(String s, int v, boolean z) {
        A.checkNotNullParameter(s, "rankingName");
        Spanned spanned0 = F0.e.fromHtml((s + " <font color=\"#ED3E49\">" + v + "</font>단계"), 0);
        A.checkNotNullExpressionValue(spanned0, "fromHtml(...)");
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeRanking;
            if(textView0 != null) {
                textView0.setText(spanned0);
            }
        }
        Y y1 = this.o;
        if(y1 != null) {
            TextView textView1 = y1.infoCafeIsPrivate;
            if(textView1 != null) {
                textView1.setText((z ? Z0.CafeProfileView_open : Z0.CafeProfileView_private));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeShortcutCount(int v) {
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.headerCafeAddedShortcutCount;
            if(textView0 != null) {
                textView0.setText(z.separateLargeNumberByComma(v));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    @SuppressLint({"SetTextI18n"})
    public void setCafeUrl(String s) {
        A.checkNotNullParameter(s, "grpCode");
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeUrl;
            if(textView0 != null) {
                textView0.setText("cafe.daum.net/" + s);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setCafeVisitCount(int v) {
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.headerCafeVisitCount;
            if(textView0 != null) {
                textView0.setText(z.separateLargeNumberByComma(v));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setGradation(boolean z) {
        Y y0 = this.o;
        if(y0 != null) {
            ImageView imageView0 = y0.gradationView;
            if(imageView0 != null) {
                imageView0.setVisibility((z ? 0 : 8));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setIconImage(String s) {
        A.checkNotNullParameter(s, "url");
        if(T.isBlank(s)) {
            Y y1 = this.o;
            if(y1 != null) {
                ImageView imageView1 = y1.headerCafeIcon;
                if(imageView1 != null) {
                    imageView1.setImageResource(S0.img_placeholder_cafe_98_only_white);
                }
            }
        }
        else {
            Y y0 = this.o;
            if(y0 != null) {
                ImageView imageView0 = y0.headerCafeIcon;
                if(imageView0 != null) {
                    Qb.m.loadImage$default(imageView0, net.daum.android.cafe.image.c.convertImageSize(s, new g(150, 150)), Qb.z.Companion.getProfileCircleIcon(), null, null, null, 28, null);
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setIntroduction(String s) {
        A.checkNotNullParameter(s, "introduction");
        if(z.isEmpty(s)) {
            s = this.getString(Z0.CafeProfileView_empty);
            A.checkNotNullExpressionValue(s, "getString(...)");
        }
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeIntroduction;
            if(textView0 != null) {
                textView0.setText(s);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setQualification(String s) {
        A.checkNotNullParameter(s, "qualification");
        if(z.isEmpty(s)) {
            s = this.getString(Z0.CafeProfileView_empty);
        }
        A.checkNotNull(s);
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeQualification;
            if(textView0 != null) {
                textView0.setText(F0.e.fromHtml(s, 0));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void setQualificationHide() {
        Y y0 = this.o;
        if(y0 != null) {
            RelativeLayout relativeLayout0 = y0.infoCafeQualificationWrapper;
            if(relativeLayout0 != null) {
                relativeLayout0.setVisibility(8);
            }
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void setStatusBarType(StatusBarType statusBarType0) {
        A.checkNotNullParameter(statusBarType0, "<set-?>");
        this.m = statusBarType0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showDialogSelectAlarmType(CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(cafeDataModel0, "cafeDataModel");
        net.daum.android.cafe.external.tiara.t.click$default(Section.cafe, Page.cafe_profile, Layer.noti_btn, null, null, null, 56, null);
        String[] arr_s = {this.getString(Z0.keyword_alim_setup), this.getString(Z0.hotply_alim_setup)};
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.NavigationBar_string_title_notification_setting).setItems(arr_s, new Bb.m(10, this, cafeDataModel0)).setCancelable(true).setOnCancelListener(new Ab.g(3)).show();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showDialogSelectInviteType(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "cafeName");
        A.checkNotNullParameter(s2, "nickName");
        A.checkNotNullParameter(s3, "iconImage");
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        K.Companion.getInstance(o0, s, s1, s2, s3).showDialog();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showExit(boolean z) {
        Y y0 = this.o;
        if(y0 != null) {
            TextView textView0 = y0.infoCafeExit;
            if(textView0 != null) {
                textView0.setVisibility((z ? 0 : 8));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showFavErrorToast() {
        x0.showToast(this.getContext(), Z0.FavoriteActionTemplateForCafe_toast_failed);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showFavErrorToastBecauseNotMember() {
        x0.showToast(this.getContext(), Z0.FavoriteActionTemplateForCafe_toast_failed_not_member);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showFavToast(boolean z) {
        if(z) {
            x0.showToast(this.getContext(), Z0.FavoriteActionTemplateForCafe_toast_not_follow_to_follow);
            return;
        }
        x0.showToast(this.getContext(), Z0.FavoriteActionTemplateForCafe_toast_follow_to_not_follow);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showJoinDialog(String s) {
        A.checkNotNullParameter(s, "grpCode");
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.alert_need_join_for_keyword).setPositiveButton(Z0.SearchContent_alert_allow_join, new Bb.m(11, this, s)).setNegativeButton(Z0.cancel, new e(15)).setCancelable(true).show();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showJoinException(Exception exception0) {
        A.checkNotNullParameter(exception0, "exception");
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(exception0);
        switch((exceptionCode0 == null ? -1 : net.daum.android.cafe.activity.cafe.home.g.$EnumSwitchMapping$0[exceptionCode0.ordinal()])) {
            case 1: {
                x0.showToast(this.getActivity(), Z0.MCAFE_MEMBER_EXIT_SAMEDAY_JOINFAIL);
                return;
            }
            case 2: {
                x0.showToast(this.getActivity(), Z0.MCAFE_MEMBER_EXIT_SELF_NOEXITFOUNDER);
                return;
            }
            default: {
                x0.showErrorToast(this.getActivity(), exception0);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.s
    public void showProgress() {
        Y y0 = this.o;
        if(y0 != null) {
            ProgressLayout progressLayout0 = y0.infoProgress;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
    }
}

