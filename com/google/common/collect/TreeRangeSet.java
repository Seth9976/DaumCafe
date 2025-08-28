package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Map.Entry;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

public class TreeRangeSet extends N implements Serializable {
    final class Complement extends TreeRangeSet {
        public Complement(TreeRangeSet treeRangeSet0) {
            TreeRangeSet.this = treeRangeSet0;
            super(new u7(treeRangeSet0.rangesByLowerBound, Range.all()), null);
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public void add(Range range0) {
            TreeRangeSet.this.remove(range0);
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public N5 complement() {
            return TreeRangeSet.this;
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public boolean contains(Comparable comparable0) {
            return !TreeRangeSet.this.contains(comparable0);
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public void remove(Range range0) {
            TreeRangeSet.this.add(range0);
        }
    }

    final class SubRangeSet extends TreeRangeSet {
        private final Range restriction;

        public SubRangeSet(TreeRangeSet treeRangeSet0, Range range0) {
            TreeRangeSet.this = treeRangeSet0;
            super(new w7(Range.all(), range0, treeRangeSet0.rangesByLowerBound), null);
            this.restriction = range0;
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public void add(Range range0) {
            j0.checkArgument(this.restriction.encloses(range0), "Cannot add range %s to subRangeSet(%s)", range0, this.restriction);
            TreeRangeSet.this.add(range0);
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public void clear() {
            TreeRangeSet.this.remove(this.restriction);
        }

        // 去混淆评级： 低(20)
        @Override  // com.google.common.collect.TreeRangeSet
        public boolean contains(Comparable comparable0) {
            return this.restriction.contains(comparable0) && TreeRangeSet.this.contains(comparable0);
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public boolean encloses(Range range0) {
            if(!this.restriction.isEmpty() && this.restriction.encloses(range0)) {
                Range range1 = TreeRangeSet.this.rangeEnclosing(range0);
                return range1 != null && !range1.intersection(this.restriction).isEmpty();
            }
            return false;
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public Range rangeContaining(Comparable comparable0) {
            if(!this.restriction.contains(comparable0)) {
                return null;
            }
            Range range0 = TreeRangeSet.this.rangeContaining(comparable0);
            return range0 == null ? null : range0.intersection(this.restriction);
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public void remove(Range range0) {
            if(range0.isConnected(this.restriction)) {
                Range range1 = range0.intersection(this.restriction);
                TreeRangeSet.this.remove(range1);
            }
        }

        @Override  // com.google.common.collect.TreeRangeSet
        public N5 subRangeSet(Range range0) {
            if(range0.encloses(this.restriction)) {
                return this;
            }
            return range0.isConnected(this.restriction) ? new SubRangeSet(this, this.restriction.intersection(range0)) : ImmutableRangeSet.of();
        }
    }

    private transient Set asDescendingSetOfRanges;
    private transient Set asRanges;
    private transient N5 complement;
    final NavigableMap rangesByLowerBound;

    private TreeRangeSet(NavigableMap navigableMap0) {
        super();
        this.rangesByLowerBound = navigableMap0;
    }

    public TreeRangeSet(NavigableMap navigableMap0, s7 s70) {
        this(navigableMap0);
    }

    @Override  // com.google.common.collect.N
    public void add(Range range0) {
        j0.checkNotNull(range0);
        if(range0.isEmpty()) {
            return;
        }
        Cut cut0 = range0.lowerBound;
        Cut cut1 = range0.upperBound;
        Map.Entry map$Entry0 = this.rangesByLowerBound.lowerEntry(cut0);
        if(map$Entry0 != null) {
            Range range1 = (Range)map$Entry0.getValue();
            if(range1.upperBound.compareTo(cut0) >= 0) {
                if(range1.upperBound.compareTo(cut1) >= 0) {
                    cut1 = range1.upperBound;
                }
                cut0 = range1.lowerBound;
            }
        }
        Map.Entry map$Entry1 = this.rangesByLowerBound.floorEntry(cut1);
        if(map$Entry1 != null) {
            Range range2 = (Range)map$Entry1.getValue();
            if(range2.upperBound.compareTo(cut1) >= 0) {
                cut1 = range2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(cut0, cut1).clear();
        this.replaceRangeWithSameLowerBound(Range.create(cut0, cut1));
    }

    @Override  // com.google.common.collect.N
    public void addAll(N5 n50) {
        super.addAll(n50);
    }

    @Override  // com.google.common.collect.N
    public void addAll(Iterable iterable0) {
        super.addAll(iterable0);
    }

    @Override  // com.google.common.collect.N
    public Set asDescendingSetOfRanges() {
        Set set0 = this.asDescendingSetOfRanges;
        if(set0 == null) {
            set0 = new t7(this.rangesByLowerBound.descendingMap().values());
            this.asDescendingSetOfRanges = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.N
    public Set asRanges() {
        Set set0 = this.asRanges;
        if(set0 == null) {
            set0 = new t7(this.rangesByLowerBound.values());
            this.asRanges = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.N
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.N
    public N5 complement() {
        N5 n50 = this.complement;
        if(n50 == null) {
            n50 = new Complement(this);
            this.complement = n50;
        }
        return n50;
    }

    @Override  // com.google.common.collect.N
    public boolean contains(Comparable comparable0) {
        return super.contains(comparable0);
    }

    public static TreeRangeSet create() {
        return new TreeRangeSet(new TreeMap());
    }

    public static TreeRangeSet create(N5 n50) {
        TreeRangeSet treeRangeSet0 = TreeRangeSet.create();
        treeRangeSet0.addAll(n50);
        return treeRangeSet0;
    }

    public static TreeRangeSet create(Iterable iterable0) {
        TreeRangeSet treeRangeSet0 = TreeRangeSet.create();
        treeRangeSet0.addAll(iterable0);
        return treeRangeSet0;
    }

    @Override  // com.google.common.collect.N
    public boolean encloses(Range range0) {
        j0.checkNotNull(range0);
        Map.Entry map$Entry0 = this.rangesByLowerBound.floorEntry(range0.lowerBound);
        return map$Entry0 != null && ((Range)map$Entry0.getValue()).encloses(range0);
    }

    @Override  // com.google.common.collect.N
    public boolean enclosesAll(N5 n50) {
        return super.enclosesAll(n50);
    }

    @Override  // com.google.common.collect.N
    public boolean enclosesAll(Iterable iterable0) {
        return super.enclosesAll(iterable0);
    }

    @Override  // com.google.common.collect.N
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.N
    public boolean intersects(Range range0) {
        j0.checkNotNull(range0);
        Map.Entry map$Entry0 = this.rangesByLowerBound.ceilingEntry(range0.lowerBound);
        if(map$Entry0 != null && ((Range)map$Entry0.getValue()).isConnected(range0) && !((Range)map$Entry0.getValue()).intersection(range0).isEmpty()) {
            return true;
        }
        Map.Entry map$Entry1 = this.rangesByLowerBound.lowerEntry(range0.lowerBound);
        return map$Entry1 != null && ((Range)map$Entry1.getValue()).isConnected(range0) && !((Range)map$Entry1.getValue()).intersection(range0).isEmpty();
    }

    @Override  // com.google.common.collect.N
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.N
    public Range rangeContaining(Comparable comparable0) {
        j0.checkNotNull(comparable0);
        Cut cut0 = Cut.belowValue(comparable0);
        Map.Entry map$Entry0 = this.rangesByLowerBound.floorEntry(cut0);
        return map$Entry0 == null || !((Range)map$Entry0.getValue()).contains(comparable0) ? null : ((Range)map$Entry0.getValue());
    }

    private Range rangeEnclosing(Range range0) {
        j0.checkNotNull(range0);
        Map.Entry map$Entry0 = this.rangesByLowerBound.floorEntry(range0.lowerBound);
        return map$Entry0 == null || !((Range)map$Entry0.getValue()).encloses(range0) ? null : ((Range)map$Entry0.getValue());
    }

    @Override  // com.google.common.collect.N
    public void remove(Range range0) {
        j0.checkNotNull(range0);
        if(range0.isEmpty()) {
            return;
        }
        Map.Entry map$Entry0 = this.rangesByLowerBound.lowerEntry(range0.lowerBound);
        if(map$Entry0 != null) {
            Range range1 = (Range)map$Entry0.getValue();
            if(range1.upperBound.compareTo(range0.lowerBound) >= 0) {
                if(range0.hasUpperBound() && range1.upperBound.compareTo(range0.upperBound) >= 0) {
                    this.replaceRangeWithSameLowerBound(Range.create(range0.upperBound, range1.upperBound));
                }
                this.replaceRangeWithSameLowerBound(Range.create(range1.lowerBound, range0.lowerBound));
            }
        }
        Map.Entry map$Entry1 = this.rangesByLowerBound.floorEntry(range0.upperBound);
        if(map$Entry1 != null) {
            Range range2 = (Range)map$Entry1.getValue();
            if(range0.hasUpperBound() && range2.upperBound.compareTo(range0.upperBound) >= 0) {
                this.replaceRangeWithSameLowerBound(Range.create(range0.upperBound, range2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(range0.lowerBound, range0.upperBound).clear();
    }

    @Override  // com.google.common.collect.N
    public void removeAll(N5 n50) {
        super.removeAll(n50);
    }

    @Override  // com.google.common.collect.N
    public void removeAll(Iterable iterable0) {
        super.removeAll(iterable0);
    }

    private void replaceRangeWithSameLowerBound(Range range0) {
        if(range0.isEmpty()) {
            this.rangesByLowerBound.remove(range0.lowerBound);
            return;
        }
        this.rangesByLowerBound.put(range0.lowerBound, range0);
    }

    @Override  // com.google.common.collect.N
    public Range span() {
        Map.Entry map$Entry0 = this.rangesByLowerBound.firstEntry();
        Map.Entry map$Entry1 = this.rangesByLowerBound.lastEntry();
        if(map$Entry0 == null || map$Entry1 == null) {
            throw new NoSuchElementException();
        }
        return Range.create(((Range)map$Entry0.getValue()).lowerBound, ((Range)map$Entry1.getValue()).upperBound);
    }

    @Override  // com.google.common.collect.N
    public N5 subRangeSet(Range range0) {
        return range0.equals(Range.all()) ? this : new SubRangeSet(this, range0);
    }
}

