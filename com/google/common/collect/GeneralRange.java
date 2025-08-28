package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Comparator;

final class GeneralRange implements Serializable {
    private final Comparator comparator;
    private final boolean hasLowerBound;
    private final boolean hasUpperBound;
    private final BoundType lowerBoundType;
    private final Object lowerEndpoint;
    private transient GeneralRange reverse;
    private final BoundType upperBoundType;
    private final Object upperEndpoint;

    private GeneralRange(Comparator comparator0, boolean z, Object object0, BoundType boundType0, boolean z1, Object object1, BoundType boundType1) {
        super();
        this.comparator = (Comparator)j0.checkNotNull(comparator0);
        this.hasLowerBound = z;
        this.hasUpperBound = z1;
        this.lowerEndpoint = object0;
        this.lowerBoundType = (BoundType)j0.checkNotNull(boundType0);
        this.upperEndpoint = object1;
        this.upperBoundType = (BoundType)j0.checkNotNull(boundType1);
        if(z) {
            comparator0.compare(object0, object0);
        }
        if(z1) {
            comparator0.compare(object1, object1);
        }
        if(z && z1) {
            int v = comparator0.compare(object0, object1);
            boolean z2 = false;
            j0.checkArgument(v <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", object0, object1);
            if(v == 0) {
                if(boundType0 != BoundType.OPEN || boundType1 != BoundType.OPEN) {
                    z2 = true;
                }
                j0.checkArgument(z2);
            }
        }
    }

    public static GeneralRange all(Comparator comparator0) {
        return new GeneralRange(comparator0, false, null, BoundType.OPEN, false, null, BoundType.OPEN);
    }

    public Comparator comparator() {
        return this.comparator;
    }

    // 去混淆评级： 低(20)
    public boolean contains(Object object0) {
        return !this.tooLow(object0) && !this.tooHigh(object0);
    }

    public static GeneralRange downTo(Comparator comparator0, Object object0, BoundType boundType0) {
        return new GeneralRange(comparator0, true, object0, boundType0, false, null, BoundType.OPEN);
    }

    // 去混淆评级： 中等(60)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof GeneralRange && this.comparator.equals(((GeneralRange)object0).comparator) && this.hasLowerBound == ((GeneralRange)object0).hasLowerBound && this.hasUpperBound == ((GeneralRange)object0).hasUpperBound && this.getLowerBoundType().equals(((GeneralRange)object0).getLowerBoundType()) && this.getUpperBoundType().equals(((GeneralRange)object0).getUpperBoundType()) && d0.equal(this.getLowerEndpoint(), ((GeneralRange)object0).getLowerEndpoint()) && d0.equal(this.getUpperEndpoint(), ((GeneralRange)object0).getUpperEndpoint());
    }

    public static GeneralRange from(Range range0) {
        Comparable comparable0 = null;
        Comparable comparable1 = range0.hasLowerBound() ? range0.lowerEndpoint() : null;
        BoundType boundType0 = range0.hasLowerBound() ? range0.lowerBoundType() : BoundType.OPEN;
        if(range0.hasUpperBound()) {
            comparable0 = range0.upperEndpoint();
        }
        return range0.hasUpperBound() ? new GeneralRange(H5.natural(), range0.hasLowerBound(), comparable1, boundType0, range0.hasUpperBound(), comparable0, range0.upperBoundType()) : new GeneralRange(H5.natural(), range0.hasLowerBound(), comparable1, boundType0, range0.hasUpperBound(), comparable0, BoundType.OPEN);
    }

    public BoundType getLowerBoundType() {
        return this.lowerBoundType;
    }

    public Object getLowerEndpoint() {
        return this.lowerEndpoint;
    }

    public BoundType getUpperBoundType() {
        return this.upperBoundType;
    }

    public Object getUpperEndpoint() {
        return this.upperEndpoint;
    }

    public boolean hasLowerBound() {
        return this.hasLowerBound;
    }

