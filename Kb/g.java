package kb;

import Qb.m;
import Qb.z;
import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import jb.b;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.interest.InterestArticle;

public final class g {
    public final InterestArticle a;
    public final b b;

    public g(InterestArticle interestArticle0, b b0) {
        super();
        this.a = interestArticle0;
        this.b = b0;
    }

    public View getItemView(Context context0, View view0, ViewGroup viewGroup0) {
        f f0;
        if(view0 == null || view0.getTag() == null) {
            view0 = LayoutInflater.from(context0).inflate(V0.item_interest_article_setting, viewGroup0, false);
            f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
            f0.a = view0.findViewById(T0.item_interest_article_layout_wrap);
            f0.b = (ImageView)view0.findViewById(T0.item_interest_article_setting_image_cafe);
            f0.c = (TextView)view0.findViewById(T0.item_interest_article_setting_text_title);
            f0.d = (TextView)view0.findViewById(T0.item_interest_article_setting_text_sub_cafe);
            f0.e = (TextView)view0.findViewById(T0.item_interest_article_setting_text_sub_board);
            f0.f = (TextView)view0.findViewById(T0.item_interest_article_setting_btn_delete);
            view0.setTag(f0);
        }
        else {
            f0 = (f)view0.getTag();
        }
        f0.a.setOnClickListener(new d(this));
        f0.f.setOnClickListener(new e(this));
        m.loadBitmap(f0.b, this.a.getIconImage(), z.Companion.getProfileCircleIcon());
        f0.c.setText(this.a.getHtmlDataname());
        f0.d.setText(net.daum.android.cafe.util.z.cutString(Html.fromHtml(this.a.getGrpname()).toString(), 24));
        f0.e.setText(this.a.getFldname());
        return view0;
    }

    public void setIsLastItem(boolean z) {
    }
}

