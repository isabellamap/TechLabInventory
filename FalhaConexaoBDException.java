import java.sql.SQLException;

public class FalhaConexaoBDException extends Exception {

    public FalhaConexaoBDException(String mensagem, SQLException causa) {
        super(mensagem, causa);
    }
}
