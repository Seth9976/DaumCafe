package k9;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import j9.a;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.C;
import net.daum.android.cafe.activity.cafe.articlelist.u;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z;

public final class h extends RelativeLayout implements d {
    public static final int $stable = 8;
    public final a b;
    public final DecimalFormat c;
    public final TextView d;
    public final TextView e;
    public Board f;

    public h(Context context0, a a0) {
        A.checkNotNullParameter(a0, "listener");
        super(context0);
        this.b = a0;
        this.c = new DecimalFormat("#,###,###");
        Bb.h h0 = new Bb.h(this, 28);
        View.inflate(this.getContext(), V0.view_header_memo_board, this);
        View view0 = this.findViewById(T0.view_memo_board_header_button_notice);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.e = (TextView)view0;
        View view1 = this.findViewById(T0.view_memo_board_header_text_article_count);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.d = (TextView)view1;
        TextView textView0 = this.e;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("notice");
            textView0 = null;
        }
        textView0.setOnClickListener(h0);
    }

    @Override  // k9.d
    public String getHeadcont() {
        return null;
    }

    @Override  // k9.d
    public boolean hasHeadConts() {
        return false;
    }

    public final void onClickButtonNotice(View view0) {
        A.checkNotNullParameter(view0, "v");
        t.click$default(Section.Companion.getSectionByBoard(this.f), Page.article_list, Layer.notice_setting, null, null, null, 56, null);
        boolean z = view0.isSelected();
        ((u)this.b).setNoticeHidden(!z);
        this.setNotice(!z);
    }

    @Override  // k9.d
    public void onUpdateData(C c0, String s, String s1) {
        A.checkNotNullParameter(c0, "data");
        int v = c0.getTotalNewCount();
        int v1 = c0.getTotalCount();
        TextView textView0 = this.d;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("info");
            textView0 = null;
        }
        textView0.setText(z.getTemplateMessage(this.getContext(), Z0.ArticleListFragment_header_new_article_count, new String[]{x.toHexColor(u0.h.getColor(this.getContext(), Q0.type_red)), this.c.format(((long)v)), this.c.format(((long)v1))}));
        this.f = c0.getBoard();
        this.setNotice(SettingManager.isHideNoticeSetting());
        List list0 = c0.getNotices();
        TextView textView2 = this.e;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("notice");
        }
        else {
            textView1 = textView2;
        }
        textView1.setVisibility((list0.isEmpty() ? 8 : 0));
    }

    @Override  // k9.d
    public void restoreHeadContentState(String s, String s1) {
    }

    private final void setNotice(boolean z) {
        TextView textView0 = this.e;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("notice");
            textView0 = null;
        }
        textView0.setSelected(z);
        TextView textView2 = this.e;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("notice");
        }
        else {
            textView1 = textView2;
        }
        textView1.setText((z ? Z0.BoardFragment_notice_on : Z0.BoardFragment_notice_off));
    }

    @Override  // k9.d
    public void setNoticeHidden(boolean z) {
    }

    @Override  // k9.d
    public void toggleDisplay(int v) {
        this.setVisibility(v);
    }
}

