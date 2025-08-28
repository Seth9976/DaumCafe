package kb;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.List;
import jb.b;
import lb.d;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.interest.InterestArticleList;
import net.daum.android.cafe.util.z;
import u0.h;
import xd.m;
import xd.q;

public final class c extends RelativeLayout {
    public TextView b;
    public TextView c;
    public q d;
    public Cafe e;
    public b f;
    public int g;
    public int h;
    public ViewGroup i;

    public c(Context context0) {
        super(context0);
        this.a(context0);
    }

    public c(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a(context0);
    }

    public c(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.a(context0);
    }

    public final void a(Context context0) {
        LayoutInflater.from(context0).inflate(V0.view_interest_article_list_header, this, true);
        this.i = (ViewGroup)this.findViewById(T0.view_interest_article_header);
        this.b = (TextView)this.findViewById(T0.view_interest_article_header_count);
        this.b(0, 0);
        TextView textView0 = (TextView)this.findViewById(T0.view_interest_article_header_button_select_cafe);
        this.c = textView0;
        textView0.setOnClickListener(new a(this));
        View view0 = this.findViewById(T0.view_interest_article_header_button_select_cafe_arrow);
        if(view0 != null) {
            view0.setOnClickListener(new kb.b(this));
        }
    }

    public final void b(int v, int v1) {
        if(this.e != null && !z.isEmpty(this.e.getGrpid())) {
            this.b.setText(Html.fromHtml(this.getContext().getString(Z0.InterestArticleSettingFragment_article_count_title, new Object[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), v, v1})));
            return;
        }
        this.b.setText(Html.fromHtml(this.getContext().getString(Z0.InterestArticleSettingFragment_article_total_count_title, new Object[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), v1})));
    }

    public void clear() {
        this.d = null;
        this.e = null;
        this.c.setText(Z0.InterestArticleSettingFragment_select_cafe);
        this.g = 0;
        this.h = 0;
        this.b(0, 0);
    }

    public int getSelectAreaHeight() {
        return this.i.getMeasuredHeight();
    }

    public Cafe getSelectedCafe() {
        return this.e;
    }

    public void setSelectedCafe(Cafe cafe0) {
        this.e = cafe0;
    }

    public void setSelectedCafeName() {
        Cafe cafe0 = this.e;
        if(cafe0 != null) {
            this.c.setText(cafe0.getEscapedGrpname());
        }
    }

    public void setViewActionListener(b b0) {
        this.f = b0;
    }

    public void showCafeListDialog(List list0, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        m m0 = new m(this.getContext()).setTitle(Z0.WriteFragment_select_cafe);
        vd.b b0 = new vd.b();
        b0.initialize(this.getContext(), d.getBuilder());
        b0.addAll(list0);
        q q0 = m0.setSingleChoiceItems(b0, 0, dialogInterface$OnClickListener0).setOnCancelListener(new wd.b()).setCancelable(true).create();
        this.d = q0;
        q0.show();
    }

    public void showHeaderView(boolean z) {
        this.b.setVisibility((z ? 0 : 8));
    }

    public void updateArticleCount(int v) {
        int v1 = this.h - v;
        this.h = v1;
        int v2 = this.g - v;
        this.g = v2;
        this.b(v1, v2);
    }

    public void updateArticleCount(InterestArticleList interestArticleList0) {
        this.g = interestArticleList0.getTotalArticleCount();
        this.h = interestArticleList0.getCafeArticleCount();
        if(this.g > 0) {
            this.showHeaderView(true);
        }
        else {
            this.showHeaderView(false);
        }
        this.b(this.h, this.g);
    }
}

