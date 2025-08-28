package net.daum.android.cafe.widget.list;

import Gd.g;
import Gd.h;
import Gd.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.HeaderViewListAdapter;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.util.z0;

public class PullDownRefreshWrapper extends LinearLayout implements View.OnTouchListener {
    public h b;
    public AbsListView c;
    public g d;
    public int e;
    public final int f;
    public final int g;
    public float h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;

    public PullDownRefreshWrapper(Context context0) {
        super(context0);
        this.f = -1;
        this.g = -1;
        this.i = true;
        this.j = false;
        this.k = false;
        this.l = false;
        this.n = 30;
        this.a();
    }

    public PullDownRefreshWrapper(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.f = -1;
        this.g = -1;
        this.i = true;
        this.j = false;
        this.k = false;
        this.l = false;
        this.n = 30;
        this.a();
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.PullDownRefreshWrapper);
            this.f = typedArray0.getResourceId(b1.PullDownRefreshWrapper_listview, -1);
            this.g = typedArray0.getResourceId(b1.PullDownRefreshWrapper_header_layout, -1);
            typedArray0.recycle();
        }
    }

    public final void a() {
        this.setOrientation(1);
        this.m = 8;
        this.n = z0.convertDipToPx(this.getContext(), 30);
        this.e = ((WindowManager)this.getContext().getSystemService("window")).getDefaultDisplay().getHeight();
    }

    public final void b(int v) {
        AbsListView absListView0 = this.c;
        if(absListView0 != null) {
            Adapter adapter0 = absListView0.getAdapter();
            if(adapter0 instanceof HeaderViewListAdapter) {
                adapter0 = ((HeaderViewListAdapter)adapter0).getWrappedAdapter();
            }
            if(adapter0 instanceof AbsListView.OnScrollListener) {
                ((AbsListView.OnScrollListener)adapter0).onScrollStateChanged(this.c, v);
            }
        }
    }

    public void cancel() {
        this.j = false;
    }

    public void endLoading() {
        this.b(0);
        this.setHeaderViewHeight(0);
        this.l = false;
        this.d.onUpdated();
    }

    public View getHeaderView() {
        return (View)this.d;
    }

    public boolean isUpdating() {
        return this.l;
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        int v = this.f;
        if(v > 0) {
            this.setListView(((AbsListView)this.findViewById(v)));
        }
        if(this.g > 0) {
            this.setHeaderView(((g)View.inflate(this.getContext(), this.g, null)));
        }
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        if(this.i && !this.l && motionEvent0.getAction() == 0) {
            int v = this.c.getFirstVisiblePosition();
            View view0 = this.c.getChildAt(v);
            if(view0 != null && (v == 0 && ((float)view0.getTop()) >= 0.0f)) {
                this.j = true;
                this.h = motionEvent0.getRawY();
            }
        }
        return false;
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        if(this.i && !this.l) {
            int v = motionEvent0.getAction();
            if(v == 1) {
                this.h = 0.0f;
                ViewGroup.LayoutParams viewGroup$LayoutParams1 = this.getHeaderView().getLayoutParams();
                if(this.k) {
                    motionEvent0.setAction(3);
                    if(this.j) {
                        this.c.dispatchTouchEvent(motionEvent0);
                        int v6 = this.n;
                        if(viewGroup$LayoutParams1.height > v6) {
                            viewGroup$LayoutParams1.height = v6;
                            this.getHeaderView().setLayoutParams(viewGroup$LayoutParams1);
                            this.j = false;
                            this.k = false;
                            this.l = true;
                            this.d.onLoading();
                            h h0 = this.b;
                            if(h0 != null) {
                                h0.refresh();
                            }
                            return true;
                        }
                        viewGroup$LayoutParams1.height = 0;
                    }
                }
                else {
                    viewGroup$LayoutParams1.height = 0;
                }
                this.j = false;
                this.k = false;
                this.getHeaderView().setLayoutParams(viewGroup$LayoutParams1);
            }
            else {
                switch(v) {
                    case 2: {
                        goto label_8;
                    }
                    case 3: {
                        this.j = false;
                        this.k = false;
                        return false;
                    }
                }
                return false;
            label_8:
                if(this.j) {
                    int v1 = (int)(motionEvent0.getRawY() - this.h);
                    if(this.k) {
                        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getHeaderView().getLayoutParams();
                        if(v1 >= 0) {
                            float f = -((float)(this.e / 6));
                            float f1 = ((float)v1) / ((float)this.e);
                            float f2 = 1.0f;
                            int v2 = (int)((f1 - 2.0f) * (f * f1) + 1.0f);
                            g g0 = this.d;
                            int v3 = this.n;
                            if(v2 < v3) {
                                f2 = ((float)v2) / ((float)v3);
                            }
                            g0.onTouch(f2);
                            int v4 = viewGroup$LayoutParams0.height;
                            int v5 = this.n;
                            if(v4 < v5 && v2 >= v5) {
                                this.d.onUpdateEnable();
                            }
                            else if(v4 > v5 && v2 <= v5) {
                                this.d.onUpdateDisable();
                            }
                            viewGroup$LayoutParams0.height = v2;
                            this.getHeaderView().setLayoutParams(viewGroup$LayoutParams0);
                            this.b(1);
                            return true;
                        }
                        viewGroup$LayoutParams0.height = 0;
                        this.getHeaderView().setLayoutParams(viewGroup$LayoutParams0);
                        return true;
                    }
                    if(v1 > this.m) {
                        this.c.scrollBy(0, 0);
                        this.h += (float)this.m;
                        this.k = true;
                        this.c.dispatchTouchEvent(motionEvent0);
                        motionEvent0.setAction(3);
                        this.c.onTouchEvent(motionEvent0);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        this.i = z;
    }

    public void setHeaderView(g g0) {
        this.d = g0;
        this.n = g0.getGap();
        this.addView(((View)g0), 0, new LinearLayout.LayoutParams(-1, 0));
    }

    public void setHeaderViewHeight(int v) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getHeaderView().getLayoutParams();
        viewGroup$LayoutParams0.height = v;
        this.getHeaderView().setLayoutParams(viewGroup$LayoutParams0);
    }

    public void setListView(AbsListView absListView0) {
        this.c = absListView0;
        absListView0.setOnTouchListener(this);
    }

    public void setOuterHeaderView(g g0) {
        this.d = g0;
        this.n = g0.getGap();
    }

    public void setPullDownRefreshListListener(h h0) {
        this.b = h0;
    }

    public void setPullDownRefreshListSubListener(i i0) {
    }
}

