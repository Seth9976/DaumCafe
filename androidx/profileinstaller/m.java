package androidx.profileinstaller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;
import jeb.synthetic.TWR;

public final class m {
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public m(int v, int v1, long v2, long v3) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
    }

    public static m a(File file0) {
        m m0;
        DataInputStream dataInputStream0 = new DataInputStream(new FileInputStream(file0));
        try {
            m0 = new m(dataInputStream0.readInt(), dataInputStream0.readInt(), dataInputStream0.readLong(), dataInputStream0.readLong());
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(dataInputStream0, throwable0);
            throw throwable0;
        }
        dataInputStream0.close();
        return m0;
    }

    public final void b(File file0) {
        file0.delete();
        DataOutputStream dataOutputStream0 = new DataOutputStream(new FileOutputStream(file0));
        try {
            dataOutputStream0.writeInt(this.a);
            dataOutputStream0.writeInt(this.b);
            dataOutputStream0.writeLong(this.c);
            dataOutputStream0.writeLong(this.d);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(dataOutputStream0, throwable0);
            throw throwable0;
        }
        dataOutputStream0.close();
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && object0 instanceof m && (this.b == ((m)object0).b && this.c == ((m)object0).c && this.a == ((m)object0).a && this.d == ((m)object0).d);
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.b, this.c, this.a, this.d});
    }
}

