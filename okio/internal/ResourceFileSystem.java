package okio.internal;

import U7.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.t;
import kotlin.text.N;
import kotlin.text.T;
import okio.U;
import okio.V;
import okio.e0;
import okio.g0;
import okio.u;
import okio.v;
import okio.x;

public final class ResourceFileSystem extends x {
    public final ClassLoader a;
    public final x b;
    public final l c;
    public static final g d;
    public static final V e;

    static {
        ResourceFileSystem.d = new g(null);
        ResourceFileSystem.e = U.get$default(V.Companion, "/", false, 1, null);
    }

    public ResourceFileSystem(ClassLoader classLoader0, boolean z, x x0) {
        A.checkNotNullParameter(classLoader0, "classLoader");
        A.checkNotNullParameter(x0, "systemFileSystem");
        super();
        this.a = classLoader0;
        this.b = x0;
        l l0 = n.lazy(new a() {
            {
                ResourceFileSystem.this = resourceFileSystem0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                ClassLoader classLoader0 = ResourceFileSystem.access$getClassLoader$p(ResourceFileSystem.this);
                return ResourceFileSystem.access$toClasspathRoots(ResourceFileSystem.this, classLoader0);
            }
        });
        this.c = l0;
        if(z) {
            ((List)l0.getValue()).size();
        }
    }

    public ResourceFileSystem(ClassLoader classLoader0, boolean z, x x0, int v, s s0) {
        if((v & 4) != 0) {
            x0 = x.SYSTEM;
        }
        this(classLoader0, z, x0);
    }

    public static final ClassLoader access$getClassLoader$p(ResourceFileSystem resourceFileSystem0) {
        return resourceFileSystem0.a;
    }

    public static final g access$getCompanion$p() {
        return ResourceFileSystem.d;
    }

