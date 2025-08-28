package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

public final class v3 implements J4 {
    public final u3 a;
    public int b;
    public int c;
    public int d;

    public v3(u3 u30) {
        super();
        this.d = 0;
        if(u30 == null) {
            throw new NullPointerException("input");
        }
        this.a = u30;
        u30.c = this;
    }

    public final void a(int v) {
        if(this.a.zzc() != v) {
            throw zzjq.zzh();
        }
    }

    public final void b(List list0, boolean z) {
        int v1;
        int v;
        if((this.b & 7) != 2) {
            throw zzjq.zza();
        }
        u3 u30 = this.a;
        if(list0 instanceof b4 && !z) {
            do {
                ((b4)list0).zza(this.zzp());
                if(u30.zzt()) {
                    return;
                }
                v = u30.zzi();
            }
            while(v == this.b);
            this.d = v;
            return;
        }
        do {
            list0.add((z ? this.zzr() : this.zzq()));
            if(u30.zzt()) {
                return;
            }
            v1 = u30.zzi();
        }
        while(v1 == this.b);
        this.d = v1;
    }

    public final void c(int v) {
        if((this.b & 7) != v) {
            throw zzjq.zza();
        }
    }

    public static void d(int v) {
        if((v & 3) != 0) {
            throw zzjq.zzg();
        }
    }

    public final void e(Object object0, I4 i40, B3 b30) {
        int v;
        try {
            v = this.c;
            this.c = this.b >>> 3 << 3 | 4;
            i40.zza(object0, this, b30);
            if(this.b != this.c) {
                throw zzjq.zzg();
            }
            this.c = v;
        }
        catch(Throwable throwable0) {
            this.c = v;
            throw throwable0;
        }
    }

    public static void f(int v) {
        if((v & 7) != 0) {
            throw zzjq.zzg();
        }
    }

