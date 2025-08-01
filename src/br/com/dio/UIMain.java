package br.com.dio;

import br.com.dio.ui.custom.screen.MainScreen;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toMap;

public class UIMain {

    public static void main(String[] args) {
        try {
            // Lê os dados do arquivo testes.txt
            String[] fileArgs = Files.readAllLines(Paths.get("testes.txt"))
                    .toArray(new String[0]);
            
            // Se args estiver vazio, usa os dados do arquivo
            String[] argsToUse = (args.length == 0) ? fileArgs : args;
            
            final var gameConfig = Stream.of(argsToUse)
                    .collect(toMap(k -> k.split(";")[0], v -> v.split(";")[1]));
            var mainsScreen = new MainScreen(gameConfig);
            mainsScreen.buildMainScreen();
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo testes.txt: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
