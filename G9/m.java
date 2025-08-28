package g9;

import A9.a;
import Ib.j1;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.function.Supplier;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.model.apply.ApplyHistory;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.q;
import net.daum.android.cafe.util.z;
import u0.h;

public final class m implements Supplier {
    public final j1 a;
    public final o b;

    public m(o o0, j1 j10) {
        super();
        this.b = o0;
        this.a = j10;
    }

    public View get() {
        return this.a.getRoot();
    }

    @Override
    public Object get() {
        return this.get();
    }

    public void render(ApplyHistory applyHistory0) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        j1 j10 = this.a;
        Context context0 = j10.getRoot().getContext();
        o o0 = this.b;
        if(!o0.h) {
            spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.ApplyBoard_text_participate_title, new String[]{applyHistory0.getWriter().getNickName()}));
        }
        else if("return".equals(applyHistory0.getStatus())) {
            spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_return_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_red)), applyHistory0.getWriter().getNickName()}));
        }
        else if("progressing".equals(applyHistory0.getStatus())) {
            spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_progressing_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_blue)), applyHistory0.getWriter().getNickName()}));
        }
        else if("done".equals(applyHistory0.getStatus())) {
            spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_done_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_4)), applyHistory0.getWriter().getNickName()}));
        }
        else {
            spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.ApplyBoard_text_level_up_apply_title, new String[]{x.toHexColor(h.getColor(context0, Q0.type_1)), applyHistory0.getWriter().getNickName()}));
        }
        if(o0.h && applyHistory0.getWriter().isExist()) {
            if(applyHistory0.getWriter().isPrivate()) {
                spannableStringBuilder0.append(context0.getResources().getText(Z0.ApplyBoard_text_is_private));
            }
            else {
                spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.ApplyBoard_text_member_email, new String[]{applyHistory0.getWriter().getEmail()}));
            }
        }
        j10.tvTitle.setText(spannableStringBuilder0);
        SpannableStringBuilder spannableStringBuilder1 = new SpannableStringBuilder();
        spannableStringBuilder1.append(K.formatApplyArticleList(applyHistory0.getUpdatedWhen()));
        if(applyHistory0.getHasReply() != null && applyHistory0.getHasReply().booleanValue()) {
            spannableStringBuilder1.append(q.get(" ・ ", o0.d.getColor(Q0.gray_dot)));
            spannableStringBuilder1.append(o0.d.getResources().getString(Z0.ApplyBoard_reply_is_has));
        }
        j10.ivBadgeNew.setVisibility((applyHistory0.isLatest() ? 0 : 8));
        j10.tvRegDate.setText(spannableStringBuilder1);
        j10.getRoot().setOnClickListener(new a(23, this, applyHistory0));
    }
}