    public final void g(Object object0, I4 i40, B3 b30) {
        u3 u30 = this.a;
        int v = u30.zzj();
        if(u30.a >= u30.b) {
            throw new zzjq("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int v1 = u30.zza(v);
        ++u30.a;
        i40.zza(object0, this, b30);
        u30.zzb(0);
        --u30.a;
        u30.zzc(v1);
    }

    public static v3 zza(u3 u30) {
        v3 v30 = u30.c;
        return v30 == null ? new v3(u30) : v30;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final double zza() {
        this.c(1);
        return this.a.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zza(Object object0, I4 i40, B3 b30) {
        this.c(3);
        this.e(object0, i40, b30);
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zza(List list0) {
        int v;
        u3 u30 = this.a;
        if(list0 instanceof i3) {
            if(list0 == null) {
                switch(this.b & 7) {
                    case 0: {
                        u30.zzu();
                        throw null;
                    }
                    case 2: {
                        u30.zzj();
                        u30.zzc();
                        u30.zzu();
                        throw null;
                    }
                    default: {
                        throw zzjq.zza();
                    }
                }
            }
            throw new ClassCastException();
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(Boolean.valueOf(u30.zzu()));
                    if(u30.zzt()) {
                        return;
                    }
                    v = u30.zzi();
                }
                while(v == this.b);
                this.d = v;
                return;
            }
            case 2: {
                int v1 = u30.zzj();
                int v2 = u30.zzc() + v1;
                do {
                    list0.add(Boolean.valueOf(u30.zzu()));
                }
                while(u30.zzc() < v2);
                this.a(v2);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    @Deprecated
    public final void zza(List list0, I4 i40, B3 b30) {
        int v = this.b;
        if((v & 7) != 3) {
            throw zzjq.zza();
        }
        while(true) {
            Object object0 = i40.zza();
            this.e(object0, i40, b30);
            i40.zzc(object0);
            list0.add(object0);
            u3 u30 = this.a;
            if(u30.zzt() || this.d != 0) {
                break;
            }
            int v1 = u30.zzi();
            if(v1 != v) {
                this.d = v1;
                return;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zza(Map map0, m4 m40, B3 b30) {
        this.c(2);
        int v = this.a.zzj();
        this.a.zza(v);
        throw null;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final float zzb() {
        this.c(5);
        return this.a.zzb();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzb(Object object0, I4 i40, B3 b30) {
        this.c(2);
        this.g(object0, i40, b30);
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzb(List list0) {
        int v;
        if((this.b & 7) != 2) {
            throw zzjq.zza();
        }
        do {
            list0.add(this.zzp());
            u3 u30 = this.a;
            if(u30.zzt()) {
                return;
            }
            v = u30.zzi();
        }
        while(v == this.b);
        this.d = v;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzb(List list0, I4 i40, B3 b30) {
        int v = this.b;
        if((v & 7) != 2) {
            throw zzjq.zza();
        }
        while(true) {
            Object object0 = i40.zza();
            this.g(object0, i40, b30);
            i40.zzc(object0);
            list0.add(object0);
            u3 u30 = this.a;
            if(u30.zzt() || this.d != 0) {
                break;
            }
            int v1 = u30.zzi();
            if(v1 != v) {
                this.d = v1;
                return;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzc() {
        int v = this.d;
        if(v != 0) {
            this.b = v;
            this.d = 0;
            return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
        }
        this.b = this.a.zzi();
        return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzc(List list0) {
        int v;
        u3 u30 = this.a;
        if(list0 instanceof y3) {
            if(list0 == null) {
                switch(this.b & 7) {
                    case 1: {
                        u30.zza();
                        throw null;
                    }
                    case 2: {
                        v3.f(u30.zzj());
                        u30.zzc();
                        u30.zza();
                        throw null;
                    }
                    default: {
                        throw zzjq.zza();
                    }
                }
            }
            throw new ClassCastException();
        }
        switch(this.b & 7) {
            case 1: {
                do {
                    list0.add(u30.zza());
                    if(u30.zzt()) {
                        return;
                    }
                    v = u30.zzi();
                }
                while(v == this.b);
                this.d = v;
                return;
            }
            case 2: {
                int v1 = u30.zzj();
                v3.f(v1);
                int v2 = u30.zzc();
                do {
                    list0.add(u30.zza());
                }
                while(u30.zzc() < v2 + v1);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzd() {
        return this.b;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzd(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof T3) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((T3)list0).zzd(u30.zzd());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((T3)list0).zzd(u30.zzd());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzd());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzd());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zze() {
        this.c(0);
        return this.a.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zze(List list0) {
        int v5;
        int v2;
        u3 u30 = this.a;
        if(list0 instanceof T3) {
            switch(this.b & 7) {
                case 2: {
                    int v = u30.zzj();
                    v3.d(v);
                    int v1 = u30.zzc();
                    do {
                        ((T3)list0).zzd(u30.zze());
                    }
                    while(u30.zzc() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw zzjq.zza();
                }
            }
            do {
                ((T3)list0).zzd(u30.zze());
                if(u30.zzt()) {
                    return;
                }
                v2 = u30.zzi();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 2: {
                int v3 = u30.zzj();
                v3.d(v3);
                int v4 = u30.zzc();
                do {
                    list0.add(u30.zze());
                }
                while(u30.zzc() < v4 + v3);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw zzjq.zza();
            }
        }
        do {
            list0.add(u30.zze());
            if(u30.zzt()) {
                return;
            }
            v5 = u30.zzi();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzf() {
        this.c(5);
        return this.a.zze();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzf(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof i4) {
            switch(this.b & 7) {
                case 1: {
                    do {
                        ((i4)list0).zza(u30.zzk());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    v3.f(v1);
                    int v2 = u30.zzc();
                    do {
                        ((i4)list0).zza(u30.zzk());
                    }
                    while(u30.zzc() < v2 + v1);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 1: {
                do {
                    list0.add(u30.zzk());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                v3.f(v4);
                int v5 = u30.zzc();
                do {
                    list0.add(u30.zzk());
                }
                while(u30.zzc() < v5 + v4);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzg() {
        this.c(0);
        return this.a.zzf();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzg(List list0) {
        int v2;
        u3 u30 = this.a;
        if(list0 instanceof K3) {
            if(list0 == null) {
                switch(this.b & 7) {
                    case 2: {
                        v3.d(u30.zzj());
                        u30.zzc();
                        u30.zzb();
                        throw null;
                    }
                    case 5: {
                        u30.zzb();
                        throw null;
                    }
                    default: {
                        throw zzjq.zza();
                    }
                }
            }
            throw new ClassCastException();
        }
        switch(this.b & 7) {
            case 2: {
                int v = u30.zzj();
                v3.d(v);
                int v1 = u30.zzc();
                do {
                    list0.add(u30.zzb());
                }
                while(u30.zzc() < v1 + v);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw zzjq.zza();
            }
        }
        do {
            list0.add(u30.zzb());
            if(u30.zzt()) {
                return;
            }
            v2 = u30.zzi();
        }
        while(v2 == this.b);
        this.d = v2;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzh() {
        this.c(5);
        return this.a.zzg();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzh(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof T3) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((T3)list0).zzd(u30.zzf());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((T3)list0).zzd(u30.zzf());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzf());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzf());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzi() {
        this.c(0);
        return this.a.zzh();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzi(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof i4) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((i4)list0).zza(u30.zzl());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((i4)list0).zza(u30.zzl());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzl());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzl());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final int zzj() {
        this.c(0);
        return this.a.zzj();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzj(List list0) {
        int v5;
        int v2;
        u3 u30 = this.a;
        if(list0 instanceof T3) {
            switch(this.b & 7) {
                case 2: {
                    int v = u30.zzj();
                    v3.d(v);
                    int v1 = u30.zzc();
                    do {
                        ((T3)list0).zzd(u30.zzg());
                    }
                    while(u30.zzc() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw zzjq.zza();
                }
            }
            do {
                ((T3)list0).zzd(u30.zzg());
                if(u30.zzt()) {
                    return;
                }
                v2 = u30.zzi();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 2: {
                int v3 = u30.zzj();
                v3.d(v3);
                int v4 = u30.zzc();
                do {
                    list0.add(u30.zzg());
                }
                while(u30.zzc() < v4 + v3);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw zzjq.zza();
            }
        }
        do {
            list0.add(u30.zzg());
            if(u30.zzt()) {
                return;
            }
            v5 = u30.zzi();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final long zzk() {
        this.c(1);
        return this.a.zzk();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzk(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof i4) {
            switch(this.b & 7) {
                case 1: {
                    do {
                        ((i4)list0).zza(u30.zzn());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    v3.f(v1);
                    int v2 = u30.zzc();
                    do {
                        ((i4)list0).zza(u30.zzn());
                    }
                    while(u30.zzc() < v2 + v1);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 1: {
                do {
                    list0.add(u30.zzn());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                v3.f(v4);
                int v5 = u30.zzc();
                do {
                    list0.add(u30.zzn());
                }
                while(u30.zzc() < v5 + v4);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final long zzl() {
        this.c(0);
        return this.a.zzl();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzl(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof T3) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((T3)list0).zzd(u30.zzh());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((T3)list0).zzd(u30.zzh());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzh());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzh());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final long zzm() {
        this.c(1);
        return this.a.zzn();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzm(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof i4) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((i4)list0).zza(u30.zzo());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((i4)list0).zza(u30.zzo());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzo());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzo());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final long zzn() {
        this.c(0);
        return this.a.zzo();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzn(List list0) {
        this.b(list0, false);
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final long zzo() {
        this.c(0);
        return this.a.zzp();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzo(List list0) {
        this.b(list0, true);
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final zzhu zzp() {
        this.c(2);
        return this.a.zzq();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzp(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof T3) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((T3)list0).zzd(u30.zzj());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((T3)list0).zzd(u30.zzj());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzj());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzj());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final String zzq() {
        this.c(2);
        return this.a.zzr();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final void zzq(List list0) {
        int v3;
        int v;
        u3 u30 = this.a;
        if(list0 instanceof i4) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((i4)list0).zza(u30.zzp());
                        if(u30.zzt()) {
                            return;
                        }
                        v = u30.zzi();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = u30.zzj();
                    int v2 = u30.zzc() + v1;
                    do {
                        ((i4)list0).zza(u30.zzp());
                    }
                    while(u30.zzc() < v2);
                    this.a(v2);
                    return;
                }
                default: {
                    throw zzjq.zza();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(u30.zzp());
                    if(u30.zzt()) {
                        return;
                    }
                    v3 = u30.zzi();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = u30.zzj();
                int v5 = u30.zzc() + v4;
                do {
                    list0.add(u30.zzp());
                }
                while(u30.zzc() < v5);
                this.a(v5);
                return;
            }
            default: {
                throw zzjq.zza();
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final String zzr() {
        this.c(2);
        return this.a.zzs();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final boolean zzs() {
        this.c(0);
        return this.a.zzu();
    }

    @Override  // com.google.android.gms.internal.measurement.J4
    public final boolean zzt() {
        u3 u30 = this.a;
        if(!u30.zzt()) {
            return this.b == this.c ? false : u30.zzd(this.b);
        }
        return false;
    }
}

