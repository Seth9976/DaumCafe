package J1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.collection.f;
import androidx.constraintlayout.widget.q;
import androidx.versionedparcelable.VersionedParcel.ParcelException;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;

public final class g extends d {
    public final DataInputStream d;
    public final DataOutputStream e;
    public final DataInputStream f;
    public DataOutputStream g;
    public q h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public static final Charset m;

    static {
        g.m = Charset.forName("UTF-16");
    }

    public g(InputStream inputStream0, OutputStream outputStream0) {
        this(inputStream0, outputStream0, new f(), new f(), new f());
    }

    public g(InputStream inputStream0, OutputStream outputStream0, f f0, f f1, f f2) {
        super(f0, f1, f2);
        this.j = 0;
        this.k = -1;
        this.l = -1;
        DataOutputStream dataOutputStream0 = null;
        DataInputStream dataInputStream0 = inputStream0 == null ? null : new DataInputStream(new J1.f(this, inputStream0));
        this.d = dataInputStream0;
        if(outputStream0 != null) {
            dataOutputStream0 = new DataOutputStream(outputStream0);
        }
        this.e = dataOutputStream0;
        this.f = dataInputStream0;
        this.g = dataOutputStream0;
    }

    @Override  // J1.d
    public final d a() {
        return new g(this.f, this.g, this.a, this.b, this.c);
    }

    @Override  // J1.d
    public void closeField() {
        q q0 = this.h;
        if(q0 != null) {
            try {
                if(((ByteArrayOutputStream)q0.b).size() != 0) {
                    q q1 = this.h;
                    ((DataOutputStream)q1.c).flush();
                    ByteArrayOutputStream byteArrayOutputStream0 = (ByteArrayOutputStream)q1.b;
                    int v = byteArrayOutputStream0.size();
                    int v1 = q1.d << 16;
                    DataOutputStream dataOutputStream0 = (DataOutputStream)q1.e;
                    dataOutputStream0.writeInt(v1 | (v < 0xFFFF ? v : 0xFFFF));
                    if(v >= 0xFFFF) {
                        dataOutputStream0.writeInt(v);
                    }
                    byteArrayOutputStream0.writeTo(dataOutputStream0);
                }
                this.h = null;
            }
            catch(IOException iOException0) {
                throw new VersionedParcel.ParcelException(iOException0);
            }
        }
    }

    @Override  // J1.d
    public final CharSequence g() {
        return null;
    }

    @Override  // J1.d
    public boolean isStream() {
        return true;
    }

