package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import j4.Y;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import w3.r;
import w3.t;
import w3.v;
import w3.w;
import w3.y;

public final class d implements e {
    public d() {
        super();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void acquire() {
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void closeSession(byte[] arr_b) {
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public r createMediaCrypto(byte[] arr_b) {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public Class getExoMediaCryptoType() {
        return null;
    }

    public static d getInstance() {
        return new d();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public t getKeyRequest(byte[] arr_b, List list0, int v, HashMap hashMap0) {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public byte[] getPropertyByteArray(String s) {
        return Y.EMPTY_BYTE_ARRAY;
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public String getPropertyString(String s) {
        return "";
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public y getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public byte[] openSession() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public byte[] provideKeyResponse(byte[] arr_b, byte[] arr_b1) {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void provideProvisionResponse(byte[] arr_b) {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public Map queryKeyStatus(byte[] arr_b) {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void release() {
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void restoreKeys(byte[] arr_b, byte[] arr_b1) {
        throw new IllegalStateException();
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setOnEventListener(v v0) {
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setOnKeyStatusChangeListener(w w0) {
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setPropertyByteArray(String s, byte[] arr_b) {
    }

    @Override  // com.google.android.exoplayer2.drm.e
    public void setPropertyString(String s, String s1) {
    }
}

