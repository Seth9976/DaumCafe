package N;

import java.util.Set;
import kotlin.collections.S0;
import kotlin.collections.U0;

public final class n {
    public static final int $stable;
    public static final n A;
    public static final n B;
    public static final n C;
    public static final m Companion;
    public static final n D;
    public static final n E;
    public static final n F;
    public static final n G;
    public static final n H;
    public static final n I;
    public static final n J;
    public static final n K;
    public final Set a;
    public static final n b;
    public static final n c;
    public static final n d;
    public static final n e;
    public static final n f;
    public static final n g;
    public static final n h;
    public static final n i;
    public static final n j;
    public static final n k;
    public static final n l;
    public static final n m;
    public static final n n;
    public static final n o;
    public static final n p;
    public static final n q;
    public static final n r;
    public static final n s;
    public static final n t;
    public static final n u;
    public static final n v;
    public static final n w;
    public static final n x;
    public static final n y;
    public static final n z;

    static {
        n.Companion = new m(null);
        n.$stable = 8;
        n.b = new n("username");
        n.c = new n("password");
        n.d = new n("emailAddress");
        n.e = new n("newUsername");
        n.f = new n("newPassword");
        n.g = new n("postalAddress");
        n.h = new n("postalCode");
        n.i = new n("creditCardNumber");
        n.j = new n("creditCardSecurityCode");
        n.k = new n("creditCardExpirationDate");
        n.l = new n("creditCardExpirationMonth");
        n.m = new n("creditCardExpirationYear");
        n.n = new n("creditCardExpirationDay");
        n.o = new n("addressCountry");
        n.p = new n("addressRegion");
        n.q = new n("addressLocality");
        n.r = new n("streetAddress");
        n.s = new n("extendedAddress");
        n.t = new n("extendedPostalCode");
        n.u = new n("personName");
        n.v = new n("personGivenName");
        n.w = new n("personFamilyName");
        n.x = new n("personMiddleName");
        n.y = new n("personMiddleInitial");
        n.z = new n("personNamePrefix");
        n.A = new n("personNameSuffix");
        n.B = new n("phoneNumber");
        n.C = new n("phoneNumberDevice");
        n.D = new n("phoneCountryCode");
        n.E = new n("phoneNational");
        n.F = new n("gender");
        n.G = new n("birthDateFull");
        n.H = new n("birthDateDay");
        n.I = new n("birthDateMonth");
        n.J = new n("birthDateYear");
        n.K = new n("smsOTPCode");
    }

    public n(String s) {
        this(S0.setOf(s));
    }

    public n(Set set0) {
        super();
        this.a = set0;
    }

    public final n plus$ui_release(n n0) {
        return new n(U0.plus(this.a, n0.a));
    }
}

