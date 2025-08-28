package net.daum.android.cafe.activity.popular.view;

public final class o implements G1.o {
    public final PopularListFragment b;

    public o(PopularListFragment popularListFragment0) {
        super();
        this.b = popularListFragment0;
    }

    @Override  // G1.o
    public final void onRefresh() {
        this.b.p().loadListAll(false, this.b.getAdLoaders());
        this.b.n().swiperefreshlayout.setRefreshing(false);
    }
}

