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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.toolbar.KeditorToolbar;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class r implements a {
    public final AppBarLayout ablKeditor;
    public final ConstraintLayout b;
    public final ImageView btnClose;
    public final TextView btnDebugCdmCopy;
    public final TextView btnDebugCdmPaste;
    public final TextView btnPost;
    public final ConstraintLayout cafeLayoutToolbar;
    public final CoordinatorLayout clKeditor;
    public final ConstraintLayout clOtableWrite;
    public final CollapsingToolbarLayout ctlKeditor;
    public final View divider;
    public final EditText etTitle;
    public final ImageView ivSelectTable;
    public final KeditorToolbar keditorToolbar;
    public final KeditorView keditorView;
    public final LinearLayout llKeditor;
    public final LinearLayout llSelectTable;
    public final TextView tvTableName;

    public r(ConstraintLayout constraintLayout0, AppBarLayout appBarLayout0, ImageView imageView0, TextView textView0, TextView textView1, TextView textView2, ConstraintLayout constraintLayout1, CoordinatorLayout coordinatorLayout0, ConstraintLayout constraintLayout2, CollapsingToolbarLayout collapsingToolbarLayout0, View view0, EditText editText0, ImageView imageView1, KeditorToolbar keditorToolbar0, KeditorView keditorView0, LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView3) {
        super();
        this.b = constraintLayout0;
        this.ablKeditor = appBarLayout0;
        this.btnClose = imageView0;
        this.btnDebugCdmCopy = textView0;
        this.btnDebugCdmPaste = textView1;
        this.btnPost = textView2;
        this.cafeLayoutToolbar = constraintLayout1;
        this.clKeditor = coordinatorLayout0;
        this.clOtableWrite = constraintLayout2;
        this.ctlKeditor = collapsingToolbarLayout0;
        this.divider = view0;
        this.etTitle = editText0;
        this.ivSelectTable = imageView1;
        this.keditorToolbar = keditorToolbar0;
        this.keditorView = keditorView0;
        this.llKeditor = linearLayout0;
        this.llSelectTable = linearLayout1;
        this.tvTableName = textView3;
    }

    public static r bind(View view0) {
        int v = T0.abl_keditor;
        View view1 = b.findChildViewById(view0, v);
        if(((AppBarLayout)view1) != null) {
            v = T0.btn_close;
            View view2 = b.findChildViewById(view0, v);
            if(((ImageView)view2) != null) {
                v = T0.btn_debug_cdm_copy;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = T0.btn_debug_cdm_paste;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = T0.btn_post;
                        View view5 = b.findChildViewById(view0, v);
                        if(((TextView)view5) != null) {
                            v = T0.cafe_layout_toolbar;
                            View view6 = b.findChildViewById(view0, v);
                            if(((ConstraintLayout)view6) != null) {
                                v = T0.cl_keditor;
                                View view7 = b.findChildViewById(view0, v);
                                if(((CoordinatorLayout)view7) != null) {
                                    v = T0.ctl_keditor;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((CollapsingToolbarLayout)view8) != null) {
                                        v = T0.divider;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(view9 != null) {
                                            v = T0.et_title;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((EditText)view10) != null) {
                                                v = T0.iv_select_table;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((ImageView)view11) != null) {
                                                    v = T0.keditor_toolbar;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((KeditorToolbar)view12) != null) {
                                                        v = T0.keditor_view;
                                                        View view13 = b.findChildViewById(view0, v);
                                                        if(((KeditorView)view13) != null) {
                                                            v = T0.ll_keditor;
                                                            View view14 = b.findChildViewById(view0, v);
                                                            if(((LinearLayout)view14) != null) {
                                                                v = T0.ll_select_table;
                                                                View view15 = b.findChildViewById(view0, v);
                                                                if(((LinearLayout)view15) != null) {
                                                                    v = T0.tv_table_name;
                                                                    View view16 = b.findChildViewById(view0, v);
                                                                    if(((TextView)view16) != null) {
                                                                        return new r(((ConstraintLayout)view0), ((AppBarLayout)view1), ((ImageView)view2), ((TextView)view3), ((TextView)view4), ((TextView)view5), ((ConstraintLayout)view6), ((CoordinatorLayout)view7), ((ConstraintLayout)view0), ((CollapsingToolbarLayout)view8), view9, ((EditText)view10), ((ImageView)view11), ((KeditorToolbar)view12), ((KeditorView)view13), ((LinearLayout)view14), ((LinearLayout)view15), ((TextView)view16));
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

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static r inflate(LayoutInflater layoutInflater0) {
        return r.inflate(layoutInflater0, null, false);
    }

    public static r inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.activity_otable_write, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return r.bind(view0);
    }
}

