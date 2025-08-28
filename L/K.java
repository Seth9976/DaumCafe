package l;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import androidx.appcompat.app.AlertController.RecycleListView;

public final class k extends CursorAdapter {
    public final int b;
    public final int c;
    public final AlertController.RecycleListView d;
    public final r e;
    public final o f;

    public k(o o0, Context context0, Cursor cursor0, AlertController.RecycleListView alertController$RecycleListView0, r r0) {
        this.f = o0;
        this.d = alertController$RecycleListView0;
        this.e = r0;
        super(context0, cursor0, false);
        Cursor cursor1 = this.getCursor();
        this.b = cursor1.getColumnIndexOrThrow(o0.mLabelColumn);
        this.c = cursor1.getColumnIndexOrThrow(o0.mIsCheckedColumn);
    }

    @Override  // android.widget.CursorAdapter
    public void bindView(View view0, Context context0, Cursor cursor0) {
        ((CheckedTextView)view0.findViewById(0x1020014)).setText(cursor0.getString(this.b));
        int v = cursor0.getPosition();
        boolean z = cursor0.getInt(this.c) == 1;
        this.d.setItemChecked(v, z);
    }

    @Override  // android.widget.CursorAdapter
    public View newView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
        return this.f.mInflater.inflate(this.e.M, viewGroup0, false);
    }
}

