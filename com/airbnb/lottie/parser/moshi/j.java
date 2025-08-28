package com.airbnb.lottie.parser.moshi;

import java.util.AbstractSet;
import java.util.Iterator;

public final class j extends AbstractSet {
    public final LinkedHashTreeMap b;

    public j(LinkedHashTreeMap linkedHashTreeMap0) {
        this.b = linkedHashTreeMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override
    public Iterator iterator() {
        return new i(this.b);  // 初始化器: Lcom/airbnb/lottie/parser/moshi/k;-><init>(Lcom/airbnb/lottie/parser/moshi/LinkedHashTreeMap;)V
    }

    @Override
    public boolean remove(Object object0) {
        return this.b.removeInternalByKey(object0) != null;
    }

    @Override
    public int size() {
        return this.b.size;
    }
}

