package V3;

import j4.a;
import java.io.BufferedReader;
import java.util.NoSuchElementException;
import java.util.Queue;

public final class l {
    public final BufferedReader a;
    public final Queue b;
    public String c;

    public l(Queue queue0, BufferedReader bufferedReader0) {
        super();
        this.b = queue0;
        this.a = bufferedReader0;
    }

    public boolean hasNext() {
        if(this.c != null) {
            return true;
        }
        Queue queue0 = this.b;
        if(!queue0.isEmpty()) {
            this.c = (String)a.checkNotNull(queue0.poll());
            return true;
        }
        while(true) {
            String s = this.a.readLine();
            this.c = s;
            if(s == null) {
                break;
            }
            String s1 = s.trim();
            this.c = s1;
            if(!s1.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public String next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        String s = this.c;
        this.c = null;
        return s;
    }
}