    public static final List access$toClasspathRoots(ResourceFileSystem resourceFileSystem0, ClassLoader classLoader0) {
        Pair pair1;
        x x0;
        resourceFileSystem0.getClass();
        Enumeration enumeration0 = classLoader0.getResources("");
        A.checkNotNullExpressionValue(enumeration0, "getResources(...)");
        ArrayList arrayList0 = Collections.list(enumeration0);
        A.checkNotNullExpressionValue(arrayList0, "list(this)");
        ArrayList arrayList1 = new ArrayList();
        Iterator iterator0 = arrayList0.iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            x0 = resourceFileSystem0.b;
            Pair pair0 = null;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            URL uRL0 = (URL)object0;
            A.checkNotNull(uRL0);
            if(A.areEqual(uRL0.getProtocol(), "file")) {
                File file0 = new File(uRL0.toURI());
                pair0 = t.to(x0, U.get$default(V.Companion, file0, false, 1, null));
            }
            if(pair0 != null) {
                arrayList1.add(pair0);
            }
        }
        Enumeration enumeration1 = classLoader0.getResources("META-INF/MANIFEST.MF");
        A.checkNotNullExpressionValue(enumeration1, "getResources(...)");
        ArrayList arrayList2 = Collections.list(enumeration1);
        A.checkNotNullExpressionValue(arrayList2, "list(this)");
        ArrayList arrayList3 = new ArrayList();
        for(Object object1: arrayList2) {
            A.checkNotNull(((URL)object1));
            String s = ((URL)object1).toString();
            A.checkNotNullExpressionValue(s, "toString(...)");
            if(N.startsWith$default(s, "jar:file:", false, 2, null)) {
                int v = T.lastIndexOf$default(s, "!", 0, false, 6, null);
                if(v != -1) {
                    String s1 = s.substring(4, v);
                    A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                    File file1 = new File(URI.create(s1));
                    pair1 = t.to(ZipFilesKt.openZip(U.get$default(V.Companion, file1, false, 1, null), x0, ResourceFileSystem.toJarRoot.zip.1.INSTANCE), ResourceFileSystem.e);
                }
            }
            else {
                pair1 = null;
            }
            if(pair1 != null) {
                arrayList3.add(pair1);
            }
        }
        return s0.plus(arrayList1, arrayList3);
    }

    @Override  // okio.x
    public e0 appendingSink(V v0, boolean z) {
        A.checkNotNullParameter(v0, "file");
        throw new IOException(this + " is read-only");
    }

    @Override  // okio.x
    public void atomicMove(V v0, V v1) {
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        throw new IOException(this + " is read-only");
    }

    @Override  // okio.x
    public V canonicalize(V v0) {
        A.checkNotNullParameter(v0, "path");
        return ResourceFileSystem.e.resolve(v0, true);
    }

    @Override  // okio.x
    public void createDirectory(V v0, boolean z) {
        A.checkNotNullParameter(v0, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override  // okio.x
    public void createSymlink(V v0, V v1) {
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        throw new IOException(this + " is read-only");
    }

    @Override  // okio.x
    public void delete(V v0, boolean z) {
        A.checkNotNullParameter(v0, "path");
        throw new IOException(this + " is read-only");
    }

    @Override  // okio.x
    public List list(V v0) {
        g g0;
        A.checkNotNullParameter(v0, "dir");
        String s = ResourceFileSystem.e.resolve(v0, true).relativeTo(ResourceFileSystem.e).toString();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        boolean z = false;
        for(Object object0: ((List)this.c.getValue())) {
            x x0 = (x)((Pair)object0).component1();
            V v1 = (V)((Pair)object0).component2();
            try {
                Iterable iterable0 = x0.list(v1.resolve(s));
                ArrayList arrayList0 = new ArrayList();
                Iterator iterator1 = iterable0.iterator();
                while(true) {
                    boolean z1 = iterator1.hasNext();
                    g0 = ResourceFileSystem.d;
                    if(!z1) {
                        break;
                    }
                    Object object1 = iterator1.next();
                    if(g.access$keepPath(g0, ((V)object1))) {
                        arrayList0.add(object1);
                    }
                }
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                for(Object object2: arrayList0) {
                    arrayList1.add(g0.removeBase(((V)object2), v1));
                }
                n0.addAll(linkedHashSet0, arrayList1);
                z = true;
            }
            catch(IOException unused_ex) {
            }
        }
        if(!z) {
            throw new FileNotFoundException("file not found: " + v0);
        }
        return s0.toList(linkedHashSet0);
    }

    @Override  // okio.x
    public List listOrNull(V v0) {
        g g0;
        A.checkNotNullParameter(v0, "dir");
        String s = ResourceFileSystem.e.resolve(v0, true).relativeTo(ResourceFileSystem.e).toString();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        Iterator iterator0 = ((List)this.c.getValue()).iterator();
        boolean z = false;
        while(true) {
            List list0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            V v1 = (V)((Pair)object0).component2();
            List list1 = ((x)((Pair)object0).component1()).listOrNull(v1.resolve(s));
            if(list1 != null) {
                ArrayList arrayList0 = new ArrayList();
                Iterator iterator1 = list1.iterator();
                while(true) {
                    boolean z1 = iterator1.hasNext();
                    g0 = ResourceFileSystem.d;
                    if(!z1) {
                        break;
                    }
                    Object object1 = iterator1.next();
                    if(g.access$keepPath(g0, ((V)object1))) {
                        arrayList0.add(object1);
                    }
                }
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                for(Object object2: arrayList0) {
                    arrayList1.add(g0.removeBase(((V)object2), v1));
                }
                list0 = arrayList1;
            }
            if(list0 != null) {
                n0.addAll(linkedHashSet0, list0);
                z = true;
            }
        }
        return z ? s0.toList(linkedHashSet0) : null;
    }

    @Override  // okio.x
    public v metadataOrNull(V v0) {
        A.checkNotNullParameter(v0, "path");
        if(!g.access$keepPath(ResourceFileSystem.d, v0)) {
            return null;
        }
        String s = ResourceFileSystem.e.resolve(v0, true).relativeTo(ResourceFileSystem.e).toString();
        for(Object object0: ((List)this.c.getValue())) {
            v v1 = ((x)((Pair)object0).component1()).metadataOrNull(((V)((Pair)object0).component2()).resolve(s));
            if(v1 != null) {
                return v1;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    @Override  // okio.x
    public u openReadOnly(V v0) {
        A.checkNotNullParameter(v0, "file");
        if(!g.access$keepPath(ResourceFileSystem.d, v0)) {
            throw new FileNotFoundException("file not found: " + v0);
        }
        String s = ResourceFileSystem.e.resolve(v0, true).relativeTo(ResourceFileSystem.e).toString();
        Iterator iterator0 = ((List)this.c.getValue()).iterator();
    label_4:
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            x x0 = (x)((Pair)object0).component1();
            V v1 = (V)((Pair)object0).component2();
            try {
                return x0.openReadOnly(v1.resolve(s));
            }
            catch(FileNotFoundException unused_ex) {
                goto label_4;
            }
        }
        throw new FileNotFoundException("file not found: " + v0);
    }

    @Override  // okio.x
    public u openReadWrite(V v0, boolean z, boolean z1) {
        A.checkNotNullParameter(v0, "file");
        throw new IOException("resources are not writable");
    }

    @Override  // okio.x
    public e0 sink(V v0, boolean z) {
        A.checkNotNullParameter(v0, "file");
        throw new IOException(this + " is read-only");
    }

    @Override  // okio.x
    public g0 source(V v0) {
        A.checkNotNullParameter(v0, "file");
        if(!g.access$keepPath(ResourceFileSystem.d, v0)) {
            throw new FileNotFoundException("file not found: " + v0);
        }
        String s = V.resolve$default(ResourceFileSystem.e, v0, false, 2, null).relativeTo(ResourceFileSystem.e).toString();
        InputStream inputStream0 = this.a.getResourceAsStream(s);
        if(inputStream0 != null) {
            g0 g00 = okio.N.source(inputStream0);
            if(g00 != null) {
                return g00;
            }
        }
        throw new FileNotFoundException("file not found: " + v0);
    }
}

