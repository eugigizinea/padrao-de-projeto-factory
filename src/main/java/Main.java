import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        UsuarioFactory usuarioFactory = new UsuarioFactory();
        Usuario usuario = usuarioFactory.create(UUID.randomUUID(), 19,
                "Giovanna", "Feminino");
        System.out.println(usuario);
    }
}