    public boolean hasUpperBound() {
        return this.hasUpperBound;
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.comparator, this.getLowerEndpoint(), this.getLowerBoundType(), this.getUpperEndpoint(), this.getUpperBoundType()});
    }

    public GeneralRange intersect(GeneralRange generalRange0) {
        j0.checkNotNull(generalRange0);
        j0.checkArgument(this.comparator.equals(generalRange0.comparator));
        boolean z = this.hasLowerBound;
        Object object0 = this.getLowerEndpoint();
        BoundType boundType0 = this.getLowerBoundType();
        if(!this.hasLowerBound()) {
            z = generalRange0.hasLowerBound;
            object0 = generalRange0.getLowerEndpoint();
            boundType0 = generalRange0.getLowerBoundType();
        }
        else if(generalRange0.hasLowerBound()) {
            int v = this.comparator.compare(this.getLowerEndpoint(), generalRange0.getLowerEndpoint());
            if(v < 0 || v == 0 && generalRange0.getLowerBoundType() == BoundType.OPEN) {
                object0 = generalRange0.getLowerEndpoint();
                boundType0 = generalRange0.getLowerBoundType();
            }
        }
        boolean z1 = this.hasUpperBound;
        Object object1 = this.getUpperEndpoint();
        BoundType boundType1 = this.getUpperBoundType();
        if(!this.hasUpperBound()) {
            z1 = generalRange0.hasUpperBound;
            object1 = generalRange0.getUpperEndpoint();
            boundType1 = generalRange0.getUpperBoundType();
        }
        else if(generalRange0.hasUpperBound()) {
            int v1 = this.comparator.compare(this.getUpperEndpoint(), generalRange0.getUpperEndpoint());
            if(v1 > 0 || v1 == 0 && generalRange0.getUpperBoundType() == BoundType.OPEN) {
                object1 = generalRange0.getUpperEndpoint();
                boundType1 = generalRange0.getUpperBoundType();
            }
        }
        if(z && z1) {
            int v2 = this.comparator.compare(object0, object1);
            return v2 <= 0 && (v2 != 0 || (boundType0 != BoundType.OPEN || boundType1 != BoundType.OPEN)) ? new GeneralRange(this.comparator, z, object0, boundType0, z1, object1, boundType1) : new GeneralRange(this.comparator, z, object1, BoundType.OPEN, z1, object1, BoundType.CLOSED);
        }
        return new GeneralRange(this.comparator, z, object0, boundType0, z1, object1, boundType1);
    }

    // 去混淆评级： 低(40)
    public boolean isEmpty() {
        return this.hasUpperBound() && this.tooLow(this.getUpperEndpoint()) || this.hasLowerBound() && this.tooHigh(this.getLowerEndpoint());
    }

    public static GeneralRange range(Comparator comparator0, Object object0, BoundType boundType0, Object object1, BoundType boundType1) {
        return new GeneralRange(comparator0, true, object0, boundType0, true, object1, boundType1);
    }

    public GeneralRange reverse() {
        GeneralRange generalRange0 = this.reverse;
        if(generalRange0 == null) {
            generalRange0 = new GeneralRange(H5.from(this.comparator).reverse(), this.hasUpperBound, this.getUpperEndpoint(), this.getUpperBoundType(), this.hasLowerBound, this.getLowerEndpoint(), this.getLowerBoundType());
            generalRange0.reverse = this;
            this.reverse = generalRange0;
        }
        return generalRange0;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.comparator);
        BoundType boundType0 = BoundType.CLOSED;
        int v = this.lowerBoundType == boundType0 ? 91 : 40;
        Object object0 = this.hasLowerBound ? this.lowerEndpoint : "-∞";
        String s1 = String.valueOf(object0);
        Object object1 = this.hasUpperBound ? this.upperEndpoint : "∞";
        String s2 = String.valueOf(object1);
        return this.upperBoundType == boundType0 ? s + ":" + ((char)v) + s1 + ',' + s2 + ']' : s + ":" + ((char)v) + s1 + ',' + s2 + ')';
    }

    public boolean tooHigh(Object object0) {
        int v = 0;
        if(!this.hasUpperBound()) {
            return false;
        }
        int v1 = this.comparator.compare(object0, this.getUpperEndpoint());
        if(this.getUpperBoundType() == BoundType.OPEN) {
            v = 1;
        }
        return (v1 == 0 ? 1 : 0) & v | (v1 <= 0 ? 0 : 1);
    }

    public boolean tooLow(Object object0) {
        int v = 0;
        if(!this.hasLowerBound()) {
            return false;
        }
        int v1 = this.comparator.compare(object0, this.getLowerEndpoint());
        if(this.getLowerBoundType() == BoundType.OPEN) {
            v = 1;
        }
        return (v1 == 0 ? 1 : 0) & v | (v1 >= 0 ? 0 : 1);
    }

    public static GeneralRange upTo(Comparator comparator0, Object object0, BoundType boundType0) {
        return new GeneralRange(comparator0, false, null, BoundType.OPEN, true, object0, boundType0);
    }
}

