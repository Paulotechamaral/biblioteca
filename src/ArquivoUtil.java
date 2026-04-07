import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {

    public static <T> void salvar(String nomeArquivo, List<T> lista) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {

            out.writeObject(lista);

        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public static <T> List<T> carregar(String nomeArquivo) {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(nomeArquivo))) {

            return (List<T>) in.readObject();

        } catch (Exception e) {
            return new ArrayList<>(); // se não existir arquivo
        }
    }
}