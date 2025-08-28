package Id;

import Ib.G;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.util.p0;

public class i extends e {
    public static final String ASSOCIATE_MEMBER_ROLE_CODE = "22";
    public View.OnClickListener c;
    public Article d;

    public i() {
        super();
    }

    // 去混淆评级： 低(20)
    public static boolean i(Article article0) {
        return article0 != null && article0.getMember() != null && article0.isMine() && p0.hasRole("22", article0.getMember().getRolecode());
    }

    public static i newInstance() {
        return new i();
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        return G.inflate(layoutInflater0).getRoot();
    }

    @Override  // Id.e
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        if(i.i(this.d)) {
            View view1 = view0.findViewById(T0.popup_menu_article_button_edit);
            if(view1 != null) {
                view1.setVisibility(0);
                view1.setOnClickListener(this.c);
            }
        }
        Article article0 = this.d;
        if(!i.i(article0) && ((article0 == null || article0.getMember() == null ? false : article0.getMember().isAdmin()) || article0.getMember().getUserid().equals(article0.getBoard().getUserid()) || d0.INSTANCE.hasModifyOrDeletePerm(article0.getMember()))) {
            View view2 = view0.findViewById(T0.popup_menu_article_button_spam);
            if(view2 != null) {
                view2.setVisibility(0);
                view2.setOnClickListener(this.c);
            }
        }
        Article article1 = this.d;
        if(i.i(article1) || ((article1 == null || article1.getMember() == null ? false : article1.getMember().isAdmin()) || d0.INSTANCE.hasDeletePerm(article1.getMember()))) {
            View view3 = view0.findViewById(T0.popup_menu_article_button_delete);
            if(view3 != null) {
                view3.setVisibility(0);
                view3.setOnClickListener(this.c);
            }
        }
    }

    public i setArticle(Article article0) {
        this.d = article0;
        return this;
    }

    public void setListener(View.OnClickListener view$OnClickListener0) {
        this.c = view$OnClickListener0;
    }
}

