package g4;

import j4.t;
import java.nio.FloatBuffer;
import l4.e;

public final class c {
    public final int a;
    public final FloatBuffer b;
    public final FloatBuffer c;
    public final int d;

    public c(e e0) {
        super();
        this.a = e0.getVertexCount();
        this.b = t.createBuffer(e0.vertices);
        this.c = t.createBuffer(e0.textureCoords);
        switch(e0.mode) {
            case 1: {
                this.d = 5;
                return;
            }
            case 2: {
                this.d = 6;
                return;
            }
            default: {
                this.d = 4;
            }
        }
    }
}

