import java.util.UUID;

public class UsuarioFactory implements Factory<Usuario>{
    public Usuario create(UUID id,int idade, String nome, String sexo){
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNome(nome);
        usuario.setIdade(idade);
        usuario.setSexo(sexo);
        return usuario;
    }

    @Override
    public Usuario create(Object[] args) {
        return null;
    }
}
