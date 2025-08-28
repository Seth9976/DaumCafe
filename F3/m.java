package f3;

import com.google.android.datatransport.Priority;

public final class m extends D {
    public String a;
    public byte[] b;
    public Priority c;

    @Override  // f3.D
    public E build() {
        String s = this.a == null ? " backendName" : "";
        if(this.c == null) {
            s = s + " priority";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new n(this.a, this.b, this.c);
    }

    @Override  // f3.D
    public D setBackendName(String s) {
        if(s == null) {
            throw new NullPointerException("Null backendName");
        }
        this.a = s;
        return this;
    }

    @Override  // f3.D
    public D setExtras(byte[] arr_b) {
        this.b = arr_b;
        return this;
    }

    @Override  // f3.D
    public D setPriority(Priority priority0) {
        if(priority0 == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = priority0;
        return this;
    }
}

