import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.ArrayList;

public class PasswordStorage {

    public void salvar(List<PasswordEntry> entradas) throws IOException {
        Gson convert = new Gson();
        String json = convert.toJson(entradas);

        try (FileWriter writer = new FileWriter("senhas.json")) {
            writer.write(json);
        }
    }

    public List<PasswordEntry> carregar() throws IOException {
        File arquivo = new File("senhas.json");

        if (!arquivo.exists()) {
            return new ArrayList<>(); // Retorna uma lista vazia se o arquivo não existir.
        }

        try (FileReader leitor = new FileReader(arquivo)) {
            Gson converter = new Gson();

            // Informa ao Gson que o JSON deve ser convertido em uma lista de PasswordEntry.
            Type tipoLista = new TypeToken<List<PasswordEntry>>() {}.getType();

            return converter.fromJson(leitor, tipoLista);
        }
    }
}
