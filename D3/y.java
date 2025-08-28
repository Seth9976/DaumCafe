package D3;

import j4.a;
import j4.v;
import x3.E;

public final class y {
    public final E cryptoData;
    public final byte[] defaultInitializationVector;
    public final boolean isEncrypted;
    public final int perSampleIvSize;
    public final String schemeType;

    public y(boolean z, String s, int v, byte[] arr_b, int v1, int v2, byte[] arr_b1) {
        int v3 = 2;
        super();
        a.checkArgument(((boolean)((v == 0 ? 1 : 0) ^ (arr_b1 == null ? 1 : 0))));
        this.isEncrypted = z;
        this.schemeType = s;
        this.perSampleIvSize = v;
        this.defaultInitializationVector = arr_b1;
        if(s == null) {
            v3 = 1;
        }
        else {
            switch(s) {
                case "cbc1": 
                case "cbcs": {
                    break;
                }
                case "cenc": {
                    v3 = 1;
                    break;
                }
                case "cens": {
                    v3 = 1;
                    break;
                }
                default: {
                    v.w("TrackEncryptionBox", "Unsupported protection scheme type \'" + s + "\'. Assuming AES-CTR crypto mode.");
                    v3 = 1;
                }
            }
        }
        this.cryptoData = new E(v3, arr_b, v1, v2);
    }
}

