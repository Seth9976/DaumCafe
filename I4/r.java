package i4;

import android.util.SparseArray;
import j4.J;
import j4.Y;
import j4.a;
import j4.c;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class r implements s {
    public final boolean a;
    public final Cipher b;
    public final SecretKeySpec c;
    public final Random d;
    public final c e;
    public boolean f;
    public J g;

    public r(File file0, byte[] arr_b, boolean z) {
        super();
        SecretKeySpec secretKeySpec0;
        Cipher cipher0;
        Random random0 = null;
        if(arr_b == null) {
            a.checkArgument(!z);
            cipher0 = null;
            secretKeySpec0 = null;
        }
        else {
            a.checkArgument(arr_b.length == 16);
            if(Y.SDK_INT == 18) {
                try {
                    cipher0 = Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
                    secretKeySpec0 = new SecretKeySpec(arr_b, "AES");
                    goto label_15;
                }
                catch(Throwable unused_ex) {
                }
                cipher0 = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                secretKeySpec0 = new SecretKeySpec(arr_b, "AES");
                goto label_15;
            }
            else {
                try {
                    cipher0 = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec0 = new SecretKeySpec(arr_b, "AES");
                    goto label_15;
                }
                catch(NoSuchAlgorithmException | NoSuchPaddingException noSuchAlgorithmException0) {
                }
                throw new IllegalStateException(noSuchAlgorithmException0);
            }
            secretKeySpec0 = new SecretKeySpec(arr_b, "AES");
        }
    label_15:
        this.a = z;
        this.b = cipher0;
        this.c = secretKeySpec0;
        if(z) {
            random0 = new Random();
        }
        this.d = random0;
        this.e = new c(file0);
    }

    public static int a(p p0, int v) {
        int v1 = p0.key.hashCode() + p0.id * 0x1F;
        if(v < 2) {
            long v2 = u.getContentLength(p0.getMetadata());
            return v1 * 0x1F + ((int)(v2 ^ v2 >>> 0x20));
        }
        return v1 * 0x1F + p0.getMetadata().hashCode();
    }

    public static p b(int v, DataInputStream dataInputStream0) {
        int v1 = dataInputStream0.readInt();
        String s = dataInputStream0.readUTF();
        if(v < 2) {
            long v2 = dataInputStream0.readLong();
            v v3 = new v();
            v.setContentLength(v3, v2);
            return new p(v1, s, w.EMPTY.copyWithMutationsApplied(v3));
        }
        return new p(v1, s, t.a(dataInputStream0));
    }

    @Override  // i4.s
    public void delete() {
        this.e.delete();
    }

    @Override  // i4.s
    public boolean exists() {
        return this.e.exists();
    }

    @Override  // i4.s
    public void initialize(long v) {
    }

    @Override  // i4.s
    public void load(HashMap hashMap0, SparseArray sparseArray0) {
        DataInputStream dataInputStream1;
        BufferedInputStream bufferedInputStream0;
        DataInputStream dataInputStream0;
        boolean z = true;
        a.checkState(!this.f);
        c c0 = this.e;
        if(c0.exists()) {
            try {
                dataInputStream0 = null;
                bufferedInputStream0 = new BufferedInputStream(c0.openRead());
                dataInputStream1 = new DataInputStream(bufferedInputStream0);
                goto label_10;
            }
            catch(IOException unused_ex) {
                goto label_43;
            }
            catch(Throwable throwable0) {
            }
            goto label_46;
            try {
            label_10:
                int v = dataInputStream1.readInt();
                if(v < 0 || v > 2) {
                    goto label_57;
                }
                else if((dataInputStream1.readInt() & 1) != 0) {
                    Cipher cipher0 = this.b;
                    if(cipher0 == null) {
                        goto label_55;
                    }
                    else {
                        byte[] arr_b = new byte[16];
                        dataInputStream1.readFully(arr_b);
                        IvParameterSpec ivParameterSpec0 = new IvParameterSpec(arr_b);
                        try {
                            cipher0.init(2, this.c, ivParameterSpec0);
                        }
                        catch(InvalidKeyException | InvalidAlgorithmParameterException invalidKeyException0) {
                            throw new IllegalStateException(invalidKeyException0);
                        }
                        dataInputStream1 = new DataInputStream(new CipherInputStream(bufferedInputStream0, cipher0));
                    label_26:
                        int v1 = dataInputStream1.readInt();
                        int v3 = 0;
                        for(int v2 = 0; v2 < v1; ++v2) {
                            p p0 = r.b(v, dataInputStream1);
                            hashMap0.put(p0.key, p0);
                            sparseArray0.put(p0.id, p0.key);
                            v3 += r.a(p0, v);
                        }
                        int v4 = dataInputStream1.readInt();
                        if(dataInputStream1.read() == -1) {
                            goto label_50;
                        }
                        else {
                            goto label_49;
                        }
                    }
                }
                else if(this.a) {
                    this.f = true;
                    goto label_26;
                }
                else {
                    goto label_26;
                }
                goto label_58;
            }
            catch(IOException unused_ex) {
                dataInputStream0 = dataInputStream1;
            }
            catch(Throwable throwable0) {
                dataInputStream0 = dataInputStream1;
                goto label_46;
            }
        label_43:
            if(dataInputStream0 != null) {
                Y.closeQuietly(dataInputStream0);
                goto label_58;
            label_46:
                if(dataInputStream0 != null) {
                    Y.closeQuietly(dataInputStream0);
                }
                throw throwable0;
            label_49:
                z = false;
            label_50:
                if(v4 == v3 && z) {
                    Y.closeQuietly(dataInputStream1);
                    return;
                }
                Y.closeQuietly(dataInputStream1);
                goto label_58;
            label_55:
                Y.closeQuietly(dataInputStream1);
                goto label_58;
            label_57:
                Y.closeQuietly(dataInputStream1);
            }
        label_58:
            hashMap0.clear();
            sparseArray0.clear();
            c0.delete();
        }
    }

    @Override  // i4.s
    public void onRemove(p p0, boolean z) {
        this.f = true;
    }

    @Override  // i4.s
    public void onUpdate(p p0) {
        this.f = true;
    }

    @Override  // i4.s
    public void storeFully(HashMap hashMap0) {
        DataOutputStream dataOutputStream0;
        Closeable closeable0;
        c c0;
        Cipher cipher0;
        try {
            cipher0 = this.b;
            c0 = this.e;
            closeable0 = null;
            OutputStream outputStream0 = c0.startWrite();
            J j0 = this.g;
            if(j0 == null) {
                this.g = new J(outputStream0);
            }
            else {
                j0.reset(outputStream0);
            }
            dataOutputStream0 = new DataOutputStream(this.g);
            goto label_13;
        }
        catch(Throwable throwable0) {
        }
        Y.closeQuietly(closeable0);
        throw throwable0;
        try {
        label_13:
            dataOutputStream0.writeInt(2);
            dataOutputStream0.writeInt(((int)this.a));
            if(this.a) {
                byte[] arr_b = new byte[16];
                this.d.nextBytes(arr_b);
                dataOutputStream0.write(arr_b);
                IvParameterSpec ivParameterSpec0 = new IvParameterSpec(arr_b);
                try {
                    cipher0.init(1, this.c, ivParameterSpec0);
                }
                catch(InvalidKeyException | InvalidAlgorithmParameterException invalidKeyException0) {
                    throw new IllegalStateException(invalidKeyException0);
                }
                dataOutputStream0.flush();
                dataOutputStream0 = new DataOutputStream(new CipherOutputStream(this.g, cipher0));
            }
            dataOutputStream0.writeInt(hashMap0.size());
            int v = 0;
            for(Object object0: hashMap0.values()) {
                dataOutputStream0.writeInt(((p)object0).id);
                dataOutputStream0.writeUTF(((p)object0).key);
                t.b(((p)object0).getMetadata(), dataOutputStream0);
                v += r.a(((p)object0), 2);
            }
            dataOutputStream0.writeInt(v);
            c0.endWrite(dataOutputStream0);
        }
        catch(Throwable throwable0) {
            closeable0 = dataOutputStream0;
            Y.closeQuietly(closeable0);
            throw throwable0;
        }
        Y.closeQuietly(null);
        this.f = false;
    }

    @Override  // i4.s
    public void storeIncremental(HashMap hashMap0) {
        if(!this.f) {
            return;
        }
        this.storeFully(hashMap0);
    }
}

