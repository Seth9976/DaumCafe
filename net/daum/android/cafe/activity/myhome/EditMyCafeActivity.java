package net.daum.android.cafe.activity.myhome;

import Kd.c;
import android.os.Bundle;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.Cafe;
import v7.N;
import xc.b;
import za.i;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001B2\u00020\u0001:\u0002\u001A\u001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0016J\b\u0010\u000E\u001A\u00020\u000BH\u0002J\b\u0010\u000F\u001A\u00020\u000BH\u0002J\u0006\u0010\u0010\u001A\u00020\u000BJ\b\u0010\u0011\u001A\u00020\u000BH\u0002J\b\u0010\u0012\u001A\u00020\u000BH\u0014J\b\u0010\u0013\u001A\u00020\u000BH\u0002J\u0006\u0010\u0014\u001A\u00020\u000BJ\u0006\u0010\u0015\u001A\u00020\u000BJ\u0014\u0010\u0016\u001A\u00020\u000B2\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/EditMyCafeActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "view", "Lnet/daum/android/cafe/activity/myhome/view/EditMyCafeView;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "retrofitManager", "Lnet/daum/android/cafe/external/retrofit/RetrofitManager;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "afterSetContentView", "doCancel", "doFinish", "onDestroy", "showError", "doAfterViews", "load", "doSave", "data", "", "Lnet/daum/android/cafe/model/Cafe;", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EditMyCafeActivity extends a {
    public static final int $stable;
    public static final d Companion;
    public i r;
    public c s;
    public final RetrofitManager t;

    static {
        EditMyCafeActivity.Companion = new d(null);
        EditMyCafeActivity.$stable = 8;
    }

    public EditMyCafeActivity() {
        super();
        this.t = new RetrofitManager();
    }

    public final void doAfterViews() {
        this.load();
    }

    public final void doCancel() {
        this.setResult(0);
        this.finish();
    }

    public final void doSave(List list0) {
        A.checkNotNullParameter(list0, "data");
        String s = "";
        for(Object object0: list0) {
            s = j0.p(s, ",", ((Cafe)object0).getGrpid());
        }
        String s1 = s.substring(1);
        A.checkNotNullExpressionValue(s1, "substring(...)");
        c c0 = this.s;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.show();
        N n0 = v.getMyHomeApi().modifyFavoriteCafe(s1);
        net.daum.android.cafe.activity.myhome.c c1 = new net.daum.android.cafe.activity.myhome.c(this, 0);
        net.daum.android.cafe.activity.myhome.c c2 = new net.daum.android.cafe.activity.myhome.c(this, 1);
        this.t.subscribe(n0, c1, c2);
    }

    public final void load() {
        N n0 = v.getCafeApi().getFavoriteCafes();
        A.checkNotNullExpressionValue(n0, "getFavoriteCafes(...)");
        net.daum.android.cafe.activity.myhome.c c0 = new net.daum.android.cafe.activity.myhome.c(this, 2);
        net.daum.android.cafe.activity.myhome.c c1 = new net.daum.android.cafe.activity.myhome.c(this, 3);
        this.t.subscribe(n0, c0, c1);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        this.s = c.Companion.getInstance(this);
        i i0 = i.getInstance(this);
        A.checkNotNullExpressionValue(i0, "getInstance(...)");
        this.r = i0;
        super.onCreate(bundle0);
        this.setContentView(V0.activity_edit_my_cafe);
        c c0 = this.s;
        i i1 = null;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.afterSetContentView();
        i i2 = this.r;
        if(i2 == null) {
            A.throwUninitializedPropertyAccessException("view");
        }
        else {
            i1 = i2;
        }
        i1.afterSetContentView();
        this.doAfterViews();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onDestroy() {
        this.t.unsubscribeAll();
        i i0 = this.r;
        c c0 = null;
        if(i0 == null) {
            A.throwUninitializedPropertyAccessException("view");
            i0 = null;
        }
        c c1 = this.s;
        if(c1 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
        }
        else {
            c0 = c1;
        }
        xc.a.release(new b[]{i0, c0});
        super.onDestroy();
    }
}

