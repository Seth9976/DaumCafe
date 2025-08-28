package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.S0;
import java.util.Collections;
import java.util.List;

public final class i extends S0 implements k {
    public i addAllStrings(Iterable iterable0) {
        this.c();
        j.w(((j)this.c), iterable0);
        return this;
    }

    public i addStrings(String s) {
        this.c();
        j.v(((j)this.c), s);
        return this;
    }

    public i addStringsBytes(ByteString byteString0) {
        this.c();
        j.y(((j)this.c), byteString0);
        return this;
    }

    public i clearStrings() {
        this.c();
        j.x(((j)this.c));
        return this;
    }

    @Override  // androidx.datastore.preferences.k
    public String getStrings(int v) {
        return ((j)this.c).getStrings(v);
    }

    @Override  // androidx.datastore.preferences.k
    public ByteString getStringsBytes(int v) {
        return ((j)this.c).getStringsBytes(v);
    }

    @Override  // androidx.datastore.preferences.k
    public int getStringsCount() {
        return ((j)this.c).getStringsCount();
    }

    @Override  // androidx.datastore.preferences.k
    public List getStringsList() {
        return Collections.unmodifiableList(((j)this.c).getStringsList());
    }

    public i setStrings(int v, String s) {
        this.c();
        j.u(((j)this.c), v, s);
        return this;
    }
}

