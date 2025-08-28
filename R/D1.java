package r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import q.m;
import q.p;
import q.t;

public final class d1 extends H0 {
    public final int n;
    public final int o;
    public a1 p;
    public t q;

    public d1(Context context0, boolean z) {
        super(context0, z);
        if(1 == context0.getResources().getConfiguration().getLayoutDirection()) {
            this.n = 21;
            this.o = 22;
            return;
        }
        this.n = 22;
        this.o = 21;
    }

    public void clearSelection() {
        this.setSelection(-1);
    }

    @Override  // r.H0
    public boolean hasFocus() {
        return super.hasFocus();
    }

    @Override  // r.H0
    public boolean hasWindowFocus() {
        return super.hasWindowFocus();
    }

    @Override  // r.H0
    public boolean isFocused() {
        return super.isFocused();
    }

    @Override  // r.H0
    public boolean isInTouchMode() {
        return super.isInTouchMode();
    }

    @Override  // r.H0
    public int lookForSelectablePosition(int v, boolean z) {
        return super.lookForSelectablePosition(v, z);
    }

    @Override  // r.H0
    public int measureHeightOfChildrenCompat(int v, int v1, int v2, int v3, int v4) {
        return super.measureHeightOfChildrenCompat(v, v1, v2, v3, v4);
    }

    @Override  // r.H0
    public boolean onForwardedEvent(MotionEvent motionEvent0, int v) {
        return super.onForwardedEvent(motionEvent0, v);
    }

    @Override  // r.H0
    public boolean onHoverEvent(MotionEvent motionEvent0) {
        t t0;
        m m0;
        int v;
        if(this.p != null) {
            ListAdapter listAdapter0 = this.getAdapter();
            if(listAdapter0 instanceof HeaderViewListAdapter) {
                v = ((HeaderViewListAdapter)listAdapter0).getHeadersCount();
                m0 = (m)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter();
            }
            else {
                m0 = (m)listAdapter0;
                v = 0;
            }
            if(motionEvent0.getAction() == 10) {
                t0 = null;
            }
            else {
                int v1 = this.pointToPosition(((int)motionEvent0.getX()), ((int)motionEvent0.getY()));
                if(v1 == -1) {
                    t0 = null;
                }
                else {
                    int v2 = v1 - v;
                    t0 = v2 < 0 || v2 >= m0.getCount() ? null : m0.getItem(v2);
                }
            }
            t t1 = this.q;
            if(t1 != t0) {
                p p0 = m0.getAdapterMenu();
                if(t1 != null) {
                    this.p.onItemHoverExit(p0, t1);
                }
                this.q = t0;
                if(t0 != null) {
                    this.p.onItemHoverEnter(p0, t0);
                }
            }
        }
        return super.onHoverEvent(motionEvent0);
    }

    @Override  // android.widget.ListView
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        ListMenuItemView listMenuItemView0 = (ListMenuItemView)this.getSelectedView();
        if(listMenuItemView0 != null && v == this.n) {
            if(listMenuItemView0.isEnabled() && listMenuItemView0.getItemData().hasSubMenu()) {
                this.performItemClick(listMenuItemView0, this.getSelectedItemPosition(), this.getSelectedItemId());
            }
            return true;
        }
        if(listMenuItemView0 != null && v == this.o) {
            this.setSelection(-1);
            ListAdapter listAdapter0 = this.getAdapter();
            (listAdapter0 instanceof HeaderViewListAdapter ? ((m)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter()) : ((m)listAdapter0)).getAdapterMenu().close(false);
            return true;
        }
        return super.onKeyDown(v, keyEvent0);
    }

    @Override  // r.H0
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return super.onTouchEvent(motionEvent0);
    }

    public void setHoverListener(a1 a10) {
        this.p = a10;
    }

    @Override  // r.H0
    public void setSelector(Drawable drawable0) {
        super.setSelector(drawable0);
    }
}

