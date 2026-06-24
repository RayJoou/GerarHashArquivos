/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gerarhash;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.MessageDigest;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author rayjo
 */
public class GerarHASH {

       public static void main(String[] args) {
        Path pastaInicial = Paths.get("C:\\ARQUIVOS");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
                                        .withZone(ZoneId.systemDefault());

        try {
            Files.walkFileTree(pastaInicial, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    String dataCriacao = formatter.format(attrs.creationTime().toInstant());
                    String dataModificacao = formatter.format(attrs.lastModifiedTime().toInstant());
                    String hash = calcularHash(file);

                    System.out.println("Nome do Arquivo: " + file.getFileName().toString());
                    System.out.println("Data Criação: " + dataCriacao);
                    System.out.println("Ultima Alteração: " + dataModificacao);
                    System.out.println("Hash (SHA-256): " + hash);
                    System.out.println("----------------------------------------------");

                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            System.err.println("Erro ao percorrer diretórios: " + e.getMessage());
        }
    }

    public static String calcularHash(Path path) {
        try (InputStream is = new FileInputStream(path.toFile())) {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] buffer = new byte[8192];
            int read;
            while ((read = is.read(buffer)) > 0) {
                digest.update(buffer, 0, read);
            }
            byte[] hashBytes = digest.digest();
            
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "Erro ao calcular hash";
        }
    }
    
}
