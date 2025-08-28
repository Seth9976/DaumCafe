package com.google.android.gms.internal.measurement;

public final class h4 implements L4 {
    public final l4 a;
    public static final k4 b;

    static {
        h4.b = new k4();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public h4() {
        s4 s40;
        R3 r30;
        try {
            r30 = R3.zza();
            s40 = (s4)Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        }
        catch(Exception unused_ex) {
            s40 = h4.b;
        }
        l4 l40 = new l4();  // 初始化器: Ljava/lang/Object;-><init>()V
        l40.a = new s4[]{r30, s40};
        super();
        this.a = l40;
    }

    @Override  // com.google.android.gms.internal.measurement.L4
    public final I4 zza(Class class0) {
        K4.zza(class0);
        p4 p40 = this.a.zza(class0);
        Class class1 = Q3.class;
        if(((G4)p40).zzc()) {
            if(class1.isAssignableFrom(class0)) {
                r4 r40 = ((G4)p40).zza();
                return new x4(K4.zzb(), C3.a, r40);
            }
            Z4 z40 = K4.zza();
            D3 d30 = C3.b;
            if(d30 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            return new x4(z40, d30, ((G4)p40).zza());
        }
        if(class1.isAssignableFrom(class0)) {
            return j4.a[((G4)p40).zzb().ordinal()] == 1 ? v4.c(((G4)p40), B4.b, f4.b, K4.zzb(), null, q4.b) : v4.c(((G4)p40), B4.b, f4.b, K4.zzb(), C3.a, q4.b);
        }
        if(j4.a[((G4)p40).zzb().ordinal()] != 1) {
            y4 y40 = B4.a;
            d4 d40 = f4.a;
            Z4 z41 = K4.zza();
            D3 d31 = C3.b;
            if(d31 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            return v4.c(((G4)p40), y40, d40, z41, d31, q4.a);
        }
        return v4.c(((G4)p40), B4.a, f4.a, K4.zza(), null, q4.a);
    }
}

