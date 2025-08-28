package l4;

public final class d {
    public final e[] a;

    public d(e[] arr_e) {
        super();
        this.a = arr_e;
    }

    public e getSubMesh(int v) {
        return this.a[v];
    }

    public int getSubMeshCount() {
        return this.a.length;
    }
}

