package okhttp3;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class z {
    public static final y Companion;
    public static final z TLS_AES_128_CCM_8_SHA256;
    public static final z TLS_AES_128_CCM_SHA256;
    public static final z TLS_AES_128_GCM_SHA256;
    public static final z TLS_AES_256_GCM_SHA384;
    public static final z TLS_CHACHA20_POLY1305_SHA256;
    public static final z TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA;
    public static final z TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_DHE_DSS_WITH_AES_128_CBC_SHA;
    public static final z TLS_DHE_DSS_WITH_AES_128_CBC_SHA256;
    public static final z TLS_DHE_DSS_WITH_AES_128_GCM_SHA256;
    public static final z TLS_DHE_DSS_WITH_AES_256_CBC_SHA;
    public static final z TLS_DHE_DSS_WITH_AES_256_CBC_SHA256;
    public static final z TLS_DHE_DSS_WITH_AES_256_GCM_SHA384;
    public static final z TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA;
    public static final z TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA;
    public static final z TLS_DHE_DSS_WITH_DES_CBC_SHA;
    public static final z TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA;
    public static final z TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_DHE_RSA_WITH_AES_128_CBC_SHA;
    public static final z TLS_DHE_RSA_WITH_AES_128_CBC_SHA256;
    public static final z TLS_DHE_RSA_WITH_AES_128_GCM_SHA256;
    public static final z TLS_DHE_RSA_WITH_AES_256_CBC_SHA;
    public static final z TLS_DHE_RSA_WITH_AES_256_CBC_SHA256;
    public static final z TLS_DHE_RSA_WITH_AES_256_GCM_SHA384;
    public static final z TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA;
    public static final z TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA;
    public static final z TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
    public static final z TLS_DHE_RSA_WITH_DES_CBC_SHA;
    public static final z TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA;
    public static final z TLS_DH_anon_EXPORT_WITH_RC4_40_MD5;
    public static final z TLS_DH_anon_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_DH_anon_WITH_AES_128_CBC_SHA;
    public static final z TLS_DH_anon_WITH_AES_128_CBC_SHA256;
    public static final z TLS_DH_anon_WITH_AES_128_GCM_SHA256;
    public static final z TLS_DH_anon_WITH_AES_256_CBC_SHA;
    public static final z TLS_DH_anon_WITH_AES_256_CBC_SHA256;
    public static final z TLS_DH_anon_WITH_AES_256_GCM_SHA384;
    public static final z TLS_DH_anon_WITH_DES_CBC_SHA;
    public static final z TLS_DH_anon_WITH_RC4_128_MD5;
    public static final z TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA;
    public static final z TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256;
    public static final z TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;
    public static final z TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA;
    public static final z TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384;
    public static final z TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;
    public static final z TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;
    public static final z TLS_ECDHE_ECDSA_WITH_NULL_SHA;
    public static final z TLS_ECDHE_ECDSA_WITH_RC4_128_SHA;
    public static final z TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA;
    public static final z TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA;
    public static final z TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256;
    public static final z TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA;
    public static final z TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256;
    public static final z TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;
    public static final z TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA;
    public static final z TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384;
    public static final z TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;
    public static final z TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
    public static final z TLS_ECDHE_RSA_WITH_NULL_SHA;
    public static final z TLS_ECDHE_RSA_WITH_RC4_128_SHA;
    public static final z TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA;
    public static final z TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256;
    public static final z TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256;
    public static final z TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA;
    public static final z TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384;
    public static final z TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384;
    public static final z TLS_ECDH_ECDSA_WITH_NULL_SHA;
    public static final z TLS_ECDH_ECDSA_WITH_RC4_128_SHA;
    public static final z TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_ECDH_RSA_WITH_AES_128_CBC_SHA;
    public static final z TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256;
    public static final z TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256;
    public static final z TLS_ECDH_RSA_WITH_AES_256_CBC_SHA;
    public static final z TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384;
    public static final z TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384;
    public static final z TLS_ECDH_RSA_WITH_NULL_SHA;
    public static final z TLS_ECDH_RSA_WITH_RC4_128_SHA;
    public static final z TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_ECDH_anon_WITH_AES_128_CBC_SHA;
    public static final z TLS_ECDH_anon_WITH_AES_256_CBC_SHA;
    public static final z TLS_ECDH_anon_WITH_NULL_SHA;
    public static final z TLS_ECDH_anon_WITH_RC4_128_SHA;
    public static final z TLS_EMPTY_RENEGOTIATION_INFO_SCSV;
    public static final z TLS_FALLBACK_SCSV;
    public static final z TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5;
    public static final z TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA;
    public static final z TLS_KRB5_EXPORT_WITH_RC4_40_MD5;
    public static final z TLS_KRB5_EXPORT_WITH_RC4_40_SHA;
    public static final z TLS_KRB5_WITH_3DES_EDE_CBC_MD5;
    public static final z TLS_KRB5_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_KRB5_WITH_DES_CBC_MD5;
    public static final z TLS_KRB5_WITH_DES_CBC_SHA;
    public static final z TLS_KRB5_WITH_RC4_128_MD5;
    public static final z TLS_KRB5_WITH_RC4_128_SHA;
    public static final z TLS_PSK_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_PSK_WITH_AES_128_CBC_SHA;
    public static final z TLS_PSK_WITH_AES_256_CBC_SHA;
    public static final z TLS_PSK_WITH_RC4_128_SHA;
    public static final z TLS_RSA_EXPORT_WITH_DES40_CBC_SHA;
    public static final z TLS_RSA_EXPORT_WITH_RC4_40_MD5;
    public static final z TLS_RSA_WITH_3DES_EDE_CBC_SHA;
    public static final z TLS_RSA_WITH_AES_128_CBC_SHA;
    public static final z TLS_RSA_WITH_AES_128_CBC_SHA256;
    public static final z TLS_RSA_WITH_AES_128_GCM_SHA256;
    public static final z TLS_RSA_WITH_AES_256_CBC_SHA;
    public static final z TLS_RSA_WITH_AES_256_CBC_SHA256;
    public static final z TLS_RSA_WITH_AES_256_GCM_SHA384;
    public static final z TLS_RSA_WITH_CAMELLIA_128_CBC_SHA;
    public static final z TLS_RSA_WITH_CAMELLIA_256_CBC_SHA;
    public static final z TLS_RSA_WITH_DES_CBC_SHA;
    public static final z TLS_RSA_WITH_NULL_MD5;
    public static final z TLS_RSA_WITH_NULL_SHA;
    public static final z TLS_RSA_WITH_NULL_SHA256;
    public static final z TLS_RSA_WITH_RC4_128_MD5;
    public static final z TLS_RSA_WITH_RC4_128_SHA;
    public static final z TLS_RSA_WITH_SEED_CBC_SHA;
    public final String a;
    public static final x b;
    public static final LinkedHashMap c;

    @f
    public final String -deprecated_javaName() {
        return this.a;
    }

    static {
        y y0 = new y(null);
        z.Companion = y0;
        z.b = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.c = new LinkedHashMap();
        z.TLS_RSA_WITH_NULL_MD5 = y.access$init(y0, "SSL_RSA_WITH_NULL_MD5", 1);
        z.TLS_RSA_WITH_NULL_SHA = y.access$init(y0, "SSL_RSA_WITH_NULL_SHA", 2);
        z.TLS_RSA_EXPORT_WITH_RC4_40_MD5 = y.access$init(y0, "SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        z.TLS_RSA_WITH_RC4_128_MD5 = y.access$init(y0, "SSL_RSA_WITH_RC4_128_MD5", 4);
        z.TLS_RSA_WITH_RC4_128_SHA = y.access$init(y0, "SSL_RSA_WITH_RC4_128_SHA", 5);
        z.TLS_RSA_EXPORT_WITH_DES40_CBC_SHA = y.access$init(y0, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        z.TLS_RSA_WITH_DES_CBC_SHA = y.access$init(y0, "SSL_RSA_WITH_DES_CBC_SHA", 9);
        z.TLS_RSA_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        z.TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA = y.access$init(y0, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        z.TLS_DHE_DSS_WITH_DES_CBC_SHA = y.access$init(y0, "SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        z.TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        z.TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA = y.access$init(y0, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        z.TLS_DHE_RSA_WITH_DES_CBC_SHA = y.access$init(y0, "SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        z.TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        z.TLS_DH_anon_EXPORT_WITH_RC4_40_MD5 = y.access$init(y0, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        z.TLS_DH_anon_WITH_RC4_128_MD5 = y.access$init(y0, "SSL_DH_anon_WITH_RC4_128_MD5", 24);
        z.TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA = y.access$init(y0, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        z.TLS_DH_anon_WITH_DES_CBC_SHA = y.access$init(y0, "SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        z.TLS_DH_anon_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        z.TLS_KRB5_WITH_DES_CBC_SHA = y.access$init(y0, "TLS_KRB5_WITH_DES_CBC_SHA", 30);
        z.TLS_KRB5_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 0x1F);
        z.TLS_KRB5_WITH_RC4_128_SHA = y.access$init(y0, "TLS_KRB5_WITH_RC4_128_SHA", 0x20);
        z.TLS_KRB5_WITH_DES_CBC_MD5 = y.access$init(y0, "TLS_KRB5_WITH_DES_CBC_MD5", 34);
        z.TLS_KRB5_WITH_3DES_EDE_CBC_MD5 = y.access$init(y0, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        z.TLS_KRB5_WITH_RC4_128_MD5 = y.access$init(y0, "TLS_KRB5_WITH_RC4_128_MD5", 36);
        z.TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA = y.access$init(y0, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        z.TLS_KRB5_EXPORT_WITH_RC4_40_SHA = y.access$init(y0, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        z.TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5 = y.access$init(y0, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        z.TLS_KRB5_EXPORT_WITH_RC4_40_MD5 = y.access$init(y0, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        z.TLS_RSA_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_RSA_WITH_AES_128_CBC_SHA", 0x2F);
        z.TLS_DHE_DSS_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        z.TLS_DHE_RSA_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        z.TLS_DH_anon_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        z.TLS_RSA_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        z.TLS_DHE_DSS_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        z.TLS_DHE_RSA_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        z.TLS_DH_anon_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        z.TLS_RSA_WITH_NULL_SHA256 = y.access$init(y0, "TLS_RSA_WITH_NULL_SHA256", 59);
        z.TLS_RSA_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        z.TLS_RSA_WITH_AES_256_CBC_SHA256 = y.access$init(y0, "TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        z.TLS_DHE_DSS_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 0x40);
        z.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA = y.access$init(y0, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        z.TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA = y.access$init(y0, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        z.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA = y.access$init(y0, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        z.TLS_DHE_RSA_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        z.TLS_DHE_DSS_WITH_AES_256_CBC_SHA256 = y.access$init(y0, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        z.TLS_DHE_RSA_WITH_AES_256_CBC_SHA256 = y.access$init(y0, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        z.TLS_DH_anon_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        z.TLS_DH_anon_WITH_AES_256_CBC_SHA256 = y.access$init(y0, "TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        z.TLS_RSA_WITH_CAMELLIA_256_CBC_SHA = y.access$init(y0, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 0x84);
        z.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA = y.access$init(y0, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 0x87);
        z.TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA = y.access$init(y0, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 0x88);
        z.TLS_PSK_WITH_RC4_128_SHA = y.access$init(y0, "TLS_PSK_WITH_RC4_128_SHA", 0x8A);
        z.TLS_PSK_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_PSK_WITH_3DES_EDE_CBC_SHA", 0x8B);
        z.TLS_PSK_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        z.TLS_PSK_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_PSK_WITH_AES_256_CBC_SHA", 0x8D);
        z.TLS_RSA_WITH_SEED_CBC_SHA = y.access$init(y0, "TLS_RSA_WITH_SEED_CBC_SHA", 150);
        z.TLS_RSA_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_RSA_WITH_AES_128_GCM_SHA256", 0x9C);
        z.TLS_RSA_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_RSA_WITH_AES_256_GCM_SHA384", 0x9D);
        z.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 0x9E);
        z.TLS_DHE_RSA_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 0x9F);
        z.TLS_DHE_DSS_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 0xA2);
        z.TLS_DHE_DSS_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 0xA3);
        z.TLS_DH_anon_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_DH_anon_WITH_AES_128_GCM_SHA256", 0xA6);
        z.TLS_DH_anon_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_DH_anon_WITH_AES_256_GCM_SHA384", 0xA7);
        z.TLS_EMPTY_RENEGOTIATION_INFO_SCSV = y.access$init(y0, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 0xFF);
        z.TLS_FALLBACK_SCSV = y.access$init(y0, "TLS_FALLBACK_SCSV", 0x5600);
        z.TLS_ECDH_ECDSA_WITH_NULL_SHA = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_NULL_SHA", 0xC001);
        z.TLS_ECDH_ECDSA_WITH_RC4_128_SHA = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 0xC002);
        z.TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 0xC003);
        z.TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 0xC004);
        z.TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 0xC005);
        z.TLS_ECDHE_ECDSA_WITH_NULL_SHA = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_NULL_SHA", 0xC006);
        z.TLS_ECDHE_ECDSA_WITH_RC4_128_SHA = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 0xC007);
        z.TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 0xC008);
        z.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 0xC009);
        z.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 0xC00A);
        z.TLS_ECDH_RSA_WITH_NULL_SHA = y.access$init(y0, "TLS_ECDH_RSA_WITH_NULL_SHA", 0xC00B);
        z.TLS_ECDH_RSA_WITH_RC4_128_SHA = y.access$init(y0, "TLS_ECDH_RSA_WITH_RC4_128_SHA", 0xC00C);
        z.TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 0xC00D);
        z.TLS_ECDH_RSA_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 0xC00E);
        z.TLS_ECDH_RSA_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 0xC00F);
        z.TLS_ECDHE_RSA_WITH_NULL_SHA = y.access$init(y0, "TLS_ECDHE_RSA_WITH_NULL_SHA", 0xC010);
        z.TLS_ECDHE_RSA_WITH_RC4_128_SHA = y.access$init(y0, "TLS_ECDHE_RSA_WITH_RC4_128_SHA", 0xC011);
        z.TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 0xC012);
        z.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 0xC013);
        z.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 0xC014);
        z.TLS_ECDH_anon_WITH_NULL_SHA = y.access$init(y0, "TLS_ECDH_anon_WITH_NULL_SHA", 0xC015);
        z.TLS_ECDH_anon_WITH_RC4_128_SHA = y.access$init(y0, "TLS_ECDH_anon_WITH_RC4_128_SHA", 0xC016);
        z.TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA = y.access$init(y0, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 0xC017);
        z.TLS_ECDH_anon_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 0xC018);
        z.TLS_ECDH_anon_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 0xC019);
        z.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 0xC023);
        z.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384 = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 0xC024);
        z.TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 0xC025);
        z.TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384 = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 0xC026);
        z.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 0xC027);
        z.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384 = y.access$init(y0, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 0xC028);
        z.TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256 = y.access$init(y0, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 0xC029);
        z.TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384 = y.access$init(y0, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 0xC02A);
        z.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 0xC02B);
        z.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 0xC02C);
        z.TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 0xC02D);
        z.TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 0xC02E);
        z.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 0xC02F);
        z.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 0xC030);
        z.TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 0xC031);
        z.TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 0xC032);
        z.TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA = y.access$init(y0, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 0xC035);
        z.TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA = y.access$init(y0, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 0xC036);
        z.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = y.access$init(y0, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 0xCCA8);
        z.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = y.access$init(y0, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 0xCCA9);
        z.TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = y.access$init(y0, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 0xCCAA);
        z.TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256 = y.access$init(y0, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 0xCCAC);
        z.TLS_AES_128_GCM_SHA256 = y.access$init(y0, "TLS_AES_128_GCM_SHA256", 0x1301);
        z.TLS_AES_256_GCM_SHA384 = y.access$init(y0, "TLS_AES_256_GCM_SHA384", 0x1302);
        z.TLS_CHACHA20_POLY1305_SHA256 = y.access$init(y0, "TLS_CHACHA20_POLY1305_SHA256", 0x1303);
        z.TLS_AES_128_CCM_SHA256 = y.access$init(y0, "TLS_AES_128_CCM_SHA256", 0x1304);
        z.TLS_AES_128_CCM_8_SHA256 = y.access$init(y0, "TLS_AES_128_CCM_8_SHA256", 0x1305);
    }

    public z(String s, s s1) {
        super();
        this.a = s;
    }

    public static final Map access$getINSTANCES$cp() {
        return z.c;
    }

    public static final Comparator access$getORDER_BY_NAME$cp() {
        return z.b;
    }

    public static final z forJavaName(String s) {
        z z0;
        Class class0 = z.class;
        __monitor_enter(class0);
        try {
            z0 = z.Companion.forJavaName(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return z0;
    }

    public final String javaName() {
        return this.a;
    }

    @Override
    public String toString() {
        return this.a;
    }
}

