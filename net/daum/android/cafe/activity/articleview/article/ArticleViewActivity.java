package net.daum.android.cafe.activity.articleview.article;

import K8.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.A0;
import androidx.fragment.app.Q0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.extension.f0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.article.ArticleMeta;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001A\u00020\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001A\u00020\u0007H\u0002J\u0016\u0010\u000B\u001A\u00020\u00072\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000FJ+\u0010\u0010\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u00122\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u000F0\u00142\u0006\u0010\u0015\u001A\u00020\u0016H\u0016¢\u0006\u0002\u0010\u0017R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/ArticleViewActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "addfileDownloadHelper", "Lnet/daum/android/cafe/activity/addfile/AddfileDownloadHelper;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initFragment", "downloadAddfile", "article", "Lnet/daum/android/cafe/model/Article;", "addfileUrl", "", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleViewActivity extends j0 {
    public static final int $stable;
    public static final a Companion;
    public final c x;

    static {
        ArticleViewActivity.Companion = new a(null);
        ArticleViewActivity.$stable = 8;
    }

    public ArticleViewActivity() {
        super();
        this.x = new c();
    }

    public final void downloadAddfile(Article article0, String s) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "addfileUrl");
        this.x.download(this, article0, s);
    }

    public static final Intent newIntentForOldSearch(Context context0, ArticleMeta articleMeta0, String s) {
        return ArticleViewActivity.Companion.newIntentForOldSearch(context0, articleMeta0, s);
    }

    public static final Intent newIntentForSearch(Context context0, ArticleMeta articleMeta0) {
        return ArticleViewActivity.Companion.newIntentForSearch(context0, articleMeta0);
    }

    @Override  // net.daum.android.cafe.activity.articleview.article.j0
    public final void onCreate(Bundle bundle0) {
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "getWindow(...)");
        f0.setStatusBarFullScreen(window0, true);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_article_view);
        A0 a00 = this.getSupportFragmentManager();
        A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
        Q0 q00 = a00.beginTransaction();
        int v = T0.fragment_container;
        Bundle bundle1 = this.getIntent().getExtras();
        q00.replace(v, ArticleViewFragment.class, bundle1);
        q00.commit();
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        this.x.onRequestPermissionsResult(this, v, arr_v);
    }
}

