package net.daum.android.cafe.activity.comment;

import A7.q;
import U7.l;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.ArticleInfo;

public final class a implements q, c {
    public final int b;
    public final l c;

    public a(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent0 = ((ActivityResult)object0).getData();
            ArticleInfo articleInfo0 = intent0 == null ? null : ((ArticleInfo)y.getSerializableExtraCompat(intent0, "return_article_info", ArticleInfo.class));
            if(articleInfo0 != null) {
                this.c.invoke(articleInfo0);
            }
        }
    }

    @Override  // A7.q
    public boolean test(Object object0) {
        l l0 = this.c;
        if(this.b != 1) {
            A.checkNotNullParameter(object0, "p0");
            return ((Boolean)((f)l0).invoke(object0)).booleanValue();
        }
        A.checkNotNullParameter(object0, "p0");
        return ((Boolean)((e)l0).invoke(object0)).booleanValue();
    }
}

