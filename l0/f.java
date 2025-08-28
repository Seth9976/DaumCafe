package L0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class f extends c {
    public int k;
    public int l;
    public final LayoutInflater m;

    @Deprecated
    public f(Context context0, int v, Cursor cursor0) {
        super(context0, cursor0);
        this.l = v;
        this.k = v;
        this.m = (LayoutInflater)context0.getSystemService("layout_inflater");
    }

    public f(Context context0, int v, Cursor cursor0, int v1) {
        super(context0, cursor0, v1);
        this.l = v;
        this.k = v;
        this.m = (LayoutInflater)context0.getSystemService("layout_inflater");
    }

    @Deprecated
    public f(Context context0, int v, Cursor cursor0, boolean z) {
        super(context0, cursor0, z);
        this.l = v;
        this.k = v;
        this.m = (LayoutInflater)context0.getSystemService("layout_inflater");
    }

    @Override  // L0.c
    public View newDropDownView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
        return this.m.inflate(this.l, viewGroup0, false);
    }

    @Override  // L0.c
    public View newView(Context context0, Cursor cursor0, ViewGroup viewGroup0) {
        return this.m.inflate(this.k, viewGroup0, false);
    }

    public void setDropDownViewResource(int v) {
        this.l = v;
    }

    public void setViewResource(int v) {
        this.k = v;
    }
}

