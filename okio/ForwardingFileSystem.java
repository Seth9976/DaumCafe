package okio;

import U7.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.m0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public abstract class ForwardingFileSystem extends x {
    public final x a;

    public ForwardingFileSystem(x x0) {
        A.checkNotNullParameter(x0, "delegate");
        super();
        this.a = x0;
    }

    @Override  // okio.x
    public e0 appendingSink(V v0, boolean z) {
        A.checkNotNullParameter(v0, "file");
        V v1 = this.onPathParameter(v0, "appendingSink", "file");
        return this.a.appendingSink(v1, z);
    }

    @Override  // okio.x
    public void atomicMove(V v0, V v1) {
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        V v2 = this.onPathParameter(v0, "atomicMove", "source");
        V v3 = this.onPathParameter(v1, "atomicMove", "target");
        this.a.atomicMove(v2, v3);
    }

    @Override  // okio.x
    public V canonicalize(V v0) {
        A.checkNotNullParameter(v0, "path");
        V v1 = this.onPathParameter(v0, "canonicalize", "path");
        return this.onPathResult(this.a.canonicalize(v1), "canonicalize");
    }

    @Override  // okio.x
    public void createDirectory(V v0, boolean z) {
        A.checkNotNullParameter(v0, "dir");
        V v1 = this.onPathParameter(v0, "createDirectory", "dir");
        this.a.createDirectory(v1, z);
    }

    @Override  // okio.x
    public void createSymlink(V v0, V v1) {
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        V v2 = this.onPathParameter(v0, "createSymlink", "source");
        V v3 = this.onPathParameter(v1, "createSymlink", "target");
        this.a.createSymlink(v2, v3);
    }

    public final x delegate() {
        return this.a;
    }

    @Override  // okio.x
    public void delete(V v0, boolean z) {
        A.checkNotNullParameter(v0, "path");
        V v1 = this.onPathParameter(v0, "delete", "path");
        this.a.delete(v1, z);
    }

    @Override  // okio.x
    public List list(V v0) {
        A.checkNotNullParameter(v0, "dir");
        V v1 = this.onPathParameter(v0, "list", "dir");
        Iterable iterable0 = this.a.list(v1);
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            list0.add(this.onPathResult(((V)object0), "list"));
        }
        m0.sort(list0);
        return list0;
    }

    @Override  // okio.x
    public List listOrNull(V v0) {
        A.checkNotNullParameter(v0, "dir");
        V v1 = this.onPathParameter(v0, "listOrNull", "dir");
        List list0 = this.a.listOrNull(v1);
        if(list0 == null) {
            return null;
        }
        List list1 = new ArrayList();
        for(Object object0: list0) {
            list1.add(this.onPathResult(((V)object0), "listOrNull"));
        }
        m0.sort(list1);
        return list1;
    }

    @Override  // okio.x
    public t listRecursively(V v0, boolean z) {
        A.checkNotNullParameter(v0, "dir");
        V v1 = this.onPathParameter(v0, "listRecursively", "dir");
        return SequencesKt___SequencesKt.map(this.a.listRecursively(v1, z), new l() {
            {
                ForwardingFileSystem.this = forwardingFileSystem0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((V)object0));
            }

            public final V invoke(V v0) {
                A.checkNotNullParameter(v0, "it");
                return ForwardingFileSystem.this.onPathResult(v0, "listRecursively");
            }
        });
    }

    @Override  // okio.x
    public v metadataOrNull(V v0) {
        A.checkNotNullParameter(v0, "path");
        V v1 = this.onPathParameter(v0, "metadataOrNull", "path");
        v v2 = this.a.metadataOrNull(v1);
        if(v2 == null) {
            return null;
        }
        return v2.getSymlinkTarget() == null ? v2 : v.copy$default(v2, false, false, this.onPathResult(v2.getSymlinkTarget(), "metadataOrNull"), null, null, null, null, null, 0xFB, null);
    }

    public V onPathParameter(V v0, String s, String s1) {
        A.checkNotNullParameter(v0, "path");
        A.checkNotNullParameter(s, "functionName");
        A.checkNotNullParameter(s1, "parameterName");
        return v0;
    }

    public V onPathResult(V v0, String s) {
        A.checkNotNullParameter(v0, "path");
        A.checkNotNullParameter(s, "functionName");
        return v0;
    }

    @Override  // okio.x
    public u openReadOnly(V v0) {
        A.checkNotNullParameter(v0, "file");
        V v1 = this.onPathParameter(v0, "openReadOnly", "file");
        return this.a.openReadOnly(v1);
    }

    @Override  // okio.x
    public u openReadWrite(V v0, boolean z, boolean z1) {
        A.checkNotNullParameter(v0, "file");
        V v1 = this.onPathParameter(v0, "openReadWrite", "file");
        return this.a.openReadWrite(v1, z, z1);
    }

    @Override  // okio.x
    public e0 sink(V v0, boolean z) {
        A.checkNotNullParameter(v0, "file");
        V v1 = this.onPathParameter(v0, "sink", "file");
        return this.a.sink(v1, z);
    }

    @Override  // okio.x
    public g0 source(V v0) {
        A.checkNotNullParameter(v0, "file");
        V v1 = this.onPathParameter(v0, "source", "file");
        return this.a.source(v1);
    }

    @Override
    public String toString() {
        return G.getOrCreateKotlinClass(this.getClass()).getSimpleName() + '(' + this.a + ')';
    }
}

