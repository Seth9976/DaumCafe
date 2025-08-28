package com.google.common.hash;

import java.io.OutputStream;
import java.nio.charset.Charset;

public abstract class r {
    public static OutputStream asOutputStream(U u0) {
        return new q(u0);
    }

    public static Funnel byteArrayFunnel() {
        return Funnels.ByteArrayFunnel.INSTANCE;
    }

    public static Funnel integerFunnel() {
        return Funnels.IntegerFunnel.INSTANCE;
    }

    public static Funnel longFunnel() {
        return Funnels.LongFunnel.INSTANCE;
    }

    public static Funnel sequentialFunnel(Funnel funnel0) {
        return new Funnels.SequentialFunnel(funnel0);
    }

    public static Funnel stringFunnel(Charset charset0) {
        return new Funnels.StringCharsetFunnel(charset0);
    }

    public static Funnel unencodedCharsFunnel() {
        return Funnels.UnencodedCharsFunnel.INSTANCE;
    }
}

