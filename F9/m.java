package F9;

import android.view.View.OnClickListener;
import android.view.View;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public abstract class m extends z1 {
    public static final int $stable = 8;

    public m(View view0) {
        A.checkNotNullParameter(view0, "view");
        super(view0);
    }

    public void bind(Article article0, String s, boolean z, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "searchCondition");
        A.checkNotNullParameter(view$OnClickListener0, "clickListener");
    }
}

