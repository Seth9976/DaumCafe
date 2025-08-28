package org.checkerframework.checker.units.qual;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Prefix extends Enum {
    private static final Prefix[] $VALUES;
    public static final enum Prefix atto;
    public static final enum Prefix centi;
    public static final enum Prefix deca;
    public static final enum Prefix deci;
    public static final enum Prefix exa;
    public static final enum Prefix femto;
    public static final enum Prefix giga;
    public static final enum Prefix hecto;
    public static final enum Prefix kilo;
    public static final enum Prefix mega;
    public static final enum Prefix micro;
    public static final enum Prefix milli;
    public static final enum Prefix nano;
    public static final enum Prefix one;
    public static final enum Prefix peta;
    public static final enum Prefix pico;
    public static final enum Prefix tera;
    public static final enum Prefix yocto;
    public static final enum Prefix yotta;
    public static final enum Prefix zepto;
    public static final enum Prefix zetta;

    static {
        Prefix.yotta = new Prefix("yotta", 0);
        Prefix.zetta = new Prefix("zetta", 1);
        Prefix.exa = new Prefix("exa", 2);
        Prefix.peta = new Prefix("peta", 3);
        Prefix.tera = new Prefix("tera", 4);
        Prefix.giga = new Prefix("giga", 5);
        Prefix.mega = new Prefix("mega", 6);
        Prefix.kilo = new Prefix("kilo", 7);
        Prefix.hecto = new Prefix("hecto", 8);
        Prefix.deca = new Prefix("deca", 9);
        Prefix.one = new Prefix("one", 10);
        Prefix.deci = new Prefix("deci", 11);
        Prefix.centi = new Prefix("centi", 12);
        Prefix.milli = new Prefix("milli", 13);
        Prefix.micro = new Prefix("micro", 14);
        Prefix.nano = new Prefix("nano", 15);
        Prefix.pico = new Prefix("pico", 16);
        Prefix.femto = new Prefix("femto", 17);
        Prefix.atto = new Prefix("atto", 18);
        Prefix.zepto = new Prefix("zepto", 19);
        Prefix.yocto = new Prefix("yocto", 20);
        Prefix.$VALUES = new Prefix[]{Prefix.yotta, Prefix.zetta, Prefix.exa, Prefix.peta, Prefix.tera, Prefix.giga, Prefix.mega, Prefix.kilo, Prefix.hecto, Prefix.deca, Prefix.one, Prefix.deci, Prefix.centi, Prefix.milli, Prefix.micro, Prefix.nano, Prefix.pico, Prefix.femto, Prefix.atto, Prefix.zepto, Prefix.yocto};
    }

    private Prefix(String s, int v) {
        super(s, v);
    }

    public static Prefix valueOf(String s) {
        return (Prefix)Enum.valueOf(Prefix.class, s);
    }

    public static Prefix[] values() {
        return (Prefix[])Prefix.$VALUES.clone();
    }
}

