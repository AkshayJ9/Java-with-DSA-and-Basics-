// class - class -> extends
// class - interface -> implements
// interface - interface -> extends

interface Computer {
    void code();

}

class Laptop implements Computer {
    public void code() {
        System.out.println("code , compile, run");
    }
}

class Desktop implements Computer {
    public void code() {
        System.out.println("code,compile,run: Faster");
    }
}

class Developer {
    public void devApp(Computer lap) {
        lap.code();

        // System.out.println("Coding...");
    }

}

public class NeedOfInterface {
    public static void main(String[] args) {

        // This are called Interface Reference
        Computer lap = new Laptop();
        Computer desk = new Desktop();
        Developer Akshay = new Developer();
        // Akshay.devApp(lap);
        Akshay.devApp(lap);

    }
}