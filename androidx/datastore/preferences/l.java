package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.S0;

public final class l extends S0 implements n {
    public l clearBoolean() {
        this.c();
        m.J(((m)this.c));
        return this;
    }

    public l clearBytes() {
        this.c();
        m.F(((m)this.c));
        return this;
    }

    public l clearDouble() {
        this.c();
        m.D(((m)this.c));
        return this;
    }

    public l clearFloat() {
        this.c();
        m.L(((m)this.c));
        return this;
    }

    public l clearInteger() {
        this.c();
        m.t(((m)this.c));
        return this;
    }

    public l clearLong() {
        this.c();
        m.v(((m)this.c));
        return this;
    }

    public l clearString() {
        this.c();
        m.x(((m)this.c));
        return this;
    }

    public l clearStringSet() {
        this.c();
        m.B(((m)this.c));
        return this;
    }

    public l clearValue() {
        this.c();
        m.H(((m)this.c));
        return this;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean getBoolean() {
        return ((m)this.c).getBoolean();
    }

    @Override  // androidx.datastore.preferences.n
    public ByteString getBytes() {
        return ((m)this.c).getBytes();
    }

    @Override  // androidx.datastore.preferences.n
    public double getDouble() {
        return ((m)this.c).getDouble();
    }

    @Override  // androidx.datastore.preferences.n
    public float getFloat() {
        return ((m)this.c).getFloat();
    }

    @Override  // androidx.datastore.preferences.n
    public int getInteger() {
        return ((m)this.c).getInteger();
    }

    @Override  // androidx.datastore.preferences.n
    public long getLong() {
        return ((m)this.c).getLong();
    }

    @Override  // androidx.datastore.preferences.n
    public String getString() {
        return ((m)this.c).getString();
    }

    @Override  // androidx.datastore.preferences.n
    public ByteString getStringBytes() {
        return ((m)this.c).getStringBytes();
    }

    @Override  // androidx.datastore.preferences.n
    public j getStringSet() {
        return ((m)this.c).getStringSet();
    }

    @Override  // androidx.datastore.preferences.n
    public PreferencesProto.Value.ValueCase getValueCase() {
        return ((m)this.c).getValueCase();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasBoolean() {
        return ((m)this.c).hasBoolean();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasBytes() {
        return ((m)this.c).hasBytes();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasDouble() {
        return ((m)this.c).hasDouble();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasFloat() {
        return ((m)this.c).hasFloat();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasInteger() {
        return ((m)this.c).hasInteger();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasLong() {
        return ((m)this.c).hasLong();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasString() {
        return ((m)this.c).hasString();
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasStringSet() {
        return ((m)this.c).hasStringSet();
    }

    public l mergeStringSet(j j0) {
        this.c();
        m.A(((m)this.c), j0);
        return this;
    }

    public l setBoolean(boolean z) {
        this.c();
        m.I(((m)this.c), z);
        return this;
    }

    public l setBytes(ByteString byteString0) {
        this.c();
        m.E(((m)this.c), byteString0);
        return this;
    }

    public l setDouble(double f) {
        this.c();
        m.C(((m)this.c), f);
        return this;
    }

    public l setFloat(float f) {
        this.c();
        m.K(((m)this.c), f);
        return this;
    }

    public l setInteger(int v) {
        this.c();
        m.M(((m)this.c), v);
        return this;
    }

    public l setLong(long v) {
        this.c();
        m.u(((m)this.c), v);
        return this;
    }

    public l setString(String s) {
        this.c();
        m.w(s, ((m)this.c));
        return this;
    }

    public l setStringBytes(ByteString byteString0) {
        this.c();
        m.y(((m)this.c), byteString0);
        return this;
    }

    public l setStringSet(i i0) {
        this.c();
        m.z(((m)this.c), ((j)i0.build()));
        return this;
    }

    public l setStringSet(j j0) {
        this.c();
        m.z(((m)this.c), j0);
        return this;
    }
}

