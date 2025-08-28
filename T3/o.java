package t3;

import j4.Y;

public abstract class O {
    public static final int DATA_FOURCC = 1684108385;
    public static final int FMT_FOURCC = 0x666D7420;
    public static final int RIFF_FOURCC = 1380533830;
    public static final int TYPE_ALAW = 6;
    public static final int TYPE_FLOAT = 3;
    public static final int TYPE_IMA_ADPCM = 17;
    public static final int TYPE_MLAW = 7;
    public static final int TYPE_PCM = 1;
    public static final int TYPE_WAVE_FORMAT_EXTENSIBLE = 0xFFFE;
    public static final int WAVE_FOURCC = 0x57415645;

    public static int getPcmEncodingForType(int v, int v1) {
        if(v != 1) {
            switch(v) {
                case 3: {
                    return v1 == 0x20 ? 4 : 0;
                }
                case 0xFFFE: {
                    break;
                }
                default: {
                    return 0;
                }
            }
        }
        return Y.getPcmEncoding(v1);
    }

    public static int getTypeForPcmEncoding(int v) {
        switch(v) {
            case 4: {
                return 3;
            }
            case 2: 
            case 3: 
            case 0x20000000: 
            case 0x30000000: {
                return 1;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }
}

