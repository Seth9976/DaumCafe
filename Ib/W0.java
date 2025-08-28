package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;

public final class w0 implements a {
    public final ConstraintLayout b;
    public final ConstraintLayout clRoot;
    public final MaterialCardView cvCertifiedTable;
    public final MaterialCardView cvPublicTable;
    public final ImageView ivNiniz;
    public final ImageView ivNinizBgRepeat;
    public final LinearLayout llCertifiedTable;
    public final LinearLayout llPublicTable;
    public final CafeSimpleTopNavigationBar navigationBar;
    public final TextView tvGuideDesc1;
    public final TextView tvGuideDesc2;
    public final TextView tvGuideDesc3;
    public final TextView tvQuestionForTable;

    public w0(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1, MaterialCardView materialCardView0, MaterialCardView materialCardView1, ImageView imageView0, ImageView imageView1, LinearLayout linearLayout0, LinearLayout linearLayout1, CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0, TextView textView0, TextView textView1, TextView textView2, TextView textView3) {
        super();
        this.b = constraintLayout0;
        this.clRoot = constraintLayout1;
        this.cvCertifiedTable = materialCardView0;
        this.cvPublicTable = materialCardView1;
        this.ivNiniz = imageView0;
        this.ivNinizBgRepeat = imageView1;
        this.llCertifiedTable = linearLayout0;
        this.llPublicTable = linearLayout1;
        this.navigationBar = cafeSimpleTopNavigationBar0;
        this.tvGuideDesc1 = textView0;
        this.tvGuideDesc2 = textView1;
        this.tvGuideDesc3 = textView2;
        this.tvQuestionForTable = textView3;
    }

    public static w0 bind(View view0) {
        int v = T0.cv_certified_table;
        View view1 = b.findChildViewById(view0, v);
        if(((MaterialCardView)view1) != null) {
            v = T0.cv_public_table;
            View view2 = b.findChildViewById(view0, v);
            if(((MaterialCardView)view2) != null) {
                v = T0.iv_niniz;
                View view3 = b.findChildViewById(view0, v);
                if(((ImageView)view3) != null) {
                    v = T0.iv_niniz_bg_repeat;
                    View view4 = b.findChildViewById(view0, v);
                    if(((ImageView)view4) != null) {
                        v = T0.ll_certified_table;
                        View view5 = b.findChildViewById(view0, v);
                        if(((LinearLayout)view5) != null) {
                            v = T0.ll_public_table;
                            View view6 = b.findChildViewById(view0, v);
                            if(((LinearLayout)view6) != null) {
                                v = T0.navigation_bar;
                                View view7 = b.findChildViewById(view0, v);
                                if(((CafeSimpleTopNavigationBar)view7) != null) {
                                    v = T0.tv_guide_desc_1;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((TextView)view8) != null) {
                                        v = T0.tv_guide_desc_2;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((TextView)view9) != null) {
                                            v = T0.tv_guide_desc_3;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((TextView)view10) != null) {
                                                v = T0.tv_question_for_table;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((TextView)view11) != null) {
                                                    return new w0(((ConstraintLayout)view0), ((ConstraintLayout)view0), ((MaterialCardView)view1), ((MaterialCardView)view2), ((ImageView)view3), ((ImageView)view4), ((LinearLayout)view5), ((LinearLayout)view6), ((CafeSimpleTopNavigationBar)view7), ((TextView)view8), ((TextView)view9), ((TextView)view10), ((TextView)view11));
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

    public static w0 inflate(LayoutInflater layoutInflater0) {
        return w0.inflate(layoutInflater0, null, false);
    }

    public static w0 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_ocafe_create_otable_step1_select_type, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return w0.bind(view0);
    }
}

