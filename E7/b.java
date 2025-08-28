package e7;

import com.squareup.moshi.C;
import com.squareup.moshi.H;
import com.squareup.moshi.JsonReader.Token;
import com.squareup.moshi.Q;

public final class b extends C {
    public final C a;

    public b(C c0) {
        super();
        this.a = c0;
    }

    public C delegate() {
        return this.a;
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return h0.peek() == JsonReader.Token.NULL ? h0.nextNull() : this.a.fromJson(h0);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        if(object0 == null) {
            q0.nullValue();
            return;
        }
        this.a.toJson(q0, object0);
    }

    @Override
    public String toString() {
        return this.a + ".nullSafe()";
    }
}

