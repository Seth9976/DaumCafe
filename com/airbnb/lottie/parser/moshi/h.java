package com.airbnb.lottie.parser.moshi;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

public final class h extends AbstractSet {
    public final LinkedHashTreeMap b;

    public h(LinkedHashTreeMap linkedHashTreeMap0) {
        this.b = linkedHashTreeMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Map.Entry && this.b.findByEntry(((Map.Entry)object0)) != null;
    }

    @Override
    public Iterator iterator() {
        return new g(this.b);  // 初始化器: Lcom/airbnb/lottie/parser/moshi/k;-><init>(Lcom/airbnb/lottie/parser/moshi/LinkedHashTreeMap;)V
    }

    @Override
    public boolean remove(Object object0) {
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        LinkedHashTreeMap linkedHashTreeMap0 = this.b;
        l l0 = linkedHashTreeMap0.findByEntry(((Map.Entry)object0));
        if(l0 == null) {
            return false;
        }
        linkedHashTreeMap0.removeInternal(l0, true);
        return true;
    }

    @Override
    public int size() {
        return this.b.size;
    }
}

