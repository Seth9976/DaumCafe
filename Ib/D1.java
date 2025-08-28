package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

public final class d1 implements a {
    public final FrameLayout b;
    public final FrameLayout cafeHeader;
    public final FrameLayout fragmentSearchableListWrapper;
    public final FrameLayout fragmentSearchableNavigation;
    public final EditText fragmentSearchableSelectSearchField;
    public final ErrorLayout searchableErrorLayout;
    public final RecyclerView searchableList;
    public final ProgressLayout searchableProgress;
    public final ImageView selectBtnClose;
    public final ImageView selectBtnSearch;
    public final ImageView selectSearchCancelBtn;
    public final RelativeLayout selectSearchLayer;
    public final TextView selectTitle;

    public d1(FrameLayout frameLayout0, FrameLayout frameLayout1, FrameLayout frameLayout2, FrameLayout frameLayout3, EditText editText0, ErrorLayout errorLayout0, RecyclerView recyclerView0, ProgressLayout progressLayout0, ImageView imageView0, ImageView imageView1, ImageView imageView2, RelativeLayout relativeLayout0, TextView textView0) {
        super();
        this.b = frameLayout0;
        this.cafeHeader = frameLayout1;
        this.fragmentSearchableListWrapper = frameLayout2;
        this.fragmentSearchableNavigation = frameLayout3;
        this.fragmentSearchableSelectSearchField = editText0;
        this.searchableErrorLayout = errorLayout0;
        this.searchableList = recyclerView0;
        this.searchableProgress = progressLayout0;
        this.selectBtnClose = imageView0;
        this.selectBtnSearch = imageView1;
        this.selectSearchCancelBtn = imageView2;
        this.selectSearchLayer = relativeLayout0;
        this.selectTitle = textView0;
    }

    public static d1 bind(View view0) {
        int v = T0.cafe_header;
        View view1 = b.findChildViewById(view0, v);
        if(((FrameLayout)view1) != null) {
            v = T0.fragment_searchable_list_wrapper;
            View view2 = b.findChildViewById(view0, v);
            if(((FrameLayout)view2) != null) {
                v = T0.fragment_searchable_navigation;
                View view3 = b.findChildViewById(view0, v);
                if(((FrameLayout)view3) != null) {
                    v = T0.fragment_searchable_select_search_field;
                    View view4 = b.findChildViewById(view0, v);
                    if(((EditText)view4) != null) {
                        v = T0.searchable_error_layout;
                        View view5 = b.findChildViewById(view0, v);
                        if(((ErrorLayout)view5) != null) {
                            v = T0.searchable_list;
                            View view6 = b.findChildViewById(view0, v);
                            if(((RecyclerView)view6) != null) {
                                v = T0.searchable_progress;
                                View view7 = b.findChildViewById(view0, v);
                                if(((ProgressLayout)view7) != null) {
                                    v = T0.select_btn_close;
                                    View view8 = b.findChildViewById(view0, v);
                                    if(((ImageView)view8) != null) {
                                        v = T0.select_btn_search;
                                        View view9 = b.findChildViewById(view0, v);
                                        if(((ImageView)view9) != null) {
                                            v = T0.select_search_cancel_btn;
                                            View view10 = b.findChildViewById(view0, v);
                                            if(((ImageView)view10) != null) {
                                                v = T0.select_search_layer;
                                                View view11 = b.findChildViewById(view0, v);
                                                if(((RelativeLayout)view11) != null) {
                                                    v = T0.select_title;
                                                    View view12 = b.findChildViewById(view0, v);
                                                    if(((TextView)view12) != null) {
                                                        return new d1(((FrameLayout)view0), ((FrameLayout)view1), ((FrameLayout)view2), ((FrameLayout)view3), ((EditText)view4), ((ErrorLayout)view5), ((RecyclerView)view6), ((ProgressLayout)view7), ((ImageView)view8), ((ImageView)view9), ((ImageView)view10), ((RelativeLayout)view11), ((TextView)view12));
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

    public FrameLayout getRoot() {
        return this.b;
    }

    public static d1 inflate(LayoutInflater layoutInflater0) {
        return d1.inflate(layoutInflater0, null, false);
    }

    public static d1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_searchable_select, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return d1.bind(view0);
    }
}

