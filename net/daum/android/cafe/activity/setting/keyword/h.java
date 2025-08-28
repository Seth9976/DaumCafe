package net.daum.android.cafe.activity.setting.keyword;

import Hb.e;
import Ib.m0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.O;
import androidx.lifecycle.N0;
import androidx.lifecycle.X;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import m3.k;
import mb.a;
import mb.b;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.Keyword;
import net.daum.android.cafe.model.Keywords;
import net.daum.android.cafe.model.SuggestedKeywords;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import ob.m;
import ob.r;
import v7.N;

@Metadata(d1 = {"\u0000\u00C0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 u2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003stuB\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010)\u001A\u00020*2\b\u0010+\u001A\u0004\u0018\u00010,H\u0016J\b\u0010-\u001A\u00020*H\u0002J$\u0010.\u001A\u00020/2\u0006\u00100\u001A\u0002012\b\u00102\u001A\u0004\u0018\u0001032\b\u0010+\u001A\u0004\u0018\u00010,H\u0016J\u001A\u00104\u001A\u00020*2\u0006\u00105\u001A\u00020/2\b\u0010+\u001A\u0004\u0018\u00010,H\u0016J\u0010\u00106\u001A\u00020*2\u0006\u00107\u001A\u00020/H\u0002J\b\u00108\u001A\u00020*H\u0002J\u0006\u00109\u001A\u00020\u0000J\u0010\u0010\u001A\u001A\u00020\u00002\b\u0010\u001A\u001A\u0004\u0018\u00010\u0015J\u0010\u0010\u0014\u001A\u00020\u00002\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015J\u0010\u0010\u001D\u001A\u00020\u00002\b\u0010\u001D\u001A\u0004\u0018\u00010\u0015J\b\u0010:\u001A\u00020*H\u0002J\b\u0010;\u001A\u00020*H\u0002J\b\u0010<\u001A\u00020*H\u0002J\b\u0010=\u001A\u00020*H\u0002J\u0010\u0010A\u001A\u00020*2\u0006\u0010\u001D\u001A\u00020BH\u0002J\u0010\u0010C\u001A\u00020*2\u0006\u0010\u001D\u001A\u00020BH\u0002J\u0012\u0010F\u001A\u00020*2\b\u0010G\u001A\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010H\u001A\u00020*2\b\u0010\u001D\u001A\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010I\u001A\u00020*2\u0006\u0010#\u001A\u00020$H\u0016J\b\u0010J\u001A\u00020!H\u0002J\b\u0010K\u001A\u00020*H\u0016J\u0010\u0010L\u001A\u00020*2\u0006\u0010M\u001A\u00020NH\u0016J\u001E\u0010O\u001A\u00020*2\u0006\u0010P\u001A\u00020Q2\f\u0010R\u001A\b\u0012\u0004\u0012\u00020T0SH\u0016J\u0012\u0010U\u001A\u00020*2\b\u0010P\u001A\u0004\u0018\u00010QH\u0002J\u0010\u0010V\u001A\u00020*2\u0006\u0010W\u001A\u00020XH\u0016J\u0010\u0010Y\u001A\u00020*2\u0006\u0010Z\u001A\u00020[H\u0016J\"\u0010\\\u001A\u00020*2\u0006\u0010]\u001A\u00020^2\u0006\u0010_\u001A\u00020^2\b\u0010`\u001A\u0004\u0018\u00010aH\u0016J\b\u0010b\u001A\u00020*H\u0002J\b\u0010c\u001A\u00020*H\u0002J\u001C\u0010d\u001A\u00020*2\b\u00105\u001A\u0004\u0018\u00010/2\b\u0010e\u001A\u0004\u0018\u00010fH\u0016J\u001A\u0010g\u001A\u00020*2\u0006\u0010h\u001A\u00020\u00152\b\u0010e\u001A\u0004\u0018\u00010fH\u0016J\u0018\u0010i\u001A\u00020*2\u0006\u0010h\u001A\u00020\u00152\u0006\u0010e\u001A\u00020fH\u0016J\b\u0010j\u001A\u00020*H\u0016J\u0018\u0010k\u001A\u00020*2\u0006\u0010l\u001A\u00020^2\b\u0010m\u001A\u0004\u0018\u00010nJ\u0010\u0010o\u001A\u00020*2\u0006\u0010l\u001A\u00020^H\u0002J\b\u0010r\u001A\u00020*H\u0002R\u0010\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u0010\b\u001A\u0004\u0018\u00010\tX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001C\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001C\u0010\u0014\u001A\u0004\u0018\u00010\u0015X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001C\u0010\u001A\u001A\u0004\u0018\u00010\u0015X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u0017\"\u0004\b\u001C\u0010\u0019R\u001C\u0010\u001D\u001A\u0004\u0018\u00010\u0015X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\u0017\"\u0004\b\u001F\u0010\u0019R\u000E\u0010 \u001A\u00020!X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\"\u001A\u0004\u0018\u00010\u0015X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010#\u001A\u0004\u0018\u00010$X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010%\u001A\u00020&X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\'\u001A\u00020(X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010>\u001A\u00020*8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b?\u0010@R\u0014\u0010D\u001A\u00020*8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bE\u0010@R\u0014\u0010p\u001A\u00020!8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bp\u0010q\u00A8\u0006v"}, d2 = {"Lnet/daum/android/cafe/activity/setting/keyword/KeywordNotiSettingFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/setting/keyword/callback/DataListener;", "Lnet/daum/android/cafe/activity/setting/keyword/view/OnActionViewListener;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/setting/keyword/KeywordNotiSettingViewModel;", "getKeywordsCallback", "Lnet/daum/android/cafe/activity/setting/keyword/callback/KeywordNotiSettingCallback;", "getGetKeywordsCallback", "()Lnet/daum/android/cafe/activity/setting/keyword/callback/KeywordNotiSettingCallback;", "setGetKeywordsCallback", "(Lnet/daum/android/cafe/activity/setting/keyword/callback/KeywordNotiSettingCallback;)V", "settingView", "Lnet/daum/android/cafe/activity/setting/keyword/view/KeywordNotiSettingView;", "getSettingView", "()Lnet/daum/android/cafe/activity/setting/keyword/view/KeywordNotiSettingView;", "setSettingView", "(Lnet/daum/android/cafe/activity/setting/keyword/view/KeywordNotiSettingView;)V", "grpCode", "", "getGrpCode", "()Ljava/lang/String;", "setGrpCode", "(Ljava/lang/String;)V", "fldId", "getFldId", "setFldId", "keyword", "getKeyword", "setKeyword", "isFromArg", "", "grpId", "keywords", "Lnet/daum/android/cafe/model/Keywords;", "retrofitManager", "Lnet/daum/android/cafe/external/retrofit/RetrofitManager;", "cafeApi", "Lnet/daum/android/cafe/dao/CafeApi;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "afterSetContentView", "rootView", "initViewModel", "build", "initAfterLogin", "initData", "loadData", "initKeyword", "keywordList", "getKeywordList", "()Lkotlin/Unit;", "addKeyword", "Lnet/daum/android/cafe/model/Keyword;", "deleteKeyword", "cafeList", "getCafeList", "getBoardList", "grpcode", "getSuggestKeywords", "onGetKeywords", "fromArg", "onKeywordDeleted", "onGetCafeList", "cafes", "Lnet/daum/android/cafe/model/Cafes;", "onGetBoardList", "cafeInfo", "Lnet/daum/android/cafe/model/CafeInfo;", "keywordNotiEnableBoard", "", "Lnet/daum/android/cafe/model/Board;", "setGrpId", "onGetSuggestKeywords", "result", "Lnet/daum/android/cafe/model/SuggestedKeywords;", "onException", "code", "Lnet/daum/android/cafe/exception/ExceptionCode;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "doUnRestChatMember", "resetList", "onClick", "object", "", "onRequestData", "type", "onResultData", "onDestroyView", "showAlert", "resId", "listener", "Lnet/daum/android/cafe/view/listener/DefaultAlertListener;", "showToast", "isEnablePushKeyword", "()Z", "goJoinActivity", "AlertListener", "NoMemberAlertListener", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class h extends CafeBaseFragment implements a, r {
    public static final int $stable;
    public static final d Companion;
    public KeywordNotiSettingViewModel h;
    public b i;
    public m j;
    public String k;
    public String l;
    public String m;
    public boolean n;
    public String o;
    public Keywords p;
    public final RetrofitManager q;
    public final e r;
    public static final String s;

    static {
        h.Companion = new d(null);
        h.$stable = 8;
        h.s = h.class.getSimpleName();
    }

    public h() {
        super();
        this.q = new RetrofitManager();
        this.r = v.getCafeApi();
    }

    public static final String access$getTAG$cp() {
        return h.s;
    }

    public static final void access$goJoinActivity(h h0) {
        Context context0 = h0.getContext();
        if(context0 != null) {
            CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.JOIN_FROM_SCHEME).grpCode(h0.k).start();
        }
    }

    public static final void access$loadData(h h0) {
        h0.n = z.isNotEmpty(h0.k) || z.isNotEmpty(h0.m);
        KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = h0.h;
        if(keywordNotiSettingViewModel0 != null) {
            keywordNotiSettingViewModel0.getKeywordList();
        }
    }

    public final h build() {
        h h0 = new h();
        h0.l = this.l;
        h0.k = this.k;
        h0.m = this.m;
        return h0;
    }

    public final h fldId(String s) {
        this.l = s;
        return this;
    }

    public final String getFldId() {
        return this.l;
    }

    public final b getGetKeywordsCallback() {
        return this.i;
    }

    public final String getGrpCode() {
        return this.k;
    }

    public final String getKeyword() {
        return this.m;
    }

    public final m getSettingView() {
        return this.j;
    }

    public final h grpCode(String s) {
        this.k = s;
        return this;
    }

    public final h keyword(String s) {
        this.m = s;
        return this;
    }

    public final void l(String s) {
        if(z.isNotEmpty(s)) {
            m m0 = this.j;
            if(m0 != null) {
                Kd.d d0 = m0.getProgress();
                if(d0 != null) {
                    d0.show();
                }
            }
            this.k = s;
            N n0 = this.r.getBoardsList(s);
            A.checkNotNullExpressionValue(n0, "getBoardsList(...)");
            net.daum.android.cafe.activity.setting.keyword.b b0 = new net.daum.android.cafe.activity.setting.keyword.b(this, 3);
            net.daum.android.cafe.activity.setting.keyword.b b1 = new net.daum.android.cafe.activity.setting.keyword.b(this, 4);
            this.q.subscribe(n0, b0, b1);
        }
    }

    public final void m() {
        if(this.n) {
            this.n = false;
            m m0 = this.j;
            if(m0 != null) {
                m0.setKeywordsListItem(this.p, new ArrayList());
            }
        }
    }

    public final void n(int v) {
        x0.showToast(this.getContext(), v);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityResult(int v, int v1, Intent intent0) {
        if(v == RequestCode.UNLOCK_REST_USER.getCode()) {
            switch(v1) {
                case -1: {
                    this.l(this.k);
                    break;
                }
                case 0: {
                    this.n(Z0.MCAFE_RESTRICTED_BECAUSE_FAILED_UNREST);
                }
            }
        }
        super.onActivityResult(v, v1, intent0);
    }

    @Override  // ob.r
    public void onClick(View view0, Object object0) {
        if(view0 == null) {
            return;
        }
        int v = view0.getId();
        if(v == T0.btn_keyword_add) {
            A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.model.Keyword");
            KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = this.h;
            if(keywordNotiSettingViewModel0 != null) {
                keywordNotiSettingViewModel0.insertKeyword(((Keyword)object0));
            }
        }
        else if(v == T0.fragment_noti_keyword_setting_list_keyword) {
            A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.model.Keyword");
            KeywordNotiSettingViewModel keywordNotiSettingViewModel1 = this.h;
            if(keywordNotiSettingViewModel1 != null) {
                String s = ((Keyword)object0).getGrpid();
                A.checkNotNullExpressionValue(s, "getGrpid(...)");
                String s1 = ((Keyword)object0).getFldid();
                A.checkNotNullExpressionValue(s1, "getFldid(...)");
                String s2 = ((Keyword)object0).getKeyword();
                A.checkNotNullExpressionValue(s2, "getKeyword(...)");
                keywordNotiSettingViewModel1.deleteKeyword(s, s1, s2);
            }
        }
        else if(v == T0.rl_select_cafe) {
            m m0 = this.j;
            if(m0 != null) {
                Kd.d d0 = m0.getProgress();
                if(d0 != null) {
                    d0.show();
                }
            }
            N n0 = this.r.getCafeLists();
            A.checkNotNullExpressionValue(n0, "getCafeLists(...)");
            net.daum.android.cafe.activity.setting.keyword.b b0 = new net.daum.android.cafe.activity.setting.keyword.b(this, 1);
            net.daum.android.cafe.activity.setting.keyword.b b1 = new net.daum.android.cafe.activity.setting.keyword.b(this, 2);
            this.q.subscribe(n0, b0, b1);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.i = new b(this);
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        k k0 = new k(this, 27);
        this.j = m.Companion.getInstance(o0, k0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = m0.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        m m0 = this.j;
        if(m0 != null) {
            m0.onDestroy();
        }
        super.onDestroyView();
    }

    @Override  // mb.a
    public void onException(ExceptionCode exceptionCode0) {
        A.checkNotNullParameter(exceptionCode0, "code");
        if(ExceptionCode.CAFE_LIST_NOT_EXISTS == exceptionCode0) {
            this.n(Z0.CAFE_LIST_NOT_EXISTS);
            this.m();
            return;
        }
        if(ExceptionCode.BOARD_LIST_NOT_EXISTS == exceptionCode0) {
            this.n(Z0.BOARD_LIST_NOT_EXISTS);
            this.m();
            return;
        }
        if(ExceptionCode.KEYWORD_LOAD_ERROR == exceptionCode0) {
            m m0 = this.j;
            if(m0 != null) {
                ErrorLayoutType errorLayoutType0 = exceptionCode0.getErrorLayoutType();
                A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
                m0.showErrorView(errorLayoutType0);
            }
        }
        else if(ExceptionCode.KEYWORD_NOT_EXIST == exceptionCode0) {
            m m1 = this.j;
            if(m1 != null) {
                ErrorLayoutType errorLayoutType1 = exceptionCode0.getErrorLayoutType();
                A.checkNotNullExpressionValue(errorLayoutType1, "getErrorLayoutType(...)");
                m1.showErrorView(errorLayoutType1);
            }
        }
        else {
            if(ExceptionCode.KEYWORD_ADD_ERROR == exceptionCode0) {
                this.showAlert(Z0.KeyWordNotiSettingFragment_add_error, new wd.a());
                return;
            }
            if(ExceptionCode.KEYWORD_DEL_ERROR == exceptionCode0) {
                this.showAlert(Z0.KeyWordNotiSettingFragment_del_error, new wd.a());
                return;
            }
            if(ExceptionCode.INVALID_KEYWORD_ADD_ERROR == exceptionCode0) {
                this.n(Z0.KeyWordNotiSettingFragment_invalid_keyword_add_error);
                return;
            }
            if(ExceptionCode.DUPLICATION_KEYWORD_ADD_ERROR == exceptionCode0) {
                this.n(Z0.KeyWordNotiSettingFragment_duplication_keyword_add_error);
                return;
            }
            if(ExceptionCode.MAX_KEYWORD_ADD_ERROR == exceptionCode0) {
                this.showAlert(Z0.KeyWordNotiSettingFragment_max_keyword_add_error, new wd.a());
                return;
            }
            if(ExceptionCode.MCAFE_CAFE_RESTRICT == exceptionCode0) {
                this.n(Z0.MCAFE_CAFE_RESTRICT);
                this.m();
                return;
            }
            if(ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER == exceptionCode0) {
                this.showAlert(Z0.MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER_REDIRECT, new net.daum.android.cafe.activity.setting.keyword.e(this));
                return;
            }
            if(ExceptionCode.MCAFE_MEMBER_EXIT_FORCE_FORCE == exceptionCode0) {
                this.n(Z0.ErrorLayout_description_cafe_ban);
                this.m();
                return;
            }
            if(ExceptionCode.MPRIVATE == exceptionCode0) {
                this.n(Z0.ErrorLayout_description_cafe_non_public);
                this.m();
                return;
            }
            if(ExceptionCode.API_CAFE_NOT_EXISTS == exceptionCode0) {
                this.n(Z0.ErrorLayout_description_cafe_not_exist);
                this.m();
                return;
            }
            if(ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ACCESS == exceptionCode0) {
                this.n(Z0.ErrorLayout_description_cafe_stop);
                this.m();
                return;
            }
            if(ExceptionCode.MCAFE_LONG_TIME_NO_VISIT == exceptionCode0) {
                Context context0 = this.getContext();
                this.startActivityForResult(LockScreenActivity.Companion.getRestIntentNotiKeyword(context0, this.k, 0x64000000), RequestCode.UNLOCK_REST_USER.getCode());
                return;
            }
            Context context1 = this.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            this.q.onCommonFail(context1, exceptionCode0);
        }
    }

    @Override  // mb.a
    public void onGetBoardList(CafeInfo cafeInfo0, List list0) {
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(list0, "keywordNotiEnableBoard");
        m m0 = this.j;
        if(m0 != null) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: list0) {
                if(!A.areEqual(((Board)object0).getBoardType(), "V")) {
                    arrayList0.add(object0);
                }
            }
            m0.createBoardList(cafeInfo0, arrayList0, this.n, this.l);
        }
        if(this.n) {
            this.n = false;
            if(cafeInfo0 != null) {
                this.o = cafeInfo0.getGrpid();
            }
            Keywords keywords0 = this.p;
            if(keywords0 != null) {
                m m1 = this.j;
                if(m1 != null) {
                    ArrayList arrayList1 = z.createFilter(new String[]{this.o, this.l});
                    A.checkNotNullExpressionValue(arrayList1, "createFilter(...)");
                    m1.setKeywordsListItem(keywords0, arrayList1);
                }
            }
        }
    }

    @Override  // mb.a
    public void onGetCafeList(Cafes cafes0) {
        A.checkNotNullParameter(cafes0, "cafes");
        m m0 = this.j;
        if(m0 != null) {
            m0.showCafeList(cafes0);
        }
    }

    @Override  // mb.a
    public void onGetKeywords(Keywords keywords0) {
        A.checkNotNullParameter(keywords0, "keywords");
        this.p = keywords0;
        if(this.n) {
            String s = this.m;
            if(s != null && z.isNotEmpty(s)) {
                m m0 = this.j;
                if(m0 != null) {
                    m0.setKeyword(s);
                }
            }
            this.l(this.k);
        }
        if(keywords0.getKeywords().size() <= 0) {
            m m1 = this.j;
            if(m1 != null) {
                m1.showErrorView(ErrorLayoutType.ALARM_KEYWORD_NOT_EXIST);
            }
        }
        else if(this.n) {
            m m2 = this.j;
            if(m2 != null) {
                m2.setKeywordsListItem(new Keywords(), new ArrayList());
            }
        }
        else {
            m m3 = this.j;
            if(m3 != null) {
                m3.setKeywordsListItem(keywords0, new ArrayList());
            }
        }
    }

    @Override  // mb.a
    public void onGetSuggestKeywords(SuggestedKeywords suggestedKeywords0) {
        A.checkNotNullParameter(suggestedKeywords0, "result");
        m m0 = this.j;
        if(m0 != null) {
            m0.setSuggestKeywords(suggestedKeywords0);
        }
    }

    @Override  // mb.a
    public void onKeywordDeleted() {
        x0.showToast(this.getContext(), Z0.KeyWordNotiSettingFragment_describe_toast);
        KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = this.h;
        if(keywordNotiSettingViewModel0 != null) {
            keywordNotiSettingViewModel0.getKeywordList();
        }
    }

    @Override  // ob.r
    public void onRequestData(String s, Object object0) {
        A.checkNotNullParameter(s, "type");
        if(A.areEqual("BOARDS", s)) {
            this.l(((String)object0));
            return;
        }
        if(A.areEqual("INPUT", s)) {
            if(!z.isEmpty(((String)object0))) {
                N n0 = this.r.getSuggestKeywords(((String)object0));
                A.checkNotNullExpressionValue(n0, "getSuggestKeywords(...)");
                net.daum.android.cafe.activity.setting.keyword.b b0 = new net.daum.android.cafe.activity.setting.keyword.b(this, 5);
                net.daum.android.cafe.activity.setting.keyword.b b1 = new net.daum.android.cafe.activity.setting.keyword.b(this, 0);
                this.q.subscribe(n0, b0, b1);
            }
        }
        else if(A.areEqual("LIST", s)) {
            KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = this.h;
            if(keywordNotiSettingViewModel0 != null) {
                keywordNotiSettingViewModel0.getKeywordList();
            }
        }
    }

    @Override  // ob.r
    public void onResultData(String s, Object object0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(object0, "object");
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = (KeywordNotiSettingViewModel)new N0(this).get(KeywordNotiSettingViewModel.class);
        this.h = keywordNotiSettingViewModel0;
        if(keywordNotiSettingViewModel0 != null) {
            ac.d d0 = keywordNotiSettingViewModel0.getLoadingEvent();
            if(d0 != null) {
                d0.observe(this.getViewLifecycleOwner(), new g(new net.daum.android.cafe.activity.setting.keyword.a(this, 0)));
            }
        }
        KeywordNotiSettingViewModel keywordNotiSettingViewModel1 = this.h;
        if(keywordNotiSettingViewModel1 != null) {
            X x0 = keywordNotiSettingViewModel1.getKeywordsLiveData();
            if(x0 != null) {
                x0.observe(this.getViewLifecycleOwner(), new g(new net.daum.android.cafe.activity.setting.keyword.a(this, 1)));
            }
        }
        KeywordNotiSettingViewModel keywordNotiSettingViewModel2 = this.h;
        if(keywordNotiSettingViewModel2 != null) {
            ac.d d1 = keywordNotiSettingViewModel2.getKeywordDeletedEvent();
            if(d1 != null) {
                d1.observe(this.getViewLifecycleOwner(), new g(new net.daum.android.cafe.activity.setting.keyword.a(this, 2)));
            }
        }
        KeywordNotiSettingViewModel keywordNotiSettingViewModel3 = this.h;
        if(keywordNotiSettingViewModel3 != null) {
            ac.d d2 = keywordNotiSettingViewModel3.getErrorEvent();
            if(d2 != null) {
                d2.observe(this.getViewLifecycleOwner(), new g(new net.daum.android.cafe.activity.setting.keyword.a(this, 3)));
            }
        }
        KeywordNotiSettingViewModel keywordNotiSettingViewModel4 = this.h;
        if(keywordNotiSettingViewModel4 != null) {
            ac.d d3 = keywordNotiSettingViewModel4.getToastEvent();
            if(d3 != null) {
                d3.observe(this.getViewLifecycleOwner(), new g(new net.daum.android.cafe.activity.setting.keyword.a(this, 4)));
            }
        }
        m m0 = this.j;
        if(m0 != null) {
            m0.afterSetContentView(view0);
        }
        m m1 = this.j;
        if(m1 != null) {
            m1.setListener(this);
        }
        O o0 = this.getActivity();
        net.daum.android.cafe.activity.setting.keyword.a a0 = new net.daum.android.cafe.activity.setting.keyword.a(this, 5);
        net.daum.android.cafe.activity.cafe.menu.view.a a1 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 18);
        LoginFacade.INSTANCE.startLogin(o0, a0, a1);
    }

    public final void setFldId(String s) {
        this.l = s;
    }

    public final void setGetKeywordsCallback(b b0) {
        this.i = b0;
    }

    public final void setGrpCode(String s) {
        this.k = s;
    }

    public final void setKeyword(String s) {
        this.m = s;
    }

    public final void setSettingView(m m0) {
        this.j = m0;
    }

    public final void showAlert(int v, wd.a a0) {
        if(!C0.isEnableToShowDialog(this.getContext())) {
            return;
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setTitle(v).setPositiveButton(Z0.ok, a0).setOnCancelListener(a0).setCancelable(true).show();
    }
}

