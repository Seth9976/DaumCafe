package j4;

import android.opengl.GLES20;

public final class s {
    public final int a;
    public final int b;
    public final float[] c;
    public int d;
    public int e;
    public final String name;

    public s(int v, int v1) {
        super();
        byte[] arr_b2;
        int[] arr_v = new int[1];
        GLES20.glGetProgramiv(v, 0x8B87, arr_v, 0);
        int[] arr_v1 = new int[1];
        int v2 = arr_v[0];
        byte[] arr_b = new byte[v2];
        byte[] arr_b1 = arr_b;
        GLES20.glGetActiveUniform(v, v1, v2, new int[1], 0, new int[1], 0, arr_v1, 0, arr_b, 0);
        int v3 = 0;
        while(true) {
            if(v3 >= v2) {
                arr_b2 = arr_b1;
                v3 = v2;
                break;
            }
            arr_b2 = arr_b1;
            if(arr_b2[v3] == 0) {
                break;
            }
            ++v3;
            arr_b1 = arr_b2;
        }
        String s = new String(arr_b2, 0, v3);
        this.name = s;
        this.a = GLES20.glGetUniformLocation(v, s);
        this.b = arr_v1[0];
        this.c = new float[1];
    }

    public void bind() {
        int v = this.a;
        int v1 = this.b;
        if(v1 == 0x1406) {
            GLES20.glUniform1fv(v, 1, this.c, 0);
            t.checkGlError();
            return;
        }
        if(this.d == 0) {
            throw new IllegalStateException("call setSamplerTexId before bind");
        }
        GLES20.glActiveTexture(this.e + 0x84C0);
        if(v1 == 0x8D66) {
            GLES20.glBindTexture(0x8D65, this.d);
        }
        else if(v1 == 0x8B5E) {
            GLES20.glBindTexture(0xDE1, this.d);
        }
        else {
            throw new IllegalStateException("unexpected uniform type: " + v1);
        }
        GLES20.glUniform1i(v, this.e);
        GLES20.glTexParameteri(0xDE1, 0x2800, 0x2601);
        GLES20.glTexParameteri(0xDE1, 0x2801, 0x2601);
        GLES20.glTexParameteri(0xDE1, 0x2802, 0x812F);
        GLES20.glTexParameteri(0xDE1, 0x2803, 0x812F);
        t.checkGlError();
    }

    public void setFloat(float f) {
        this.c[0] = f;
    }

    public void setSamplerTexId(int v, int v1) {
        this.d = v;
        this.e = v1;
    }
}

