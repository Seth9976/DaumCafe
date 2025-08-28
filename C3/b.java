package c3;

public final class b extends e {
    public final Integer a;

    public b(Integer integer0) {
        super();
        this.a = integer0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof e) {
            Integer integer0 = ((e)object0).getProductId();
            return this.a == null ? integer0 == null : this.a.equals(integer0);
        }
        return false;
    }

    @Override  // c3.e
    public Integer getProductId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 1000003 : this.a.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
        return "ProductData{productId=" + this.a + "}";
    }
}

