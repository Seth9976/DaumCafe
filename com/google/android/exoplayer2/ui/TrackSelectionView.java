package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride;
import com.google.android.exoplayer2.trackselection.o;
import f4.d;
import f4.p;
import f4.u;
import f4.v;
import f4.w;
import j4.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TrackSelectionView extends LinearLayout {
    public final int b;
    public final LayoutInflater c;
    public final CheckedTextView d;
    public final CheckedTextView e;
    public final v f;
    public final SparseArray g;
    public boolean h;
    public boolean i;
    public u j;
    public CheckedTextView[][] k;
    public o l;
    public int m;
    public TrackGroupArray n;
    public boolean o;

    public TrackSelectionView(Context context0) {
        this(context0, null);
    }

    public TrackSelectionView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public TrackSelectionView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.setOrientation(1);
        this.g = new SparseArray();
        this.setSaveFromParentEnabled(false);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(new int[]{0x101030E});
        int v1 = typedArray0.getResourceId(0, 0);
        this.b = v1;
        typedArray0.recycle();
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        this.c = layoutInflater0;
        v v2 = new v(this);
        this.f = v2;
        this.j = new d(this.getResources());
        this.n = TrackGroupArray.EMPTY;
        CheckedTextView checkedTextView0 = (CheckedTextView)layoutInflater0.inflate(0x109000F, this, false);
        this.d = checkedTextView0;
        checkedTextView0.setBackgroundResource(v1);
        checkedTextView0.setText(p.exo_track_selection_none);
        checkedTextView0.setEnabled(false);
        checkedTextView0.setFocusable(true);
        checkedTextView0.setOnClickListener(v2);
        checkedTextView0.setVisibility(8);
        this.addView(checkedTextView0);
        this.addView(layoutInflater0.inflate(f4.o.exo_list_divider, this, false));
        CheckedTextView checkedTextView1 = (CheckedTextView)layoutInflater0.inflate(0x109000F, this, false);
        this.e = checkedTextView1;
        checkedTextView1.setBackgroundResource(v1);
        checkedTextView1.setText(p.exo_track_selection_auto);
        checkedTextView1.setEnabled(false);
        checkedTextView1.setFocusable(true);
        checkedTextView1.setOnClickListener(v2);
        this.addView(checkedTextView1);
    }

    public final boolean b(int v) {
        return this.h && this.n.get(v).length > 1 && this.l.getAdaptiveSupport(this.m, v, false) != 0;
    }

    public final void c() {
        this.d.setChecked(this.o);
        SparseArray sparseArray0 = this.g;
        this.e.setChecked(!this.o && sparseArray0.size() == 0);
        for(int v = 0; v < this.k.length; ++v) {
            DefaultTrackSelector.SelectionOverride defaultTrackSelector$SelectionOverride0 = (DefaultTrackSelector.SelectionOverride)sparseArray0.get(v);
            for(int v1 = 0; true; ++v1) {
                CheckedTextView[] arr_checkedTextView = this.k[v];
                if(v1 >= arr_checkedTextView.length) {
                    break;
                }
                arr_checkedTextView[v1].setChecked(defaultTrackSelector$SelectionOverride0 != null && defaultTrackSelector$SelectionOverride0.containsTrack(v1));
            }
        }
    }

    public final void d() {
        for(int v = this.getChildCount() - 1; v >= 3; --v) {
            this.removeViewAt(v);
        }
        CheckedTextView checkedTextView0 = this.e;
        CheckedTextView checkedTextView1 = this.d;
        if(this.l == null) {
            checkedTextView1.setEnabled(false);
            checkedTextView0.setEnabled(false);
            return;
        }
        checkedTextView1.setEnabled(true);
        checkedTextView0.setEnabled(true);
        TrackGroupArray trackGroupArray0 = this.l.getTrackGroups(this.m);
        this.n = trackGroupArray0;
        this.k = new CheckedTextView[trackGroupArray0.length][];
        boolean z = this.i && trackGroupArray0.length > 1;
        for(int v1 = 0; true; ++v1) {
            TrackGroupArray trackGroupArray1 = this.n;
            if(v1 >= trackGroupArray1.length) {
                break;
            }
            TrackGroup trackGroup0 = trackGroupArray1.get(v1);
            boolean z1 = this.b(v1);
            this.k[v1] = new CheckedTextView[trackGroup0.length];
            for(int v2 = 0; v2 < trackGroup0.length; ++v2) {
                LayoutInflater layoutInflater0 = this.c;
                if(v2 == 0) {
                    this.addView(layoutInflater0.inflate(f4.o.exo_list_divider, this, false));
                }
                CheckedTextView checkedTextView2 = (CheckedTextView)layoutInflater0.inflate((z1 || z ? 0x1090010 : 0x109000F), this, false);
                checkedTextView2.setBackgroundResource(this.b);
                checkedTextView2.setText(((d)this.j).getTrackName(trackGroup0.getFormat(v2)));
                if(this.l.getTrackSupport(this.m, v1, v2) == 4) {
                    checkedTextView2.setFocusable(true);
                    checkedTextView2.setTag(Pair.create(v1, v2));
                    checkedTextView2.setOnClickListener(this.f);
                }
                else {
                    checkedTextView2.setFocusable(false);
                    checkedTextView2.setEnabled(false);
                }
                this.k[v1][v2] = checkedTextView2;
                this.addView(checkedTextView2);
            }
        }
        this.c();
    }

    public boolean getIsDisabled() {
        return this.o;
    }

    public List getOverrides() {
        SparseArray sparseArray0 = this.g;
        List list0 = new ArrayList(sparseArray0.size());
        for(int v = 0; v < sparseArray0.size(); ++v) {
            ((ArrayList)list0).add(sparseArray0.valueAt(v));
        }
        return list0;
    }

    public void init(o o0, int v, boolean z, List list0, w w0) {
        this.l = o0;
        this.m = v;
        this.o = z;
        int v1 = this.i ? list0.size() : Math.min(list0.size(), 1);
        for(int v2 = 0; v2 < v1; ++v2) {
            DefaultTrackSelector.SelectionOverride defaultTrackSelector$SelectionOverride0 = (DefaultTrackSelector.SelectionOverride)list0.get(v2);
            this.g.put(defaultTrackSelector$SelectionOverride0.groupIndex, defaultTrackSelector$SelectionOverride0);
        }
        this.d();
    }

    private void onClick(View view0) {
        SparseArray sparseArray0 = this.g;
        if(view0 == this.d) {
            this.o = true;
            sparseArray0.clear();
        }
        else if(view0 == this.e) {
            this.o = false;
            sparseArray0.clear();
        }
        else {
            this.o = false;
            Pair pair0 = (Pair)view0.getTag();
            int v1 = (int)(((Integer)pair0.first));
            int v2 = (int)(((Integer)pair0.second));
            DefaultTrackSelector.SelectionOverride defaultTrackSelector$SelectionOverride0 = (DefaultTrackSelector.SelectionOverride)sparseArray0.get(v1);
            a.checkNotNull(this.l);
            if(defaultTrackSelector$SelectionOverride0 == null) {
                if(!this.i && sparseArray0.size() > 0) {
                    sparseArray0.clear();
                }
                sparseArray0.put(v1, new DefaultTrackSelector.SelectionOverride(v1, new int[]{v2}));
            }
            else {
                int v3 = defaultTrackSelector$SelectionOverride0.length;
                int[] arr_v = defaultTrackSelector$SelectionOverride0.tracks;
                boolean z = ((CheckedTextView)view0).isChecked();
                boolean z1 = this.b(v1);
                if(!z || !z1 && (!this.i || this.n.length <= 1)) {
                    if(!z) {
                        if(z1) {
                            int[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + 1);
                            arr_v2[arr_v2.length - 1] = v2;
                            sparseArray0.put(v1, new DefaultTrackSelector.SelectionOverride(v1, arr_v2));
                        }
                        else {
                            sparseArray0.put(v1, new DefaultTrackSelector.SelectionOverride(v1, new int[]{v2}));
                        }
                    }
                }
                else if(v3 == 1) {
                    sparseArray0.remove(v1);
                }
                else {
                    int[] arr_v1 = new int[arr_v.length - 1];
                    int v4 = 0;
                    for(int v = 0; v < arr_v.length; ++v) {
                        int v5 = arr_v[v];
                        if(v5 != v2) {
                            arr_v1[v4] = v5;
                            ++v4;
                        }
                    }
                    sparseArray0.put(v1, new DefaultTrackSelector.SelectionOverride(v1, arr_v1));
                }
            }
        }
        this.c();
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if(this.h != z) {
            this.h = z;
            this.d();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if(this.i != z) {
            this.i = z;
            if(!z) {
                SparseArray sparseArray0 = this.g;
                if(sparseArray0.size() > 1) {
                    for(int v = sparseArray0.size() - 1; v > 0; --v) {
                        sparseArray0.remove(v);
                    }
                }
            }
            this.d();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.d.setVisibility((z ? 0 : 8));
    }

    public void setTrackNameProvider(u u0) {
        this.j = (u)a.checkNotNull(u0);
        this.d();
    }
}

