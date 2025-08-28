package j4;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

public final class r {
    public final int a;
    public final int b;
    public FloatBuffer c;
    public int d;
    public final String name;

    public r(int v, int v1) {
        super();
        int[] arr_v = new int[1];
        GLES20.glGetProgramiv(v, 0x8B8A, arr_v, 0);
        int v2 = arr_v[0];
        byte[] arr_b = new byte[v2];
        GLES20.glGetActiveAttrib(v, v1, v2, new int[1], 0, new int[1], 0, new int[1], 0, arr_b, 0);
        for(int v3 = 0; v3 < v2; ++v3) {
            if(arr_b[v3] == 0) {
                v2 = v3;
                break;
            }
        }
        String s = new String(arr_b, 0, v2);
        this.name = s;
        this.b = GLES20.glGetAttribLocation(v, s);
        this.a = v1;
    }

    public void bind() {
        Object object0 = a.checkNotNull(this.c, "call setBuffer before bind");
        GLES20.glBindBuffer(0x8892, 0);
        GLES20.glVertexAttribPointer(this.b, this.d, 0x1406, false, 0, ((Buffer)object0));
        GLES20.glEnableVertexAttribArray(this.a);
        t.checkGlError();
    }

    public void setBuffer(float[] arr_f, int v) {
        this.c = t.createBuffer(arr_f);
        this.d = v;
    }
}

