package k9;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import j9.a;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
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
import u0.h;
import xd.m;

public final class c extends RelativeLayout implements d {
    public static final int $stable = 8;
    public final a b;
    public final DecimalFormat c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final ArrayList j;
    public final String[] k;
    public List l;
    public String m;
    public Board n;

    public c(Context context0, a a0) {
        A.checkNotNullParameter(a0, "listener");
        super(context0);
        this.b = a0;
        this.c = new DecimalFormat("#,###,###");
        this.j = new ArrayList();
        this.k = new String[]{"0", "2"};
        this.l = new ArrayList();
        View.inflate(this.getContext(), V0.view_header_album_board, this);
        View view0 = this.findViewById(T0.view_album_board_header_button_heading_wrapper);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.f = view0;
        View view1 = this.findViewById(T0.view_album_board_header_button_headings);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.g = (TextView)view1;
        View view2 = this.findViewById(T0.view_album_board_header_button_sort_headcont);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.h = (TextView)view2;
        View view3 = this.findViewById(T0.view_album_board_header_button_notice);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.i = (TextView)view3;
        View view4 = this.findViewById(T0.view_album_board_header_text_new_post);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.d = (TextView)view4;
        View view5 = this.findViewById(T0.view_album_board_header_text_article_count);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.e = (TextView)view5;
        TextView textView0 = this.i;
        View view6 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("notice");
            textView0 = null;
        }
        textView0.setOnClickListener(new b(this, 0));
        View view7 = this.f;
        if(view7 == null) {
            A.throwUninitializedPropertyAccessException("headingWrapper");
        }
        else {
            view6 = view7;
        }
        view6.setOnClickListener(new b(this, 1));
        this.doAfterViews();
    }

    public static void a(c c0, DialogInterface dialogInterface0, int v) {
        c0.setHeadContFromDialog(((String)c0.l.get(v)));
        dialogInterface0.dismiss();
    }

    public static void b(c c0, DialogInterface dialogInterface0, int v) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        c0.setSortType(v);
        dialogInterface0.dismiss();
        String s = c0.m;
        String s1 = c0.getSortTypeOption();
        ((u)c0.b).onRequestArticlesWith(s, s1);
        t.click$default(Section.Companion.getSectionByBoard(c0.n), Page.article_list, Layer.board_sorting_option, null, null, null, 56, null);
    }

    public final void c(int v, int v1) {
        boolean z = z.isEmpty(this.m);
        DecimalFormat decimalFormat0 = this.c;
        TextView textView0 = null;
        if(z) {
            TextView textView1 = this.d;
            if(textView1 == null) {
                A.throwUninitializedPropertyAccessException("newPost");
                textView1 = null;
            }
            textView1.setText(Z0.ArticleListFragment_header_new_article);
            TextView textView2 = this.e;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("info");
            }
            else {
                textView0 = textView2;
            }
            textView0.setText(z.getTemplateMessage(this.getContext(), Z0.ArticleListFragment_header_new_article_count, new String[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), decimalFormat0.format(((long)v)), decimalFormat0.format(((long)v1))}));
            return;
        }
        TextView textView3 = this.d;
        if(textView3 == null) {
            A.throwUninitializedPropertyAccessException("newPost");
            textView3 = null;
        }
        textView3.setText(Z0.ArticleListFragment_header_article);
        TextView textView4 = this.e;
        if(textView4 == null) {
            A.throwUninitializedPropertyAccessException("info");
        }
        else {
            textView0 = textView4;
        }
        textView0.setText(z.getTemplateMessage(this.getContext(), Z0.ArticleListFragment_header_headcont_article_count, new String[]{x.toHexColor(h.getColor(this.getContext(), Q0.type_red)), decimalFormat0.format(((long)v1))}));
    }

    public final void doAfterViews() {
        String s = this.getResources().getString(Z0.SearchContent_item_select_sorttype_newest);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.j.add(s);
        String s1 = this.getResources().getString(Z0.SearchContent_item_select_sorttype_comments);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        this.j.add(s1);
        TextView textView0 = this.h;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("sortTypeButton");
            textView0 = null;
        }
        textView0.setTag(0);
        TextView textView2 = this.h;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("sortTypeButton");
        }
        else {
            textView1 = textView2;
        }
        textView1.setOnClickListener(new b(this, 2));
    }

    @Override  // k9.d
    public String getHeadcont() {
        return this.m;
    }

    private final String getSortTypeOption() {
        TextView textView0 = this.h;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("sortTypeButton");
            textView0 = null;
        }
        Object object0 = textView0.getTag();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        int v = (int)(((Integer)object0));
        if(v >= 0) {
            return v >= this.k.length ? "0" : this.k[v];
        }
        return "0";
    }

    @Override  // k9.d
    public boolean hasHeadConts() {
        return !this.l.isEmpty();
    }

    public final void onClickButtonHeadings() {
        t.click$default(Section.album, Page.article_list, Layer.subject_option, null, null, null, 56, null);
        ArrayAdapter arrayAdapter0 = new ArrayAdapter(this.getContext(), V0.item_cafe_flatdialog_list, 0x1020014, this.l);
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.Search_head_cont_dialog_select_title).setAdapter(arrayAdapter0, new k9.a(this, 0)).setCancelable(true).show();
    }

    public final void onClickButtonNotice(View view0) {
        A.checkNotNullParameter(view0, "v");
        t.click$default(Section.Companion.getSectionByBoard(this.n), Page.article_list, Layer.notice_setting, null, null, null, 56, null);
        boolean z = view0.isSelected();
        ((u)this.b).setNoticeHidden(!z);
    }

    @Override  // k9.d
    public void onUpdateData(C c0, String s, String s1) {
        A.checkNotNullParameter(c0, "data");
        int v = 0;
        this.toggleDisplay(0);
        this.c(c0.getTotalNewCount(), c0.getTotalCount());
        Board board0 = c0.getBoard();
        this.n = board0;
        this.setHeadings(board0);
        this.setNoticeHidden(SettingManager.isHideNoticeSetting());
        List list0 = c0.getNotices();
        TextView textView0 = this.i;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("notice");
            textView0 = null;
        }
        if(list0.isEmpty()) {
            v = 8;
        }
        textView0.setVisibility(v);
    }

    @Override  // k9.d
    public void restoreHeadContentState(String s, String s1) {
        int v = 0;
        if(z.isNotEmpty(s)) {
            TextView textView0 = this.i;
            TextView textView1 = null;
            if(textView0 == null) {
                A.throwUninitializedPropertyAccessException("notice");
                textView0 = null;
            }
            textView0.setVisibility(8);
            TextView textView2 = this.h;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("sortTypeButton");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.g;
            if(textView3 == null) {
                A.throwUninitializedPropertyAccessException("headings");
            }
            else {
                textView1 = textView3;
            }
            textView1.setText(s);
            this.m = s;
        }
        if(z.isNotEmpty(s1)) {
            String[] arr_s = this.k;
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                if(A.areEqual(s1, arr_s[v1])) {
                    v = v1;
                    break;
                }
            }
            this.setSortType(v);
        }
    }

    private final void setHeadContFromDialog(String s) {
        boolean z = A.areEqual(this.getResources().getString(Z0.SearchContent_item_emtpy_head_cont), s);
        a a0 = this.b;
        if(z) {
            TextView textView0 = this.g;
            if(textView0 == null) {
                A.throwUninitializedPropertyAccessException("headings");
                textView0 = null;
            }
            textView0.setText(Z0.Search_head_cont);
            TextView textView1 = this.i;
            if(textView1 == null) {
                A.throwUninitializedPropertyAccessException("notice");
                textView1 = null;
            }
            textView1.setVisibility(8);
            TextView textView2 = this.h;
            if(textView2 == null) {
                A.throwUninitializedPropertyAccessException("sortTypeButton");
                textView2 = null;
            }
            textView2.setVisibility(8);
            this.setSortType(0);
            this.m = null;
            ((u)a0).onClearHeadContent();
            ((u)a0).onRequestRefresh();
            return;
        }
        if(A.areEqual(s, this.m)) {
            return;
        }
        ((u)a0).onRequestArticlesWith(s, this.getSortTypeOption());
    }

    private final void setHeadings(Board board0) {
        View view0 = null;
        if(board0 == null || board0.getHeadConts() == null || board0.getHeadConts().getHeadCont().size() == 0) {
            View view2 = this.f;
            if(view2 == null) {
                A.throwUninitializedPropertyAccessException("headingWrapper");
            }
            else {
                view0 = view2;
            }
            view0.setVisibility(8);
        }
        else {
            View view1 = this.f;
            if(view1 == null) {
                A.throwUninitializedPropertyAccessException("headingWrapper");
                view1 = null;
            }
            view1.setVisibility(0);
            List list0 = board0.getHeadConts().getHeadCont();
            A.checkNotNull(list0, "null cannot be cast to non-null type java.util.ArrayList<*>");
            Object object0 = ((ArrayList)list0).clone();
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
            List list1 = M.asMutableList(object0);
            String s = this.getResources().getString(Z0.SearchContent_item_emtpy_head_cont);
            A.checkNotNullExpressionValue(s, "getString(...)");
            list1.add(0, s);
            this.l = list1;
            if(z.isNotEmpty(this.m)) {
                TextView textView0 = this.h;
                if(textView0 == null) {
                    A.throwUninitializedPropertyAccessException("sortTypeButton");
                }
                else {
                    view0 = textView0;
                }
                view0.setVisibility(0);
            }
        }
    }

    @Override  // k9.d
    public void setNoticeHidden(boolean z) {
        TextView textView0 = this.i;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("notice");
            textView0 = null;
        }
        textView0.setSelected(z);
        TextView textView2 = this.i;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("notice");
        }
        else {
            textView1 = textView2;
        }
        textView1.setText((z ? Z0.BoardFragment_notice_on : Z0.BoardFragment_notice_off));
    }

    private final void setSortType(int v) {
        TextView textView0 = this.h;
        TextView textView1 = null;
        if(textView0 == null) {
            A.throwUninitializedPropertyAccessException("sortTypeButton");
            textView0 = null;
        }
        textView0.setTag(v);
        TextView textView2 = this.h;
        if(textView2 == null) {
            A.throwUninitializedPropertyAccessException("sortTypeButton");
        }
        else {
            textView1 = textView2;
        }
        textView1.setText(((CharSequence)this.j.get(v)));
    }

    @Override  // k9.d
    public void toggleDisplay(int v) {
        if(z.isNotEmpty(this.m)) {
            this.c(0, 0);
            return;
        }
        this.setVisibility(v);
    }
}

