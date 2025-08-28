package J1;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.NetworkOnMainThreadException;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import androidx.collection.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public abstract class d {
    public final f a;
    public final f b;
    public final f c;

    public d(f f0, f f1, f f2) {
        super();
        this.a = f0;
        this.b = f1;
        this.c = f2;
    }

    public abstract d a();

    public final Class b(Class class0) {
        f f0 = this.c;
        Class class1 = (Class)f0.get(class0.getName());
        if(class1 == null) {
            class1 = Class.forName((class0.getPackage().getName() + "." + class0.getSimpleName() + "Parcelizer"), false, class0.getClassLoader());
            f0.put(class0.getName(), class1);
        }
        return class1;
    }

    public final Method c(String s) {
        f f0 = this.a;
        Method method0 = (Method)f0.get(s);
        if(method0 == null) {
            method0 = Class.forName(s, true, d.class.getClassLoader()).getDeclaredMethod("read", d.class);
            f0.put(s, method0);
        }
        return method0;
    }

    public abstract void closeField();

    public static int d(Object object0) {
        if(object0 instanceof String) {
            return 4;
        }
        if(object0 instanceof Parcelable) {
            return 2;
        }
        if(object0 instanceof h) {
            return 1;
        }
        if(object0 instanceof Serializable) {
            return 3;
        }
        if(object0 instanceof IBinder) {
            return 5;
        }
        if(object0 instanceof Integer) {
            return 7;
        }
        if(!(object0 instanceof Float)) {
            throw new IllegalArgumentException(object0.getClass().getName() + " cannot be VersionedParcelled");
        }
        return 8;
    }

    public final Method e(Class class0) {
        f f0 = this.b;
        Method method0 = (Method)f0.get(class0.getName());
        if(method0 == null) {
            method0 = this.b(class0).getDeclaredMethod("write", class0, d.class);
            f0.put(class0.getName(), method0);
        }
        return method0;
    }

    public final Object[] f(Object[] arr_object) {
        int v = this.readInt();
        if(v < 0) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList(v);
        if(v != 0) {
            switch(this.readInt()) {
                case 1: {
                    break;
                }
                case 2: {
                    while(v > 0) {
                        arrayList0.add(this.readParcelable());
                        --v;
                    }
                    return arrayList0.toArray(arr_object);
                }
                case 3: {
                    while(v > 0) {
                        arrayList0.add(this.i());
                        --v;
                    }
                    return arrayList0.toArray(arr_object);
                }
                case 4: {
                    while(v > 0) {
                        arrayList0.add(this.readString());
                        --v;
                    }
                    return arrayList0.toArray(arr_object);
                }
                case 5: {
                    while(v > 0) {
                        arrayList0.add(this.readStrongBinder());
                        --v;
                    }
                    return arrayList0.toArray(arr_object);
                }
                default: {
                    return arrayList0.toArray(arr_object);
                }
            }
            while(v > 0) {
                arrayList0.add(this.j());
                --v;
            }
        }
        return arrayList0.toArray(arr_object);
    }

    public abstract CharSequence g();

    public final Collection h(Collection collection0) {
        int v = this.readInt();
        if(v < 0) {
            return null;
        }
        if(v != 0) {
            switch(this.readInt()) {
                case 1: {
                    break;
                }
                case 2: {
                    while(v > 0) {
                        collection0.add(this.readParcelable());
                        --v;
                    }
                    return collection0;
                }
                case 3: {
                    while(v > 0) {
                        collection0.add(this.i());
                        --v;
                    }
                    return collection0;
                }
                case 4: {
                    while(v > 0) {
                        collection0.add(this.readString());
                        --v;
                    }
                    return collection0;
                }
                case 5: {
                    while(v > 0) {
                        collection0.add(this.readStrongBinder());
                        --v;
                    }
                    return collection0;
                }
                default: {
                    return collection0;
                }
            }
            while(v > 0) {
                collection0.add(this.j());
                --v;
            }
        }
        return collection0;
    }

    public final Serializable i() {
        String s = this.readString();
        if(s == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(this.readByteArray());
        try {
            return (Serializable)new c(byteArrayInputStream0).readObject();  // 初始化器: Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
        }
        catch(IOException iOException0) {
            throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + s + ")", iOException0);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + s + ")", classNotFoundException0);
        }
    }

    public boolean isStream() {
        return false;
    }

    public final h j() {
        String s = this.readString();
        if(s == null) {
            return null;
        }
        d d0 = this.a();
        try {
            return (h)this.c(s).invoke(null, d0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw invocationTargetException0.getCause() instanceof RuntimeException ? ((RuntimeException)invocationTargetException0.getCause()) : new RuntimeException("VersionedParcel encountered InvocationTargetException", invocationTargetException0);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", noSuchMethodException0);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", classNotFoundException0);
        }
    }

    public final void k(Object[] arr_object) {
        if(arr_object == null) {
            this.writeInt(-1);
            return;
        }
        this.writeInt(arr_object.length);
        if(arr_object.length > 0) {
            int v = 0;
            int v1 = d.d(arr_object[0]);
            this.writeInt(v1);
            switch(v1) {
                case 1: {
                    break;
                }
                case 2: {
                    while(v < arr_object.length) {
                        this.writeParcelable(((Parcelable)arr_object[v]));
                        ++v;
                    }
                    return;
                }
                case 3: {
                    while(v < arr_object.length) {
                        this.n(((Serializable)arr_object[v]));
                        ++v;
                    }
                    return;
                }
                case 4: {
                    while(v < arr_object.length) {
                        this.writeString(((String)arr_object[v]));
                        ++v;
                    }
                    return;
                }
                case 5: {
                    while(v < arr_object.length) {
                        this.writeStrongBinder(((IBinder)arr_object[v]));
                        ++v;
                    }
                    return;
                }
                default: {
                    return;
                }
            }
            while(v < arr_object.length) {
                this.o(((h)arr_object[v]));
                ++v;
            }
        }
    }

    public abstract void l(CharSequence arg1);

    public final void m(Collection collection0) {
        if(collection0 == null) {
            this.writeInt(-1);
            return;
        }
        int v = collection0.size();
        this.writeInt(v);
        if(v > 0) {
            Object object0 = collection0.iterator().next();
            int v1 = d.d(object0);
            this.writeInt(v1);
        alab1:
            switch(v1) {
                case 1: {
                    for(Object object1: collection0) {
                        this.o(((h)object1));
                    }
                    return;
                }
                case 2: {
                    for(Object object2: collection0) {
                        this.writeParcelable(((Parcelable)object2));
                    }
                    return;
                }
                case 3: {
                    for(Object object3: collection0) {
                        this.n(((Serializable)object3));
                    }
                    return;
                }
                case 4: {
                    for(Object object4: collection0) {
                        this.writeString(((String)object4));
                    }
                    return;
                }
                case 5: {
                    for(Object object5: collection0) {
                        this.writeStrongBinder(((IBinder)object5));
                    }
                    return;
                }
                case 7: {
                    for(Object object6: collection0) {
                        this.writeInt(((int)(((Integer)object6))));
                    }
                    return;
                }
                case 8: {
                    Iterator iterator6 = collection0.iterator();
                    while(true) {
                        if(!iterator6.hasNext()) {
                            break alab1;
                        }
                        Object object7 = iterator6.next();
                        this.writeFloat(((float)(((Float)object7))));
                    }
                }
            }
        }
    }

    public final void n(Serializable serializable0) {
        if(serializable0 == null) {
            this.writeString(null);
            return;
        }
        String s = serializable0.getClass().getName();
        this.writeString(s);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(byteArrayOutputStream0);
            objectOutputStream0.writeObject(serializable0);
            objectOutputStream0.close();
            this.writeByteArray(byteArrayOutputStream0.toByteArray());
        }
        catch(IOException iOException0) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + s + ")", iOException0);
        }
    }

    public final void o(h h0) {
        Class class0;
        if(h0 == null) {
            this.writeString(null);
            return;
        }
        try {
            class0 = this.b(h0.getClass());
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException(h0.getClass().getSimpleName() + " does not have a Parcelizer", classNotFoundException0);
        }
        this.writeString(class0.getName());
        d d0 = this.a();
        try {
            this.e(h0.getClass()).invoke(null, h0, d0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw invocationTargetException0.getCause() instanceof RuntimeException ? ((RuntimeException)invocationTargetException0.getCause()) : new RuntimeException("VersionedParcel encountered InvocationTargetException", invocationTargetException0);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", noSuchMethodException0);
        }
        catch(ClassNotFoundException classNotFoundException1) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", classNotFoundException1);
        }
        d0.closeField();
    }

    public Object[] readArray(Object[] arr_object, int v) {
        return this.readField(v) ? this.f(arr_object) : arr_object;
    }

    public abstract boolean readBoolean();

    public boolean readBoolean(boolean z, int v) {
        return this.readField(v) ? this.readBoolean() : z;
    }

    public boolean[] readBooleanArray(boolean[] arr_z, int v) {
        if(!this.readField(v)) {
            return arr_z;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        boolean[] arr_z1 = new boolean[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_z1[v2] = this.readInt() != 0;
        }
        return arr_z1;
    }

    public abstract Bundle readBundle();

    public Bundle readBundle(Bundle bundle0, int v) {
        return this.readField(v) ? this.readBundle() : bundle0;
    }

    public byte readByte(byte b, int v) {
        return this.readField(v) ? ((byte)(this.readInt() & 0xFF)) : b;
    }

    public abstract byte[] readByteArray();

    public byte[] readByteArray(byte[] arr_b, int v) {
        return this.readField(v) ? this.readByteArray() : arr_b;
    }

    public char[] readCharArray(char[] arr_c, int v) {
        if(!this.readField(v)) {
            return arr_c;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        char[] arr_c1 = new char[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_c1[v2] = (char)this.readInt();
        }
        return arr_c1;
    }

    public CharSequence readCharSequence(CharSequence charSequence0, int v) {
        return this.readField(v) ? this.g() : charSequence0;
    }

    public abstract double readDouble();

    public double readDouble(double f, int v) {
        return this.readField(v) ? this.readDouble() : f;
    }

    public double[] readDoubleArray(double[] arr_f, int v) {
        if(!this.readField(v)) {
            return arr_f;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        double[] arr_f1 = new double[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_f1[v2] = this.readDouble();
        }
        return arr_f1;
    }

    public Exception readException(Exception exception0, int v) {
        if(!this.readField(v)) {
            return exception0;
        }
        int v1 = this.readInt();
        if(v1 != 0) {
            String s = this.readString();
            switch(v1) {
                case -9: {
                    return (Exception)this.readParcelable();
                }
                case -7: {
                    return new UnsupportedOperationException(s);
                }
                case -6: {
                    return new NetworkOnMainThreadException();
                }
                case -5: {
                    return new IllegalStateException(s);
                }
                case -4: {
                    return new NullPointerException(s);
                }
                case -3: {
                    return new IllegalArgumentException(s);
                }
                case -2: {
                    return new BadParcelableException(s);
                }
                case -1: {
                    return new SecurityException(s);
                }
                default: {
                    return new RuntimeException("Unknown exception code: " + v1 + " msg " + s);
                }
            }
        }
        return exception0;
    }

    public abstract boolean readField(int arg1);

    public abstract float readFloat();

    public float readFloat(float f, int v) {
        return this.readField(v) ? this.readFloat() : f;
    }

    public float[] readFloatArray(float[] arr_f, int v) {
        if(!this.readField(v)) {
            return arr_f;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        float[] arr_f1 = new float[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_f1[v2] = this.readFloat();
        }
        return arr_f1;
    }

    public abstract int readInt();

    public int readInt(int v, int v1) {
        return this.readField(v1) ? this.readInt() : v;
    }

    public int[] readIntArray(int[] arr_v, int v) {
        if(!this.readField(v)) {
            return arr_v;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        int[] arr_v1 = new int[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_v1[v2] = this.readInt();
        }
        return arr_v1;
    }

    public List readList(List list0, int v) {
        return this.readField(v) ? ((List)this.h(new ArrayList())) : list0;
    }

    public abstract long readLong();

    public long readLong(long v, int v1) {
        return this.readField(v1) ? this.readLong() : v;
    }

    public long[] readLongArray(long[] arr_v, int v) {
        if(!this.readField(v)) {
            return arr_v;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        long[] arr_v1 = new long[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_v1[v2] = this.readLong();
        }
        return arr_v1;
    }

    public Map readMap(Map map0, int v) {
        if(!this.readField(v)) {
            return map0;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        Map map1 = new f();
        if(v1 == 0) {
            return map1;
        }
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        this.h(arrayList0);
        this.h(arrayList1);
        for(int v2 = 0; v2 < v1; ++v2) {
            map1.put(arrayList0.get(v2), arrayList1.get(v2));
        }
        return map1;
    }

    public abstract Parcelable readParcelable();

    public Parcelable readParcelable(Parcelable parcelable0, int v) {
        return this.readField(v) ? this.readParcelable() : parcelable0;
    }

    public Set readSet(Set set0, int v) {
        return this.readField(v) ? ((Set)this.h(new androidx.collection.h())) : set0;
    }

    public Size readSize(Size size0, int v) {
        if(!this.readField(v)) {
            return size0;
        }
        return this.readBoolean() ? new Size(this.readInt(), this.readInt()) : null;
    }

    public SizeF readSizeF(SizeF sizeF0, int v) {
        if(!this.readField(v)) {
            return sizeF0;
        }
        return this.readBoolean() ? new SizeF(this.readFloat(), this.readFloat()) : null;
    }

    public SparseBooleanArray readSparseBooleanArray(SparseBooleanArray sparseBooleanArray0, int v) {
        if(!this.readField(v)) {
            return sparseBooleanArray0;
        }
        int v1 = this.readInt();
        if(v1 < 0) {
            return null;
        }
        SparseBooleanArray sparseBooleanArray1 = new SparseBooleanArray(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            sparseBooleanArray1.put(this.readInt(), this.readBoolean());
        }
        return sparseBooleanArray1;
    }

    public abstract String readString();

    public String readString(String s, int v) {
        return this.readField(v) ? this.readString() : s;
    }

    public abstract IBinder readStrongBinder();

    public IBinder readStrongBinder(IBinder iBinder0, int v) {
        return this.readField(v) ? this.readStrongBinder() : iBinder0;
    }

    public h readVersionedParcelable(h h0, int v) {
        return this.readField(v) ? this.j() : h0;
    }

    public abstract void setOutputField(int arg1);

    public void setSerializationFlags(boolean z, boolean z1) {
    }

    public void writeArray(Object[] arr_object, int v) {
        this.setOutputField(v);
        this.k(arr_object);
    }

    public abstract void writeBoolean(boolean arg1);

    public void writeBoolean(boolean z, int v) {
        this.setOutputField(v);
        this.writeBoolean(z);
    }

    public void writeBooleanArray(boolean[] arr_z, int v) {
        this.setOutputField(v);
        if(arr_z != null) {
            this.writeInt(arr_z.length);
            for(int v1 = 0; v1 < arr_z.length; ++v1) {
                this.writeInt(((int)arr_z[v1]));
            }
            return;
        }
        this.writeInt(-1);
    }

    public abstract void writeBundle(Bundle arg1);

    public void writeBundle(Bundle bundle0, int v) {
        this.setOutputField(v);
        this.writeBundle(bundle0);
    }

    public void writeByte(byte b, int v) {
        this.setOutputField(v);
        this.writeInt(((int)b));
    }

    public abstract void writeByteArray(byte[] arg1);

    public void writeByteArray(byte[] arr_b, int v) {
        this.setOutputField(v);
        this.writeByteArray(arr_b);
    }

    public abstract void writeByteArray(byte[] arg1, int arg2, int arg3);

    public void writeByteArray(byte[] arr_b, int v, int v1, int v2) {
        this.setOutputField(v2);
        this.writeByteArray(arr_b, v, v1);
    }

    public void writeCharArray(char[] arr_c, int v) {
        this.setOutputField(v);
        if(arr_c != null) {
            this.writeInt(arr_c.length);
            for(int v1 = 0; v1 < arr_c.length; ++v1) {
                this.writeInt(((int)arr_c[v1]));
            }
            return;
        }
        this.writeInt(-1);
    }

    public void writeCharSequence(CharSequence charSequence0, int v) {
        this.setOutputField(v);
        this.l(charSequence0);
    }

    public abstract void writeDouble(double arg1);

    public void writeDouble(double f, int v) {
        this.setOutputField(v);
        this.writeDouble(f);
    }

    public void writeDoubleArray(double[] arr_f, int v) {
        this.setOutputField(v);
        if(arr_f != null) {
            this.writeInt(arr_f.length);
            for(int v1 = 0; v1 < arr_f.length; ++v1) {
                this.writeDouble(arr_f[v1]);
            }
            return;
        }
        this.writeInt(-1);
    }

    public void writeException(Exception exception0, int v) {
        this.setOutputField(v);
        int v1 = 0;
        if(exception0 == null) {
            this.writeInt(0);
            return;
        }
        if(exception0 instanceof Parcelable && exception0.getClass().getClassLoader() == Parcelable.class.getClassLoader()) {
            v1 = -9;
        }
        else if(exception0 instanceof SecurityException) {
            v1 = -1;
        }
        else if(exception0 instanceof BadParcelableException) {
            v1 = -2;
        }
        else if(exception0 instanceof IllegalArgumentException) {
            v1 = -3;
        }
        else if(exception0 instanceof NullPointerException) {
            v1 = -4;
        }
        else if(exception0 instanceof IllegalStateException) {
            v1 = -5;
        }
        else if(exception0 instanceof NetworkOnMainThreadException) {
            v1 = -6;
        }
        else if(exception0 instanceof UnsupportedOperationException) {
            v1 = -7;
        }
        this.writeInt(v1);
        if(v1 == 0) {
            throw exception0 instanceof RuntimeException ? ((RuntimeException)exception0) : new RuntimeException(exception0);
        }
        this.writeString(exception0.getMessage());
        if(v1 == -9) {
            this.writeParcelable(((Parcelable)exception0));
        }
    }

    public abstract void writeFloat(float arg1);

    public void writeFloat(float f, int v) {
        this.setOutputField(v);
        this.writeFloat(f);
    }

    public void writeFloatArray(float[] arr_f, int v) {
        this.setOutputField(v);
        if(arr_f != null) {
            this.writeInt(arr_f.length);
            for(int v1 = 0; v1 < arr_f.length; ++v1) {
                this.writeFloat(arr_f[v1]);
            }
            return;
        }
        this.writeInt(-1);
    }

    public abstract void writeInt(int arg1);

    public void writeInt(int v, int v1) {
        this.setOutputField(v1);
        this.writeInt(v);
    }

    public void writeIntArray(int[] arr_v, int v) {
        this.setOutputField(v);
        if(arr_v != null) {
            this.writeInt(arr_v.length);
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                this.writeInt(arr_v[v1]);
            }
            return;
        }
        this.writeInt(-1);
    }

    public void writeList(List list0, int v) {
        this.setOutputField(v);
        this.m(list0);
    }

    public abstract void writeLong(long arg1);

    public void writeLong(long v, int v1) {
        this.setOutputField(v1);
        this.writeLong(v);
    }

    public void writeLongArray(long[] arr_v, int v) {
        this.setOutputField(v);
        if(arr_v != null) {
            this.writeInt(arr_v.length);
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                this.writeLong(arr_v[v1]);
            }
            return;
        }
        this.writeInt(-1);
    }

    public void writeMap(Map map0, int v) {
        this.setOutputField(v);
        if(map0 == null) {
            this.writeInt(-1);
            return;
        }
        int v1 = map0.size();
        this.writeInt(v1);
        if(v1 == 0) {
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: map0.entrySet()) {
            arrayList0.add(((Map.Entry)object0).getKey());
            arrayList1.add(((Map.Entry)object0).getValue());
        }
        this.m(arrayList0);
        this.m(arrayList1);
    }

    public abstract void writeParcelable(Parcelable arg1);

    public void writeParcelable(Parcelable parcelable0, int v) {
        this.setOutputField(v);
        this.writeParcelable(parcelable0);
    }

    public void writeSerializable(Serializable serializable0, int v) {
        this.setOutputField(v);
        this.n(serializable0);
    }

    public void writeSet(Set set0, int v) {
        this.setOutputField(v);
        this.m(set0);
    }

    public void writeSize(Size size0, int v) {
        this.setOutputField(v);
        this.writeBoolean(size0 != null);
        if(size0 != null) {
            this.writeInt(size0.getWidth());
            this.writeInt(size0.getHeight());
        }
    }

    public void writeSizeF(SizeF sizeF0, int v) {
        this.setOutputField(v);
        this.writeBoolean(sizeF0 != null);
        if(sizeF0 != null) {
            this.writeFloat(sizeF0.getWidth());
            this.writeFloat(sizeF0.getHeight());
        }
    }

    public void writeSparseBooleanArray(SparseBooleanArray sparseBooleanArray0, int v) {
        this.setOutputField(v);
        if(sparseBooleanArray0 == null) {
            this.writeInt(-1);
            return;
        }
        int v1 = sparseBooleanArray0.size();
        this.writeInt(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            this.writeInt(sparseBooleanArray0.keyAt(v2));
            this.writeBoolean(sparseBooleanArray0.valueAt(v2));
        }
    }

    public abstract void writeString(String arg1);

    public void writeString(String s, int v) {
        this.setOutputField(v);
        this.writeString(s);
    }

    public abstract void writeStrongBinder(IBinder arg1);

    public void writeStrongBinder(IBinder iBinder0, int v) {
        this.setOutputField(v);
        this.writeStrongBinder(iBinder0);
    }

    public abstract void writeStrongInterface(IInterface arg1);

    public void writeStrongInterface(IInterface iInterface0, int v) {
        this.setOutputField(v);
        this.writeStrongInterface(iInterface0);
    }

    public void writeVersionedParcelable(h h0, int v) {
        this.setOutputField(v);
        this.o(h0);
    }
}

