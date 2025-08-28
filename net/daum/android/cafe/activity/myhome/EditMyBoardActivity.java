package net.daum.android.cafe.activity.myhome;

import Hb.e;
import Kd.c;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.FavoriteFolder;
import net.daum.android.cafe.model.OrderedFavoriteFolder;
import net.daum.android.cafe.model.OrderedFavoriteFolders;
import okhttp3.B0;
import okhttp3.j0;
import v7.N;
import za.d;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0016J\u0006\u0010\u0010\u001A\u00020\rJ\u0014\u0010\u0011\u001A\u00020\r2\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00140\u0013J\b\u0010\u0015\u001A\u00020\rH\u0002J\u0006\u0010\u0016\u001A\u00020\rJ\b\u0010\u0017\u001A\u00020\rH\u0014R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/EditMyBoardActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "view", "Lnet/daum/android/cafe/activity/myhome/view/EditMyBoardView;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "api", "Lnet/daum/android/cafe/dao/CafeApi;", "retrofitManager", "Lnet/daum/android/cafe/external/retrofit/RetrofitManager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "load", "submit", "favoriteFolders", "", "Lnet/daum/android/cafe/model/FavoriteFolder;", "finishWithOk", "finishWithCancel", "onDestroy", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EditMyBoardActivity extends a {
    public static final int $stable;
    public static final b Companion;
    public d r;
    public c s;
    public final e t;
    public final RetrofitManager u;
    public static final String v;

    static {
        EditMyBoardActivity.Companion = new b(null);
        EditMyBoardActivity.$stable = 8;
        EditMyBoardActivity.v = "EditMyBoardActivity";
    }

    public EditMyBoardActivity() {
        super();
        this.t = v.getCafeApi();
        this.u = new RetrofitManager();
    }

    public final void finishWithCancel() {
        this.setResult(0);
        this.finish();
    }

    public final void load() {
        c c0 = this.s;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.show();
        N n0 = this.t.getFavoriteBoards();
        A.checkNotNullExpressionValue(n0, "getFavoriteBoards(...)");
        net.daum.android.cafe.activity.myhome.a a0 = new net.daum.android.cafe.activity.myhome.a(this, 2);
        net.daum.android.cafe.activity.myhome.a a1 = new net.daum.android.cafe.activity.myhome.a(this, 3);
        this.u.subscribe(n0, a0, a1);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_edit_my_board);
        this.r = new d(this);
        c c0 = c.Companion.getInstance(this);
        this.s = c0;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.afterSetContentView();
        this.load();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onDestroy() {
        this.u.unsubscribeAll();
        c c0 = this.s;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.dismiss();
        super.onDestroy();
    }

    public final void submit(List list0) {
        A.checkNotNullParameter(list0, "favoriteFolders");
        c c0 = this.s;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.show();
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(Object object0: list0) {
            OrderedFavoriteFolder orderedFavoriteFolder0 = new OrderedFavoriteFolder();
            orderedFavoriteFolder0.setGrpid(((FavoriteFolder)object0).getGrpid());
            orderedFavoriteFolder0.setFldid(((FavoriteFolder)object0).getFldid());
            arrayList0.add(orderedFavoriteFolder0);
        }
        OrderedFavoriteFolders orderedFavoriteFolders0 = new OrderedFavoriteFolders();
        orderedFavoriteFolders0.addAll(arrayList0);
        String s = new com.google.gson.d().toJson(orderedFavoriteFolders0);
        A.checkNotNull(s);
        j0 j00 = j0.Companion.parse("application/json; charset=utf-8");
        B0 b00 = B0.Companion.create(s, j00);
        N n0 = this.t.reorderFavoriteBoards(b00);
        A.checkNotNullExpressionValue(n0, "reorderFavoriteBoards(...)");
        net.daum.android.cafe.activity.myhome.a a0 = new net.daum.android.cafe.activity.myhome.a(this, 0);
        net.daum.android.cafe.activity.myhome.a a1 = new net.daum.android.cafe.activity.myhome.a(this, 1);
        this.u.subscribe(n0, a0, a1);
    }
}

