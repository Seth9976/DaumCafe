package q;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;

public abstract class z implements AdapterView.OnItemClickListener, D, H {
    public Rect b;

    public static int a(ListAdapter listAdapter0, Context context0, int v) {
        int v2 = listAdapter0.getCount();
        int v3 = 0;
        int v4 = 0;
        FrameLayout frameLayout0 = null;
        View view0 = null;
        for(int v1 = 0; v1 < v2; ++v1) {
            int v5 = listAdapter0.getItemViewType(v1);
            if(v5 != v4) {
                view0 = null;
                v4 = v5;
            }
            if(frameLayout0 == null) {
                frameLayout0 = new FrameLayout(context0);
            }
            view0 = listAdapter0.getView(v1, view0, frameLayout0);
            view0.measure(0, 0);
            int v6 = view0.getMeasuredWidth();
            if(v6 >= v) {
                return v;
            }
            if(v6 > v3) {
                v3 = v6;
            }
        }
        return v3;
    }

    public abstract void addMenu(p arg1);

    @Override  // q.D
    public boolean collapseItemActionView(p p0, t t0) {
        return false;
    }

    @Override  // q.H
    public abstract void dismiss();

    @Override  // q.D
    public boolean expandItemActionView(p p0, t t0) {
        return false;
    }

    @Override  // q.D
    public abstract boolean flagActionItems();

    public Rect getEpicenterBounds() {
        return this.b;
    }

    @Override  // q.D
    public int getId() {
        return 0;
    }

    @Override  // q.H
    public abstract ListView getListView();

    @Override  // q.D
    public F getMenuView(ViewGroup viewGroup0) {
        throw new UnsupportedOperationException("MenuPopups manage their own views");
    }

    @Override  // q.D
    public void initForMenu(Context context0, p p0) {
    }

    @Override  // q.H
    public abstract boolean isShowing();

    @Override  // q.D
    public abstract void onCloseMenu(p arg1, boolean arg2);

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        ListAdapter listAdapter0 = (ListAdapter)adapterView0.getAdapter();
        (listAdapter0 instanceof HeaderViewListAdapter ? ((m)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter()) : ((m)listAdapter0)).b.performItemAction(((MenuItem)listAdapter0.getItem(v)), this, (this instanceof j ? 4 : 0));
    }

    @Override  // q.D
    public abstract void onRestoreInstanceState(Parcelable arg1);

    @Override  // q.D
    public abstract Parcelable onSaveInstanceState();

    @Override  // q.D
    public abstract boolean onSubMenuSelected(L arg1);

    public abstract void setAnchorView(View arg1);

    @Override  // q.D
    public abstract void setCallback(C arg1);

    public void setEpicenterBounds(Rect rect0) {
        this.b = rect0;
    }

    public abstract void setForceShowIcon(boolean arg1);

    public abstract void setGravity(int arg1);

    public abstract void setHorizontalOffset(int arg1);

    public abstract void setOnDismissListener(PopupWindow.OnDismissListener arg1);

    public abstract void setShowTitle(boolean arg1);

    public abstract void setVerticalOffset(int arg1);

    @Override  // q.H
    public abstract void show();

    @Override  // q.D
    public abstract void updateMenuView(boolean arg1);
}

