package net.daum.android.cafe.activity.select;

import Bd.g;
import Hb.e;
import Wa.c;
import Wa.d;
import Wa.h;
import Wa.j;
import Xa.B;
import Xa.i;
import Xa.l;
import Xa.w;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.I0;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.select.fragment.adapter.type.m;
import net.daum.android.cafe.activity.select.fragment.adapter.type.o;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.Cafes;
import net.daum.android.cafe.model.HotplyBoard;
import net.daum.android.cafe.model.HotplyBoards;
import net.daum.android.cafe.model.hotply.BoardWithHotplys;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0002FGB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\b\u0010!\u001A\u00020\u001EH\u0016J\b\u0010\'\u001A\u00020\u001EH\u0016J\f\u0010(\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014J\b\u0010)\u001A\u00020\u001EH\u0016J\u0010\u0010*\u001A\u00020\u001E2\u0006\u0010+\u001A\u00020,H\u0016J\u0010\u0010-\u001A\u00020\u001E2\u0006\u0010.\u001A\u00020#H\u0002J\b\u0010/\u001A\u00020\u001EH\u0002J\u0010\u00100\u001A\u00020\u001E2\u0006\u0010.\u001A\u00020\u0017H\u0002J\u001E\u00101\u001A\u00020\u001E2\u0014\u00102\u001A\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u000103H\u0002J\u001E\u00106\u001A\u00020\u001E2\u0014\u00102\u001A\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u000103H\u0002J\u0014\u00107\u001A\u000E\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020503H\u0002J\u0014\u00108\u001A\u000E\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020503H\u0002J,\u00109\u001A\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u0001032\u0014\u0010:\u001A\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020;\u0018\u000103H\u0002J\u0010\u0010<\u001A\u00020\u001E2\u0006\u0010=\u001A\u00020;H\u0002J\u0018\u0010>\u001A\u00020\u001E2\u0006\u0010?\u001A\u00020;2\u0006\u0010=\u001A\u00020;H\u0002J\u0010\u0010@\u001A\u0002052\u0006\u0010A\u001A\u00020BH\u0002J\u0016\u0010C\u001A\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u000103H\u0002J$\u0010D\u001A\u00020\u001E2\b\u0010\u0016\u001A\u0004\u0018\u00010\u00172\b\u0010\"\u001A\u0004\u0018\u00010#2\u0006\u0010=\u001A\u00020;H\u0002J*\u0010E\u001A\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020;\u0018\u0001032\b\u0010\u0016\u001A\u0004\u0018\u00010\u00172\b\u0010\"\u001A\u0004\u0018\u00010#H\u0002R\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001A\u0010\u000B\u001A\u00020\fX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u0017X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0010\u0010\"\u001A\u0004\u0018\u00010#X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010$\u001A\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006H"}, d2 = {"Lnet/daum/android/cafe/activity/select/SelectHotplaceActivity;", "Lnet/daum/android/cafe/activity/select/BaseSelectActivity;", "Lnet/daum/android/cafe/activity/select/HotplaceContentLoadListener;", "<init>", "()V", "retrofitManger", "Lnet/daum/android/cafe/external/retrofit/RetrofitManager;", "getRetrofitManger", "()Lnet/daum/android/cafe/external/retrofit/RetrofitManager;", "setRetrofitManger", "(Lnet/daum/android/cafe/external/retrofit/RetrofitManager;)V", "cafeApi", "Lnet/daum/android/cafe/dao/CafeApi;", "getCafeApi", "()Lnet/daum/android/cafe/dao/CafeApi;", "setCafeApi", "(Lnet/daum/android/cafe/dao/CafeApi;)V", "isLoadedAlreadyAddedBoard", "", "alreadyAddedBoards", "", "Lnet/daum/android/cafe/model/HotplyBoard;", "selectedCafe", "Lnet/daum/android/cafe/model/Cafe;", "needPushOffAlert", "selectCountResultListener", "Landroidx/fragment/app/FragmentResultListener;", "getSelectCountResultListener", "()Landroidx/fragment/app/FragmentResultListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "selectedBoard", "Lnet/daum/android/cafe/model/Board;", "apiResult", "Lio/reactivex/subscribers/DisposableSubscriber;", "Lnet/daum/android/cafe/model/RequestResult;", "initArgs", "getAlreadyAddedBoards", "initFragment", "onHotplaceContentLoaded", "hotplyBoards", "Lnet/daum/android/cafe/model/HotplyBoards;", "onSelectBoard", "item", "moveToList", "onSelectCafe", "addFragment", "fragment", "Landroidx/core/util/Pair;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "", "replaceFragment", "getCafeSelectFragment", "getBoardSelectFragment", "getCountSelectFragment", "alreadyAddedHoply", "", "onSelectCount", "value", "updateCount", "id", "getToastMsg", "e", "", "getFirstFragment", "addHoply", "getRegisteredHotplyIdAndCount", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SelectHotplaceActivity extends c implements d {
    public static final int $stable = 0;
    public List A;
    public Cafe B;
    public boolean C;
    public static final h Companion = null;
    public final g D;
    public Board E;
    public final j F;
    public static final String INTENT_KEY_BOARD = "Board";
    public static final String INTENT_KEY_CAFE = "Cafe";
    public static final String INTENT_KEY_NEED_PUSH_OFF_ALERT = "PushOffAlert";
    public RetrofitManager x;
    public e y;
    public boolean z;

    static {
        SelectHotplaceActivity.Companion = new h(null);
        SelectHotplaceActivity.$stable = 8;
    }

    public SelectHotplaceActivity() {
        super();
        this.x = new RetrofitManager();
        this.y = v.getCafeApi();
        this.A = new ArrayList();
        this.D = new g(this, 9);
        this.F = new j(this);
    }

    public static final String access$getToastMsg(SelectHotplaceActivity selectHotplaceActivity0, Throwable throwable0) {
        String s1;
        String s;
        selectHotplaceActivity0.getClass();
        if(throwable0 instanceof NestedCafeException) {
            s = ((NestedCafeException)throwable0).getNestException().getResultMessage();
            s1 = "getResultMessage(...)";
        }
        else {
            s = selectHotplaceActivity0.getResources().getString(Z0.ErrorLayout_description_bad_network);
            s1 = "getString(...)";
        }
        A.checkNotNullExpressionValue(s, s1);
        return s;
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        super.finish();
        this.overridePendingTransition(N0.no_anim, N0.slide_down);
    }

    public final List getAlreadyAddedBoards() {
        return this.A;
    }

    public final e getCafeApi() {
        return this.y;
    }

    public final RetrofitManager getRetrofitManger() {
        return this.x;
    }

    public final I0 getSelectCountResultListener() {
        return this.D;
    }

    public final void h(androidx.core.util.g g0) {
        if(g0 == null) {
            return;
        }
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
        q00.setCustomAnimations(N0.in_from_right, 0, 0, N0.out_to_right).add(a.Companion.getRESOURCE_ID_CONTAINER(), ((J)g0.first), ((String)g0.second)).commitAllowingStateLoss();
    }

    public final androidx.core.util.g i() {
        w w0 = B.Companion.builder();
        w0.setCafe(this.B);
        B b0 = w0.build(BoardWithHotplys.class);
        A.checkNotNull(b0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.fragment.BoardWithHotplysSearchableSelectFragment");
        ((Xa.a)b0).setTitle(this.getResources().getString(Z0.HotplyNotiSettingFragment_select_board));
        ((Xa.a)b0).setSearchFieldHint(this.getResources().getString(Z0.HotplyNotiSettingFragment_search_board));
        ((Xa.a)b0).setLoaderAndAdapter(new cb.c(this.B, this), new o(new Bc.c(8, ((Xa.a)b0), this)));
        return new androidx.core.util.g(((Xa.a)b0), "SearchableSelectFragmentBoard");
    }

    @Override  // net.daum.android.cafe.activity.select.a
    public void initArgs() {
        Intent intent0 = this.getIntent();
        A.checkNotNullExpressionValue(intent0, "getIntent(...)");
        this.B = (Cafe)y.getSerializableExtraCompat(intent0, "Cafe", Cafe.class);
        Intent intent1 = this.getIntent();
        A.checkNotNullExpressionValue(intent1, "getIntent(...)");
        this.E = (Board)y.getSerializableExtraCompat(intent1, "Board", Board.class);
        this.C = this.getIntent().getBooleanExtra("PushOffAlert", false);
    }

    @Override  // net.daum.android.cafe.activity.select.a
    public void initFragment() {
        androidx.core.util.g g0;
        Cafe cafe0 = this.B;
        if(cafe0 != null || this.E != null) {
            g0 = cafe0 == null || this.E != null ? this.j(null) : this.i();
        }
        else {
            B b0 = B.Companion.builder().build(Cafes.class);
            A.checkNotNull(b0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.fragment.CafesSearchableSelectFragment");
            ((Xa.e)b0).setTitle(this.getResources().getString(Z0.HotplyNotiSettingFragment_select_cafe));
            ((Xa.e)b0).setSearchFieldHint(this.getString(Z0.HotplyNotiSettingFragment_search_cafe));
            ((Xa.e)b0).setLoaderAndAdapter(new cb.e(), new m(new Bc.c(9, ((Xa.e)b0), this)));
            g0 = new androidx.core.util.g(((Xa.e)b0), "SearchableSelectFragmentCafe");
        }
        if(g0 != null) {
            Q0 q00 = this.getSupportFragmentManager().beginTransaction();
            A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
            q00.setCustomAnimations(0, 0, 0, 0).replace(a.Companion.getRESOURCE_ID_CONTAINER(), ((J)g0.first), ((String)g0.second)).commitAllowingStateLoss();
            Object object0 = g0.first;
            if(object0 instanceof Wa.e && this.C) {
                A.checkNotNull(object0, "null cannot be cast to non-null type net.daum.android.cafe.activity.select.PushStateCheckable");
                ((Wa.e)object0).setNeedPushOffAlert();
            }
        }
    }

    public final androidx.core.util.g j(androidx.core.util.g g0) {
        Cafe cafe0 = this.B;
        if(cafe0 == null && this.E == null) {
            return null;
        }
        i i0 = l.Companion;
        Xa.j j0 = i0.builder(cafe0, this.E);
        if(!this.z) {
            j0.needAlreadyAddedBoard();
        }
        if(g0 != null) {
            A.checkNotNullExpressionValue(g0.second, "second");
            j0.setDefaultCount(((Number)g0.second).intValue());
        }
        return new androidx.core.util.g(j0.build(), i0.getTAG());
    }

    public final androidx.core.util.g k(Cafe cafe0, Board board0) {
        HotplyBoard hotplyBoard0;
        Iterator iterator0 = this.getAlreadyAddedBoards().iterator();
    alab1:
        while(true) {
            do {
                String s = null;
                if(!iterator0.hasNext()) {
                    break alab1;
                }
                Object object0 = iterator0.next();
                hotplyBoard0 = (HotplyBoard)object0;
                if(!A.areEqual(hotplyBoard0.getFldid(), (board0 == null ? null : board0.getFldid()))) {
                    continue alab1;
                }
                String s1 = hotplyBoard0.getGrpid();
                if(cafe0 != null) {
                    s = cafe0.getGrpid();
                }
            }
            while(!A.areEqual(s1, s));
            return new androidx.core.util.g(hotplyBoard0.getId(), hotplyBoard0.getCount());
        }
        return null;
    }

    public final void l() {
        new xd.m(this, 0, 2, null).setTitle(Z0.HotplyNotiSettingFragment_hotply_already_added_max_count).setMessage(Z0.HotplyNotiSettingFragment_hotply_already_added_max_count_msg).setPositiveButton(Z0.HotplyNotiSettingFragment_hotply_move_list, new Wa.g(this, 0)).setNegativeButton(Z0.cancel, new Wa.g(this, 1)).setCancelable(true).show();
    }

    @Override  // Wa.c
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.getSupportFragmentManager().setFragmentResultListener("RESULT_FOR_COUNT_SELECT", this, this.D);
    }

    @Override  // Wa.d
    public void onHotplaceContentLoaded(HotplyBoards hotplyBoards0) {
        A.checkNotNullParameter(hotplyBoards0, "hotplyBoards");
        this.z = true;
        List list0 = hotplyBoards0.getList();
        A.checkNotNullExpressionValue(list0, "getList(...)");
        this.A = list0;
    }

    public final void setCafeApi(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.y = e0;
    }

    public final void setRetrofitManger(RetrofitManager retrofitManager0) {
        A.checkNotNullParameter(retrofitManager0, "<set-?>");
        this.x = retrofitManager0;
    }
}

