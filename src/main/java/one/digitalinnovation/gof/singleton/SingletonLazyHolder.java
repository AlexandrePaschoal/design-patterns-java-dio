package one.digitalinnovation.gof.singleton;

public class SingletonLazyHolder {

    private SingletonLazyHolder() {
    }

    private static class InstanceHolder {
        public static final SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    public static SingletonLazyHolder getInstancia() {
        return InstanceHolder.instancia;
    }
}
