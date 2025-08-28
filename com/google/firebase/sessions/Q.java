package com.google.firebase.sessions;

import G5.d;
import G5.i;

public final class q implements i {
    public final int a;

    public q(int v) {
        this.a = v;
        super();
    }

    @Override  // G5.i
    public final Object create(d d0) {
        switch(this.a) {
            case 0: {
                return FirebaseSessionsRegistrar.getComponents$lambda-0(d0);
            }
            case 1: {
                return FirebaseSessionsRegistrar.getComponents$lambda-1(d0);
            }
            case 2: {
                return FirebaseSessionsRegistrar.getComponents$lambda-2(d0);
            }
            case 3: {
                return FirebaseSessionsRegistrar.getComponents$lambda-3(d0);
            }
            case 4: {
                return FirebaseSessionsRegistrar.getComponents$lambda-4(d0);
            }
            default: {
                return FirebaseSessionsRegistrar.getComponents$lambda-5(d0);
            }
        }
    }
}

