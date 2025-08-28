package com.airbnb.lottie.parser.moshi;

import java.util.Comparator;

public final class d implements Comparator {
    public int compare(Comparable comparable0, Comparable comparable1) {
        return comparable0.compareTo(comparable1);
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((Comparable)object0), ((Comparable)object1));
    }
}

