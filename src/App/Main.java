package App;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);

        Map<String, Integer> votos = new LinkedHashMap<>();

        System.out.println("Digite o caminho do arquivo: ");
        String path = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(path))){

            String linha = br.readLine();
            while (linha != null){
                String[] campo = linha.split(",");
                String nome = campo[0];
                int quantidade = Integer.parseInt(campo[1]);

                if (votos.containsKey(nome)){
                    int votosAntigos = votos.get(nome);
                    votos.put(nome, quantidade + votosAntigos);
                } else {
                    votos.put(nome, quantidade);
                }

                linha = br.readLine();
            }

            for (String key : votos.keySet()){
                System.out.println(key + ": " + votos.get(key));
            }
        } catch (IOException e){
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }
}
