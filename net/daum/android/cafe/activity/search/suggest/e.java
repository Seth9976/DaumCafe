package net.daum.android.cafe.activity.search.suggest;

import Ib.a1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.N0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;

public class e extends CafeBaseFragment {
    public static String TAG = "e";
    public TextView h;
    public View i;
    public RecyclerView j;
    public List k;
    public boolean l;
    public final d m;

    public e() {
        super();
        this.m = new d(this);
    }

    public final void l() {
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        if(!this.l) {
            this.h.setText(Z0.Search_error_off_recent_query);
        }
        else if(this.k == null || this.k.size() <= 0) {
            this.h.setText(Z0.Search_error_not_exist_recent_query);
        }
    }

    public final void m() {
        if(this.i == null) {
            return;
        }
        if(this.k != null && this.k.size() > 0 && this.l) {
            this.i.setVisibility(8);
            this.j.setVisibility(0);
            b b0 = new b(this.m);
            b0.updateData(this.k);
            this.j.setLayoutManager(new LinearLayoutManager(this.getContext(), 1, false));
            this.j.setAdapter(b0);
            return;
        }
        this.l();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        return a1.inflate(layoutInflater0).getRoot();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.j = (RecyclerView)view0.findViewById(T0.fragment_search_recent_keyword_recycler_view);
        this.i = view0.findViewById(T0.fragment_search_recent_keyword_empty_view);
        this.h = (TextView)view0.findViewById(T0.fragment_search_recent_keyword_error_text);
        SearchActivityViewModel searchActivityViewModel0 = (SearchActivityViewModel)new N0(this.requireActivity()).get(SearchActivityViewModel.class);
        searchActivityViewModel0.getSearchHistoryList().observe(this.getViewLifecycleOwner(), new c(this, 0));
        searchActivityViewModel0.isRecentKeywordVisibleLiveData().observe(this.getViewLifecycleOwner(), new c(this, 1));
    }
}

