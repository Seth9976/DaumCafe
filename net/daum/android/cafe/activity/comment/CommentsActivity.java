package net.daum.android.cafe.activity.comment;

import Ib.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import n1.c;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EH\u0014J\b\u0010\u000F\u001A\u00020\fH\u0016J\b\u0010\u0010\u001A\u00020\fH\u0016R\u001B\u0010\u0005\u001A\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/comment/CommentsActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/ApplicationStopCallback;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/comment/CommentsViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/comment/CommentsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "onApplicationStop", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentsActivity extends y0 implements a {
    public static final int $stable = 0;
    public static final b Companion = null;
    public static final String DATAID = "DATAID";
    public static final String FLDID = "FLDID";
    public static final String GRPCODE = "GRPCODE";
    public static final String LAST_READ_COMMENT_ID = "LAST_READ_COMMENT_ID";
    public static final String MODE = "MODE";
    public static final String REFRSH_DATAID = "refresh_dataid";
    public static final String REFRSH_FLDID = "refresh_fldid";
    public static final String REFRSH_STATUS = "refresh_status";
    public static final String RETURN_ARTICLE_INFO = "return_article_info";
    public static final String TARGET_COMMENT_ID = "TRAGET_COMMENT_ID";
    public final ViewModelLazy x;

    static {
        CommentsActivity.Companion = new b(null);
        CommentsActivity.$stable = 8;
    }

    public CommentsActivity() {
        super();
        net.daum.android.cafe.activity.comment.CommentsActivity.special..inlined.viewModels.default.1 commentsActivity$special$$inlined$viewModels$default$10 = new U7.a() {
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
        this.x = new ViewModelLazy(G.getOrCreateKotlinClass(CommentsViewModel.class), new U7.a() {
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
        }, commentsActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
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

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        super.finish();
        this.overridePendingTransition(N0.in_from_left, N0.out_to_right);
    }

    public final CommentsViewModel getViewModel() {
        return (CommentsViewModel)this.x.getValue();
    }

    public static final Intent newIntent(Context context0, String s, String s1, String s2) {
        return CommentsActivity.Companion.newIntent(context0, s, s1, s2);
    }

    public static final Intent newIntent(Context context0, String s, String s1, String s2, String s3) {
        return CommentsActivity.Companion.newIntent(context0, s, s1, s2, s3);
    }

    public static final Intent newIntent(Context context0, String s, String s1, String s2, String s3, LastReadCommentId lastReadCommentId0) {
        return CommentsActivity.Companion.newIntent(context0, s, s1, s2, s3, lastReadCommentId0);
    }

    public static final Intent newIntent(Context context0, String s, String s1, String s2, String s3, LastReadCommentId lastReadCommentId0, int v) {
        return CommentsActivity.Companion.newIntent(context0, s, s1, s2, s3, lastReadCommentId0, v);
    }

    @Override  // net.daum.android.cafe.a
    public void onApplicationStop() {
        List list0 = this.getSupportFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        for(Object object0: list0) {
            J j0 = (J)object0;
            if(j0 instanceof a) {
                ((a)j0).onApplicationStop();
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.comment.y0
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        d d0 = d.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(d0, "inflate(...)");
        this.setContentView(d0.getRoot());
    }
}

