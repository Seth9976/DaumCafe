package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

abstract class RegularImmutableTable extends ImmutableTable {
    final class CellSet extends IndexedImmutableSet {
        private CellSet(RegularImmutableTable regularImmutableTable0) {
            RegularImmutableTable.this = regularImmutableTable0;
            super();
        }

        public CellSet(RegularImmutableTable regularImmutableTable0, S5 s50) {
            this(regularImmutableTable0);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            if(object0 instanceof W6) {
                Object object1 = ((W6)object0).getRowKey();
                Object object2 = ((W6)object0).getColumnKey();
                Object object3 = RegularImmutableTable.this.get(object1, object2);
                return object3 != null && object3.equals(((W6)object0).getValue());
            }
            return false;
        }

        public W6 get(int v) {
            return RegularImmutableTable.this.getCell(v);
        }

        @Override  // com.google.common.collect.IndexedImmutableSet
        public Object get(int v) {
            return this.get(v);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override
        public int size() {
            return RegularImmutableTable.this.size();
        }
    }

    final class Values extends ImmutableList {
        private Values(RegularImmutableTable regularImmutableTable0) {
            RegularImmutableTable.this = regularImmutableTable0;
            super();
        }

        public Values(RegularImmutableTable regularImmutableTable0, S5 s50) {
            this(regularImmutableTable0);
        }

        @Override
        public Object get(int v) {
            return RegularImmutableTable.this.getValue(v);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override
        public int size() {
            return RegularImmutableTable.this.size();
        }
    }

    public RegularImmutableTable() {
        super();
    }

    public final void checkNoDuplicate(Object object0, Object object1, Object object2, Object object3) {
        j0.checkArgument(object2 == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", object0, object1, object3, object2);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public final ImmutableSet createCellSet() {
        return this.isEmpty() ? ImmutableSet.of() : new CellSet(this, null);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Set createCellSet() {
        return this.createCellSet();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public final ImmutableCollection createValues() {
        return this.isEmpty() ? ImmutableList.of() : new Values(this, null);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Collection createValues() {
        return this.createValues();
    }

    public static RegularImmutableTable forCells(Iterable iterable0) {
        return RegularImmutableTable.forCellsInternal(iterable0, null, null);
    }

    public static RegularImmutableTable forCells(List list0, Comparator comparator0, Comparator comparator1) {
        j0.checkNotNull(list0);
        if(comparator0 != null || comparator1 != null) {
            Collections.sort(list0, new R5(comparator0, comparator1));
        }
        return RegularImmutableTable.forCellsInternal(list0, comparator0, comparator1);
    }

    private static RegularImmutableTable forCellsInternal(Iterable iterable0, Comparator comparator0, Comparator comparator1) {
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        LinkedHashSet linkedHashSet1 = new LinkedHashSet();
        ImmutableList immutableList0 = ImmutableList.copyOf(iterable0);
        for(Object object0: iterable0) {
            linkedHashSet0.add(((W6)object0).getRowKey());
            linkedHashSet1.add(((W6)object0).getColumnKey());
        }
        ImmutableSet immutableSet0 = comparator0 == null ? ImmutableSet.copyOf(linkedHashSet0) : ImmutableSet.copyOf(ImmutableList.sortedCopyOf(comparator0, linkedHashSet0));
        return comparator1 == null ? RegularImmutableTable.forOrderedComponents(immutableList0, immutableSet0, ImmutableSet.copyOf(linkedHashSet1)) : RegularImmutableTable.forOrderedComponents(immutableList0, immutableSet0, ImmutableSet.copyOf(ImmutableList.sortedCopyOf(comparator1, linkedHashSet1)));
    }

    public static RegularImmutableTable forOrderedComponents(ImmutableList immutableList0, ImmutableSet immutableSet0, ImmutableSet immutableSet1) {
        return ((long)immutableList0.size()) > ((long)immutableSet0.size()) * ((long)immutableSet1.size()) / 2L ? new DenseImmutableTable(immutableList0, immutableSet0, immutableSet1) : new SparseImmutableTable(immutableList0, immutableSet0, immutableSet1);
    }

    public abstract W6 getCell(int arg1);

    public abstract Object getValue(int arg1);

    private static int lambda$forCells$0(Comparator comparator0, Comparator comparator1, W6 w60, W6 w61) {
        int v = comparator0 == null ? 0 : comparator0.compare(w60.getRowKey(), w61.getRowKey());
        if(v != 0) {
            return v;
        }
        return comparator1 == null ? 0 : comparator1.compare(w60.getColumnKey(), w61.getColumnKey());
    }

    @Override  // com.google.common.collect.ImmutableTable
    public abstract int size();
}

