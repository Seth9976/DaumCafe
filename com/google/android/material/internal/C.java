package com.google.android.material.internal;

import a5.g;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class c {
    public final HashMap a;
    public final HashSet b;
    public b c;
    public boolean d;
    public boolean e;

    public c() {
        super();
        this.a = new HashMap();
        this.b = new HashSet();
    }

    public final boolean a(u u0) {
        int v = u0.getId();
        HashSet hashSet0 = this.b;
        if(hashSet0.contains(v)) {
            return false;
        }
        Integer integer0 = this.getSingleCheckedId();
        u u1 = (u)this.a.get(integer0);
        if(u1 != null) {
            this.c(u1, false);
        }
        boolean z = hashSet0.add(v);
        if(!u0.isChecked()) {
            u0.setChecked(true);
        }
        return z;
    }

    public void addCheckable(u u0) {
        Integer integer0 = u0.getId();
        this.a.put(integer0, u0);
        if(u0.isChecked()) {
            this.a(u0);
        }
        u0.setInternalOnCheckedChangeListener(new a(this));
    }

    public final void b() {
        b b0 = this.c;
        if(b0 != null) {
            ((g)b0).onCheckedStateChanged(this.getCheckedIds());
        }
    }

    public final boolean c(u u0, boolean z) {
        int v = u0.getId();
        HashSet hashSet0 = this.b;
        if(!hashSet0.contains(v)) {
            return false;
        }
        if(z && hashSet0.size() == 1 && hashSet0.contains(v)) {
            u0.setChecked(true);
            return false;
        }
        boolean z1 = hashSet0.remove(v);
        if(u0.isChecked()) {
            u0.setChecked(false);
        }
        return z1;
    }

    public void check(int v) {
        u u0 = (u)this.a.get(v);
        if(u0 == null) {
            return;
        }
        if(this.a(u0)) {
            this.b();
        }
    }

    public void clearCheck() {
        boolean z = this.b.isEmpty();
        for(Object object0: this.a.values()) {
            this.c(((u)object0), false);
        }
        if(!z) {
            this.b();
        }
    }

    public Set getCheckedIds() {
        return new HashSet(this.b);
    }

    public List getCheckedIdsSortedByChildOrder(ViewGroup viewGroup0) {
        Set set0 = this.getCheckedIds();
        List list0 = new ArrayList();
        for(int v = 0; v < viewGroup0.getChildCount(); ++v) {
            View view0 = viewGroup0.getChildAt(v);
            if(view0 instanceof u && set0.contains(view0.getId())) {
                ((ArrayList)list0).add(view0.getId());
            }
        }
        return list0;
    }

    public int getSingleCheckedId() {
        if(this.d) {
            HashSet hashSet0 = this.b;
            if(!hashSet0.isEmpty()) {
                return hashSet0.iterator().next();
            }
        }
        return -1;
    }

    public boolean isSelectionRequired() {
        return this.e;
    }

    public boolean isSingleSelection() {
        return this.d;
    }

    public void removeCheckable(u u0) {
        u0.setInternalOnCheckedChangeListener(null);
        Integer integer0 = u0.getId();
        this.a.remove(integer0);
        Integer integer1 = u0.getId();
        this.b.remove(integer1);
    }

    public void setOnCheckedStateChangeListener(b b0) {
        this.c = b0;
    }

    public void setSelectionRequired(boolean z) {
        this.e = z;
    }

    public void setSingleSelection(boolean z) {
        if(this.d != z) {
            this.d = z;
            this.clearCheck();
        }
    }

    public void uncheck(int v) {
        u u0 = (u)this.a.get(v);
        if(u0 == null) {
            return;
        }
        if(this.c(u0, this.e)) {
            this.b();
        }
    }
}

