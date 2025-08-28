package D3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import j4.E;
import j4.v;
import net.daum.android.cafe.widget.errorlayout.d;
import x3.w;

public abstract class r {
    public static final String[] a;

    static {
        r.a = new String[]{"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    }

    public static CommentFrame a(int v, E e0) {
        int v1 = e0.readInt();
        if(e0.readInt() == 1684108385) {
            e0.skipBytes(8);
            String s = e0.readNullTerminatedString(v1 - 16);
            return new CommentFrame("und", s, s);
        }
        v.w("MetadataUtil", "Failed to parse comment attribute: " + c.getAtomTypeString(v));
        return null;
    }

    public static ApicFrame b(E e0) {
        String s;
        int v = e0.readInt();
        if(e0.readInt() == 1684108385) {
            int v1 = c.parseFullAtomFlags(e0.readInt());
            if(v1 == 13) {
                s = "image/jpeg";
            }
            else {
                s = v1 == 14 ? "image/png" : null;
            }
            if(s == null) {
                d.g(v1, "Unrecognized cover art flags: ", "MetadataUtil");
                return null;
            }
            e0.skipBytes(4);
            byte[] arr_b = new byte[v - 16];
            e0.readBytes(arr_b, 0, v - 16);
            return new ApicFrame(s, null, 3, arr_b);
        }
        v.w("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    public static TextInformationFrame c(E e0, int v, String s) {
        int v1 = e0.readInt();
        if(e0.readInt() == 1684108385 && v1 >= 22) {
            e0.skipBytes(10);
            int v2 = e0.readUnsignedShort();
            if(v2 > 0) {
                String s1 = "" + v2;
                int v3 = e0.readUnsignedShort();
                if(v3 > 0) {
                    s1 = s1 + "/" + v3;
                }
                return new TextInformationFrame(s, null, s1);
            }
        }
        v.w("MetadataUtil", "Failed to parse index/count attribute: " + c.getAtomTypeString(v));
        return null;
    }

    public static TextInformationFrame d(E e0, int v, String s) {
        int v1 = e0.readInt();
        if(e0.readInt() == 1684108385) {
            e0.skipBytes(8);
            return new TextInformationFrame(s, null, e0.readNullTerminatedString(v1 - 16));
        }
        v.w("MetadataUtil", "Failed to parse text attribute: " + c.getAtomTypeString(v));
        return null;
    }

    public static Id3Frame e(int v, String s, E e0, boolean z, boolean z1) {
        int v1 = r.f(e0);
        if(z1) {
            v1 = Math.min(1, v1);
        }
        if(v1 >= 0) {
            return z ? new TextInformationFrame(s, null, Integer.toString(v1)) : new CommentFrame("und", s, Integer.toString(v1));
        }
        v.w("MetadataUtil", "Failed to parse uint8 attribute: " + c.getAtomTypeString(v));
        return null;
    }

    public static int f(E e0) {
        e0.skipBytes(4);
        if(e0.readInt() == 1684108385) {
            e0.skipBytes(8);
            return e0.readUnsignedByte();
        }
        v.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static Format getFormatWithMetadata(int v, Format format0, Metadata metadata0, Metadata metadata1, w w0) {
        switch(v) {
            case 1: {
                if(w0.hasGaplessInfo()) {
                    format0 = format0.copyWithGaplessInfo(w0.encoderDelay, w0.encoderPadding);
                }
                return metadata0 == null ? format0 : format0.copyWithMetadata(metadata0);
            }
            case 2: {
                if(metadata1 != null) {
                    for(int v1 = 0; v1 < metadata1.length(); ++v1) {
                        Entry metadata$Entry0 = metadata1.get(v1);
                        if(metadata$Entry0 instanceof MdtaMetadataEntry && "com.android.capture.fps".equals(((MdtaMetadataEntry)metadata$Entry0).key)) {
                            format0 = format0.copyWithMetadata(new Metadata(new Entry[]{((MdtaMetadataEntry)metadata$Entry0)}));
                        }
                    }
                }
                return format0;
            }
            default: {
                return format0;
            }
        }
    }

    public static Entry parseIlstElement(E e0) {
        Entry metadata$Entry25;
        Entry metadata$Entry24;
        Entry metadata$Entry23;
        Entry metadata$Entry22;
        Entry metadata$Entry21;
        Entry metadata$Entry20;
        Entry metadata$Entry19;
        Entry metadata$Entry18;
        Entry metadata$Entry17;
        Entry metadata$Entry16;
        Entry metadata$Entry15;
        Entry metadata$Entry14;
        Entry metadata$Entry13;
        Entry metadata$Entry12;
        Entry metadata$Entry11;
        Entry metadata$Entry10;
        Entry metadata$Entry9;
        Entry metadata$Entry8;
        Entry metadata$Entry7;
        Entry metadata$Entry6;
        Entry metadata$Entry5;
        Entry metadata$Entry4;
        Entry metadata$Entry3;
        Entry metadata$Entry2;
        Entry metadata$Entry1;
        int v = e0.readInt() + e0.getPosition();
        int v1 = e0.readInt();
        Entry metadata$Entry0 = null;
        try {
            if((v1 >> 24 & 0xFF) == 0xA9 || (v1 >> 24 & 0xFF) == 0xFD) {
                goto label_87;
            }
            else {
                switch(v1) {
                    case 757935405: {
                        goto label_59;
                    }
                    case 1631670868: {
                        goto label_29;
                    }
                    case 0x636F7672: {
                        goto label_26;
                    }
                    case 0x6370696C: {
                        goto label_23;
                    }
                    case 0x6469736B: {
                        goto label_14;
                    }
                    case 0x676E7265: {
                        int v2 = r.f(e0);
                        String s = v2 <= 0 || v2 > 0xC0 ? null : r.a[v2 - 1];
                        if(s == null) {
                            v.w("MetadataUtil", "Failed to parse standard genre code");
                        }
                        else {
                            metadata$Entry0 = new TextInformationFrame("TCON", null, s);
                        }
                        goto label_12;
                    }
                    case 0x70676170: {
                        goto label_50;
                    }
                    case 1920233063: {
                        goto label_47;
                    }
                    case 0x736F6161: {
                        goto label_41;
                    }
                    case 0x736F616C: {
                        goto label_35;
                    }
                    case 0x736F6172: {
                        goto label_38;
                    }
                    case 0x736F636F: {
                        goto label_44;
                    }
                    case 0x736F6E6D: {
                        goto label_32;
                    }
                    case 0x736F736E: {
                        goto label_53;
                    }
                    case 0x746D706F: {
                        goto label_20;
                    }
                    case 0x74726B6E: {
                        goto label_17;
                    }
                    case 0x74767368: {
                        goto label_56;
                    }
                }
            }
            goto label_119;
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
    label_12:
        e0.setPosition(v);
        return metadata$Entry0;
        try {
        label_14:
            metadata$Entry1 = r.c(e0, 0x6469736B, "TPOS");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry1;
        try {
        label_17:
            metadata$Entry2 = r.c(e0, 0x74726B6E, "TRCK");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry2;
        try {
        label_20:
            metadata$Entry3 = r.e(0x746D706F, "TBPM", e0, true, false);
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry3;
        try {
        label_23:
            metadata$Entry4 = r.e(0x6370696C, "TCMP", e0, true, true);
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry4;
        try {
        label_26:
            metadata$Entry5 = r.b(e0);
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry5;
        try {
        label_29:
            metadata$Entry6 = r.d(e0, 1631670868, "TPE2");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry6;
        try {
        label_32:
            metadata$Entry7 = r.d(e0, 0x736F6E6D, "TSOT");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry7;
        try {
        label_35:
            metadata$Entry8 = r.d(e0, 0x736F616C, "TSO2");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry8;
        try {
        label_38:
            metadata$Entry9 = r.d(e0, 0x736F6172, "TSOA");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry9;
        try {
        label_41:
            metadata$Entry10 = r.d(e0, 0x736F6161, "TSOP");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry10;
        try {
        label_44:
            metadata$Entry11 = r.d(e0, 0x736F636F, "TSOC");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry11;
        try {
        label_47:
            metadata$Entry12 = r.e(1920233063, "ITUNESADVISORY", e0, false, false);
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry12;
        try {
        label_50:
            metadata$Entry13 = r.e(0x70676170, "ITUNESGAPLESS", e0, false, true);
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry13;
        try {
        label_53:
            metadata$Entry14 = r.d(e0, 0x736F736E, "TVSHOWSORT");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry14;
        try {
        label_56:
            metadata$Entry15 = r.d(e0, 0x74767368, "TVSHOW");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry15;
    label_59:
        int v3 = -1;
        int v4 = -1;
        String s1 = null;
        String s2 = null;
        try {
            while(e0.getPosition() < v) {
                int v5 = e0.getPosition();
                int v6 = e0.readInt();
                int v7 = e0.readInt();
                e0.skipBytes(4);
                if(v7 == 1835360622) {
                    s1 = e0.readNullTerminatedString(v6 - 12);
                }
                else {
                    switch(v7) {
                        case 1684108385: {
                            v3 = v5;
                            v4 = v6;
                            e0.skipBytes(v6 - 12);
                            break;
                        }
                        case 0x6E616D65: {
                            s2 = e0.readNullTerminatedString(v6 - 12);
                            break;
                        }
                        default: {
                            e0.skipBytes(v6 - 12);
                            break;
                        }
                    }
                }
            }
            if(s1 != null && s2 != null && v3 != -1) {
                e0.setPosition(v3);
                e0.skipBytes(16);
                metadata$Entry0 = new InternalFrame(s1, s2, e0.readNullTerminatedString(v4 - 16));
            }
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry0;
        try {
        label_87:
            switch(0xFFFFFF & v1) {
                case 4280916: {
                    metadata$Entry16 = r.d(e0, v1, "TPE1");
                    break;
                }
                case 0x616C62: {
                    goto label_92;
                }
                case 6516084: {
                    goto label_95;
                }
                case 0x646179: {
                    goto label_101;
                }
                case 0x67656E: {
                    goto label_104;
                }
                case 0x677270: {
                    goto label_107;
                }
                case 7108978: {
                    goto label_110;
                }
                case 0x746F6F: {
                    goto label_116;
                }
                case 7233901: 
                case 0x74726B: {
                    goto label_113;
                }
                case 0x636F6D: 
                case 7828084: {
                    goto label_98;
                }
                default: {
                    goto label_119;
                }
            }
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry16;
        try {
        label_92:
            metadata$Entry17 = r.d(e0, v1, "TALB");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry17;
        try {
        label_95:
            metadata$Entry18 = r.a(v1, e0);
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry18;
        try {
        label_98:
            metadata$Entry19 = r.d(e0, v1, "TCOM");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry19;
        try {
        label_101:
            metadata$Entry20 = r.d(e0, v1, "TDRC");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry20;
        try {
        label_104:
            metadata$Entry21 = r.d(e0, v1, "TCON");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry21;
        try {
        label_107:
            metadata$Entry22 = r.d(e0, v1, "TIT1");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry22;
        try {
        label_110:
            metadata$Entry23 = r.d(e0, v1, "USLT");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry23;
        try {
        label_113:
            metadata$Entry24 = r.d(e0, v1, "TIT2");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry24;
        try {
        label_116:
            metadata$Entry25 = r.d(e0, v1, "TSSE");
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return metadata$Entry25;
        try {
        label_119:
            v.d("MetadataUtil", "Skipped unknown metadata entry: " + c.getAtomTypeString(v1));
        }
        catch(Throwable throwable0) {
            e0.setPosition(v);
            throw throwable0;
        }
        e0.setPosition(v);
        return null;
    }

    public static MdtaMetadataEntry parseMdtaMetadataEntryFromIlst(E e0, int v, String s) {
        int v1;
        while((v1 = e0.getPosition()) < v) {
            int v2 = e0.readInt();
            if(e0.readInt() == 1684108385) {
                int v3 = e0.readInt();
                int v4 = e0.readInt();
                byte[] arr_b = new byte[v2 - 16];
                e0.readBytes(arr_b, 0, v2 - 16);
                return new MdtaMetadataEntry(s, arr_b, v4, v3);
            }
            e0.setPosition(v1 + v2);
        }
        return null;
    }
}

