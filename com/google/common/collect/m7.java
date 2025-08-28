package com.google.common.collect;

public final class m7 extends q5 {
    public final q7 b;
    public final TreeMultiset c;

    public m7(TreeMultiset treeMultiset0, q7 q70) {
        this.c = treeMultiset0;
        this.b = q70;
        super();
    }

    @Override  // com.google.common.collect.q5
    public int getCount() {
        int v = this.b.b;
        return v == 0 ? this.c.count(this.getElement()) : v;
    }

    @Override  // com.google.common.collect.q5
    public Object getElement() {
        return this.b.a;
    }
}

