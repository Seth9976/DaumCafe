package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.toolbar.KeditorToolbar;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextColorMenuBtnView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class z implements a {
    public final AppBarLayout appbar;
    public final LinearLayout b;
    public final ImageView btnClose;
    public final TextView btnPost;
    public final LinearLayout btnSelectBoard;
    public final View btnSelectBoardArrow;
    public final LinearLayout btnSelectHead;
    public final ImageView btnSetting;
    public final ImageView btnSubjectBold;
    public final TextColorMenuBtnView btnSubjectColor;
    public final TextView btnTempArticleList;
    public final LinearLayout cafeLayoutToolbar;
    public final CollapsingToolbarLayout collapseToolbar;
    public final LinearLayout keditorAreaTempSave;
    public final TextView keditorBtnTempSave;
    public final KeditorToolbar keditorToolbar;
    public final KeditorView keditorView;
    public final LinearLayout llSelectBoard;
    public final EditText subjectField;
    public final LinearLayout subjectFieldToolbar;
    public final TextView tvDebugCdmCopy;
    public final TextView tvDebugCdmPaste;
    public final TextView writeArticleSelectedBoardName;
    public final TextView writeArticleSelectedHeadName;

    public z(LinearLayout linearLayout0, AppBarLayout appBarLayout0, ImageView imageView0, TextView textView0, LinearLayout linearLayout1, View view0, LinearLayout linearLayout2, ImageView imageView1, ImageView imageView2, TextColorMenuBtnView textColorMenuBtnView0, TextView textView1, LinearLayout linearLayout3, CollapsingToolbarLayout collapsingToolbarLayout0, LinearLayout linearLayout4, TextView textView2, KeditorToolbar keditorToolbar0, KeditorView keditorView0, LinearLayout linearLayout5, EditText editText0, LinearLayout linearLayout6, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super();
        this.b = linearLayout0;
        this.appbar = appBarLayout0;
        this.btnClose = imageView0;
        this.btnPost = textView0;
        this.btnSelectBoard = linearLayout1;
        this.btnSelectBoardArrow = view0;
        this.btnSelectHead = linearLayout2;
        this.btnSetting = imageView1;
        this.btnSubjectBold = imageView2;
        this.btnSubjectColor = textColorMenuBtnView0;
        this.btnTempArticleList = textView1;
        this.cafeLayoutToolbar = linearLayout3;
        this.collapseToolbar = collapsingToolbarLayout0;
        this.keditorAreaTempSave = linearLayout4;
        this.keditorBtnTempSave = textView2;
        this.keditorToolbar = keditorToolbar0;
        this.keditorView = keditorView0;
        this.llSelectBoard = linearLayout5;
        this.subjectField = editText0;
        this.subjectFieldToolbar = linearLayout6;
        this.tvDebugCdmCopy = textView3;
        this.tvDebugCdmPaste = textView4;
        this.writeArticleSelectedBoardName = textView5;
        this.writeArticleSelectedHeadName = textView6;
    }

    public static z bind(View view0) {
        int v = T0.appbar;
        View view1 = b.findChildViewById(view0, v);
        if(((AppBarLayout)view1) != null) {
            v = T0.btn_close;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.btn_post;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.btn_select_board;
                    View view4 = b.findChildViewById(view0, v);
                    if(((LinearLayout)view4) != null) {
                        v = T0.btn_select_board_arrow;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            v = T0.btn_select_head;
                            View view6 = b.findChildViewById(view0, v);
                            if(((LinearLayout)view6) != null) {
                                v = T0.btn_setting;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ImageView)view7) != null) {
                                    v = T0.btn_subject_bold;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ImageView)view8) != null) {
                                        v = T0.btn_subject_color;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextColorMenuBtnView)view9) != null) {
                                            v = T0.btn_temp_article_list;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                v = T0.cafe_layout_toolbar;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((LinearLayout)view11) != null) {
                                                    v = T0.collapseToolbar;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((CollapsingToolbarLayout)view12) != null) {
                                                        v = T0.keditor_area_temp_save;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((LinearLayout)view13) != null) {
                                                            v = T0.keditor_btn_temp_save;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((TextView)view14) != null) {
                                                                v = T0.keditor_toolbar;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((KeditorToolbar)view15) != null) {
                                                                    v = T0.keditor_view;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(((KeditorView)view16) != null) {
                                                                        v = T0.ll_select_board;
                                                                        View view17 = b.findChildViewById(view0, v);
                                                                        if(((LinearLayout)view17) != null) {
                                                                            v = T0.subject_field;
                                                                            View view18 = b.findChildViewById(view0, v);
                                                                            if(((EditText)view18) != null) {
                                                                                v = T0.subject_field_toolbar;
                                                                                View view19 = b.findChildViewById(view0, v);
                                                                                if(((LinearLayout)view19) != null) {
                                                                                    v = T0.tv_debug_cdm_copy;
                                                                                    View view20 = b.findChildViewById(view0, v);
                                                                                    if(((TextView)view20) != null) {
                                                                                        v = T0.tv_debug_cdm_paste;
                                                                                        View view21 = b.findChildViewById(view0, v);
                                                                                        if(((TextView)view21) != null) {
                                                                                            v = T0.write_article_selected_board_name;
                                                                                            View view22 = b.findChildViewById(view0, v);
                                                                                            if(((TextView)view22) != null) {
                                                                                                v = T0.write_article_selected_head_name;
                                                                                                View view23 = b.findChildViewById(view0, v);
                                                                                                if(((TextView)view23) != null) {
                                                                                                    return new z(((LinearLayout)view0), ((AppBarLayout)view1), ((ImageView)view2), ((TextView)view3), ((LinearLayout)view4), view5, ((LinearLayout)view6), ((ImageView)view7), ((ImageView)view8), ((TextColorMenuBtnView)view9), ((TextView)view10), ((LinearLayout)view11), ((CollapsingToolbarLayout)view12), ((LinearLayout)view13), ((TextView)view14), ((KeditorToolbar)view15), ((KeditorView)view16), ((LinearLayout)view17), ((EditText)view18), ((LinearLayout)view19), ((TextView)view20), ((TextView)view21), ((TextView)view22), ((TextView)view23));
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
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static z inflate(LayoutInflater layoutInflater0) {
        return z.inflate(layoutInflater0, null, false);
    }

    public static z inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_write_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return z.bind(view0);
    }
}

