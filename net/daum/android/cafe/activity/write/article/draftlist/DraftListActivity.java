package net.daum.android.cafe.activity.write.article.draftlist;

import Ib.x;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import n1.c;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001A\u00020\u000FH\u0002J\u0010\u0010\u0013\u001A\u00020\u000F2\u0006\u0010\u0014\u001A\u00020\u0015H\u0002J\u0010\u0010\u0016\u001A\u00020\u000F2\u0006\u0010\u0017\u001A\u00020\u0018H\u0002J\b\u0010\u0019\u001A\u00020\u000FH\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001B\u0010\b\u001A\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\n\u0010\u000B¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/draftlist/DraftListActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "draftAdapter", "Lnet/daum/android/cafe/activity/write/article/draftlist/DraftAdapter;", "binding", "Lnet/daum/android/cafe/databinding/ActivityTempWriteArticlesBinding;", "viewModel", "Lnet/daum/android/cafe/activity/write/article/draftlist/DraftListViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/write/article/draftlist/DraftListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initList", "updateDeleteBtnBySelectedItemCount", "selectedItemCount", "", "showError", "errorLayoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "initButtons", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DraftListActivity extends a {
    public static final int $stable;
    public static final g Companion;
    public DraftAdapter r;
    public x s;
    public final ViewModelLazy t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;

    static {
        DraftListActivity.Companion = new g(null);
        DraftListActivity.$stable = 8;
        DraftListActivity.u = "id";
        DraftListActivity.v = "title";
        DraftListActivity.w = "cdm";
        DraftListActivity.x = "addFiles";
    }

    public DraftListActivity() {
        super();
        net.daum.android.cafe.activity.write.article.draftlist.DraftListActivity.special..inlined.viewModels.default.1 draftListActivity$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.t = new ViewModelLazy(G.getOrCreateKotlinClass(m.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, draftListActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
    }

    public final m h() {
        return (m)this.t.getValue();
    }

    public final void i(ErrorLayoutType errorLayoutType0) {
        x x0 = this.s;
        x x1 = null;
        if(x0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            x0 = null;
        }
        x0.errorLayout.show(errorLayoutType0);
        x x2 = this.s;
        if(x2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            x1 = x2;
        }
        x1.startEdit.setVisibility(8);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        x x0 = x.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(x0, "inflate(...)");
        this.s = x0;
        x x1 = null;
        if(x0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            x0 = null;
        }
        this.setContentView(x0.getRoot());
        this.r = new DraftAdapter(new e(this, 2), new e(this, 3));
        x x2 = this.s;
        if(x2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            x2 = null;
        }
        RecyclerView recyclerView0 = x2.tempArticles;
        DraftAdapter draftAdapter0 = this.r;
        if(draftAdapter0 == null) {
            A.throwUninitializedPropertyAccessException("draftAdapter");
            draftAdapter0 = null;
        }
        recyclerView0.setAdapter(draftAdapter0);
        this.h().getDrafts().observe(this, new h(new e(this, 4)));
        this.h().getErrorEvent().observe(this, new h(new e(this, 5)));
        x x3 = this.s;
        if(x3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            x3 = null;
        }
        d d0 = new d(this, 3);
        x3.errorLayout.setOnButtonClickListener(d0);
        this.h().getMode().observe(this, new h(new e(this, 0)));
        this.h().getLoadedContent().observe(this, new h(new e(this, 1)));
        x x4 = this.s;
        if(x4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            x4 = null;
        }
        A.checkNotNullExpressionValue(x4.selectAll, "selectAll");
        kotlin.reflect.d d1 = G.getOrCreateKotlinClass(Button.class);
        j.applyAccessibilityInfo$default(x4.selectAll, d1, null, null, null, null, null, 62, null);
        x x5 = this.s;
        if(x5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            x1 = x5;
        }
        d d2 = new d(this, 0);
        x1.startEdit.setOnClickListener(d2);
        a5.a a0 = new a5.a(this, 2);
        x1.selectAll.setOnCheckedChangeListener(a0);
        x1.btnDelete.setEnabled(false);
        A.checkNotNullExpressionValue(x1.btnDelete, "btnDelete");
        f f0 = new f(this, x1);
        ViewKt.onClick$default(x1.btnDelete, 0L, 0, false, false, false, f0, 0x1F, null);
        d d3 = new d(this, 1);
        x1.close.setOnClickListener(d3);
        d d4 = new d(this, 2);
        x1.back.setOnClickListener(d4);
    }
}

