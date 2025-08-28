package net.daum.android.cafe.activity.cafe.apply;

import Qb.m;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import g9.j;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.apply.ApplyObject;
import net.daum.android.cafe.model.apply.ApplyReply;
import net.daum.android.cafe.model.apply.ApplyWriter;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;
import u0.h;

public class ApplyDetailHeadView extends LinearLayout {
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public ApplyObject i;
    public ApplyWriter j;
    public ApplyReply k;
    public String l;
    public j m;

    public ApplyDetailHeadView(Context context0) {
        super(context0);
    }

    public ApplyDetailHeadView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        LayoutInflater.from(context0).inflate(V0.view_apply_detail_head, this);
        this.i = null;
        this.b = (TextView)this.findViewById(T0.view_header_apply_board_text_view_author);
        this.c = (TextView)this.findViewById(T0.view_header_apply_board_text_view_description);
        this.d = (ImageView)this.findViewById(T0.view_header_apply_board_image_view_profile);
        this.e = (LinearLayout)this.findViewById(T0.view_header_apply_view_reply);
        this.f = (TextView)this.findViewById(T0.view_header_apply_board_text_view_reply_author);
        this.g = (TextView)this.findViewById(T0.view_header_apply_board_text_view_reply_reg_date);
        this.h = (TextView)this.findViewById(T0.view_header_apply_board_text_view_reply_description);
    }

    public void render() {
        Spanned spanned0;
        Context context0 = this.getContext();
        if(!this.i.isLevelUp()) {
            spanned0 = z.getTemplateMessage(context0, Z0.ApplyBoard_text_detail_title, new String[0]);
        }
        else if("return".equals(this.l)) {
            spanned0 = z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_detail_return_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_red))});
        }
        else if("progressing".equals(this.l)) {
            spanned0 = z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_detail_progressing_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_blue))});
        }
        else if("done".equals(this.l)) {
            spanned0 = z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_detail_done_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_4))});
        }
        else {
            spanned0 = z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_detail_apply_title, new String[0]);
        }
        this.c.setText(spanned0);
        int v = this.i.isLevelUp() ? Z0.ApplyBoard_text_author_title_levelup : Z0.ApplyBoard_text_author_title;
        this.b.setText(z.getTemplateMessage(context0, v, new String[]{z.cutString(this.j.getNickName(), 24)}));
        String s = c.convertImageSize(this.j.getProfileImage(), new g(120, 120));
        Qb.z z0 = Qb.z.Companion.getProfileCircleIcon();
        m.loadBitmap(this.d, s, z0);
        this.e.setVisibility(8);
        if(this.k != null) {
            this.e.setVisibility(0);
            this.f.setText(Z0.ApplyBoard_detail_reply_author_admin);
            String s1 = K.formatApplyArticleDetail(this.k.getUpdatedWhen());
            this.g.setText(s1);
            Spanned spanned1 = Html.fromHtml(this.k.getContent());
            this.h.setText(spanned1);
        }
        Bb.h h0 = new Bb.h(this, 22);
        this.d.setOnClickListener(h0);
    }

    public void setApplyObject(ApplyObject applyObject0) {
        this.i = applyObject0;
    }

    public void setApplyReply(ApplyReply applyReply0) {
        this.k = applyReply0;
    }

    public void setApplyWriter(ApplyWriter applyWriter0) {
        this.j = applyWriter0;
    }

    public void setListener(j j0) {
        this.m = j0;
    }

    public void setStatus(String s) {
        this.l = s;
    }
}

