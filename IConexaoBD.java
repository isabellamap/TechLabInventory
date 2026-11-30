import java.sql.Connection;

public interface IConexaoBD {

    Connection obterConexao() throws FalhaConexaoBDException;
}