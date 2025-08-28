package Na;

import A7.a;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.F;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.db.history.cafearticle.ArticleHistoryItem;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Keyword;
import net.daum.android.cafe.util.P;
import ob.m;
import ob.r;

public final class b implements a {
    public final int b;
    public final Object c;
    public final Object d;

    public b(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // A7.a
    public final void run() {
        switch(this.b) {
            case 0: {
                ((c)this.c).getClass();
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Throwable)this.d));
                boolean z = ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_4BNICKNAME.equals(exceptionCode0);
                Context context0 = ((c)this.c).a;
                if(z) {
                    P.showCafeAlertDialog(context0, Z0.ProfileSetting_update_profile_image_fail_for_4bnickname);
                    return;
                }
                P.showCafeAlertDialog(context0, Z0.ProfileSetting_update_profile_image_fail);
                return;
            }
            case 1: {
                fb.b.INSTANCE.getClass();
                Context context1 = MainApplication.Companion.getInstance().getApplicationContext();
                A.checkNotNullExpressionValue(context1, "getApplicationContext(...)");
                ((F)(((fb.a)i7.a.get(context1, fb.a.class)))).getHistoryArticleRepository().addArticle(ArticleHistoryItem.Companion.fromArticleItem(((Article)this.c), ((String)this.d)));
                return;
            }
            case 2: {
                ((RetrofitManager)this.c).unsubscribeCompletable(((v7.a)this.d));
                return;
            }
            default: {
                m m0 = (m)this.c;
                r r0 = m0.i;
                if(r0 != null) {
                    r0.onClick(m0.e, ((Keyword)this.d));
                }
                t.click$default(Section.top, Page.setting_page, Layer.noti_keyword_unsubscribe, null, null, null, 56, null);
            }
        }
    }
}

