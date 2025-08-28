package e7;

import com.squareup.moshi.C;
import com.squareup.moshi.H;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader.Token;
import com.squareup.moshi.Q;

public final class a extends C {
    public final C a;

    public a(C c0) {
        super();
        this.a = c0;
    }

    public C delegate() {
        return this.a;
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        if(h0.peek() == JsonReader.Token.NULL) {
            throw new JsonDataException("Unexpected null at " + h0.getPath());
        }
        return this.a.fromJson(h0);
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        if(object0 == null) {
            throw new JsonDataException("Unexpected null at " + q0.getPath());
        }
        this.a.toJson(q0, object0);
    }

    @Override
    public String toString() {
        return this.a + ".nonNull()";
    }
}

