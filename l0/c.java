package L0;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;

public abstract class c extends BaseAdapter implements d, Filterable {
    @Deprecated
    public static final int FLAG_AUTO_REQUERY = 1;
    public static final int FLAG_REGISTER_CONTENT_OBSERVER = 2;
    public boolean b;
    public boolean c;
    public Cursor d;
    public Context e;
    public int f;
    public a g;
    public b h;
    public e i;
    public FilterQueryProvider j;

    @Deprecated
    public c(Context context0, Cursor cursor0) {
        super();
        this.a(context0, cursor0, 1);
    }

    public c(Context context0, Cursor cursor0, int v) {
        super();
        this.a(context0, cursor0, v);
    }

    public c(Context context0, Cursor cursor0, boolean z) {
        super();
        this.a(context0, cursor0, (z ? 1 : 2));
    }

    public final void a(Context context0, Cursor cursor0, int v) {
        boolean z = true;
        if((v & 1) == 1) {
            v |= 2;
            this.c = true;
        }
        else {
            this.c = false;
        }
        if(cursor0 == null) {
            z = false;
        }
        this.d = cursor0;
        this.b = z;
        this.e = context0;
        this.f = z ? cursor0.getColumnIndexOrThrow("_id") : -1;
        if((v & 2) == 2) {
            this.g = new a(this);
            this.h = new b(this);
        }
        else {
            this.g = null;
            this.h = null;
        }
        if(z) {
            a a0 = this.g;
            if(a0 != null) {
                cursor0.registerContentObserver(a0);
            }
            b b0 = this.h;
            if(b0 != null) {
                cursor0.registerDataSetObserver(b0);
            }
        }
    }

    public abstract void bindView(View arg1, Context arg2, Cursor arg3);

    @Override  // L0.d
    public void changeCursor(Cursor cursor0) {
        Cursor cursor1 = this.swapCursor(cursor0);
        if(cursor1 != null) {
            cursor1.close();
        }
    }

    @Override  // L0.d
    public CharSequence convertToString(Cursor cursor0) {
        return cursor0 == null ? "" : cursor0.toString();
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        if(this.b) {
            return this.d == null ? 0 : this.d.getCount();
        }
        return 0;
    }

    @Override  // L0.d
    public Cursor getCursor() {
        return this.d;
    }

    @Override  // android.widget.BaseAdapter
    public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
        if(this.b) {
            this.d.moveToPosition(v);
            if(view0 == null) {
                view0 = this.newDropDownView(this.e, this.d, viewGroup0);
            }
            this.bindView(view0, this.e, this.d);
            return view0;
        }
        return null;
    }

    @Override  // android.widget.Filterable
    public Filter getFilter() {
        if(this.i == null) {
            e e0 = new e();  // 初始化器: Landroid/widget/Filter;-><init>()V
            e0.a = this;
            this.i = e0;
        }
        return this.i;
    }

    public FilterQueryProvider getFilterQueryProvider() {
        return this.j;
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        if(this.b) {
            Cursor cursor0 = this.d;
            if(cursor0 != null) {
                cursor0.moveToPosition(v);
                return this.d;
            }
        }
        return null;
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return !this.b || (this.d == null || !this.d.moveToPosition(v)) ? 0L : this.d.getLong(this.f);
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        if(!this.b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if(!this.d.moveToPosition(v)) {
            throw new IllegalStateException("couldn\'t move cursor to position " + v);
        }
        if(view0 == null) {
            view0 = this.newView(this.e, this.d, viewGroup0);
        }
        this.bindView(view0, this.e, this.d);
        return view0;
    }

    @Override  // android.widget.BaseAdapter
    public boolean hasStableIds() {
        return true;
    }

    public View newDropDownView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
        return this.newView(context0, cursor0, viewGroup0);
    }

    public abstract View newView(Context arg1, Cursor arg2, ViewGroup arg3);

    @Override  // L0.d
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence0) {
        return this.j == null ? this.d : this.j.runQuery(charSequence0);
    }

    public void setFilterQueryProvider(FilterQueryProvider filterQueryProvider0) {
        this.j = filterQueryProvider0;
    }

    public Cursor swapCursor(Cursor cursor0) {
        Cursor cursor1 = this.d;
        if(cursor0 == cursor1) {
            return null;
        }
        if(cursor1 != null) {
            a a0 = this.g;
            if(a0 != null) {
                cursor1.unregisterContentObserver(a0);
            }
            b b0 = this.h;
            if(b0 != null) {
                cursor1.unregisterDataSetObserver(b0);
            }
        }
        this.d = cursor0;
        if(cursor0 != null) {
            a a1 = this.g;
            if(a1 != null) {
                cursor0.registerContentObserver(a1);
            }
            b b1 = this.h;
            if(b1 != null) {
                cursor0.registerDataSetObserver(b1);
            }
            this.f = cursor0.getColumnIndexOrThrow("_id");
            this.b = true;
            this.notifyDataSetChanged();
            return cursor1;
        }
        this.f = -1;
        this.b = false;
        this.notifyDataSetInvalidated();
        return cursor1;
    }
}

