package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

public abstract class o2 extends AbstractMap {
    public List b;
    public Map c;
    public boolean d;
    public volatile n2 e;
    public Map f;
    public volatile k2 g;
    public static final int h;

    public final int a(Comparable comparable0) {
        int v = this.b.size();
        int v1 = v - 1;
        if(v1 >= 0) {
            int v2 = comparable0.compareTo(((l2)this.b.get(v1)).getKey());
            if(v2 > 0) {
                return -(v + 1);
            }
            if(v2 == 0) {
                return v1;
            }
        }
        int v3 = 0;
        while(v3 <= v1) {
            int v4 = (v3 + v1) / 2;
            int v5 = comparable0.compareTo(((l2)this.b.get(v4)).getKey());
            if(v5 < 0) {
                v1 = v4 - 1;
                continue;
            }
            if(v5 > 0) {
                v3 = v4 + 1;
                continue;
            }
            return v4;
        }
        return -(v3 + 1);
    }

    public final void b() {
        if(this.d) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap c() {
        this.b();
        if(this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap0 = new TreeMap();
            this.c = treeMap0;
            this.f = treeMap0.descendingMap();
        }
        return (SortedMap)this.c;
    }

    @Override
    public void clear() {
        this.b();
        if(!this.b.isEmpty()) {
            this.b.clear();
        }
        if(!this.c.isEmpty()) {
            this.c.clear();
        }
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.a(((Comparable)object0)) >= 0 || this.c.containsKey(((Comparable)object0));
    }

    public final Object d(int v) {
        this.b();
        Object object0 = ((l2)this.b.remove(v)).getValue();
        if(!this.c.isEmpty()) {
            Iterator iterator0 = this.c().entrySet().iterator();
            List list0 = this.b;
            Object object1 = iterator0.next();
            list0.add(new l2(this, ((Comparable)((Map.Entry)object1).getKey()), ((Map.Entry)object1).getValue()));
            iterator0.remove();
        }
        return object0;
    }

    @Override
    public Set entrySet() {
        if(this.e == null) {
            this.e = new n2(this);
        }
        return this.e;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o2)) {
            return super.equals(object0);
        }
        int v = this.size();
        if(v != ((o2)object0).size()) {
            return false;
        }
        int v1 = this.getNumArrayEntries();
        if(v1 != ((o2)object0).getNumArrayEntries()) {
            return this.entrySet().equals(((o2)object0).entrySet());
        }
        for(int v2 = 0; v2 < v1; ++v2) {
            if(!this.getArrayEntryAt(v2).equals(((o2)object0).getArrayEntryAt(v2))) {
                return false;
            }
        }
        return v1 == v ? true : this.c.equals(((o2)object0).c);
    }

    @Override
    public Object get(Object object0) {
        int v = this.a(((Comparable)object0));
        return v < 0 ? this.c.get(((Comparable)object0)) : ((l2)this.b.get(v)).getValue();
    }

    public Map.Entry getArrayEntryAt(int v) {
        return (Map.Entry)this.b.get(v);
    }

    public int getNumArrayEntries() {
        return this.b.size();
    }

    public int getNumOverflowEntries() {
        return this.c.size();
    }

    // 去混淆评级： 低(20)
    public Iterable getOverflowEntries() {
        return this.c.isEmpty() ? Collections.emptySet() : this.c.entrySet();
    }

    @Override
    public int hashCode() {
        int v = this.getNumArrayEntries();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += ((l2)this.b.get(v1)).hashCode();
        }
        return this.getNumOverflowEntries() <= 0 ? v2 : v2 + this.c.hashCode();
    }

    public boolean isImmutable() {
        return this.d;
    }

    public void makeImmutable() {
        if(!this.d) {
            this.c = this.c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.c);
            this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
            this.d = true;
        }
    }

    public Object put(Comparable comparable0, Object object0) {
        this.b();
        int v = this.a(comparable0);
        if(v >= 0) {
            return ((l2)this.b.get(v)).setValue(object0);
        }
        this.b();
        if(this.b.isEmpty() && !(this.b instanceof ArrayList)) {
            this.b = new ArrayList(16);
        }
        if(-(v + 1) >= 16) {
            return this.c().put(comparable0, object0);
        }
        if(this.b.size() == 16) {
            l2 l20 = (l2)this.b.remove(15);
            this.c().put(l20.getKey(), l20.getValue());
        }
        this.b.add(-(v + 1), new l2(this, comparable0, object0));
        return null;
    }

    @Override
    public Object put(Object object0, Object object1) {
        return this.put(((Comparable)object0), object1);
    }

    @Override
    public Object remove(Object object0) {
        this.b();
        int v = this.a(((Comparable)object0));
        if(v >= 0) {
            return this.d(v);
        }
        return this.c.isEmpty() ? null : this.c.remove(((Comparable)object0));
    }

    @Override
    public int size() {
        return this.c.size() + this.b.size();
    }
}

