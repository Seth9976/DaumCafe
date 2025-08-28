package U3;

public final class u {
    public final String schemeIdUri;
    public final String value;

    public u(String s, String s1) {
        super();
        this.schemeIdUri = s;
        this.value = s1;
    }

    @Override
    public String toString() {
        return this.schemeIdUri + ", " + this.value;
    }
}

