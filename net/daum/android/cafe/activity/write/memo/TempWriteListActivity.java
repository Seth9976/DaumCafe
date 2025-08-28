package net.daum.android.cafe.activity.write.memo;

import Ab.r;
import Bb.b;
import C9.g;
import G7.j;
import Kd.c;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.write.article.o;
import v7.N;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0007\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001A\u00020\u000FH\u0002J\b\u0010\u0013\u001A\u00020\u000FH\u0002J\b\u0010\u0014\u001A\u00020\u000FH\u0016J\b\u0010\u0015\u001A\u00020\u000FH\u0002J\u0014\u0010\u0016\u001A\u00020\u000F2\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010\u0017\u001A\u00020\u000FJ\u0006\u0010\u0018\u001A\u00020\u000FJ\u0010\u0010\u0019\u001A\u00020\u000F2\u0006\u0010\u001A\u001A\u00020\nH\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\nX\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/activity/write/memo/TempWriteListActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "viewController", "Lnet/daum/android/cafe/activity/write/memo/view/TempWriteListViewController;", "progress", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "removeIds", "", "", "removeIdCount", "withoutAfter316", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "doAfterViews", "onAttachedToWindow", "loadTmpWriteArticles", "removeItemsFromDB", "toggleEditMode", "setTabButtonStatus", "deleteTempWriteArticle", "id", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TempWriteListActivity extends a {
    public static final int $stable = 0;
    public static final f Companion = null;
    public static final String WITHOUTAFTER_316 = "WITHOUTAFTER316";
    public b r;
    public c s;
    public List t;
    public int u;
    public boolean v;

    static {
        TempWriteListActivity.Companion = new f(null);
        TempWriteListActivity.$stable = 8;
    }

    public TempWriteListActivity() {
        super();
        this.t = new ArrayList();
    }

    public final void h(int v) {
        N.fromCallable(new d(v)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new g(new e(this, 0), 23), new g(new o(1), 24));
    }

    @Override  // android.app.Activity
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        N.fromCallable(new r(this, 9)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new g(new e(this, 1), 25), new g(new o(2), 26));
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        Bundle bundle1 = this.getIntent().getExtras();
        if(bundle1 != null && bundle1.containsKey("WITHOUTAFTER316")) {
            this.v = bundle1.getBoolean("WITHOUTAFTER316", false);
        }
        c c0 = c.Companion.getInstance(this);
        this.s = c0;
        if(c0 != null) {
            c0.afterSetContentView();
        }
        super.onCreate(bundle0);
        this.setContentView(V0.activity_temp_write_list);
        this.r = new b(this);
    }

    public final void removeItemsFromDB(List list0) {
        A.checkNotNullParameter(list0, "removeIds");
        int v = list0.size();
        this.u = v;
        this.t = list0;
        if(v <= 0) {
            return;
        }
        c c0 = this.s;
        if(c0 != null) {
            c0.show();
        }
        int v1 = this.u - 1;
        this.u = v1;
        this.h(((Number)this.t.get(v1)).intValue());
    }

    public final void setTabButtonStatus() {
        b b0 = this.r;
        if(b0 != null) {
            b0.setTabButtonStatus();
        }
    }

    public final void toggleEditMode() {
        b b0 = this.r;
        if(b0 != null) {
            b0.toggleEditMode();
        }
    }
}

