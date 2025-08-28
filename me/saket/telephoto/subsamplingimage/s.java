package me.saket.telephoto.subsamplingimage;

import M7.e;
import java.util.Comparator;
import me.saket.telephoto.subsamplingimage.internal.m;
import me.saket.telephoto.subsamplingimage.internal.n;
import me.saket.telephoto.zoomable.o;

public final class s implements Comparator {
    public final o b;

    public s(o o0) {
        this.b = o0;
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(Boolean.valueOf(n.contains-MZcJ67o(((m)object1).getBounds(), this.b.getCentroid-_m7T9-E())), Boolean.valueOf(n.contains-MZcJ67o(((m)object0).getBounds(), this.b.getCentroid-_m7T9-E())));
    }
}

