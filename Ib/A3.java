package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class a3 implements a {
    public final View b;
    public final Button btnGoCafe;
    public final LinearLayout llFavInfo;
    public final LinearLayout llGotoComment;
    public final LinearLayout llNext;
    public final LinearLayout llPrev;
    public final LinearLayout llWriteComment;
    public final TextView tvGotoCommentLabel;
    public final TextView tvNext;
    public final TextView tvNextCommentCount;
    public final TextView tvNextLabel;
    public final TextView tvNoCommentsHeader;
    public final TextView tvPrev;
    public final TextView tvPrevCommentCount;
    public final TextView tvPrevLabel;
    public final View viewLineBelow;
    public final View viewPrevBelowLine;

    public a3(View view0, Button button0, LinearLayout linearLayout0, LinearLayout linearLayout1, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView0, TextView textView1, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view1, View view2) {
        super();
        this.b = view0;
        this.btnGoCafe = button0;
        this.llFavInfo = linearLayout0;
        this.llGotoComment = linearLayout1;
        this.llNext = linearLayout2;
        this.llPrev = linearLayout3;
        this.llWriteComment = linearLayout4;
        this.tvGotoCommentLabel = textView0;
        this.tvNext = textView1;
        this.tvNextCommentCount = textView2;
        this.tvNextLabel = textView3;
        this.tvNoCommentsHeader = textView4;
        this.tvPrev = textView5;
        this.tvPrevCommentCount = textView6;
        this.tvPrevLabel = textView7;
        this.viewLineBelow = view1;
        this.viewPrevBelowLine = view2;
    }

    public static a3 bind(View view0) {
        int v = T0.btn_go_cafe;
        Button button0 = (Button)b.findChildViewById(view0, v);
        if(button0 != null) {
            v = T0.ll_fav_info;
            LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
            if(linearLayout0 != null) {
                v = T0.ll_goto_comment;
                LinearLayout linearLayout1 = (LinearLayout)b.findChildViewById(view0, v);
                if(linearLayout1 != null) {
                    v = T0.ll_next;
                    LinearLayout linearLayout2 = (LinearLayout)b.findChildViewById(view0, v);
                    if(linearLayout2 != null) {
                        v = T0.ll_prev;
                        LinearLayout linearLayout3 = (LinearLayout)b.findChildViewById(view0, v);
                        if(linearLayout3 != null) {
                            v = T0.ll_write_comment;
                            LinearLayout linearLayout4 = (LinearLayout)b.findChildViewById(view0, v);
                            if(linearLayout4 != null) {
                                v = T0.tv_goto_comment_label;
                                TextView textView0 = (TextView)b.findChildViewById(view0, v);
                                if(textView0 != null) {
                                    v = T0.tv_next;
                                    TextView textView1 = (TextView)b.findChildViewById(view0, v);
                                    if(textView1 != null) {
                                        v = T0.tv_next_comment_count;
                                        TextView textView2 = (TextView)b.findChildViewById(view0, v);
                                        if(textView2 != null) {
                                            v = T0.tv_next_label;
                                            TextView textView3 = (TextView)b.findChildViewById(view0, v);
                                            if(textView3 != null) {
                                                v = T0.tv_no_comments_header;
                                                TextView textView4 = (TextView)b.findChildViewById(view0, v);
                                                if(textView4 != null) {
                                                    v = T0.tv_prev;
                                                    TextView textView5 = (TextView)b.findChildViewById(view0, v);
                                                    if(textView5 != null) {
                                                        v = T0.tv_prev_comment_count;
                                                        TextView textView6 = (TextView)b.findChildViewById(view0, v);
                                                        if(textView6 != null) {
                                                            v = T0.tv_prev_label;
                                                            TextView textView7 = (TextView)b.findChildViewById(view0, v);
                                                            if(textView7 != null) {
                                                                v = T0.view_line_below;
                                                                View view1 = b.findChildViewById(view0, v);
                                                                if(view1 != null) {
                                                                    v = T0.view_prev_below_line;
                                                                    View view2 = b.findChildViewById(view0, v);
                                                                    if(view2 != null) {
                                                                        return new a3(view0, button0, linearLayout0, linearLayout1, linearLayout2, linearLayout3, linearLayout4, textView0, textView1, textView2, textView3, textView4, textView5, textView6, textView7, view1, view2);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.b;
    }

    public static a3 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0) {
        if(viewGroup0 == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater0.inflate(V0.view_article_footer, viewGroup0);
        return a3.bind(viewGroup0);
    }
}

