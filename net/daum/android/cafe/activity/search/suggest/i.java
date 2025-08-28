package net.daum.android.cafe.activity.search.suggest;

import D9.q;
import Hb.z;
import Ib.c1;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.N0;
import androidx.recyclerview.widget.RecyclerView;
import io.reactivex.disposables.b;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;
import net.daum.android.cafe.external.retrofit.v;
import y7.c;

public class i extends CafeBaseFragment {
    public static String TAG = "i";
    public SearchActivityViewModel h;
    public z i;
    public b j;
    public String k;
    public RecyclerView l;
    public Handler m;
    public final h n;

    public i() {
        super();
        this.k = "";
        this.n = new h(this);
    }

    public static void l(i i0, String s) {
        if(i0.j == null || i0.j.isDisposed()) {
            if(i0.i == null) {
                i0.i = v.getSearchApi();
            }
            i0.j = i0.i.getSuggestsFromQuery(s, 20).map(new b9.b(9)).observeOn(c.mainThread()).doOnSubscribe(new f(i0, 0)).doOnSuccess(new f(i0, 1)).doOnError(new f(i0, 2)).subscribe(new q(22, i0, s), new f(i0, 2));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        return c1.inflate(layoutInflater0).getRoot();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        if(this.j != null && !this.j.isDisposed()) {
            this.j.dispose();
        }
        this.m.removeCallbacks(this.n);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.h = (SearchActivityViewModel)new N0(this.requireActivity()).get(SearchActivityViewModel.class);
        this.l = (RecyclerView)view0.findViewById(T0.fragment_search_suggest_keyword_recycler_view);
        this.k = "";
        this.m = new Handler();
        this.n.run();
    }
}

