package G5;

import c6.b;
import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class z implements d {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;
    public final d g;

    public z(c c0, d d0) {
        super();
        HashSet hashSet0 = new HashSet();
        HashSet hashSet1 = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for(Object object0: c0.getDependencies()) {
            p p0 = (p)object0;
            if(p0.isDirectInjection()) {
                if(p0.isSet()) {
                    hashSet3.add(p0.getInterface());
                }
                else {
                    hashSet0.add(p0.getInterface());
                }
            }
            else if(p0.isDeferred()) {
                hashSet2.add(p0.getInterface());
            }
            else if(p0.isSet()) {
                hashSet4.add(p0.getInterface());
            }
            else {
                hashSet1.add(p0.getInterface());
            }
        }
        if(!c0.getPublishedEvents().isEmpty()) {
            hashSet0.add(x.unqualified(Z5.c.class));
        }
        this.a = Collections.unmodifiableSet(hashSet0);
        this.b = Collections.unmodifiableSet(hashSet1);
        this.c = Collections.unmodifiableSet(hashSet2);
        this.d = Collections.unmodifiableSet(hashSet3);
        this.e = Collections.unmodifiableSet(hashSet4);
        this.f = c0.getPublishedEvents();
        this.g = d0;
    }

    @Override  // G5.d
    public Object get(x x0) {
        if(!this.a.contains(x0)) {
            throw new DependencyException("Attempting to request an undeclared dependency " + x0 + ".");
        }
        return this.g.get(x0);
    }

    @Override  // G5.d
    public Object get(Class class0) {
        x x0 = x.unqualified(class0);
        if(!this.a.contains(x0)) {
            throw new DependencyException("Attempting to request an undeclared dependency " + class0 + ".");
        }
        Object object0 = this.g.get(class0);
        return !class0.equals(Z5.c.class) ? object0 : new y(this.f, ((Z5.c)object0));
    }

    @Override  // G5.d
    public b getDeferred(x x0) {
        if(!this.c.contains(x0)) {
            throw new DependencyException("Attempting to request an undeclared dependency Deferred<" + x0 + ">.");
        }
        return this.g.getDeferred(x0);
    }

    @Override  // G5.d
    public b getDeferred(Class class0) {
        return this.getDeferred(x.unqualified(class0));
    }

    @Override  // G5.d
    public c6.c getProvider(x x0) {
        if(!this.b.contains(x0)) {
            throw new DependencyException("Attempting to request an undeclared dependency Provider<" + x0 + ">.");
        }
        return this.g.getProvider(x0);
    }

    @Override  // G5.d
    public c6.c getProvider(Class class0) {
        return this.getProvider(x.unqualified(class0));
    }

    @Override  // G5.d
    public Set setOf(x x0) {
        if(!this.d.contains(x0)) {
            throw new DependencyException("Attempting to request an undeclared dependency Set<" + x0 + ">.");
        }
        return this.g.setOf(x0);
    }

    @Override  // G5.d
    public Set setOf(Class class0) {
        return d.super.setOf(class0);
    }

    @Override  // G5.d
    public c6.c setOfProvider(x x0) {
        if(!this.e.contains(x0)) {
            throw new DependencyException("Attempting to request an undeclared dependency Provider<Set<" + x0 + ">>.");
        }
        return this.g.setOfProvider(x0);
    }

    @Override  // G5.d
    public c6.c setOfProvider(Class class0) {
        return this.setOfProvider(x.unqualified(class0));
    }
}

