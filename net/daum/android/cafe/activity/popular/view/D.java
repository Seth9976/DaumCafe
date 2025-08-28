package net.daum.android.cafe.activity.popular.view;

import U7.a;
import android.net.Uri;
import androidx.fragment.app.J;
import androidx.navigation.fragment.NavHostFragment;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class d implements a {
    public final int b;
    public final Object c;

    public d(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            Uri uri0 = (Uri)((PopularFragmentViewModel)this.c).r.remove("URI");
            if(uri0 == null) {
                return null;
            }
            String s = uri0.getQueryParameter("grpcode");
            String s1 = "";
            if(s == null) {
                s = "";
            }
            String s2 = uri0.getQueryParameter("fldid");
            if(s2 == null) {
                s2 = "";
            }
            String s3 = uri0.getQueryParameter("dataid");
            if(s3 != null) {
                s1 = s3;
            }
            return new ArticleMeta(s, s2, s1, "cafeapp");
        }
        J j0 = ((PopularFragment)this.c).getChildFragmentManager().findFragmentById(T0.content_view);
        A.checkNotNull(j0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        return (NavHostFragment)j0;
    }
}

