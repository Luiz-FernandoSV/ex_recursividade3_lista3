package controller;

public class Controller{
    public Controller(){
        super();
    }
    
    /*
    Crie uma função recursiva que exiba o resultado da inversão de uma cadeia de caracteres
    Deve se utilizar a função SUBSTRING da Java
    (Ex.: entrada = teste ; saída = etset):
    O código deve trazer como comentários:
        • A condição de parada
        • Como escrever a função para o termo n em função do termo anterior
    */

    public String inverterString(String texto){
        if(texto.length() == 1){
            System.out.println("ultima string: "+texto);
            return texto;
            // Condição de parada: quando a string tiver apenas um unico caractere
            // retorna a ultima letra da string
        }
        // guarda a primeira letra da string
        String letra = texto.substring(0,1);
        // guarda o resto da string
        texto = texto.substring(1);
        // passo recursivo, envia o restante da string
        return inverterString(texto) + letra; // na volta, a ordem das letras estara invertida
    }

    // Ex: teste
    /*
        letra = t | texto = este
        letra = e | texto = ste
        letra = s | texto = te
        letra = t | texto = e
        texto.length = 1 | return e

        retornando as chamadas:
        e + t = et
        et + s = ets
        ets + e = etse
        etse + t = etset

        resultado = teste => etset 
    */
}