package Pd;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;

public abstract class g extends BaseAdapter implements WrapperListAdapter {
    public final ListAdapter b;

    public g(ListAdapter listAdapter0) {
        super();
        this.b = listAdapter0;
    }

    @Override  // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return this.b.areAllItemsEnabled();
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.b.getCount();
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.b.getItem(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return this.b.getItemId(v);
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int v) {
        return this.b.getItemViewType(v);
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        return this.b.getView(v, view0, viewGroup0);
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.b.getViewTypeCount();
    }

    @Override  // android.widget.WrapperListAdapter
    public ListAdapter getWrappedAdapter() {
        return this.b;
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return this.b.hasStableIds();
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override  // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int v) {
        return this.b.isEnabled(v);
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
        this.b.registerDataSetObserver(dataSetObserver0);
    }

    @Override  // android.widget.BaseAdapter, android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
        this.b.unregisterDataSetObserver(dataSetObserver0);
    }
}

