package J3;

import M3.a;
import N3.i;
import com.google.android.exoplayer2.Format;

public final class c implements d {
    @Override  // J3.d
    public b createDecoder(Format format0) {
        String s = format0.sampleMimeType;
        if(s != null) {
            switch(s) {
                case "application/id3": {
                    return new i();
                }
                case "application/x-emsg": {
                    return new K3.b();
                }
                case "application/x-icy": {
                    return new a();
                }
                case "application/x-scte35": {
                    return new O3.b();
                }
            }
        }
        throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + s);
    }

    // 去混淆评级： 低(40)
    @Override  // J3.d
    public boolean supportsFormat(Format format0) {
        return "application/id3".equals(format0.sampleMimeType) || "application/x-emsg".equals(format0.sampleMimeType) || "application/x-scte35".equals(format0.sampleMimeType) || "application/x-icy".equals(format0.sampleMimeType);
    }
}

