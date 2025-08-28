package com.google.android.exoplayer2.drm;

import D3.v;
import android.annotation.TargetApi;
import android.media.MediaDrm.KeyRequest;
import android.media.MediaDrm.ProvisionRequest;
import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import android.os.PersistableBundle;
import android.text.TextUtils;
import j4.E;
import j4.Y;
import j4.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import r3.k;
import w3.A;
import w3.B;
import w3.C;
import w3.r;
import w3.t;
import w3.w;
import w3.x;
import w3.y;
import w3.z;

public final class f implements e {
    public static final x DEFAULT_PROVIDER;
    public final UUID a;
    public final MediaDrm b;
    public int c;

    static {
        f.DEFAULT_PROVIDER = new B();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f(UUID uUID0) {
        super();
        a.checkNotNull(uUID0);
        a.checkArgument(!k.COMMON_PSSH_UUID.equals(uUID0), "Use C.CLEARKEY_UUID instead");
        this.a = uUID0;
        MediaDrm mediaDrm0 = new MediaDrm(f.a(uUID0));
        this.b = mediaDrm0;
        this.c = 1;
        if(k.WIDEVINE_UUID.equals(uUID0) && "ASUS_Z00AD".equals(Y.MODEL)) {
            mediaDrm0.setPropertyString("securityLevel", "L3");
        }
    }

    public static UUID a(UUID uUID0) {
        return Y.SDK_INT >= 27 || !k.CLEARKEY_UUID.equals(uUID0) ? uUID0 : k.COMMON_PSSH_UUID;
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void acquire() {
        __monitor_enter(this);
        try {
            a.checkState(this.c > 0);
            ++this.c;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void closeSession(byte[] arr_b) {
        this.b.closeSession(arr_b);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public r createMediaCrypto(byte[] arr_b) {
        return this.createMediaCrypto(arr_b);
    }

    // 去混淆评级： 低(20)
    public z createMediaCrypto(byte[] arr_b) {
        return Y.SDK_INT >= 21 || !k.WIDEVINE_UUID.equals(this.a) || !"L3".equals(this.getPropertyString("securityLevel")) ? new z(f.a(this.a), arr_b, false) : new z(f.a(this.a), arr_b, true);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public Class getExoMediaCryptoType() {
        return z.class;
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public t getKeyRequest(byte[] arr_b, List list0, int v, HashMap hashMap0) {
        String s2;
        byte[] arr_b7;
        SchemeData drmInitData$SchemeData0;
        UUID uUID0 = this.a;
        if(list0 == null) {
            drmInitData$SchemeData0 = null;
            arr_b7 = null;
            s2 = null;
        }
        else {
            if(k.WIDEVINE_UUID.equals(uUID0)) {
                if(Y.SDK_INT >= 28 && list0.size() > 1) {
                    SchemeData drmInitData$SchemeData1 = (SchemeData)list0.get(0);
                    int v1 = 0;
                    int v2 = 0;
                    while(v1 < list0.size()) {
                        SchemeData drmInitData$SchemeData2 = (SchemeData)list0.get(v1);
                        byte[] arr_b1 = drmInitData$SchemeData2.data;
                        if(!Y.areEqual(drmInitData$SchemeData2.mimeType, drmInitData$SchemeData1.mimeType) || !Y.areEqual(drmInitData$SchemeData2.licenseServerUrl, drmInitData$SchemeData1.licenseServerUrl) || !v.isPsshAtom(arr_b1)) {
                            goto label_27;
                        }
                        v2 += arr_b1.length;
                        ++v1;
                    }
                    byte[] arr_b2 = new byte[v2];
                    int v4 = 0;
                    for(int v3 = 0; v3 < list0.size(); ++v3) {
                        byte[] arr_b3 = (byte[])Y.castNonNull(((SchemeData)list0.get(v3)).data);
                        System.arraycopy(arr_b3, 0, arr_b2, v4, arr_b3.length);
                        v4 += arr_b3.length;
                    }
                    drmInitData$SchemeData0 = drmInitData$SchemeData1.copyWithData(arr_b2);
                    goto label_37;
                }
            label_27:
                int v5 = 0;
                while(v5 < list0.size()) {
                    SchemeData drmInitData$SchemeData3 = (SchemeData)list0.get(v5);
                    int v6 = v.parseVersion(drmInitData$SchemeData3.data);
                    if((Y.SDK_INT >= 23 || v6 != 0) && (Y.SDK_INT < 23 || v6 != 1)) {
                        ++v5;
                        continue;
                    }
                    drmInitData$SchemeData0 = drmInitData$SchemeData3;
                    goto label_37;
                }
            }
            drmInitData$SchemeData0 = (SchemeData)list0.get(0);
        label_37:
            byte[] arr_b4 = (byte[])a.checkNotNull(drmInitData$SchemeData0.data);
            UUID uUID1 = k.PLAYREADY_UUID;
            if(uUID1.equals(uUID0)) {
                byte[] arr_b5 = v.parseSchemeSpecificData(arr_b4, uUID0);
                if(arr_b5 != null) {
                    arr_b4 = arr_b5;
                }
                E e0 = new E(arr_b4);
                int v7 = e0.readLittleEndianInt();
                if(e0.readLittleEndianShort() != 1 || e0.readLittleEndianShort() != 1) {
                    j4.v.i("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                else {
                    String s = e0.readString(e0.readLittleEndianShort(), Charset.forName("UTF-16LE"));
                    if(!s.contains("<LA_URL>")) {
                        int v8 = s.indexOf("</DATA>");
                        if(v8 == -1) {
                            j4.v.w("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String s1 = s.substring(0, v8) + "<LA_URL>https://x</LA_URL>" + s.substring(v8);
                        ByteBuffer byteBuffer0 = ByteBuffer.allocate(v7 + 52);
                        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
                        byteBuffer0.putInt(v7 + 52);
                        byteBuffer0.putShort(1);
                        byteBuffer0.putShort(1);
                        byteBuffer0.putShort(((short)(s1.length() * 2)));
                        byteBuffer0.put(s1.getBytes(Charset.forName("UTF-16LE")));
                        arr_b4 = byteBuffer0.array();
                    }
                }
                arr_b4 = v.buildPsshAtom(uUID1, arr_b4);
            }
            int v9 = Y.SDK_INT;
            if(v9 < 23 && k.WIDEVINE_UUID.equals(uUID0) || uUID1.equals(uUID0) && "Amazon".equals(Y.MANUFACTURER) && ("AFTB".equals(Y.MODEL) || "AFTS".equals(Y.MODEL) || "AFTM".equals(Y.MODEL) || "AFTT".equals(Y.MODEL))) {
                byte[] arr_b6 = v.parseSchemeSpecificData(arr_b4, uUID0);
                if(arr_b6 != null) {
                    arr_b4 = arr_b6;
                }
            }
            arr_b7 = arr_b4;
            s2 = v9 >= 26 || !k.CLEARKEY_UUID.equals(uUID0) || !"video/mp4".equals(drmInitData$SchemeData0.mimeType) && !"audio/mp4".equals(drmInitData$SchemeData0.mimeType) ? drmInitData$SchemeData0.mimeType : "cenc";
        }
        MediaDrm.KeyRequest mediaDrm$KeyRequest0 = this.b.getKeyRequest(arr_b, arr_b7, s2, v, hashMap0);
        byte[] arr_b8 = mediaDrm$KeyRequest0.getData();
        if(k.CLEARKEY_UUID.equals(uUID0)) {
            arr_b8 = w3.a.adjustRequestData(arr_b8);
        }
        String s3 = mediaDrm$KeyRequest0.getDefaultUrl();
        if("https://x".equals(s3)) {
            s3 = "";
        }
        if(TextUtils.isEmpty(s3) && drmInitData$SchemeData0 != null && !TextUtils.isEmpty(drmInitData$SchemeData0.licenseServerUrl)) {
            s3 = drmInitData$SchemeData0.licenseServerUrl;
        }
        return new t(arr_b8, s3);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    @TargetApi(28)
    public PersistableBundle getMetrics() {
        return Y.SDK_INT >= 28 ? this.b.getMetrics() : null;
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public byte[] getPropertyByteArray(String s) {
        return this.b.getPropertyByteArray(s);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public String getPropertyString(String s) {
        return this.b.getPropertyString(s);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public y getProvisionRequest() {
        MediaDrm.ProvisionRequest mediaDrm$ProvisionRequest0 = this.b.getProvisionRequest();
        return new y(mediaDrm$ProvisionRequest0.getData(), mediaDrm$ProvisionRequest0.getDefaultUrl());
    }

    public static boolean isCryptoSchemeSupported(UUID uUID0) {
        return MediaDrm.isCryptoSchemeSupported(f.a(uUID0));
    }

    public static f newInstance(UUID uUID0) {
        try {
            return new f(uUID0);
        }
        catch(UnsupportedSchemeException unsupportedSchemeException0) {
            throw new UnsupportedDrmException(1, unsupportedSchemeException0);
        }
        catch(Exception exception0) {
            throw new UnsupportedDrmException(2, exception0);
        }
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public byte[] openSession() {
        return this.b.openSession();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public byte[] provideKeyResponse(byte[] arr_b, byte[] arr_b1) {
        if(k.CLEARKEY_UUID.equals(this.a)) {
            arr_b1 = w3.a.adjustResponseData(arr_b1);
        }
        return this.b.provideKeyResponse(arr_b, arr_b1);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void provideProvisionResponse(byte[] arr_b) {
        this.b.provideProvisionResponse(arr_b);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public Map queryKeyStatus(byte[] arr_b) {
        return this.b.queryKeyStatus(arr_b);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void release() {
        __monitor_enter(this);
        try {
            int v = this.c - 1;
            this.c = v;
            if(v == 0) {
                this.b.release();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void restoreKeys(byte[] arr_b, byte[] arr_b1) {
        this.b.restoreKeys(arr_b, arr_b1);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setOnEventListener(w3.v v0) {
        C c0 = v0 == null ? null : new C(this, v0);
        this.b.setOnEventListener(c0);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setOnKeyStatusChangeListener(w w0) {
        if(Y.SDK_INT < 23) {
            throw new UnsupportedOperationException();
        }
        A a0 = w0 == null ? null : new A(this);
        this.b.setOnKeyStatusChangeListener(a0, null);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setPropertyByteArray(String s, byte[] arr_b) {
        this.b.setPropertyByteArray(s, arr_b);
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setPropertyString(String s, String s1) {
        this.b.setPropertyString(s, s1);
    }
}

