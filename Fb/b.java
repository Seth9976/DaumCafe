package fb;

import G7.j;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.setting.SettingManager;
import v7.a;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void addArticle(Context context0, Article article0, String s) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "boardType");
        if(context0 == null) {
            return;
        }
        if(SettingManager.getUseHistory()) {
            a.fromAction(new Na.b(1, article0, s)).subscribeOn(j.io()).subscribe();
        }
    }
}

