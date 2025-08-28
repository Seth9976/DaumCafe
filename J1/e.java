package J1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.f;
import androidx.compose.animation.j0;

public final class e extends d {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public e(Parcel parcel0) {
        this(parcel0, parcel0.dataPosition(), parcel0.dataSize(), "", new f(), new f(), new f());
    }

    public e(Parcel parcel0, int v, int v1, String s, f f0, f f1, f f2) {
        super(f0, f1, f2);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel0;
        this.f = v;
        this.g = v1;
        this.j = v;
        this.h = s;
    }

    @Override  // J1.d
    public final d a() {
        int v = this.e.dataPosition();
        return new e(this.e, v, (this.j == this.f ? this.g : this.j), j0.r(new StringBuilder(), this.h, "  "), this.a, this.b, this.c);
    }

    @Override  // J1.d
    public void closeField() {
        int v = this.i;
        if(v >= 0) {
            int v1 = this.d.get(v);
            int v2 = this.e.dataPosition();
            this.e.setDataPosition(v1);
            this.e.writeInt(v2 - v1);
            this.e.setDataPosition(v2);
        }
    }

    @Override  // J1.d
    public final CharSequence g() {
        return (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override  // J1.d
    public final void l(CharSequence charSequence0) {
        TextUtils.writeToParcel(charSequence0, this.e, 0);
    }

    @Override  // J1.d
    public boolean readBoolean() {
        return this.e.readInt() != 0;
    }

    @Override  // J1.d
    public Bundle readBundle() {
        return this.e.readBundle(e.class.getClassLoader());
    }

    @Override  // J1.d
    public byte[] readByteArray() {
        Parcel parcel0 = this.e;
        int v = parcel0.readInt();
        if(v < 0) {
            return null;
        }
        byte[] arr_b = new byte[v];
        parcel0.readByteArray(arr_b);
        return arr_b;
    }

    @Override  // J1.d
    public double readDouble() {
        return this.e.readDouble();
    }

    @Override  // J1.d
    public boolean readField(int v) {
        boolean z;
        while(this.j < this.g) {
            int v1 = this.k;
            if(v1 == v) {
                return true;
            }
            if(String.valueOf(v1).compareTo(String.valueOf(v)) > 0) {
                return false;
            }
            z = false;
            this.e.setDataPosition(this.j);
            int v2 = this.e.readInt();
            this.k = this.e.readInt();
            this.j += v2;
        }
        return this.k == v ? true : z;
    }

    @Override  // J1.d
    public float readFloat() {
        return this.e.readFloat();
    }

    @Override  // J1.d
    public int readInt() {
        return this.e.readInt();
    }

    @Override  // J1.d
    public long readLong() {
        return this.e.readLong();
    }

    @Override  // J1.d
    public Parcelable readParcelable() {
        return this.e.readParcelable(e.class.getClassLoader());
    }

    @Override  // J1.d
    public String readString() {
        return this.e.readString();
    }

    @Override  // J1.d
    public IBinder readStrongBinder() {
        return this.e.readStrongBinder();
    }

    @Override  // J1.d
    public void setOutputField(int v) {
        this.closeField();
        this.i = v;
        int v1 = this.e.dataPosition();
        this.d.put(v, v1);
        this.writeInt(0);
        this.writeInt(v);
    }

    @Override  // J1.d
    public void writeBoolean(boolean z) {
        this.e.writeInt(((int)z));
    }

    @Override  // J1.d
    public void writeBundle(Bundle bundle0) {
        this.e.writeBundle(bundle0);
    }

    @Override  // J1.d
    public void writeByteArray(byte[] arr_b) {
        Parcel parcel0 = this.e;
        if(arr_b != null) {
            parcel0.writeInt(arr_b.length);
            parcel0.writeByteArray(arr_b);
            return;
        }
        parcel0.writeInt(-1);
    }

    @Override  // J1.d
    public void writeByteArray(byte[] arr_b, int v, int v1) {
        Parcel parcel0 = this.e;
        if(arr_b != null) {
            parcel0.writeInt(arr_b.length);
            parcel0.writeByteArray(arr_b, v, v1);
            return;
        }
        parcel0.writeInt(-1);
    }

    @Override  // J1.d
    public void writeDouble(double f) {
        this.e.writeDouble(f);
    }

    @Override  // J1.d
    public void writeFloat(float f) {
        this.e.writeFloat(f);
    }

    @Override  // J1.d
    public void writeInt(int v) {
        this.e.writeInt(v);
    }

    @Override  // J1.d
    public void writeLong(long v) {
        this.e.writeLong(v);
    }

    @Override  // J1.d
    public void writeParcelable(Parcelable parcelable0) {
        this.e.writeParcelable(parcelable0, 0);
    }

    @Override  // J1.d
    public void writeString(String s) {
        this.e.writeString(s);
    }

    @Override  // J1.d
    public void writeStrongBinder(IBinder iBinder0) {
        this.e.writeStrongBinder(iBinder0);
    }

    @Override  // J1.d
    public void writeStrongInterface(IInterface iInterface0) {
        this.e.writeStrongInterface(iInterface0);
    }
}

