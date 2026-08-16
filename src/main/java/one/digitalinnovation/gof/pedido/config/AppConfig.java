package one.digitalinnovation.gof.pedido.config;

public final class AppConfig {

    private static AppConfig instancia;

    private final String nomeAplicacao = "Sistema de Pedidos";

    private AppConfig() {
    }

    public static synchronized AppConfig getInstancia() {
        if (instancia == null) {
            instancia = new AppConfig();
        }
        return instancia;
    }

    public String getNomeAplicacao() {
        return nomeAplicacao;
    }
}
