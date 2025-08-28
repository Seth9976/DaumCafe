package l4;

import j4.a;

public final class e {
    public static final int VIDEO_TEXTURE_ID;
    public final int mode;
    public final float[] textureCoords;
    public final int textureId;
    public final float[] vertices;

    public e(int v, float[] arr_f, float[] arr_f1, int v1) {
        super();
        this.textureId = v;
        a.checkArgument(((long)arr_f.length) * 2L == ((long)arr_f1.length) * 3L);
        this.vertices = arr_f;
        this.textureCoords = arr_f1;
        this.mode = v1;
    }

    public int getVertexCount() {
        return this.vertices.length / 3;
    }
}