    @Override  // J1.d
    public final void l(CharSequence charSequence0) {
        if(!this.i) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    public final void p(Object object0) {
        int v = 0;
        if(object0 == null) {
            this.writeInt(0);
            return;
        }
        if(object0 instanceof Bundle) {
            this.writeInt(1);
            this.writeBundle(((Bundle)object0));
            return;
        }
        if(object0 instanceof String) {
            this.writeInt(3);
            this.writeString(((String)object0));
            return;
        }
        if(object0 instanceof String[]) {
            this.writeInt(4);
            this.k(((String[])object0));
            return;
        }
        if(object0 instanceof Boolean) {
            this.writeInt(5);
            this.writeBoolean(((Boolean)object0).booleanValue());
            return;
        }
        if(object0 instanceof boolean[]) {
            this.writeInt(6);
            this.writeInt(((boolean[])object0).length);
            while(v < ((boolean[])object0).length) {
                this.writeInt(((int)((boolean[])object0)[v]));
                ++v;
            }
            return;
        }
        if(object0 instanceof Double) {
            this.writeInt(7);
            this.writeDouble(((double)(((Double)object0))));
            return;
        }
        if(object0 instanceof double[]) {
            this.writeInt(8);
            this.writeInt(((double[])object0).length);
            while(v < ((double[])object0).length) {
                this.writeDouble(((double[])object0)[v]);
                ++v;
            }
            return;
        }
        if(object0 instanceof Integer) {
            this.writeInt(9);
            this.writeInt(((int)(((Integer)object0))));
            return;
        }
        if(object0 instanceof int[]) {
            this.writeInt(10);
            this.writeInt(((int[])object0).length);
            while(v < ((int[])object0).length) {
                this.writeInt(((int[])object0)[v]);
                ++v;
            }
            return;
        }
        if(object0 instanceof Long) {
            this.writeInt(11);
            this.writeLong(((long)(((Long)object0))));
            return;
        }
        if(object0 instanceof long[]) {
            this.writeInt(12);
            this.writeInt(((long[])object0).length);
            while(v < ((long[])object0).length) {
                this.writeLong(((long[])object0)[v]);
                ++v;
            }
            return;
        }
        if(object0 instanceof Float) {
            this.writeInt(13);
            this.writeFloat(((float)(((Float)object0))));
            return;
        }
        if(!(object0 instanceof float[])) {
            throw new IllegalArgumentException("Unsupported type " + object0.getClass());
        }
        this.writeInt(14);
        this.writeInt(((float[])object0).length);
        while(v < ((float[])object0).length) {
            this.writeFloat(((float[])object0)[v]);
            ++v;
        }
    }

    @Override  // J1.d
    public boolean readBoolean() {
        try {
            return this.f.readBoolean();
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public Bundle readBundle() {
        float[] arr_f1;
        long[] arr_v1;
        int[] arr_v;
        double[] arr_f;
        boolean[] arr_z;
        int v = this.readInt();
        if(v < 0) {
            return null;
        }
        Bundle bundle0 = new Bundle();
        for(int v1 = 0; v1 < v; ++v1) {
            String s = this.readString();
            int v2 = this.readInt();
            switch(v2) {
                case 0: {
                    bundle0.putParcelable(s, null);
                    break;
                }
                case 1: {
                    bundle0.putBundle(s, this.readBundle());
                    break;
                }
                case 2: {
                    bundle0.putBundle(s, this.readBundle());
                    break;
                }
                case 3: {
                    bundle0.putString(s, this.readString());
                    break;
                }
                case 4: {
                    bundle0.putStringArray(s, ((String[])this.f(new String[0])));
                    break;
                }
                case 5: {
                    bundle0.putBoolean(s, this.readBoolean());
                    break;
                }
                case 6: {
                    int v3 = this.readInt();
                    if(v3 < 0) {
                        arr_z = null;
                    }
                    else {
                        arr_z = new boolean[v3];
                        for(int v4 = 0; v4 < v3; ++v4) {
                            arr_z[v4] = this.readInt() != 0;
                        }
                    }
                    bundle0.putBooleanArray(s, arr_z);
                    break;
                }
                case 7: {
                    bundle0.putDouble(s, this.readDouble());
                    break;
                }
                case 8: {
                    int v5 = this.readInt();
                    if(v5 < 0) {
                        arr_f = null;
                    }
                    else {
                        arr_f = new double[v5];
                        for(int v6 = 0; v6 < v5; ++v6) {
                            arr_f[v6] = this.readDouble();
                        }
                    }
                    bundle0.putDoubleArray(s, arr_f);
                    break;
                }
                case 9: {
                    bundle0.putInt(s, this.readInt());
                    break;
                }
                case 10: {
                    int v7 = this.readInt();
                    if(v7 < 0) {
                        arr_v = null;
                    }
                    else {
                        arr_v = new int[v7];
                        for(int v8 = 0; v8 < v7; ++v8) {
                            arr_v[v8] = this.readInt();
                        }
                    }
                    bundle0.putIntArray(s, arr_v);
                    break;
                }
                case 11: {
                    bundle0.putLong(s, this.readLong());
                    break;
                }
                case 12: {
                    int v9 = this.readInt();
                    if(v9 < 0) {
                        arr_v1 = null;
                    }
                    else {
                        arr_v1 = new long[v9];
                        for(int v10 = 0; v10 < v9; ++v10) {
                            arr_v1[v10] = this.readLong();
                        }
                    }
                    bundle0.putLongArray(s, arr_v1);
                    break;
                }
                case 13: {
                    bundle0.putFloat(s, this.readFloat());
                    break;
                }
                case 14: {
                    int v11 = this.readInt();
                    if(v11 < 0) {
                        arr_f1 = null;
                    }
                    else {
                        arr_f1 = new float[v11];
                        for(int v12 = 0; v12 < v11; ++v12) {
                            arr_f1[v12] = this.readFloat();
                        }
                    }
                    bundle0.putFloatArray(s, arr_f1);
                    break;
                }
                default: {
                    throw new RuntimeException("Unknown type " + v2);
                }
            }
        }
        return bundle0;
    }

    @Override  // J1.d
    public byte[] readByteArray() {
        try {
            DataInputStream dataInputStream0 = this.f;
            int v = dataInputStream0.readInt();
            if(v > 0) {
                byte[] arr_b = new byte[v];
                dataInputStream0.readFully(arr_b);
                return arr_b;
            }
            return null;
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public double readDouble() {
        try {
            return this.f.readDouble();
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public boolean readField(int v) {
        try {
            while(true) {
                int v1 = this.k;
                if(v1 == v) {
                    return true;
                }
                if(String.valueOf(v1).compareTo(String.valueOf(v)) > 0) {
                    return false;
                }
                int v2 = this.j;
                int v3 = this.l;
                DataInputStream dataInputStream0 = this.d;
                if(v2 < v3) {
                    dataInputStream0.skip(((long)(v3 - v2)));
                }
                this.l = -1;
                int v4 = dataInputStream0.readInt();
                this.j = 0;
                int v5 = (v4 & 0xFFFF) == 0xFFFF ? dataInputStream0.readInt() : v4 & 0xFFFF;
                this.k = v4 >> 16 & 0xFFFF;
                this.l = v5;
            }
        }
        catch(IOException unused_ex) {
            return false;
        }
    }

    @Override  // J1.d
    public float readFloat() {
        try {
            return this.f.readFloat();
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public int readInt() {
        try {
            return this.f.readInt();
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public long readLong() {
        try {
            return this.f.readLong();
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public Parcelable readParcelable() {
        return null;
    }

    @Override  // J1.d
    public String readString() {
        try {
            DataInputStream dataInputStream0 = this.f;
            int v = dataInputStream0.readInt();
            if(v > 0) {
                byte[] arr_b = new byte[v];
                dataInputStream0.readFully(arr_b);
                return new String(arr_b, g.m);
            }
            return null;
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public IBinder readStrongBinder() {
        return null;
    }

    @Override  // J1.d
    public void setOutputField(int v) {
        this.closeField();
        q q0 = new q(v, this.e);
        this.h = q0;
        this.g = (DataOutputStream)q0.c;
    }

    @Override  // J1.d
    public void setSerializationFlags(boolean z, boolean z1) {
        if(!z) {
            throw new RuntimeException("Serialization of this object is not allowed");
        }
        this.i = z1;
    }

    @Override  // J1.d
    public void writeBoolean(boolean z) {
        try {
            this.g.writeBoolean(z);
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public void writeBundle(Bundle bundle0) {
        try {
            if(bundle0 == null) {
                this.g.writeInt(-1);
                return;
            }
            Set set0 = bundle0.keySet();
            this.g.writeInt(set0.size());
            Iterator iterator0 = set0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    return;
                }
                Object object0 = iterator0.next();
                this.writeString(((String)object0));
                this.p(bundle0.get(((String)object0)));
            }
        }
        catch(IOException iOException0) {
        }
        throw new VersionedParcel.ParcelException(iOException0);
    }

    @Override  // J1.d
    public void writeByteArray(byte[] arr_b) {
        try {
            if(arr_b != null) {
                this.g.writeInt(arr_b.length);
                this.g.write(arr_b);
                return;
            }
            this.g.writeInt(-1);
            return;
        }
        catch(IOException iOException0) {
        }
        throw new VersionedParcel.ParcelException(iOException0);
    }

    @Override  // J1.d
    public void writeByteArray(byte[] arr_b, int v, int v1) {
        try {
            if(arr_b != null) {
                this.g.writeInt(v1);
                this.g.write(arr_b, v, v1);
                return;
            }
            this.g.writeInt(-1);
            return;
        }
        catch(IOException iOException0) {
        }
        throw new VersionedParcel.ParcelException(iOException0);
    }

    @Override  // J1.d
    public void writeDouble(double f) {
        try {
            this.g.writeDouble(f);
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public void writeFloat(float f) {
        try {
            this.g.writeFloat(f);
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public void writeInt(int v) {
        try {
            this.g.writeInt(v);
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public void writeLong(long v) {
        try {
            this.g.writeLong(v);
        }
        catch(IOException iOException0) {
            throw new VersionedParcel.ParcelException(iOException0);
        }
    }

    @Override  // J1.d
    public void writeParcelable(Parcelable parcelable0) {
        if(!this.i) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override  // J1.d
    public void writeString(String s) {
        try {
            if(s != null) {
                byte[] arr_b = s.getBytes(g.m);
                this.g.writeInt(arr_b.length);
                this.g.write(arr_b);
                return;
            }
            this.g.writeInt(-1);
            return;
        }
        catch(IOException iOException0) {
        }
        throw new VersionedParcel.ParcelException(iOException0);
    }

    @Override  // J1.d
    public void writeStrongBinder(IBinder iBinder0) {
        if(!this.i) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override  // J1.d
    public void writeStrongInterface(IInterface iInterface0) {
        if(!this.i) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }
}

