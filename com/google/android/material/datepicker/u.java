package com.google.android.material.datepicker;

public final class u extends B {
    public final v a;

    public u(v v0) {
        this.a = v0;
        super();
    }

    @Override  // com.google.android.material.datepicker.B
    public void onIncompleteSelectionChanged() {
        for(Object object0: this.a.b) {
            ((B)object0).onIncompleteSelectionChanged();
        }
    }

    @Override  // com.google.android.material.datepicker.B
    public void onSelectionChanged(Object object0) {
        for(Object object1: this.a.b) {
            ((B)object1).onSelectionChanged(object0);
        }
    }
}

