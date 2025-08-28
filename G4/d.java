package g4;

import l4.f;

public final class d {
    public int a;
    public c b;
    public c c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public static final String[] j;
    public static final String[] k;
    public static final float[] l;
    public static final float[] m;
    public static final float[] n;
    public static final float[] o;
    public static final float[] p;

    static {
        d.j = new String[]{"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};
        d.k = new String[]{"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};
        d.l = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        d.m = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
        d.n = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
        d.o = new float[]{0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        d.p = new float[]{0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    }

    public static boolean isSupported(f f0) {
        return f0.leftMesh.getSubMeshCount() == 1 && f0.leftMesh.getSubMesh(0).textureId == 0 && f0.rightMesh.getSubMeshCount() == 1 && f0.rightMesh.getSubMesh(0).textureId == 0;
    }

    public void setProjection(f f0) {
        if(!d.isSupported(f0)) {
            return;
        }
        this.a = f0.stereoMode;
        c c0 = new c(f0.leftMesh.getSubMesh(0));
        this.b = c0;
        if(!f0.singleMesh) {
            c0 = new c(f0.rightMesh.getSubMesh(0));
        }
        this.c = c0;
    }
}

