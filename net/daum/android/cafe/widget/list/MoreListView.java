package net.daum.android.cafe.widget.list;

import Gd.b;
import Gd.c;
import Gd.d;
import Gd.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import net.daum.android.cafe.b1;

public class MoreListView extends ListView implements View.OnClickListener, AbsListView.OnScrollListener {
    public b b;
    public c c;
    public boolean d;
    public boolean e;
    public boolean f;
    public AbsListView.OnScrollListener g;
    public boolean h;

    public MoreListView(Context context0) {
        this(context0, null);
    }

    public MoreListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a(context0, attributeSet0);
    }

    public MoreListView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.a(context0, attributeSet0);
    }

    public final void a(Context context0, AttributeSet attributeSet0) {
        int v = 0;
        this.e = false;
        this.f = false;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.MoreView);
            int v1 = typedArray0.getResourceId(b1.MoreView_footer_layout, -1);
            this.d = typedArray0.getBoolean(b1.MoreView_is_top, false);
            typedArray0.recycle();
            v = v1;
        }
        if(v > 0) {
            this.setFooterView(((b)View.inflate(this.getContext(), v, null)));
            super.setOnScrollListener(this);
        }
    }

    public final void b() {
        if(this.c != null && this.getAdapter() != null) {
            this.c(this.c.hasMoreList(this.getAdapter().getCount()), true);
            return;
        }
        this.c(true, false);
    }

    public final void c(boolean z, boolean z1) {
        b b0 = this.b;
        if(b0 != null) {
            if(z) {
                if(!this.h) {
                    this.showFooterView();
                }
                this.b.showMoreView(z1);
                return;
            }
            if(this.d) {
                this.removeHeaderView(((View)b0));
                return;
            }
            this.hideFooterView();
        }
    }

    public final void d() {
        if(this.e) {
            return;
        }
        this.e = true;
        if(this.c != null) {
            b b0 = this.b;
            if(b0 != null) {
                if(this.f) {
                    b0.showErrorLoadingView();
                    new Handler().postDelayed(new e(this), 500L);
                }
                else {
                    b0.showLoadingBar();
                    this.c.more();
                }
            }
            this.f = false;
        }
    }

    public void endLoading() {
        this.b();
        this.e = false;
    }

    public boolean hasMore() {
        return this.c == null || this.getAdapter() == null ? false : this.c.hasMoreList(this.getAdapter().getCount());
    }

    public void hideFooterView() {
        b b0 = this.b;
        if(b0 != null && this.h && !this.d) {
            try {
                this.removeFooterView(((View)b0));
                this.h = false;
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
    }

    public boolean isLoading() {
        return this.e;
    }

    public void loadByScroll(int v) {
        int v3;
        if(v == 0 && this.getAdapter() != null && !this.f) {
            int v1 = this.getAdapter().getCount();
            if(this.c.hasMoreList(v1)) {
                if(this.d) {
                    int v2 = this.getFirstVisiblePosition();
                    v3 = this.getHeaderViewsCount() + v2;
                }
                else {
                    int v4 = this.getLastVisiblePosition();
                    v3 = Math.abs(v1 - (this.getFooterViewsCount() + v4));
                }
                if(v3 < 8) {
                    this.d();
                }
            }
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.d();
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
        AbsListView.OnScrollListener absListView$OnScrollListener0 = this.g;
        if(absListView$OnScrollListener0 != null) {
            absListView$OnScrollListener0.onScroll(absListView0, v, v1, v2);
        }
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScrollStateChanged(AbsListView absListView0, int v) {
        this.loadByScroll(v);
        AbsListView.OnScrollListener absListView$OnScrollListener0 = this.g;
        if(absListView$OnScrollListener0 != null) {
            absListView$OnScrollListener0.onScrollStateChanged(absListView0, v);
        }
    }

    @Override  // android.widget.ListView
    public void setAdapter(Adapter adapter0) {
        this.setAdapter(((ListAdapter)adapter0));
    }

    @Override  // android.widget.ListView
    public void setAdapter(ListAdapter listAdapter0) {
        super.setAdapter(listAdapter0);
        listAdapter0.registerDataSetObserver(new d(this));
        this.b();
    }

    public void setFooterView(b b0) {
        this.b = b0;
        b0.setOnclickListener(this);
        if(this.d) {
            this.addHeaderView(((View)this.b));
            return;
        }
        this.addFooterView(((View)this.b));
        this.h = true;
    }

    public void setMoreListListener(c c0) {
        this.c = c0;
    }

    @Override  // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener absListView$OnScrollListener0) {
        this.g = absListView$OnScrollListener0;
    }

    public void showErrorView() {
        this.f = true;
        this.e = false;
        if(this.b != null) {
            if(!this.h) {
                this.showFooterView();
            }
            this.b.showErrorView();
        }
    }

    public void showFooterView() {
        b b0 = this.b;
        if(b0 != null && !this.h && !this.d) {
            try {
                this.addFooterView(((View)b0));
                this.h = true;
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
    }
}

